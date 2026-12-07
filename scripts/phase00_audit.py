#!/usr/bin/env python3
"""PlayPhoenix Phase 00 reproducible baseline and consistency auditor.

Pure Python 3.8+ standard library; no Android SDK, JDK, apktool, or jadx needed.

What it verifies against the original APK and the checked-in decompilation:
  1. Immutable reference integrity (original APK SHA-256, extracted classes*.dex
     byte-for-byte equality with APK entries, signing block and metadata hashes,
     and full coverage of all 3,112 APK ZIP entries against resources/).
  2. DEX <-> Java class and method traceability: class definitions, concrete
     bytecode methods, JADX top-level renames, package/directory consistency,
     decompiler stub (UnsupportedOperationException) inventory, JADX warnings,
     and known syntax-breaking constructs (?? types, truncated JADX method
     declarations, interface static initializers, plain try without catch/finally).
  3. Binary resources.arsc <-> decoded res/ and R.java consistency: every resource
     ID, value key, file key, qualifier directory, duplicate definitions within a
     configuration, file collisions, AAPT filename rules, private framework refs,
     unqualified vector drawables, pinned public IDs, custom layout view classes,
     XML / Java R.* reference resolution both against ARSC and against on-disk
     definitions alone (excluding values/public.xml), style parent resolution,
     and lossless <declare-styleable> recoverability from R.java int[] arrays.
  4. Binary AXML AndroidManifest.xml <-> decoded AndroidManifest.xml semantic
     equivalence, component class existence in DEX, Android 12+ exported audit,
     manifest resource reference resolution, duplicate original-package/authority
     declarations, and process split.
  5. Deterministic local-playback WAV fixture regeneration.
  6. Optional full Java 8 grammar parse of all sources via `--javalang`
     (requires `python3 -m pip install javalang`).

Typical usage:
    python3 scripts/phase00_audit.py --strict-snapshot   # Phase 00 gate
    python3 scripts/phase00_audit.py                     # after Phase 01+ edits begin
    python3 scripts/phase00_audit.py --json /tmp/phase00-report.json
"""

from __future__ import annotations

import argparse
import collections
import csv
import hashlib
import io
import json
import os
from pathlib import Path
import re
import struct
import subprocess
import sys
import time
import xml.etree.ElementTree as ET
import zipfile

REPO_ROOT = Path(__file__).resolve().parent.parent
APK_REL = "bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk"
APK_PATH = REPO_ROOT / APK_REL
APK_SHA256 = "472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01"
DEX_SHA256 = {
    "classes.dex": "70f6e65bebe12a5f734f1123794b2beb0b12a4a61cc0d8ef1d6ad029aca7ae6c",
    "classes2.dex": "9350a71d24127e366fc5baee556f00ef0a2289dd603e5c4180f633fa33ca3c17",
}
BASELINE_PATH = REPO_ROOT / "docs" / "phase00" / "baseline-checksums.json"
STUBS_TSV_PATH = REPO_ROOT / "docs" / "phase00" / "decompiler_stubs.tsv"
PUBLIC_ONLY_TSV_PATH = REPO_ROOT / "docs" / "phase00" / "public_only_symbols.tsv"
FIXTURE_REL = "tests/fixtures/tone_440hz_2s.wav"
ANDROID_NS = "{http://schemas.android.com/apk/res/android}"

# Reference inputs that must never be overwritten by build output or repairs.
IMMUTABLE_FILES = [
    APK_REL,
    "resources/classes.dex",
    "resources/classes2.dex",
    "resources/build-data.properties",
    "resources/android-support-multidex.version.txt",
    "resources/META-INF/CERT.RSA",
]

# Mutable decompilation trees: frozen in Phase 00 (--strict-snapshot), expected to
# receive reviewed repairs in Phases 01-03.
MUTABLE_TREES = [
    "sources",
    "resources/res",
    "resources/assets",
    "resources/AndroidManifest.xml",
    "PLAN.md",
]

PRIMITIVE_TYPES = {
    "V": "void",
    "Z": "boolean",
    "B": "byte",
    "S": "short",
    "C": "char",
    "I": "int",
    "J": "long",
    "F": "float",
    "D": "double",
}

# Resource types that AAPT/JADX serialize into values-*/ files rather than files
# named after the type. `color` is mixed (file ColorStateLists vs inline colors).
VALUE_TYPES = {
    "string",
    "bool",
    "integer",
    "dimen",
    "fraction",
    "plurals",
    "array",
    "style",
    "styleable",
    "attr",
    "id",
    "public",
}

# JADX-sanitized AAPT synthetic AnimatedVectorDrawable target names ($ is not a
# valid AAPT resource character, so JADX rewrites $avd_* -> res_0x7f..._avd_*).
JADX_AVD_RENAMES = {
    ("drawable", f"$avd_{action}_password__{i}"): (
        "drawable",
        f"res_0x7f0800{idx:02x}_avd_{action}_password__{i}",
    )
    for idx, (action, i) in enumerate(
        [(action, i) for action in ("hide", "show") for i in range(3)]
    )
}


# ---------------------------------------------------------------------------
# Result collection
# ---------------------------------------------------------------------------


class Report:
    def __init__(self) -> None:
        self.passed: list[tuple[str, str]] = []
        self.failed: list[tuple[str, str]] = []
        self.infos: list[tuple[str, str]] = []
        self.metrics: dict = {}

    def check(self, name: str, ok: bool, detail: str = "") -> bool:
        entry = (name, detail)
        if ok:
            self.passed.append(entry)
            print(f"PASS  {name}" + (f" — {detail}" if detail else ""))
        else:
            self.failed.append(entry)
            print(f"FAIL  {name}" + (f" — {detail}" if detail else ""))
        return ok

    def info(self, name: str, detail: str) -> None:
        self.infos.append((name, detail))
        print(f"INFO  {name} — {detail}")

    def metric(self, key: str, value) -> None:
        self.metrics[key] = value


# ---------------------------------------------------------------------------
# Low-level binary helpers (DEX, string pools, ARSC, AXML)
# ---------------------------------------------------------------------------


def sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def tree_digest(root: Path) -> tuple[str, int, int]:
    """Order-independent-content, order-dependent-path digest of a file or tree."""
    if root.is_file():
        data = root.read_bytes()
        return sha256_bytes(data), 1, len(data)
    entries = []
    count = 0
    total_bytes = 0
    for dirpath, dirnames, filenames in os.walk(root):
        dirnames.sort()
        for fname in sorted(filenames):
            full = Path(dirpath) / fname
            rel = full.relative_to(root).as_posix()
            digest = sha256_bytes(full.read_bytes())
            size = full.stat().st_size
            entries.append(f"{digest}  {rel}\n")
            count += 1
            total_bytes += size
    joined = "".join(entries).encode("utf-8")
    return sha256_bytes(joined), count, total_bytes


def read_uleb128(buf: bytes, pos: int) -> tuple[int, int]:
    result = 0
    shift = 0
    while True:
        b = buf[pos]
        pos += 1
        result |= (b & 0x7F) << shift
        if not (b & 0x80):
            return result, pos
        shift += 7


def read_string_pool(buf: bytes, off: int) -> tuple[list[str], int]:
    ctype, hsize, size = struct.unpack_from("<HHI", buf, off)
    if ctype != 0x0001:
        raise ValueError(f"Expected RES_STRING_POOL_TYPE at {off:#x}, got {ctype:#x}")
    scount, _style_count, flags, sstart, _ = struct.unpack_from("<IIIII", buf, off + 8)
    utf8 = bool(flags & 0x100)
    offsets = struct.unpack_from(f"<{scount}I", buf, off + hsize)
    base = off + sstart
    strings = []
    for o in offsets:
        p = base + o
        if utf8:
            x = buf[p]
            p += 2 if (x & 0x80) else 1  # UTF-16 length (1 or 2 bytes)
            blen = buf[p]
            p += 1
            if blen & 0x80:
                blen = ((blen & 0x7F) << 8) | buf[p]
                p += 1
            strings.append(buf[p : p + blen].decode("utf-8", "replace"))
        else:
            clen = struct.unpack_from("<H", buf, p)[0]
            p += 2
            if clen & 0x8000:
                clen = ((clen & 0x7FFF) << 16) | struct.unpack_from("<H", buf, p)[0]
                p += 2
            strings.append(buf[p : p + clen * 2].decode("utf-16le", "replace"))
    return strings, off + size


def desc_to_java(desc: str) -> str:
    dims = 0
    while desc.startswith("["):
        dims += 1
        desc = desc[1:]
    if desc in PRIMITIVE_TYPES:
        base = PRIMITIVE_TYPES[desc]
    elif desc.startswith("L") and desc.endswith(";"):
        base = desc[1:-1].replace("/", ".")
    else:
        base = desc
    return base + "[]" * dims


def parse_dex(name: str, buf: bytes) -> dict:
    if buf[:4] != b"dex\n":
        raise ValueError(f"{name}: not a DEX file")
    version = buf[4:7].decode("ascii")
    str_sz, str_off = struct.unpack_from("<II", buf, 0x38)
    type_sz, type_off = struct.unpack_from("<II", buf, 0x40)
    proto_sz, proto_off = struct.unpack_from("<II", buf, 0x48)
    meth_sz, meth_off = struct.unpack_from("<II", buf, 0x58)
    cls_sz, cls_off = struct.unpack_from("<II", buf, 0x60)

    strings = []
    for i in range(str_sz):
        p = struct.unpack_from("<I", buf, str_off + i * 4)[0]
        _, p = read_uleb128(buf, p)
        end = buf.index(b"\x00", p)
        strings.append(buf[p:end].decode("utf-8", "replace"))
    types = [strings[struct.unpack_from("<I", buf, type_off + i * 4)[0]] for i in range(type_sz)]

    protos = []
    for i in range(proto_sz):
        _, ret_idx, params_off = struct.unpack_from("<III", buf, proto_off + i * 12)
        params = []
        if params_off:
            n = struct.unpack_from("<I", buf, params_off)[0]
            params = [
                types[struct.unpack_from("<H", buf, params_off + 4 + k * 2)[0]]
                for k in range(n)
            ]
        protos.append((types[ret_idx], params))

    method_sigs = []
    for i in range(meth_sz):
        cidx, pidx, nidx = struct.unpack_from("<HHI", buf, meth_off + i * 8)
        ret, params = protos[pidx]
        method_sigs.append(
            f"{desc_to_java(types[cidx])}.{strings[nidx]}"
            f"({', '.join(desc_to_java(p) for p in params)}):{desc_to_java(ret)}"
        )

    class_defs: dict[str, str] = {}
    concrete_methods: set[str] = set()
    for i in range(cls_sz):
        cidx, _, _, _, _, _, cdata_off, _ = struct.unpack_from("<8I", buf, cls_off + i * 32)
        class_defs[types[cidx]] = name
        if not cdata_off:
            continue
        p = cdata_off
        sf, p = read_uleb128(buf, p)
        inf, p = read_uleb128(buf, p)
        dm, p = read_uleb128(buf, p)
        vm, p = read_uleb128(buf, p)
        for _ in range(sf + inf):
            _, p = read_uleb128(buf, p)
            _, p = read_uleb128(buf, p)
        for count in (dm, vm):
            midx = 0
            for _ in range(count):
                diff, p = read_uleb128(buf, p)
                _access, p = read_uleb128(buf, p)
                code_off, p = read_uleb128(buf, p)
                midx += diff
                if code_off:
                    concrete_methods.add(method_sigs[midx])

    return {
        "version": version,
        "types": set(types),
        "class_defs": class_defs,
        "concrete_methods": concrete_methods,
        "method_ref_count": meth_sz,
    }


DENSITIES = {
    120: "ldpi",
    160: "mdpi",
    213: "tvdpi",
    240: "hdpi",
    320: "xhdpi",
    480: "xxhdpi",
    640: "xxxhdpi",
}
ORIENTATIONS = {1: "port", 2: "land", 3: "square"}
SCREEN_SIZES = {1: "small", 2: "normal", 3: "large", 4: "xlarge"}
LONG_FLAGS = {1: "notlong", 2: "long"}
NIGHT_FLAGS = {1: "notnight", 2: "night"}
UI_TYPES = {1: "desk", 2: "car", 3: "television", 4: "appliance", 5: "watch", 6: "watch", 7: "vrheadset"}


def _unpack_locale_part(raw: bytes, is_region: bool = False) -> str:
    if raw[0] & 0x80:
        c0 = raw[1] & 0x1F
        c1 = ((raw[1] >> 5) & 0x07) | ((raw[0] & 0x03) << 3)
        c2 = (raw[0] >> 2) & 0x1F
        base = 0x30 if is_region else 0x60
        return "".join(chr(base + x) for x in (c0, c1, c2))
    return raw.rstrip(b"\x00").decode("ascii", "replace")


def decode_res_config(cfg: bytes) -> str:
    """Decode ResTable_config into AAPT directory qualifier syntax (JADX style)."""
    size = struct.unpack_from("<I", cfg, 0)[0]
    mcc, mnc = struct.unpack_from("<HH", cfg, 4)
    lang = _unpack_locale_part(cfg[8:10])
    region = _unpack_locale_part(cfg[10:12], is_region=True)
    orient = cfg[12] if size >= 13 else 0
    density = struct.unpack_from("<H", cfg, 14)[0] if size >= 16 else 0
    sdk = struct.unpack_from("<H", cfg, 24)[0] if size >= 26 else 0
    sl = cfg[28] if size >= 29 else 0
    uim = cfg[29] if size >= 30 else 0
    sw = struct.unpack_from("<H", cfg, 30)[0] if size >= 32 else 0
    wdp, hdp = struct.unpack_from("<HH", cfg, 32) if size >= 36 else (0, 0)
    script = cfg[36:40].rstrip(b"\x00").decode("ascii", "replace") if size >= 40 else ""
    sl2 = cfg[48] if size >= 49 else 0
    cm = cfg[49] if size >= 50 else 0

    q: list[str] = []
    if mcc:
        q.append(f"mcc{mcc}")
    if mnc:
        q.append(f"mnc{mnc}")
    if lang:
        if script:
            bcp = f"b+{lang}+{script}"
            if region:
                bcp += "+" + (region.upper() if len(region) == 2 else region)
            q.append(bcp)
        elif region:
            if len(region) == 2:
                q.append(f"{lang}-r{region.upper()}")
            else:
                q.append(f"b+{lang}+{region}")
        else:
            q.append(lang)
    layout_dir = (sl >> 6) & 0x03
    if layout_dir == 1:
        q.append("ldltr")
    elif layout_dir == 2:
        q.append("ldrtl")
    if sw:
        q.append(f"sw{sw}dp")
    if wdp:
        q.append(f"w{wdp}dp")
    if hdp:
        q.append(f"h{hdp}dp")
    screen_size = sl & 0x0F
    # JADX omits the default `normal` screen-size qualifier (e.g. layout-normal-land -> layout-land).
    if screen_size in SCREEN_SIZES and screen_size != 2:
        q.append(SCREEN_SIZES[screen_size])
    long_flag = (sl >> 4) & 0x03
    if long_flag in LONG_FLAGS:
        q.append(LONG_FLAGS[long_flag])
    if sl2 & 0x03 == 1:
        q.append("round")
    elif sl2 & 0x03 == 2:
        q.append("notround")
    wide_cg = (cm >> 2) & 0x03
    if wide_cg == 1:
        q.append("widecg")
    elif wide_cg == 2:
        q.append("nowidecg")
    if cm & 0x03 == 1:
        q.append("highdr")
    elif cm & 0x03 == 2:
        q.append("lowdr")
    if orient in ORIENTATIONS:
        q.append(ORIENTATIONS[orient])
    if (uim & 0x0F) in UI_TYPES:
        q.append(UI_TYPES[uim & 0x0F])
    night = (uim >> 4) & 0x03
    if night in NIGHT_FLAGS:
        q.append(NIGHT_FLAGS[night])
    if density == 0xFFFE:
        q.append("anydpi")
    elif density == 0xFFFF:
        q.append("nodpi")
    elif density in DENSITIES:
        q.append(DENSITIES[density])
    elif density:
        q.append(f"{density}dpi")
    if sdk:
        q.append(f"v{sdk}")
    return "-".join(q)


def parse_arsc(buf: bytes) -> dict:
    ctype, hsize, size = struct.unpack_from("<HHI", buf, 0)
    if ctype != 0x0002:
        raise ValueError("resources.arsc does not start with RES_TABLE_TYPE")
    global_strings, pos = read_string_pool(buf, hsize)
    entries_by_id: dict[int, tuple[str, str]] = {}
    values_by_key: dict[tuple[str, str], list[tuple[str, object]]] = collections.defaultdict(list)
    expected_dirs: set[str] = set()
    type_chunk_count = 0
    packages = []

    while pos < size:
        ct, hs, cs = struct.unpack_from("<HHI", buf, pos)
        if ct != 0x0200:
            pos += cs
            continue
        pkg_id = struct.unpack_from("<I", buf, pos + 8)[0]
        pkg_name = buf[pos + 12 : pos + 268].decode("utf-16le").split("\x00")[0]
        type_id_offset = struct.unpack_from("<I", buf, pos + 284)[0] if hs >= 288 else 0
        packages.append({"id": pkg_id, "name": pkg_name})

        ppos = pos + hs
        pend = pos + cs
        type_names: list[str] = []
        key_names: list[str] = []
        while ppos < pend:
            pct, phs, pcs = struct.unpack_from("<HHI", buf, ppos)
            if pct == 0x0001:
                pool, ppos = read_string_pool(buf, ppos)
                if not type_names:
                    type_names = pool
                else:
                    key_names = pool
                continue
            if pct == 0x0201:
                type_chunk_count += 1
                tid = buf[ppos + 8]
                tflags = buf[ppos + 9]
                ecount, entries_start = struct.unpack_from("<II", buf, ppos + 12)
                real_tid = tid + type_id_offset
                tname = type_names[tid - 1]
                cfg_size = struct.unpack_from("<I", buf, ppos + 20)[0]
                qual = decode_res_config(buf[ppos + 20 : ppos + 20 + cfg_size])
                suffix = "-" + qual if qual else ""
                chunk_has_file_value = False

                if tflags & 0x01:  # sparse
                    sparse_count = (phs - 20 - cfg_size) // 4
                    idx_off = ppos + 20 + cfg_size
                    pairs = []
                    for k in range(sparse_count):
                        eidx, off16 = struct.unpack_from("<HH", buf, idx_off + k * 4)
                        pairs.append((eidx, off16 * 4))
                elif tflags & 0x02:  # 16-bit offsets
                    offs16 = struct.unpack_from(f"<{ecount}H", buf, ppos + phs)
                    pairs = [(i, o * 4) for i, o in enumerate(offs16) if o != 0xFFFF]
                else:
                    offs = struct.unpack_from(f"<{ecount}I", buf, ppos + phs)
                    pairs = [(i, o) for i, o in enumerate(offs) if o != 0xFFFFFFFF]

                for eidx, eoff in pairs:
                    ep = ppos + entries_start + eoff
                    esize, eflags, key_idx = struct.unpack_from("<HHI", buf, ep)
                    kname = key_names[key_idx]
                    res_id = (pkg_id << 24) | (real_tid << 16) | eidx
                    entries_by_id[res_id] = (tname, kname)
                    if eflags & 0x0001:  # FLAG_COMPLEX (style/bag/plurals/array)
                        parent, mcount = struct.unpack_from("<II", buf, ep + 8)
                        items = []
                        for m in range(mcount):
                            mname, _, _, dtype, data = struct.unpack_from(
                                "<IHBBI", buf, ep + 16 + m * 12
                            )
                            items.append((mname, dtype, data))
                        val: object = ("complex", parent, items)
                    else:
                        _, _, dtype, data = struct.unpack_from("<HBBI", buf, ep + esize)
                        if dtype == 0x03:
                            val = global_strings[data]
                            if isinstance(val, str) and val.startswith("res/"):
                                chunk_has_file_value = True
                        elif dtype == 0x01:
                            val = ("ref", data)
                        else:
                            val = ("scalar", dtype, data)
                    values_by_key[(tname, kname)].append((qual, val))
                if tname == "color" and not chunk_has_file_value:
                    # Inline scalar colors (e.g. ARSC color-watch) are emitted by
                    # JADX into values-<qual>/colors.xml, not color-<qual>/.
                    expected_dirs.add("values" + suffix)
                else:
                    base_dir = "values" if tname in VALUE_TYPES else tname
                    expected_dirs.add(base_dir + suffix)
            if pcs == 0:
                break
            ppos += pcs
        if cs == 0:
            break
        pos += cs

    return {
        "packages": packages,
        "entries_by_id": entries_by_id,
        "values_by_key": values_by_key,
        "expected_dirs": expected_dirs,
        "type_chunk_count": type_chunk_count,
    }


def parse_axml_manifest(buf: bytes) -> ET.Element:
    ctype, hsize, size = struct.unpack_from("<HHI", buf, 0)
    if ctype != 0x0003:
        raise ValueError("AndroidManifest.xml in APK is not binary AXML")
    strings, pos = read_string_pool(buf, hsize)
    resmap: list[int] = []
    root = None
    stack: list[ET.Element] = []
    while pos < size:
        t, h, s = struct.unpack_from("<HHI", buf, pos)
        if t == 0x0180:
            resmap = list(struct.unpack_from(f"<{(s - h) // 4}I", buf, pos + h))
        elif t == 0x0102:
            (_, _, _, name_idx, attr_start, attr_size, attr_count, _, _, _) = struct.unpack_from(
                "<IIIIHHHHHH", buf, pos + 8
            )
            el = ET.Element(strings[name_idx])
            ap = pos + 16 + attr_start
            for i in range(attr_count):
                _, aname, araw, _, _, dtype, data = struct.unpack_from(
                    "<IIIHBBI", buf, ap + i * attr_size
                )
                an = strings[aname]
                rid = resmap[aname] if aname < len(resmap) else 0
                if araw != 0xFFFFFFFF:
                    val = strings[araw]
                elif dtype == 0x03:
                    val = strings[data]
                elif dtype == 0x01:
                    val = f"@res/0x{data:08x}"
                elif dtype == 0x02:
                    val = f"?res/0x{data:08x}"
                elif dtype == 0x12:
                    val = "true" if data else "false"
                elif dtype == 0x10:
                    val = str(data if data < 0x80000000 else data - 0x100000000)
                elif dtype == 0x11:
                    val = f"#hex/{data}"
                else:
                    val = f"#type/{dtype}/{data}"
                key = f"{ANDROID_NS}{an}" if rid else an
                el.set(key, val)
            if stack:
                stack[-1].append(el)
            else:
                root = el
            stack.append(el)
        elif t == 0x0103:
            stack.pop()
        pos += s
    if root is None:
        raise ValueError("Binary manifest had no root element")
    return root


# ---------------------------------------------------------------------------
# Source & resource analysis helpers
# ---------------------------------------------------------------------------


JAVA_NOISE_RE = re.compile(
    r'/\*.*?(?:\*/|\Z)|//[^\n]*|"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\\n])*\'',
    re.S,
)


def _blank_preserving_newlines(match: re.Match) -> str:
    token = match.group(0)
    has_newline = "\n" in token
    if token.startswith('"') or token.startswith("'"):
        # Keep the surrounding quotes so downstream checks still see a literal.
        if len(token) >= 2 and token[-1] == token[0]:
            if not has_newline:
                return token[0] + (" " * (len(token) - 2)) + token[-1]
            middle = re.sub(r"[^\n]", " ", token[1:-1])
            return token[0] + middle + token[-1]
        if not has_newline:
            return token[0] + (" " * (len(token) - 1))
        return token[0] + re.sub(r"[^\n]", " ", token[1:])
    if not has_newline:
        return " " * len(token)
    return re.sub(r"[^\n]", " ", token)


def strip_java_comments_and_literals(src: str) -> tuple[str, bool]:
    """Remove Java comments and literal bodies in C-speed regex passes.

    Preserves character offsets and line numbers. Returns
    (code_with_blanked_comments_and_string_bodies, has_unterminated_block_comment).
    """
    state = {"unterminated": False}

    def repl(match: re.Match) -> str:
        tok = match.group(0)
        if tok.startswith("/*") and not tok.endswith("*/"):
            state["unterminated"] = True
        return _blank_preserving_newlines(match)

    return JAVA_NOISE_RE.sub(repl, src), state["unterminated"]


BRACE_TOKEN_RE = re.compile(r"[{}]")


def find_plain_try_without_handler(code: str) -> list[int]:
    """Find `try { ... }` statements not followed by `catch` or `finally`."""
    if "try" not in code:
        return []
    bad_lines = []
    for m in re.finditer(r"\btry\s*\{", code):
        open_idx = code.index("{", m.start())
        depth = 1
        close_idx = len(code) - 1
        for tok in BRACE_TOKEN_RE.finditer(code, open_idx + 1):
            if tok.group(0) == "{":
                depth += 1
            else:
                depth -= 1
                if depth == 0:
                    close_idx = tok.start()
                    break
        tail = code[close_idx + 1 : close_idx + 200].lstrip()
        if not (tail.startswith("catch") or tail.startswith("finally")):
            bad_lines.append(code.count("\n", 0, m.start()) + 1)
    return bad_lines


def has_interface_static_initializer(code: str) -> list[int]:
    """Detect `static { ... }` blocks inside top-level interface bodies (illegal in Java)."""
    if "static" not in code or "interface " not in code:
        return []
    hits = []
    token_re = re.compile(r"\{|\}|\bstatic\s*\{")
    for m in re.finditer(r"\binterface\s+[\w$]+[^{]*\{", code):
        start = code.index("{", m.start())
        depth = 1
        for tok in token_re.finditer(code, start + 1):
            t = tok.group(0)
            if t == "{":
                depth += 1
            elif t == "}":
                depth -= 1
                if depth == 0:
                    break
            elif depth == 1:
                hits.append(code.count("\n", 0, tok.start()) + 1)
                depth += 1  # consume the static initializer's opening brace
    return hits


def classify_source(rel: str) -> str:
    if rel.startswith("com/google/android/music/"):
        return "app:com.google.android.music"
    if rel.startswith("com/google/android/gms/"):
        return "gms:com.google.android.gms"
    if rel.startswith("com/google/android/material/"):
        return "material:com.google.android.material"
    if rel.startswith("android/support/multidex/"):
        return "multidex:android.support.multidex"
    if rel.startswith("android/support/"):
        return "support:android.support"
    if rel.startswith("androidx/"):
        return "androidx:androidx"
    if rel.startswith("android/arch/"):
        return "arch:android.arch"
    if rel.startswith("com/google/android/exoplayer/"):
        return "exoplayer1:com.google.android.exoplayer"
    if rel.startswith(("com/google/common/", "com/google/flogger/")):
        return "guava:com.google.common"
    if rel.startswith("com/google/protobuf/"):
        return "protobuf:com.google.protobuf"
    if rel.startswith("com/fasterxml/"):
        return "jackson2:com.fasterxml.jackson"
    if rel.startswith("org/codehaus/"):
        return "jackson1:org.codehaus.jackson"
    if rel.startswith(("com/squareup/okhttp", "okio/")):
        return "okhttp_okio"
    if rel.startswith(("junit/", "org/junit/", "org/hamcrest/")):
        return "test_junit_hamcrest_embedded"
    if rel.startswith("com/android/volley/"):
        return "volley:com.android.volley"
    if rel.startswith("repackaged/"):
        return "repackaged:google-api-client"
    if rel.startswith("com/google/android/"):
        return "other:com.google.android.*"
    if rel.startswith("com/google/"):
        return "other:com.google.*"
    return "other:" + rel.split("/")[0]


CRITICAL_STUB_MARKERS = (
    "com/google/android/music/store/",
    "com/google/android/music/playback",
    "com/google/android/music/ui/HomeActivity",
    "com/google/android/music/ui/BaseActivity",
    "com/google/android/music/ui/mylibrary/",
    "com/google/android/music/ui/navigation/",
    "com/google/android/music/plugins/",
    "com/google/android/music/lifecycle/",
    "com/google/android/music/MusicApplication",
    "com/google/android/music/ApplicationSetup",
    "com/google/android/music/Factory",
    "com/google/android/music/SharedStrings",
    "com/google/android/music/preferences/",
    "com/google/android/music/utils/PermissionUtils",
    "android/support/v4/app/FragmentManagerImpl",
    "android/support/v4/app/FragmentTransition",
    "android/support/v7/app/AppCompatDelegateImpl",
    "android/support/v7/widget/RecyclerView",
    "androidx/viewpager/widget/ViewPager",
)


def class_in_dex(java_name: str, dex_descriptors: set[str]) -> bool:
    if not java_name or java_name.startswith(("android.", "com.android.internal.")):
        if ("L" + java_name.replace(".", "/") + ";") in dex_descriptors:
            return True
    parts = java_name.split(".")
    for split in range(len(parts), 0, -1):
        cand = ".".join(parts[:split]) + "".join("$" + p for p in parts[split:])
        if "L" + cand.replace(".", "/") + ";" in dex_descriptors:
            return True
    return False


def build_concrete_call_index(concrete: set[str]) -> dict[str, list[str]]:
    """Index `Cls.method(params):ret` by `method(params)` for O(1) bridge/rename lookup."""
    index: dict[str, list[str]] = collections.defaultdict(list)
    for sig in concrete:
        if "):" not in sig or "(" not in sig:
            continue
        head, _ret = sig.split("):", 1)
        cls_m, params = head.split("(", 1)
        dot = cls_m.rfind(".")
        if dot < 0:
            continue
        index[f"{cls_m[dot + 1:]}({params})"].append(sig)
    return index


def match_dex_concrete_method(
    sig: str, concrete: set[str], call_index: dict[str, list[str]]
) -> str:
    if sig in concrete:
        return "exact"
    if "):" not in sig or "(" not in sig:
        return "unmatched"
    head, ret = sig.split("):", 1)
    cls_m, params = head.split("(", 1)
    dot = cls_m.rfind(".")
    cls_part, mname = cls_m[:dot], cls_m[dot + 1 :]
    parts = [
        ("$" + p[len("AnonymousClass") :])
        if p.startswith("AnonymousClass") and p[len("AnonymousClass") :].isdigit()
        else p
        for p in cls_part.split(".")
    ]
    for split in range(len(parts), 0, -1):
        cand_cls = ".".join(parts[:split]) + "".join(
            p if p.startswith("$") else "$" + p for p in parts[split:]
        )
        cand = f"{cand_cls}.{mname}({params}):{ret}"
        if cand in concrete:
            return "normalized_inner_class"

    call_key = f"{mname}({params})"
    candidates = call_index.get(call_key, [])
    # Resolve the longest real DEX class prefix, then permit deeper anonymous or
    # JADX-renamed obfuscated inner segments (e.g. AnonymousClass1.C01831 -> $1$1,
    # C0200a -> obfuscated `$a`) and covariant bridge return types.
    for split in range(len(parts) - 1, 0, -1):
        prefix_cls = ".".join(parts[:split]) + "".join(
            p if p.startswith("$") else "$" + p for p in parts[split:]
        )
        prefix_dot = prefix_cls + "."
        for cand in candidates:
            cand_cls = cand.split(f".{call_key}:", 1)[0]
            if cand_cls == prefix_cls:
                return "normalized_bridge_return"
            if cand_cls.startswith(prefix_cls + "$") or cand_cls.startswith(
                ".".join(parts[:split]) + "."
            ):
                if "$" in cand_cls:
                    return "renamed_or_nested_dex_class"
    return "unmatched"


def normalize_jadx_key(t: str, name: str) -> tuple[str, str]:
    return JADX_AVD_RENAMES.get((t, name), (t, name))


# ---------------------------------------------------------------------------
# Audit stages
# ---------------------------------------------------------------------------


def audit_snapshot_and_dex(report: Report, apk: zipfile.ZipFile) -> dict:
    apk_bytes = (REPO_ROOT / APK_REL).read_bytes()
    actual_apk_sha = sha256_bytes(apk_bytes)
    report.check(
        "snapshot.original_apk_sha256",
        actual_apk_sha == APK_SHA256,
        f"{len(apk_bytes):,} bytes, sha256={actual_apk_sha[:16]}…",
    )

    # Verify APK v2 signing block magic immediately precedes central directory.
    eocd = apk_bytes.rfind(b"PK\x05\x06")
    has_v2 = False
    if eocd >= 0:
        cd_off = struct.unpack_from("<I", apk_bytes, eocd + 16)[0]
        has_v2 = apk_bytes[cd_off - 16 : cd_off] == b"APK Sig Block 42"
    report.check("snapshot.original_apk_v2_signature_present", has_v2)
    report.metric("apk", {"path": APK_REL, "size_bytes": len(apk_bytes), "sha256": actual_apk_sha, "v2_signed": has_v2})

    all_defs: dict[str, str] = {}
    all_types: set[str] = set()
    all_concrete: set[str] = set()
    dex_summary = {}
    duplicate_defs = []
    for name, expected_sha in DEX_SHA256.items():
        in_apk = apk.read(name)
        extracted_path = REPO_ROOT / "resources" / name
        extracted = extracted_path.read_bytes() if extracted_path.is_file() else b""
        sha = sha256_bytes(in_apk)
        report.check(
            f"dex.{name}_matches_apk_and_expected_hash",
            in_apk == extracted and sha == expected_sha,
            f"{len(in_apk):,} bytes, sha256={sha[:16]}…",
        )
        parsed = parse_dex(name, in_apk)
        for desc, src in parsed["class_defs"].items():
            if desc in all_defs:
                duplicate_defs.append(desc)
            all_defs[desc] = src
        all_types |= parsed["types"]
        all_concrete |= parsed["concrete_methods"]
        dex_summary[name] = {
            "version": parsed["version"],
            "size_bytes": len(in_apk),
            "sha256": sha,
            "class_defs": len(parsed["class_defs"]),
            "concrete_methods": len(parsed["concrete_methods"]),
        }
    report.check("dex.no_duplicate_class_definitions_across_dexes", not duplicate_defs, f"{len(duplicate_defs)} duplicates")
    report.metric("dex", {**dex_summary, "total_class_defs": len(all_defs), "total_concrete_methods": len(all_concrete)})

    native_entries = [
        n for n in apk.namelist() if n.startswith("lib/") or n.endswith(".so")
    ]
    report.check("apk.no_native_libraries_expected", not native_entries, f"{len(native_entries)} native entries")

    return {
        "class_defs": all_defs,
        "types": all_types,
        "concrete_methods": all_concrete,
    }


def _canonical_xml(el: ET.Element):
    return (
        el.tag,
        dict(sorted(el.attrib.items())),
        (el.text or "").strip(),
        [_canonical_xml(c) for c in el],
    )


def audit_non_res_apk_entries(report: Report, apk: zipfile.ZipFile, arsc: dict) -> None:
    """Account for every APK ZIP entry outside res/, classes*.dex, and the manifest."""
    names = set(apk.namelist())
    arsc_file_targets = {
        v
        for vals in arsc["values_by_key"].values()
        for _qual, v in vals
        if isinstance(v, str) and v.startswith("res/")
    }
    apk_res_entries = {n for n in names if n.startswith("res/")}
    report.check(
        "apk.every_res_zip_entry_is_an_arsc_file_target",
        arsc_file_targets == apk_res_entries,
        f"{len(apk_res_entries):,} APK res/* entries == {len(arsc_file_targets):,} ARSC file targets",
    )

    special = {"AndroidManifest.xml", "resources.arsc", "classes.dex", "classes2.dex"}
    other_apk = sorted(names - apk_res_entries - special)
    byte_exact = []
    crlf_normalized = []
    xml_reformatted = []
    mismatches = []
    for rel in other_apk:
        extracted = REPO_ROOT / "resources" / rel
        if not extracted.is_file():
            mismatches.append((rel, "missing in resources/"))
            continue
        apk_bytes = apk.read(rel)
        local_bytes = extracted.read_bytes()
        if apk_bytes == local_bytes:
            byte_exact.append(rel)
        elif apk_bytes.replace(b"\r\n", b"\n") == local_bytes:
            crlf_normalized.append(rel)
        elif rel.endswith(".xml"):
            try:
                same_xml = _canonical_xml(ET.fromstring(apk_bytes)) == _canonical_xml(
                    ET.fromstring(local_bytes)
                )
            except ET.ParseError as exc:
                mismatches.append((rel, f"XML parse error: {exc}"))
            else:
                if same_xml:
                    xml_reformatted.append(rel)
                else:
                    mismatches.append((rel, "XML content differs"))
        else:
            mismatches.append((rel, "content differs"))

    extracted_non_res = sorted(
        p.relative_to(REPO_ROOT / "resources").as_posix()
        for p in (REPO_ROOT / "resources").rglob("*")
        if p.is_file() and "res" not in p.relative_to(REPO_ROOT / "resources").parts[:1]
    )
    orphans = sorted(set(extracted_non_res) - set(other_apk) - special)

    report.check(
        "apk.all_non_res_payload_files_accounted_for",
        not mismatches and not orphans,
        f"{len(byte_exact)} byte-exact, {len(crlf_normalized)} CRLF->LF normalized "
        f"({crlf_normalized}), {len(xml_reformatted)} reformatted XML assets "
        f"({xml_reformatted}); {len(mismatches)} mismatches, {len(orphans)} orphans",
    )
    report.metric(
        "apk_payload",
        {
            "total_zip_entries": len(names),
            "res_zip_entries": len(apk_res_entries),
            "non_res_byte_exact": byte_exact,
            "non_res_crlf_normalized": crlf_normalized,
            "non_res_xml_reformatted": xml_reformatted,
            "orphan_resource_files": orphans,
        },
    )


def _javalang_parse_one(path_str: str):
    import javalang
    from javalang.parser import JavaSyntaxError

    text = Path(path_str).read_text(encoding="utf-8", errors="replace")
    try:
        javalang.parse.parse(text)
        return None
    except JavaSyntaxError as exc:
        return (path_str, f"{exc.description} at {exc.at}")
    except Exception as exc:  # pragma: no cover - defensive
        return (path_str, f"{type(exc).__name__}: {exc}")


def audit_sources(report: Report, dex: dict, use_javalang: bool, strict_snapshot: bool = True) -> dict:
    sources_root = REPO_ROOT / "sources"
    java_files = sorted(p for p in sources_root.rglob("*.java") if p.is_file())
    all_defs = dex["class_defs"]
    dex_desc_set = set(all_defs)
    concrete = dex["concrete_methods"]
    call_index = build_concrete_call_index(concrete)

    pkg_mismatches = []
    top_level_map: dict[str, list[str]] = collections.defaultdict(list)
    renamed_top_level = {}
    unmatched_top_level = []
    nested_without_source = []
    bucket_files = collections.Counter()
    bucket_bytes = collections.Counter()
    bucket_uoe = collections.Counter()
    styleable_ref_files: dict[str, str] = {}
    styleable_r_bodies: dict[str, str] = {}
    loaded_from = collections.Counter()
    jadx_warn_kinds = collections.Counter()
    jadx_info_kinds = collections.Counter()
    jadx_error_files = []
    stubs = []
    stub_match_kinds = collections.Counter()
    bare_uoe_total = 0
    other_uoe_total = 0
    unknown_type_decls = []
    unbalanced_paren_files = []
    truncated_method_decls = []
    interface_static_inits = []
    orphan_try_blocks = []
    hidden_api_imports = collections.defaultdict(list)
    apache_http_app_imports = 0
    buildconfig_refs = 0
    r_java_files = []
    native_load_files = []
    java8_apis = collections.Counter()
    api19_java_apis = collections.Counter()
    r_class_fields = []
    java_r_refs = []
    renamed_comment_count = 0
    total_bytes = 0

    hidden_import_re = re.compile(
        r"^import\s+(android\.view\.ViewDebug|dalvik\.system\.VMStack|sun\.misc\.Unsafe|libcore\.[\w.]+)\s*;",
        re.M,
    )
    uoe_re = re.compile(r'throw new UnsupportedOperationException\("Method not decompiled: ([^"]+)"\);')
    renamed_re = re.compile(r"/\* renamed from: ([\w.$]+)\s+reason: [^*]+ \*/")

    for full in java_files:
        rel = full.relative_to(sources_root).as_posix()
        raw = full.read_bytes()
        total_bytes += len(raw)
        txt = raw.decode("utf-8", errors="replace")
        bucket = classify_source(rel)
        bucket_files[bucket] += 1
        bucket_bytes[bucket] += len(raw)

        if full.name == "R.java":
            r_java_files.append(rel)

        pkg_m = re.search(r"^package\s+([\w.]+)\s*;", txt, re.M)
        pkg = pkg_m.group(1) if pkg_m else ""
        expected_dir = pkg.replace(".", "/")
        actual_dir = str(Path(rel).parent).replace("\\", "/")
        if expected_dir != ("" if actual_dir == "." else actual_dir):
            pkg_mismatches.append((rel, pkg))

        stem = full.name[:-5]
        top_desc = f"L{pkg.replace('.', '/')}/{stem};" if pkg else f"L{stem};"
        top_level_map[top_desc].append(rel)
        rm = renamed_re.search(txt)
        if rm:
            orig_desc = "L" + rm.group(1).replace(".", "/") + ";"
            if top_desc not in all_defs and orig_desc in all_defs:
                renamed_top_level[top_desc] = orig_desc
        eff_desc = renamed_top_level.get(top_desc, top_desc)
        if eff_desc not in all_defs:
            unmatched_top_level.append((rel, top_desc))
        elif all_defs[eff_desc] in ("classes.dex", "classes2.dex"):
            loaded_from[all_defs[eff_desc]] += 1

        renamed_comment_count += txt.count("/* renamed from: ")
        if "JADX ERROR" in txt:
            jadx_error_files.append(rel)

        code, _unterminated = strip_java_comments_and_literals(txt)
        paren_delta = code.count("(") - code.count(")")
        if paren_delta != 0:
            unbalanced_paren_files.append((rel, paren_delta))
            for lm in re.finditer(
                r"^[ \t]*(?:public|protected|private)\b[^\n;{}()]*\([ \t]*$", code, re.M
            ):
                truncated_method_decls.append(
                    (rel, code.count("\n", 0, lm.start()) + 1)
                )

        for wm in re.finditer(r"/\* JADX WARN: ([^*\n]+?)\s*(?:\*/|\n)", txt):
            msg = wm.group(1)
            if msg.startswith("Code restructure failed"):
                kind = "Code restructure failed"
            elif msg.startswith("Can't rename method to resolve collision"):
                kind = "Can't rename method to resolve collision"
            elif msg.startswith("Multi-variable type inference failed"):
                kind = "Multi-variable type inference failed"
            elif msg.startswith("Type inference failed for:"):
                kind = "Type inference failed for"
            elif msg.startswith("Removed duplicated region for block:"):
                kind = "Removed duplicated region for block"
            elif msg.startswith("Can't fix incorrect switch cases order"):
                kind = "Can't fix incorrect switch cases order"
            elif "call moved to the top of the method" in msg:
                kind = "Constructor call moved to top of method"
            elif msg.startswith("Illegal instructions before constructor call"):
                kind = "Illegal instructions before constructor call"
            elif msg.startswith("Unsupported multi-entry loop pattern"):
                kind = "Unsupported multi-entry loop pattern"
            elif msg.startswith("Can't wrap try/catch for region:"):
                kind = "Can't wrap try/catch for region"
            elif msg.startswith("Incorrect types in method signature:"):
                kind = "Incorrect types in method signature"
            elif msg.startswith("Finally extract failed"):
                kind = "Finally extract failed"
            else:
                kind = msg.split(":")[0][:60]
            jadx_warn_kinds[kind] += 1

        for im in re.finditer(r"/\* JADX INFO: ([^*]+?) \*/", txt):
            msg = im.group(1)
            jadx_info_kinds[msg.split(":")[0] if ":" in msg else msg] += 1

        file_uoes = 0
        for um in uoe_re.finditer(txt):
            sig = um.group(1)
            line_no = txt.count("\n", 0, um.start()) + 1
            match_kind = match_dex_concrete_method(sig, concrete, call_index)
            stub_match_kinds[match_kind] += 1
            is_critical = rel.startswith(CRITICAL_STUB_MARKERS)
            stubs.append(
                {
                    "file": rel,
                    "line": line_no,
                    "bucket": bucket,
                    "startup_library_playback_candidate": "yes" if is_critical else "no",
                    "dex_verification": match_kind,
                    "method": sig,
                }
            )
            file_uoes += 1
        bucket_uoe[bucket] += file_uoes

        bare_uoe_total += len(re.findall(r"throw\s+new\s+UnsupportedOperationException\(\s*\)\s*;", code))
        other_uoe_total += (
            len(re.findall(r"throw\s+new\s+UnsupportedOperationException\s*\(", code))
            - file_uoes
            - len(re.findall(r"throw\s+new\s+UnsupportedOperationException\(\s*\)\s*;", code))
        )

        for qm in re.finditer(r"(?<![?\w])\?\?\s+[\w$]+\s*(?:=|;|,)", code):
            unknown_type_decls.append((rel, code.count("\n", 0, qm.start()) + 1))
        si = has_interface_static_initializer(code)
        if si:
            interface_static_inits.append((rel, si))
        ot = find_plain_try_without_handler(code)
        if ot:
            orphan_try_blocks.append((rel, ot))

        for hm in hidden_import_re.finditer(code):
            hidden_api_imports[hm.group(1)].append(rel)

        if bucket == "app:com.google.android.music":
            apache_http_app_imports += len(re.findall(r"^import\s+org\.apache\.http\.", code, re.M))

        buildconfig_refs += len(re.findall(r"\bBuildConfig\b", code))
        if re.search(r"\bSystem\.loadLibrary\(|\bSystem\.load\(", code) or re.search(
            r"\bnative\s+[\w.<>\[\]]+\s+\w+\s*\(", code
        ):
            native_load_files.append(rel)

        for label, pat in (
            ("lambda", r"(?:\([^()]*\)|\b\w+)\s*->"),
            ("method_reference", r"[\w)\]]::(?:new|\w+)"),
            ("java.util.stream", r"\bjava\.util\.stream\b"),
            ("java.util.function", r"\bjava\.util\.function\b"),
            ("java.time", r"\bjava\.time\b"),
            ("java.util.Optional", r"\bjava\.util\.Optional\b"),
            ("default_interface_method", r"^[ \t]*(?:public[ \t]+)?default[ \t]+[\w<>\[\], ?]+[ \t]+\w+[ \t]*\("),
        ):
            if re.search(pat, code, re.M if label == "default_interface_method" else 0):
                java8_apis[label] += 1
        for label, pat in (
            ("AutoCloseable", r"\bAutoCloseable\b"),
            ("Throwable.addSuppressed", r"\.addSuppressed\("),
            ("java.util.Objects", r"\bObjects\.(?:requireNonNull|equals|hash|toString)\("),
        ):
            if re.search(pat, code):
                api19_java_apis[label] += 1

        if full.name == "R.java":
            for cm in re.finditer(r"static final class (\w+)\s*\{(.*?)\n    \}", txt, re.S):
                tname, body = cm.group(1), cm.group(2)
                if tname == "styleable":
                    styleable_r_bodies[rel] = body
                    continue
                for em in re.finditer(r"int (\w+)\s*=\s*(0x[0-9a-fA-F]+);", body):
                    r_class_fields.append((rel, tname, em.group(1), int(em.group(2), 16)))
        else:
            if re.search(r"\bR\.styleable\.", code):
                styleable_ref_files[rel] = bucket
            for rm2 in re.finditer(r"(?<![\w.])((?:[a-zA-Z_][\w]*\.)*)R\.(\w+)\.(\w+)", code):
                prefix, tname, kname = rm2.group(1), rm2.group(2), rm2.group(3)
                if tname == "styleable" or prefix == "android.":
                    continue
                java_r_refs.append((rel, tname, kname))

    duplicate_top = {k: v for k, v in top_level_map.items() if len(v) > 1}
    for desc in all_defs:
        if desc.startswith("["):
            continue
        if desc not in top_level_map and desc not in renamed_top_level.values() and "$" not in desc:
            nested_without_source.append(desc)

    javalang_errors = None
    if use_javalang:
        try:
            import javalang  # noqa: F401
        except ImportError:
            report.check(
                "java.javalang_available",
                False,
                "Install with `python3 -m pip install javalang` to run --javalang",
            )
        else:
            import multiprocessing as mp

            with mp.Pool(min(4, os.cpu_count() or 2)) as pool:
                results = pool.map(
                    _javalang_parse_one, [str(p) for p in java_files], chunksize=50
                )
            javalang_errors = [
                (str(Path(item[0]).relative_to(sources_root)), item[1])
                for item in results
                if item is not None
            ]
            report.info(
                "java.javalang_parse",
                f"{len(java_files) - len(javalang_errors)}/{len(java_files)} parse cleanly; "
                f"{len(javalang_errors)} files have grammar errors (expected 15 at baseline)",
            )
            report.check(
                "java.javalang_baseline_error_count",
                len(javalang_errors) <= 15,
                f"{len(javalang_errors)} files (Phase 00 baseline: <=15)",
            )

    report.check("java.no_package_directory_mismatches", not pkg_mismatches, f"{len(pkg_mismatches)} mismatches")
    report.check("java.no_duplicate_top_level_types", not duplicate_top, f"{len(duplicate_top)} duplicates")
    report.check(
        "java.every_top_level_type_traces_to_dex",
        not unmatched_top_level,
        f"{len(top_level_map)} Java files -> DEX ({len(renamed_top_level)} via JADX renamed-from)",
    )
    nested_msg = (
        f"{len(all_defs) - len(top_level_map)} DEX classes are nested/anonymous inside Java files"
        if not nested_without_source
        else f"{len(nested_without_source)} non-nested DEX classes lack Java files"
    )
    if strict_snapshot:
        report.check("dex.all_non_nested_classes_have_java_files", not nested_without_source, nested_msg)
    elif nested_without_source:
        report.info(
            "dex.non_nested_classes_without_java_files",
            f"{len(nested_without_source)} classes replaced/removed since Phase 00 (allowed in non-strict mode when Maven artifacts supply them)",
        )
    else:
        report.check("dex.all_non_nested_classes_have_java_files", True, nested_msg)
    report.check(
        "java.all_decompiler_stubs_trace_to_concrete_dex_bytecode",
        stub_match_kinds.get("unmatched", 0) == 0,
        f"{len(stubs)} stubs: {dict(stub_match_kinds)}",
    )
    report.check("java.no_native_loaders_or_methods", not native_load_files, f"{len(native_load_files)} files")
    report.check("java.no_buildconfig_references", buildconfig_refs == 0, f"{buildconfig_refs} references")
    report.check(
        "java.syntax_breakers_within_phase00_baseline",
        len(unknown_type_decls) <= 15
        and len({f for f, _ in unknown_type_decls}) <= 9
        and len(unbalanced_paren_files) <= 2
        and len(truncated_method_decls) <= 4
        and len(interface_static_inits) <= 1
        and len(orphan_try_blocks) <= 3,
        f"?? decls={len(unknown_type_decls)}/15 in {len({f for f,_ in unknown_type_decls})}/9 files, "
        f"truncated method decls={len(truncated_method_decls)}/4 in {len(unbalanced_paren_files)}/2 files, "
        f"interface static {{}}={len(interface_static_inits)}/1, orphan try={len(orphan_try_blocks)}/3",
    )

    report.metric(
        "java",
        {
            "files": len(java_files),
            "bytes": total_bytes,
            "loaded_from_dex": dict(loaded_from),
            "bucket_files": dict(sorted(bucket_files.items())),
            "bucket_bytes": dict(sorted(bucket_bytes.items())),
            "uoe_decompiler_stubs": len(stubs),
            "uoe_stub_files": len({s["file"] for s in stubs}),
            "uoe_stub_buckets": dict(sorted(bucket_uoe.items())),
            "uoe_stub_dex_verification": dict(stub_match_kinds),
            "uoe_bare": bare_uoe_total,
            "uoe_other_message": other_uoe_total,
            "jadx_warn_kinds": dict(jadx_warn_kinds.most_common()),
            "jadx_warn_total": sum(jadx_warn_kinds.values()),
            "jadx_info_kinds": dict(jadx_info_kinds.most_common()),
            "jadx_error_files": jadx_error_files,
            "renamed_from_comments": renamed_comment_count,
            "renamed_top_level_count": len(renamed_top_level),
            "unknown_type_declarations": unknown_type_decls,
            "unbalanced_paren_files": unbalanced_paren_files,
            "truncated_method_declarations": truncated_method_decls,
            "interface_static_initializers": interface_static_inits,
            "orphan_try_blocks": orphan_try_blocks,
            "hidden_api_imports": {k: sorted(set(v)) for k, v in hidden_api_imports.items()},
            "apache_http_app_imports": apache_http_app_imports,
            "r_java_files": r_java_files,
            "embedded_junit_hamcrest_files": bucket_files["test_junit_hamcrest_embedded"],
            "java8_apis": dict(java8_apis),
            "api19_java_apis": dict(api19_java_apis),
            "javalang_errors": javalang_errors,
        },
    )
    return {
        "stubs": stubs,
        "r_class_fields": r_class_fields,
        "java_r_refs": java_r_refs,
        "r_java_files": r_java_files,
        "styleable_ref_files": styleable_ref_files,
        "styleable_r_bodies": styleable_r_bodies,
        "top_level_map": top_level_map,
        "renamed_top_level": renamed_top_level,
    }


def audit_resources(report: Report, arsc: dict, java_info: dict, dex: dict) -> dict:
    res_root = REPO_ROOT / "resources" / "res"
    entries_by_id: dict[int, tuple[str, str]] = arsc["entries_by_id"]
    values_by_key: dict[tuple[str, str], list] = arsc["values_by_key"]
    arsc_keys = {normalize_jadx_key(t, n) for (t, n) in values_by_key}
    style_underscore_names = {n.replace(".", "_") for t, n in arsc_keys if t == "style"}

    file_res_keys_arsc = set()
    for key, vals in values_by_key.items():
        if any(isinstance(v, str) and v.startswith("res/") for _, v in vals):
            file_res_keys_arsc.add(normalize_jadx_key(*key))

    decoded_file_keys = set()
    plus_id_decls: set[str] = set()
    invalid_file_names = []
    file_collisions = []
    duplicate_value_defs = []
    empty_resource_files = []
    unqualified_vectors = []
    private_framework_refs = []
    custom_views_missing = []
    fragments_missing = []
    public_pinned_ids = 0
    xml_parse_errors = []
    missing_xml_refs = []
    local_xml_refs = []
    style_parent_refs = []
    xml_local_ref_count = 0
    res_file_count = 0
    res_xml_count = 0
    dir_counts = collections.Counter()
    dex_desc_set = set(dex["class_defs"])

    xml_ref_re = re.compile(
        r"(?<![\w:])([@?])(\+)?(?:(android):)?([a-zA-Z_][\w]*)/([a-zA-Z0-9_.$-]+)"
    )

    def check_xml_refs(rel: str, text: str) -> None:
        nonlocal xml_local_ref_count
        stripped = re.sub(r"<!--.*?-->", "", text, flags=re.S)
        for m in xml_ref_re.finditer(stripped):
            _sig, plus, pkg, t, name = m.groups()
            if pkg == "android":
                if "*android:" in m.group(0):
                    private_framework_refs.append((rel, m.group(0)))
                continue
            if plus == "+":
                continue
            xml_local_ref_count += 1
            local_xml_refs.append((rel, t, name))
            if (t, name) not in arsc_keys:
                if not (t == "style" and name in style_underscore_names):
                    missing_xml_refs.append((rel, t, name))

    all_dirs = sorted(d for d in os.listdir(res_root) if (res_root / d).is_dir())
    for d in all_dirs:
        base_type = d.split("-")[0]
        dpath = res_root / d
        files = sorted(f for f in os.listdir(dpath) if (dpath / f).is_file())
        res_file_count += len(files)
        dir_counts[base_type] += len(files)
        if base_type == "values":
            defs: dict[tuple[str, str], list[str]] = collections.defaultdict(list)
            for f in files:
                rel = f"res/{d}/{f}"
                text = (dpath / f).read_text(encoding="utf-8", errors="replace")
                if not f.endswith(".xml"):
                    continue
                res_xml_count += 1
                check_xml_refs(rel, text)
                try:
                    root_el = ET.fromstring(text)
                except ET.ParseError as exc:
                    xml_parse_errors.append((rel, str(exc)))
                    continue
                if len(root_el) == 0 and not (root_el.text or "").strip():
                    empty_resource_files.append(rel)
                for el in root_el:
                    tag = el.tag
                    name = el.attrib.get("name")
                    if tag == "public":
                        if "id" in el.attrib:
                            public_pinned_ids += 1
                        continue
                    if tag == "declare-styleable":
                        defs[("styleable", name or "")].append(f)
                        for child in el:
                            if child.tag == "attr" and "name" in child.attrib:
                                an = child.attrib["name"]
                                if not an.startswith("android:"):
                                    # Reference-form <attr name="x"/> (no format/type and
                                    # no enum/flag children) points at an attr defined
                                    # elsewhere; AAPT2 does not treat it as a definition,
                                    # so it must not count as a duplicate value.
                                    carries_definition = "format" in child.attrib or any(
                                        g.tag in ("enum", "flag") for g in child
                                    )
                                    if carries_definition:
                                        defs[("attr", an)].append(f"{f}#{name}")
                        continue
                    if tag == "style":
                        parent = el.attrib.get("parent", "")
                        if parent and not parent.startswith(("@android:", "android:")):
                            p_name = parent[7:] if parent.startswith("@style/") else parent
                            if p_name:
                                style_parent_refs.append((rel, name or "", p_name))
                    if tag == "item":
                        t = el.attrib.get("type", "")
                    elif tag == "array":
                        t = "array"
                    else:
                        t = tag
                    if name:
                        defs[(t, name)].append(f)
            for key, origins in defs.items():
                if len(origins) > 1:
                    duplicate_value_defs.append((d, key, origins))
        else:
            seen_names: dict[str, list[str]] = collections.defaultdict(list)
            for f in files:
                stem = f[:-6] if f.endswith(".9.png") else os.path.splitext(f)[0]
                seen_names[stem].append(f)
                decoded_file_keys.add((base_type, stem))
                if not re.fullmatch(r"[a-z0-9_]+", stem):
                    invalid_file_names.append((d, f))
                if not f.endswith(".xml"):
                    continue
                rel = f"res/{d}/{f}"
                text = (dpath / f).read_text(encoding="utf-8", errors="replace")
                res_xml_count += 1
                check_xml_refs(rel, text)
                stripped_no_comments = re.sub(r"<!--.*?-->", "", text, flags=re.S)
                plus_id_decls.update(re.findall(r"@\+id/([A-Za-z0-9_]+)", stripped_no_comments))
                try:
                    ET.fromstring(text)
                except ET.ParseError as exc:
                    xml_parse_errors.append((rel, str(exc)))
                if "@*android:" in text or "?*android:" in text:
                    private_framework_refs.append((rel, "@*android:"))
                if "<vector" in text and base_type == "drawable" and "v21" not in d and "anydpi" not in d:
                    unqualified_vectors.append(rel)
                if base_type == "layout":
                    for cv in set(re.findall(r"<([a-zA-Z_][\w.]*\.[a-zA-Z_][\w.$]*)[\s>]", text)):
                        if not cv.startswith(("android.", "com.android.internal.")) and not class_in_dex(cv, dex_desc_set):
                            custom_views_missing.append((cv, rel))
                    for fm in re.finditer(r"<fragment\b[^>]*android:name=\"([^\"]+)\"", text):
                        if not class_in_dex(fm.group(1), dex_desc_set):
                            fragments_missing.append((fm.group(1), rel))
            for stem, flist in seen_names.items():
                if len(flist) > 1:
                    file_collisions.append((d, stem, flist))

    decoded_value_keys = set()
    for d in all_dirs:
        if not d.startswith("values"):
            continue
        for f in os.listdir(res_root / d):
            if not f.endswith(".xml"):
                continue
            try:
                root_el = ET.parse(res_root / d / f).getroot()
            except ET.ParseError:
                continue
            for el in root_el:
                tag = el.tag
                name = el.attrib.get("name")
                if not name:
                    continue
                if tag == "declare-styleable":
                    decoded_value_keys.add(("styleable", name))
                    for c in el:
                        if c.tag == "attr" and "name" in c.attrib and not c.attrib["name"].startswith("android:"):
                            decoded_value_keys.add(("attr", c.attrib["name"]))
                elif tag == "public":
                    decoded_value_keys.add((el.attrib.get("type", ""), name))
                elif tag == "style":
                    decoded_value_keys.add((tag, name))
                elif tag == "item":
                    decoded_value_keys.add((el.attrib.get("type", ""), name))
                else:
                    decoded_value_keys.add(("array" if tag == "array" else tag, name))

    # Re-collect value definitions EXCLUDING <public> pins and <declare-styleable> names,
    # so on-disk AAPT2 resolution is proven even after values/public.xml is removed.
    defined_value_keys: set[tuple[str, str]] = set()
    for d in all_dirs:
        if not d.startswith("values"):
            continue
        for f in os.listdir(res_root / d):
            if not f.endswith(".xml") or f == "public.xml":
                continue
            try:
                root_el = ET.parse(res_root / d / f).getroot()
            except ET.ParseError:
                continue
            for el in root_el:
                name = el.attrib.get("name")
                if not name or el.tag in ("public", "declare-styleable"):
                    continue
                if el.tag == "item":
                    t = el.attrib.get("type", "")
                elif el.tag == "array":
                    t = "array"
                else:
                    t = el.tag
                defined_value_keys.add((t, name))

    # AAPT2 also defines R.id.* wherever @+id/<name> appears in non-values XML.
    on_disk_keys = decoded_file_keys | defined_value_keys | {("id", n) for n in plus_id_decls}
    public_only_symbols = sorted(arsc_keys - on_disk_keys)
    public_only_set = set(public_only_symbols)
    effective_keys = on_disk_keys | public_only_set
    on_disk_style_underscore = {n.replace(".", "_") for t, n in effective_keys if t == "style"}

    def resolves_on_disk(t: str, n: str) -> bool:
        return (t, n) in effective_keys or (t == "style" and n in on_disk_style_underscore)

    missing_on_disk_xml = [(rel, t, n) for rel, t, n in local_xml_refs if not resolves_on_disk(t, n)]
    missing_on_disk_parents = [
        (rel, s, p) for rel, s, p in style_parent_refs if not resolves_on_disk("style", p)
    ]
    missing_on_disk_java_r = [
        (rel, t, n) for rel, t, n in java_info["java_r_refs"] if not resolves_on_disk(t, n)
    ]

    nonfile_arsc = {k for k in arsc_keys if k not in file_res_keys_arsc}
    missing_nonfile = sorted(nonfile_arsc - (decoded_value_keys | {("id", n) for n in plus_id_decls}))
    missing_files = sorted(file_res_keys_arsc - decoded_file_keys)
    extra_files = sorted(decoded_file_keys - file_res_keys_arsc)

    r_mismatches = []
    for rel, t, n, val in java_info["r_class_fields"]:
        actual = entries_by_id.get(val)
        if actual is None:
            r_mismatches.append((rel, t, n, hex(val), None))
            continue
        at, an = normalize_jadx_key(*actual)
        if at != t or an.replace(".", "_") != n:
            r_mismatches.append((rel, t, n, hex(val), actual))

    missing_java_r = []
    for rel, t, n in java_info["java_r_refs"]:
        if (t, n) in arsc_keys or (t == "style" and n in style_underscore_names):
            continue
        missing_java_r.append((rel, t, n))

    decoded_dirs = set(all_dirs)
    missing_dirs = sorted(arsc["expected_dirs"] - decoded_dirs)

    report.check("res.all_xml_well_formed", not xml_parse_errors, f"{res_xml_count} res XML files")
    report.check("res.all_arsc_value_keys_decoded", not missing_nonfile, f"{len(nonfile_arsc)} value keys, {len(missing_nonfile)} missing")
    report.check("res.all_arsc_file_keys_decoded", not missing_files and not extra_files, f"{len(file_res_keys_arsc)} file keys (incl. 6 JADX $avd_* renames)")
    report.check("res.all_arsc_qualifier_dirs_present", not missing_dirs, f"{len(decoded_dirs)} decoded dirs, {len(missing_dirs)} ARSC dirs missing")
    report.check("res.no_duplicate_value_definitions_per_config", not duplicate_value_defs, f"{len(duplicate_value_defs)} duplicates")
    report.check("res.no_file_name_collisions_per_config", not file_collisions, f"{len(file_collisions)} collisions")
    report.check("res.all_file_names_valid_for_aapt", not invalid_file_names, f"{len(invalid_file_names)} invalid names")
    report.check("res.r_java_non_styleable_fields_match_arsc", not r_mismatches, f"{len(java_info['r_class_fields']):,} fields across {len(java_info['r_java_files'])} R.java files")
    report.check("res.all_local_xml_refs_resolve", not missing_xml_refs, f"{xml_local_ref_count:,} local XML references")
    report.check("res.all_local_java_r_refs_resolve", not missing_java_r, f"{len(java_info['java_r_refs']):,} Java R.* references")
    report.check(
        "res.all_refs_resolve_with_public_only_symbols_accounted_for",
        not missing_on_disk_xml and not missing_on_disk_parents and not missing_on_disk_java_r,
        f"{len(on_disk_keys):,} on-disk symbols + {len(public_only_symbols)} public-only symbols; "
        f"{len(missing_on_disk_xml)} XML ref gaps, "
        f"{len(missing_on_disk_parents)} style-parent gaps ({len(style_parent_refs)} checked), "
        f"{len(missing_on_disk_java_r)} Java R gaps",
    )
    report.check("res.no_private_android_resource_refs", not private_framework_refs, f"{len(private_framework_refs)} private refs")
    report.check("res.all_layout_custom_views_and_fragments_in_dex", not custom_views_missing and not fragments_missing, f"{len(custom_views_missing)} missing views, {len(fragments_missing)} missing fragments")
    styleable_info = audit_styleable_recovery(report, arsc, java_info)

    report.metric(
        "resources",
        {
            "res_files": res_file_count,
            "res_xml_files": res_xml_count,
            "res_dirs": len(decoded_dirs),
            "files_by_base_type": dict(sorted(dir_counts.items())),
            "arsc_packages": arsc["packages"],
            "arsc_type_chunks": arsc["type_chunk_count"],
            "arsc_unique_ids": len(entries_by_id),
            "arsc_keys_by_type": dict(
                sorted(collections.Counter(t for t, _ in values_by_key).items())
            ),
            "arsc_file_keys": len(file_res_keys_arsc),
            "arsc_nonfile_keys": len(nonfile_arsc),
            "public_xml_pinned_ids": public_pinned_ids,
            "plus_id_declarations": len(plus_id_decls),
            "on_disk_symbols": len(on_disk_keys),
            "public_only_symbols_by_type": dict(
                sorted(collections.Counter(t for t, _ in public_only_symbols).items())
            ),
            "empty_resource_xml_files": empty_resource_files,
            "unqualified_vector_drawables": unqualified_vectors,
            "jadx_avd_renames": {f"{t}/{n}": f"{nt}/{nn}" for (t, n), (nt, nn) in JADX_AVD_RENAMES.items()},
            "missing_dirs": missing_dirs,
            "styleable_recovery": styleable_info,
        },
    )
    return {
        "entries_by_id": entries_by_id,
        "on_disk_keys": on_disk_keys,
        "public_only_symbols": public_only_symbols,
        "resolves_on_disk": resolves_on_disk,
        "styleable_info": styleable_info,
    }


def verify_public_only_tsv(
    report: Report,
    arsc: dict,
    public_only_symbols: list[tuple[str, str]],
    write_tsv: bool,
    strict_snapshot: bool,
) -> None:
    id_to_key = arsc["entries_by_id"]
    normalized_to_raw: dict[tuple[str, str], tuple[str, str]] = {}
    for raw_key in arsc["values_by_key"]:
        normalized_to_raw.setdefault(normalize_jadx_key(*raw_key), raw_key)

    rows = []
    for t, n in public_only_symbols:
        if t == "id":
            kind = "id_without_values_item_or_plus_id"
            targets = ""
        else:
            kind = "jadx_dropped_alias"
            targets = "; ".join(
                f"{qual or 'default'} -> "
                + (
                    f"@{id_to_key[v[1]][0]}/{id_to_key[v[1]][1]}"
                    if isinstance(v, tuple) and v[0] == "ref" and v[1] in id_to_key
                    else repr(v)
                )
                for qual, v in arsc["values_by_key"].get(
                    normalized_to_raw.get((t, n), (t, n)), []
                )
            )
        rows.append({"type": t, "name": n, "kind": kind, "arsc_targets": targets})

    buf = io.StringIO()
    writer = csv.DictWriter(
        buf, fieldnames=["type", "name", "kind", "arsc_targets"], delimiter="\t", lineterminator="\n"
    )
    writer.writeheader()
    writer.writerows(rows)
    content = buf.getvalue()

    if write_tsv:
        PUBLIC_ONLY_TSV_PATH.parent.mkdir(parents=True, exist_ok=True)
        PUBLIC_ONLY_TSV_PATH.write_text(content, encoding="utf-8")
        report.info(
            "public_only_symbols.tsv_written",
            f"{len(rows)} rows -> {PUBLIC_ONLY_TSV_PATH.relative_to(REPO_ROOT)}",
        )
        return

    if not PUBLIC_ONLY_TSV_PATH.is_file():
        report.check("res.public_only_symbols_manifest_present", False, "file missing")
        return

    recorded = PUBLIC_ONLY_TSV_PATH.read_text(encoding="utf-8")
    if strict_snapshot:
        report.check(
            "res.public_only_symbols_manifest_up_to_date",
            recorded == content and len(rows) == 297,
            f"{len(rows)} symbols exist only in values/public.xml "
            "(296 ids + 1 layout alias at Phase 00); must be materialized before removing public.xml",
        )
    else:
        recorded_rows = list(csv.DictReader(io.StringIO(recorded), delimiter="\t"))
        allowed = {(r["type"], r["name"]) for r in recorded_rows}
        unexpected = set(public_only_symbols) - allowed
        report.check(
            "res.public_only_symbols_ratchet",
            not unexpected,
            f"{len(public_only_symbols)}/{len(allowed)} public-only symbols remain "
            "(0 once Phase 01 materializes ids.xml and layout aliases); "
            f"{len(unexpected)} unexpected new public-only symbols",
        )


def audit_styleable_recovery(report: Report, arsc: dict, java_info: dict) -> dict:
    """JADX omits <declare-styleable> from res/values (compile-time only in Android).

    Verify every styleable int[] in R.java maps to known local/platform attrs with
    in-range index constants, so Phase 01 can regenerate app/library styleables.
    """
    attr_names_arsc = {n for (t, n) in arsc["values_by_key"] if t == "attr"}
    total_arrays = 0
    total_entries = 0
    platform_attr_ids: set[int] = set()
    missing_attrs = []
    bad_indices = []

    for rel, body in sorted(java_info["styleable_r_bodies"].items()):
        arrays = {
            name: [tok.strip() for tok in vals.split(",") if tok.strip()]
            for name, vals in re.findall(
                r"public static final int\[\]\s+(\w+)\s*=\s*\{([^}]*)\}", body
            )
        }
        if not arrays:
            continue
        indices = [
            (n, int(v, 0))
            for n, v in re.findall(
                r"public static final int\s+(\w+)\s*=\s*(0x[0-9a-fA-F]+|\d+);", body
            )
        ]
        names_longest_first = sorted(arrays, key=len, reverse=True)
        total_arrays += len(arrays)
        for name, toks in arrays.items():
            total_entries += len(toks)
            for tok in toks:
                if tok.startswith("android.R.attr."):
                    continue
                if tok.startswith("R.attr."):
                    if tok[len("R.attr."):] not in attr_names_arsc:
                        missing_attrs.append((rel, name, tok))
                elif re.fullmatch(r"(?:[\w.]+\.)?R\.attr\.\w+", tok):
                    if tok.split("R.attr.", 1)[1] not in attr_names_arsc:
                        missing_attrs.append((rel, name, tok))
                elif re.fullmatch(r"\d+", tok):
                    rid = int(tok)
                    if (rid >> 24) != 0x01:
                        missing_attrs.append((rel, name, tok))
                    else:
                        platform_attr_ids.add(rid)
                else:
                    missing_attrs.append((rel, name, tok))
        for idx_name, idx_val in indices:
            owner = next((n for n in names_longest_first if idx_name.startswith(n + "_")), None)
            if owner is None or idx_val >= len(arrays[owner]):
                bad_indices.append((rel, idx_name, idx_val, owner))

    consumer_buckets = collections.Counter(java_info["styleable_ref_files"].values())
    report.check(
        "res.styleable_arrays_recoverable_from_r_java",
        not missing_attrs and not bad_indices,
        f"{total_arrays:,} arrays / {total_entries:,} entries in {len(java_info['styleable_r_bodies'])} "
        f"R.java files ({len(platform_attr_ids)} platform attrs); {len(missing_attrs)} unresolved attrs, "
        f"{len(bad_indices)} bad indices; {len(java_info['styleable_ref_files'])} non-R.java files "
        f"reference R.styleable (must restore <declare-styleable> or Maven R in Phase 01)",
    )
    return {
        "arrays": total_arrays,
        "entries": total_entries,
        "platform_attr_ids": len(platform_attr_ids),
        "consumer_files": len(java_info["styleable_ref_files"]),
        "consumer_buckets": dict(sorted(consumer_buckets.items())),
    }


MANIFEST_ENUMS: dict[str, dict[int, str]] = {
    "protectionLevel": {
        0: "normal",
        1: "dangerous",
        2: "signature",
        3: "signatureOrSystem",
        16: "privileged",
    },
    "launchMode": {0: "standard", 1: "singleTop", 2: "singleTask", 3: "singleInstance"},
    "screenOrientation": {
        -1: "unspecified",
        0: "landscape",
        1: "portrait",
        2: "user",
        3: "behind",
        4: "sensor",
        5: "nosensor",
        6: "sensorLandscape",
        7: "sensorPortrait",
        8: "reverseLandscape",
        9: "reversePortrait",
        10: "fullSensor",
        11: "userLandscape",
        12: "userPortrait",
        13: "fullUser",
        14: "locked",
    },
}

CONFIG_CHANGE_FLAGS = {
    "mcc": 0x0001,
    "mnc": 0x0002,
    "locale": 0x0004,
    "touchscreen": 0x0008,
    "keyboard": 0x0010,
    "keyboardHidden": 0x0020,
    "navigation": 0x0040,
    "orientation": 0x0080,
    "screenLayout": 0x0100,
    "uiMode": 0x0200,
    "screenSize": 0x0400,
    "smallestScreenSize": 0x0800,
    "density": 0x1000,
    "layoutDirection": 0x2000,
    "colorMode": 0x4000,
    "grammaticalGender": 0x8000,
    "fontScale": 0x40000000,
}

WINDOW_SOFT_INPUT_FLAGS = {
    "stateUnspecified": 0x00,
    "stateUnchanged": 0x01,
    "stateHidden": 0x02,
    "stateAlwaysHidden": 0x03,
    "stateVisible": 0x04,
    "stateAlwaysVisible": 0x05,
    "adjustUnspecified": 0x00,
    "adjustResize": 0x10,
    "adjustPan": 0x20,
    "adjustNothing": 0x30,
}

# Framework styles referenced by this manifest's binary AXML.
FRAMEWORK_STYLE_IDS = {
    0x0103000F: "@android:style/Theme.Translucent",
    0x01030010: "@android:style/Theme.Translucent.NoTitleBar",
    0x01030055: "@android:style/Theme.NoDisplay",
}


def _parse_int_value(val: str):
    if val.startswith("#hex/"):
        return int(val.split("/")[1])
    try:
        return int(val, 10)
    except ValueError:
        return None


def normalize_manifest_attr(el: ET.Element, key: str, val: str, entries_by_id: dict) -> str:
    aname = key[len(ANDROID_NS) :] if key.startswith(ANDROID_NS) else key

    if val.startswith("@res/0x"):
        rid = int(val[len("@res/0x") :], 16)
        if rid in entries_by_id:
            t, n = normalize_jadx_key(*entries_by_id[rid])
            return f"@{t}/{n}".replace(".", "_") if t == "style" else f"@{t}/{n}"
        if rid in FRAMEWORK_STYLE_IDS:
            return FRAMEWORK_STYLE_IDS[rid].replace(".", "_")
        return f"@framework/0x{rid:08x}"

    if aname in MANIFEST_ENUMS:
        num = _parse_int_value(val)
        if num is not None:
            base = num & 0x0F if aname == "protectionLevel" else num
            resolved = MANIFEST_ENUMS[aname].get(base)
            if resolved is not None:
                if aname == "protectionLevel" and num == 3:
                    return "signatureOrSystem"
                return resolved

    if aname == "configChanges":
        num = _parse_int_value(val)
        if num is None:
            num = 0
            for token in val.split("|"):
                num |= CONFIG_CHANGE_FLAGS.get(token.strip(), 0)
        return f"mask:{num}"

    if aname == "windowSoftInputMode":
        num = _parse_int_value(val)
        if num is None:
            state = adj = 0
            for token in val.split("|"):
                token = token.strip()
                if token in ("adjustResize", "adjustPan", "adjustNothing", "adjustUnspecified"):
                    adj = WINDOW_SOFT_INPUT_FLAGS[token]
                else:
                    state = WINDOW_SOFT_INPUT_FLAGS.get(token, 0)
            num = state | adj
        return f"mask:{num}"

    if aname in ("name", "targetActivity") and el.tag in (
        "application",
        "activity",
        "activity-alias",
        "service",
        "receiver",
        "provider",
    ):
        # Canonicalize inner-class names: binary AXML uses '$', JADX XML writes '.'.
        return val.replace("$", ".")

    if val.startswith(("@style/", "@android:style/")):
        return val.replace(".", "_")
    return val


def canonical_manifest_tree(el: ET.Element, entries_by_id: dict):
    attrs = {
        k: normalize_manifest_attr(el, k, v, entries_by_id)
        for k, v in el.attrib.items()
    }
    return (el.tag, attrs, [canonical_manifest_tree(c, entries_by_id) for c in el])


def diff_manifest(a, b, path="manifest") -> list[str]:
    diffs = []
    if a[0] != b[0]:
        diffs.append(f"{path}: tag {a[0]} != {b[0]}")
        return diffs
    for k in sorted(set(a[1]) | set(b[1])):
        if a[1].get(k) != b[1].get(k):
            diffs.append(f"{path}/{a[0]} attr {k}: binary={a[1].get(k)!r} decoded={b[1].get(k)!r}")
    if len(a[2]) != len(b[2]):
        diffs.append(f"{path}/{a[0]}: child count {len(a[2])} != {len(b[2])}")
    for i, (ca, cb) in enumerate(zip(a[2], b[2])):
        diffs.extend(diff_manifest(ca, cb, f"{path}/{a[0]}[{i}]"))
    return diffs


# Documented Phase 01 edits to resources/AndroidManifest.xml (see
# docs/PHASE_01_GRADLE.md): the AGP 8 `namespace` migration drops the legacy
# `package` attribute, and M-03 removes the second duplicate
# <original-package> node that the manifest merger rejects. Only honored in
# non-strict mode; the Phase 00 strict gate still requires byte-parity with
# the APK's binary AXML.
DOCUMENTED_PHASE01_MANIFEST_DIFFS = {
    "manifest/manifest attr package: binary='com.google.android.music' decoded=None",
    "manifest/manifest: child count 36 != 35",
    "manifest/manifest[34]: tag original-package != application",
}


def audit_manifest(
    report: Report,
    apk: zipfile.ZipFile,
    dex: dict,
    res_info: dict,
    strict_snapshot: bool = True,
) -> dict:
    bin_root = parse_axml_manifest(apk.read("AndroidManifest.xml"))
    dec_path = REPO_ROOT / "resources" / "AndroidManifest.xml"
    dec_root = ET.parse(dec_path).getroot()
    entries_by_id = res_info["entries_by_id"]

    diffs = diff_manifest(
        canonical_manifest_tree(bin_root, entries_by_id),
        canonical_manifest_tree(dec_root, entries_by_id),
    )
    if strict_snapshot:
        unexplained, documented = diffs, []
    else:
        unexplained = [d for d in diffs if d not in DOCUMENTED_PHASE01_MANIFEST_DIFFS]
        documented = [d for d in diffs if d in DOCUMENTED_PHASE01_MANIFEST_DIFFS]
    for d in documented:
        report.info("manifest.documented_phase01_edit", d)
    report.check(
        "manifest.binary_axml_matches_decoded_xml",
        not unexplained,
        f"{len(unexplained)} unexplained differences" + (f": {unexplained[:3]}" if unexplained else ""),
    )

    pkg = dec_root.attrib.get("package", "")
    uses_sdk = dec_root.find("uses-sdk")
    app = dec_root.find("application")
    if app is None:
        report.check("manifest.has_application", False)
        return {}
    dex_desc_set = set(dex["class_defs"])

    root_counts = collections.Counter(el.tag for el in dec_root)
    app_counts = collections.Counter(el.tag for el in app)
    permissions = sorted(
        el.attrib[ANDROID_NS + "name"]
        for el in dec_root
        if el.tag in ("uses-permission", "uses-permission-sdk-23")
    )

    missing_classes = []
    missing_exported = []
    unprotected_exported_no_filter = []
    processes = collections.Counter()
    authorities = collections.Counter()
    alias_targets_missing = []

    for role, el, name in (
        [("application", app, app.attrib.get(ANDROID_NS + "name", ""))]
        + ([("backupAgent", app, app.attrib[ANDROID_NS + "backupAgent"])] if app.attrib.get(ANDROID_NS + "backupAgent") else [])
    ):
        if name and not class_in_dex(name, dex_desc_set):
            missing_classes.append((role, name))

    for tag in ("activity", "activity-alias", "service", "receiver", "provider"):
        for el in app.findall(tag):
            name = el.attrib.get(ANDROID_NS + "name", "")
            # activity-alias android:name is a logical alias name, not a Java class.
            if tag != "activity-alias" and not class_in_dex(name, dex_desc_set):
                missing_classes.append((tag, name))
            if tag == "activity-alias":
                target = el.attrib.get(ANDROID_NS + "targetActivity", "")
                if not class_in_dex(target, dex_desc_set):
                    alias_targets_missing.append((name, target))
            processes[el.attrib.get(ANDROID_NS + "process", "(application default :main)")] += 1
            has_filter = el.find("intent-filter") is not None
            exported = el.attrib.get(ANDROID_NS + "exported")
            if has_filter and exported is None:
                missing_exported.append((tag, name))
            if (
                exported == "true"
                and not has_filter
                and not el.attrib.get(ANDROID_NS + "permission")
                and not el.attrib.get(ANDROID_NS + "readPermission")
            ):
                unprotected_exported_no_filter.append((tag, name))
            if tag == "provider":
                authorities[el.attrib.get(ANDROID_NS + "authorities", "")] += 1

    launcher_aliases = []
    for el in app:
        if el.tag not in ("activity", "activity-alias"):
            continue
        for filt in el.findall("intent-filter"):
            actions = {a.attrib.get(ANDROID_NS + "name") for a in filt.findall("action")}
            cats = {c.attrib.get(ANDROID_NS + "name") for c in filt.findall("category")}
            if "android.intent.action.MAIN" in actions and "android.intent.category.LAUNCHER" in cats:
                launcher_aliases.append(
                    (
                        el.tag,
                        el.attrib.get(ANDROID_NS + "name"),
                        el.attrib.get(ANDROID_NS + "targetActivity"),
                    )
                )

    dup_authorities = {k: v for k, v in authorities.items() if v > 1}
    original_packages = [el.attrib.get(ANDROID_NS + "name") for el in dec_root.findall("original-package")]

    report.check("manifest.single_launcher_entry_resolves_to_dex", len(launcher_aliases) == 1 and not alias_targets_missing, f"{launcher_aliases}")
    report.check(
        "manifest.component_classes_accounted_for",
        {n for _, n in missing_classes}.issubset(
            {
                "com.google.android.music.playback.MusicPlaybackService",
                "com.google.android.music.sync.google.gcm.DeviceGroupNotificationIntentService",
            }
        ),
        f"{len(missing_classes)} declared classes absent from DEX: {[n for _, n in missing_classes]}",
    )
    report.check("manifest.no_duplicate_provider_authorities", not dup_authorities, f"{len(authorities)} unique authorities")

    resolves_on_disk = res_info["resolves_on_disk"]
    manifest_ref_re = re.compile(r"[@?](?:(\w+):)?([a-zA-Z_]\w*)/([A-Za-z0-9_.]+)")
    dec_text = dec_path.read_text(encoding="utf-8")
    manifest_local_refs = {
        (t, n) for pkg_name, t, n in manifest_ref_re.findall(dec_text) if pkg_name != "android"
    }
    missing_manifest_res = sorted(
        (t, n) for t, n in manifest_local_refs if not resolves_on_disk(t, n)
    )
    report.check(
        "manifest.all_local_resource_refs_resolve_on_disk",
        not missing_manifest_res,
        f"{len(manifest_local_refs)} local manifest resource refs, {len(missing_manifest_res)} missing",
    )
    report.check(
        "manifest.android12_exported_gaps_baselined",
        len(missing_exported) <= 6,
        f"{len(missing_exported)}/6 components with intent-filters lack explicit android:exported (targetSdk 31+ blockers)",
    )
    report.info(
        "manifest.duplicate_original_package",
        f"<original-package android:name=\"com.android.music\"/> appears {len(original_packages)} times "
        "in both binary and decoded manifests (AGP merger risk for Phase 01)",
    )

    report.metric(
        "manifest",
        {
            "package": pkg,
            "versionCode": dec_root.attrib.get(ANDROID_NS + "versionCode"),
            "versionName": dec_root.attrib.get(ANDROID_NS + "versionName"),
            "compileSdkVersion": dec_root.attrib.get(ANDROID_NS + "compileSdkVersion"),
            "minSdkVersion": uses_sdk.attrib.get(ANDROID_NS + "minSdkVersion") if uses_sdk is not None else None,
            "targetSdkVersion": uses_sdk.attrib.get(ANDROID_NS + "targetSdkVersion") if uses_sdk is not None else None,
            "application_class": app.attrib.get(ANDROID_NS + "name"),
            "application_process": app.attrib.get(ANDROID_NS + "process"),
            "backup_agent": app.attrib.get(ANDROID_NS + "backupAgent"),
            "usesCleartextTraffic": app.attrib.get(ANDROID_NS + "usesCleartextTraffic"),
            "root_children": dict(root_counts),
            "application_children": dict(app_counts),
            "permissions": permissions,
            "launcher": launcher_aliases,
            "processes": dict(processes),
            "classes_missing_from_dex": missing_classes,
            "missing_exported_with_intent_filter": missing_exported,
            "unprotected_exported_without_intent_filter": unprotected_exported_no_filter,
            "original_package_declarations": original_packages,
        },
    )
    return {"missing_classes": missing_classes}


def audit_fixture(report: Report) -> None:
    sys.path.insert(0, str(REPO_ROOT / "scripts"))
    try:
        import generate_fixture
    except ImportError as exc:
        report.check("fixture.generator_importable", False, str(exc))
        return
    fixture_path = REPO_ROOT / FIXTURE_REL
    if not fixture_path.is_file():
        report.check("fixture.exists", False, FIXTURE_REL)
        return
    raw = fixture_path.read_bytes()
    try:
        expected = generate_fixture.build_wav_bytes()
        info = generate_fixture.describe_wav(raw)
    except Exception as exc:
        report.check("fixture.valid_wav", False, str(exc))
        return
    report.check(
        "fixture.matches_deterministic_generator",
        raw == expected,
        f"{info['duration_seconds']:.1f}s {info['sample_rate_hz']}Hz 16-bit mono, "
        f"{info['size_bytes']:,} bytes, sha256={info['sha256'][:16]}…",
    )
    report.metric("fixture", {"path": FIXTURE_REL, **info})


def compute_baseline() -> dict:
    immutable = {}
    for rel in IMMUTABLE_FILES:
        full = REPO_ROOT / rel
        immutable[rel] = {
            "sha256": sha256_bytes(full.read_bytes()),
            "size_bytes": full.stat().st_size,
        }
    trees = {}
    for rel in MUTABLE_TREES:
        digest, count, size = tree_digest(REPO_ROOT / rel)
        trees[rel] = {"tree_sha256": digest, "files": count, "bytes": size}
    fixture_raw = (REPO_ROOT / FIXTURE_REL).read_bytes()
    return {
        "schema": 1,
        "description": (
            "Phase 00 snapshot integrity manifest. `immutable_files` must never change; "
            "`phase00_mutable_trees` record the initial decompilation state and are "
            "enforced only with --strict-snapshot so reviewed Phase 01-03 repairs remain possible."
        ),
        "immutable_files": immutable,
        "phase00_mutable_trees": trees,
        "fixture": {
            "path": FIXTURE_REL,
            "sha256": sha256_bytes(fixture_raw),
            "size_bytes": len(fixture_raw),
        },
    }


def audit_baseline_hashes(report: Report, strict_snapshot: bool, skip_git: bool) -> None:
    if not BASELINE_PATH.is_file():
        report.check("baseline.checksums_present", False, str(BASELINE_PATH.relative_to(REPO_ROOT)))
        return
    baseline = json.loads(BASELINE_PATH.read_text(encoding="utf-8"))

    bad_immutable = []
    for rel, meta in baseline["immutable_files"].items():
        full = REPO_ROOT / rel
        if not full.is_file() or sha256_bytes(full.read_bytes()) != meta["sha256"]:
            bad_immutable.append(rel)
    report.check(
        "baseline.immutable_reference_files_unchanged",
        not bad_immutable,
        f"{len(baseline['immutable_files'])} files verified" + (f"; changed/missing: {bad_immutable}" if bad_immutable else ""),
    )

    drifted = []
    for rel, meta in baseline["phase00_mutable_trees"].items():
        full = REPO_ROOT / rel
        if not full.exists():
            drifted.append(rel)
            continue
        digest, _, _ = tree_digest(full)
        if digest != meta["tree_sha256"]:
            drifted.append(rel)
    if strict_snapshot:
        report.check(
            "baseline.strict_snapshot_trees_unchanged",
            not drifted,
            f"{len(baseline['phase00_mutable_trees'])} snapshot trees match Phase 00" + (f"; drifted: {drifted}" if drifted else ""),
        )
    elif drifted:
        report.info("baseline.mutable_trees_drift_since_phase00", ", ".join(drifted))
    else:
        report.info("baseline.mutable_trees_drift_since_phase00", "none (matches Phase 00 baseline)")

    if not skip_git and (REPO_ROOT / ".git").exists():
        proc = subprocess.run(
            ["git", "status", "--porcelain", "--", "bin", "resources", "sources", "PLAN.md"],
            cwd=REPO_ROOT,
            capture_output=True,
            text=True,
        )
        dirty_snapshot = [line for line in proc.stdout.splitlines() if line.strip()]
        if proc.returncode == 0:
            if strict_snapshot:
                report.check(
                    "git.original_snapshot_paths_clean_vs_head",
                    not dirty_snapshot,
                    f"{len(dirty_snapshot)} modified/untracked entries under bin/, resources/, sources/, PLAN.md",
                )
            elif dirty_snapshot:
                report.info("git.snapshot_paths_modified_vs_head", f"{len(dirty_snapshot)} entries (expected during Phase 01-03 repairs)")
            else:
                report.info("git.snapshot_paths_modified_vs_head", "none")
        head = subprocess.run(
            ["git", "rev-parse", "HEAD"], cwd=REPO_ROOT, capture_output=True, text=True
        )
        branch = subprocess.run(
            ["git", "branch", "--show-current"], cwd=REPO_ROOT, capture_output=True, text=True
        )
        report.metric(
            "git",
            {
                "head": head.stdout.strip(),
                "branch": branch.stdout.strip(),
                "snapshot_paths_dirty": dirty_snapshot,
            },
        )


def verify_stubs_tsv(
    report: Report, stubs: list[dict], write_stubs: bool, strict_snapshot: bool = True
) -> None:
    fieldnames = [
        "file",
        "line",
        "bucket",
        "startup_library_playback_candidate",
        "dex_verification",
        "method",
    ]
    buf = io.StringIO()
    writer = csv.DictWriter(buf, fieldnames=fieldnames, delimiter="\t", lineterminator="\n")
    writer.writeheader()
    writer.writerows(stubs)
    content = buf.getvalue()
    if write_stubs:
        STUBS_TSV_PATH.parent.mkdir(parents=True, exist_ok=True)
        STUBS_TSV_PATH.write_text(content, encoding="utf-8")
        report.info("stubs.tsv_written", f"{len(stubs)} rows -> {STUBS_TSV_PATH.relative_to(REPO_ROOT)}")
        return
    if STUBS_TSV_PATH.is_file():
        recorded = STUBS_TSV_PATH.read_text(encoding="utf-8")
        if strict_snapshot:
            report.check(
                "stubs.tsv_up_to_date",
                recorded == content,
                f"{len(stubs)} stub rows (Phase 00 frozen snapshot)",
            )
        else:
            recorded_rows = list(csv.DictReader(io.StringIO(recorded), delimiter="\t"))
            recorded_methods = {r["method"] for r in recorded_rows}
            recorded_critical = {
                r["method"] for r in recorded_rows if r["startup_library_playback_candidate"] == "yes"
            }
            current_methods = {r["method"] for r in stubs}
            current_critical = {
                r["method"] for r in stubs if r["startup_library_playback_candidate"] == "yes"
            }
            new_methods = current_methods - recorded_methods
            new_critical = current_critical - recorded_critical
            report.check(
                "stubs.ratchet_no_new_or_unresolved_stubs",
                not new_methods and not new_critical,
                f"{len(stubs)}/{len(recorded_rows)} total stubs remain; "
                f"{len(current_critical)}/{len(recorded_critical)} critical-path stubs remain; "
                f"{len(new_methods)} new stubs",
            )
            if recorded != content:
                report.info(
                    "stubs.tsv_differs_from_phase00_snapshot",
                    f"run with --write-stubs to record a new ratcheted stub inventory",
                )


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--record-baseline", action="store_true", help=f"write {BASELINE_PATH.relative_to(REPO_ROOT)}")
    parser.add_argument("--strict-snapshot", action="store_true", help="fail if mutable decompilation trees changed since Phase 00")
    parser.add_argument("--write-stubs", action="store_true", help=f"regenerate {STUBS_TSV_PATH.relative_to(REPO_ROOT)}")
    parser.add_argument(
        "--write-public-only",
        action="store_true",
        help=f"regenerate {PUBLIC_ONLY_TSV_PATH.relative_to(REPO_ROOT)}",
    )
    parser.add_argument("--javalang", action="store_true", help="also parse all Java files with optional javalang package")
    parser.add_argument("--json", type=Path, help="write full machine-readable JSON metrics/report to this path")
    parser.add_argument("--skip-git", action="store_true", help="skip git working-tree checks")
    args = parser.parse_args(argv)

    started = time.monotonic()
    os.chdir(REPO_ROOT)
    report = Report()

    if args.record_baseline:
        BASELINE_PATH.parent.mkdir(parents=True, exist_ok=True)
        baseline = compute_baseline()
        BASELINE_PATH.write_text(json.dumps(baseline, indent=2, sort_keys=True) + "\n", encoding="utf-8")
        report.info("baseline.recorded", str(BASELINE_PATH.relative_to(REPO_ROOT)))

    if not APK_PATH.is_file():
        print(f"FAIL: original APK not found at {APK_PATH}", file=sys.stderr)
        return 1

    audit_baseline_hashes(report, args.strict_snapshot, args.skip_git)
    with zipfile.ZipFile(APK_PATH) as apk:
        dex = audit_snapshot_and_dex(report, apk)
        arsc = parse_arsc(apk.read("resources.arsc"))
        audit_non_res_apk_entries(report, apk, arsc)
        java_info = audit_sources(report, dex, args.javalang, args.strict_snapshot)
        res_info = audit_resources(report, arsc, java_info, dex)
        audit_manifest(report, apk, dex, res_info, args.strict_snapshot)
        verify_public_only_tsv(
            report,
            arsc,
            res_info["public_only_symbols"],
            args.write_public_only,
            args.strict_snapshot,
        )

    verify_stubs_tsv(report, java_info["stubs"], args.write_stubs, args.strict_snapshot)
    audit_fixture(report)

    elapsed = time.monotonic() - started
    print(
        f"\nSummary: {len(report.passed)} passed, {len(report.failed)} failed, "
        f"{len(report.infos)} info ({elapsed:.2f}s)"
    )
    if args.json:
        args.json.parent.mkdir(parents=True, exist_ok=True)
        payload = {
            "ok": not report.failed,
            "elapsed_seconds": round(elapsed, 3),
            "passed": [{"check": n, "detail": d} for n, d in report.passed],
            "failed": [{"check": n, "detail": d} for n, d in report.failed],
            "info": [{"name": n, "detail": d} for n, d in report.infos],
            "metrics": report.metrics,
        }
        args.json.write_text(json.dumps(payload, indent=2, sort_keys=True) + "\n", encoding="utf-8")
        print(f"Wrote JSON report: {args.json}")
    return 1 if report.failed else 0


if __name__ == "__main__":
    raise SystemExit(main())
