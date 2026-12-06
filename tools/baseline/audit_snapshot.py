#!/usr/bin/env python3
"""Read-only Phase 00 baseline auditor for the PlayPhoenix decompiled snapshot.

Usage:
    python tools/baseline/audit_snapshot.py                 # verify snapshot + print summary
    python tools/baseline/audit_snapshot.py --write-report  # also write docs/baseline/generated/snapshot-audit.json

This script NEVER writes to bin/, resources/, or sources/. It only writes to
docs/baseline/generated/ when --write-report is explicitly passed.

Dependencies: see tools/baseline/requirements.txt (androguard, javalang, lxml, loguru).
No Android SDK / JDK / aapt2 / jadx is required; an optional --android-jar can point
at an android.jar (API 29) for stricter framework-class import resolution.
"""

from __future__ import annotations

import argparse
import collections
import hashlib
import json
import multiprocessing as mp
import pathlib
import re
import subprocess
import sys
import zipfile
from typing import Any

from loguru import logger

logger.remove()  # Androguard logs verbosely via loguru at import/use time.

import javalang  # noqa: E402
import lxml.etree as ET  # noqa: E402
from javalang.ast import walk_tree  # noqa: E402
from javalang.parser import JavaSyntaxError  # noqa: E402
from javalang.tree import TypeDeclaration  # noqa: E402

from androguard.core.apk import APK  # noqa: E402
from androguard.core.axml import ARSCParser, AXMLPrinter  # noqa: E402
from androguard.core.dex import DEX  # noqa: E402

REPO_ROOT = pathlib.Path(__file__).resolve().parents[2]
SNAPSHOT_ROOT = REPO_ROOT  # overridden when --verify-snapshot-commit extracts to a temp dir
APK_REL = "bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk"
EXPECTED_APK_SHA256 = "472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01"
BASE_COMMIT = "33a516d88c0c4c1490ebc37a6491a1042535b9f9"
# Git tree object IDs recorded at base commit 33a516d (and verified against HEAD:).
WORKING_TREE_SHA256 = {
    "bin": "0e72f9e65ef1c7e70e15b7cf800c39ebd859cb74d11ddc846f46b30177c14b93",
    "resources": "4e05fcaecb32dbf2942a3c70295b1c88b7be9fbfdd37b246736cc38d4a117019",
    "sources": "ef244a4a999637f986dc03b0f0c11733a18ef00ed33cd5f09472ff2aa1d1a6d0",
}
SNAPSHOT_TREES = {
    "bin": "d093b1283675fd1eb9cb148aa58922b7a1f674b6",
    "resources": "cd5c1acc9369d13ce1c441bc9ef34ea8f696882e",
    "sources": "dcb27494980387d65af542bad6b44e75e67e0acc",
}

ANDROID_NS = "{http://schemas.android.com/apk/res/android}"
VALID_FILE_RES_NAME = re.compile(r"^[a-z0-9_]+$")
STUB_TEXT_RE = re.compile(
    r'throw new UnsupportedOperationException\("Method not decompiled: ([^"]+)"\)'
)
WARN_RE = re.compile(r"/\* JADX WARN: ([^:*]+)")
FORMAT_SPEC_RE = re.compile(
    r"%(?:(\d+)\$)?([-#+ 0,(<]*)?(\d+)?(?:\.(\d+))?([tT])?([a-zA-Z%])"
)
VALID_CONVERSIONS = set("bBhHsScCdoxXeEfgGaAn%")
REF_RE = re.compile(
    r"^(@\+?|\?)(?:(?P<pkg>[a-zA-Z0-9_.]+):)?(?P<type>[a-zA-Z_]+)/(?P<name>.+)$"
)
BARE_ATTR_RE = re.compile(r"^\?(?P<name>[a-zA-Z0-9_]+)$")

JAVA_STDLIB_PREFIXES = (
    "java.lang.",
    "java.io.",
    "java.util.",
    "java.math.",
    "java.net.",
    "java.nio.",
    "java.security.",
    "java.text.",
    "java.sql.",
)

LIBRARY_GROUPS = [
    ("app", ("com/google/android/music/", "com/android/music/")),
    ("android_support", ("android/support/",)),
    ("android_arch", ("android/arch/",)),
    ("androidx", ("androidx/",)),
    ("material", ("com/google/android/material/",)),
    (
        "gms_firebase_gsf",
        ("com/google/android/gms/", "com/google/firebase/", "com/google/android/gsf/"),
    ),
    (
        "google_play_primes_bind_finsky",
        (
            "com/google/android/play/",
            "com/google/android/finsky/",
            "com/google/android/libraries/",
            "com/google/play/",
        ),
    ),
    (
        "google_music_wireless_protos",
        (
            "com/google/wireless/",
            "com/google/internal/",
            "com/google/protos/",
            "com/google/apps/",
            "logs/",
        ),
    ),
    ("guava_flogger_inject", ("com/google/common/", "javax/")),
    ("protobuf_lite", ("com/google/protobuf/",)),
    ("exoplayer", ("com/google/android/exoplayer/",)),
    (
        "jackson_google_api_client",
        ("org/codehaus/jackson/", "com/fasterxml/jackson/", "com/google/api/"),
    ),
    ("ads_ima", ("com/google/ads/",)),
    ("okhttp_okio_volley", ("com/squareup/", "okio/", "com/android/volley/", "com/google/android/volley/")),
    ("junit_hamcrest_bundled_in_prod", ("org/junit/", "org/hamcrest/", "junit/")),
]

# Baseline expectations recorded on 2026-12-06 from commit 33a516d.
EXPECTED_COUNTS = {
    "java_files": 7587,
    "java_parse_ok": 7572,
    "java_parse_fail": 15,
    "stub_total": 330,
    "app_stub_total": 89,
    "import_collisions": 87,
    "unescaped_apostrophes": 62,
    "malformed_xml": 0,
    # Both keys ('attr(bare)/?0x1000001' and 'attr(style-item)/?0x1000001') come from
    # the single element <item name="?0x1000001" value="1"/> at res/values/attrs.xml:1030.
    "missing_app_xml_resource_refs": 2,
    "duplicate_component_names": 0,
    "manifest_components_missing_from_dex": 2,
    "non_xml_file_res_missing_from_apk": 0,
    "hardcoded_app_resource_ids_outside_r": 0,
}


def sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def sha256_file(path: pathlib.Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def tree_digest(root: pathlib.Path) -> tuple[int, int, str]:
    """Deterministic digest over sorted (relative POSIX path, sha256) pairs."""
    files = sorted(p for p in root.rglob("*") if p.is_file())
    agg = hashlib.sha256()
    total_bytes = 0
    for p in files:
        rel = p.relative_to(root).as_posix().encode("utf-8")
        d = sha256_file(p)
        total_bytes += p.stat().st_size
        agg.update(rel + b"\x00" + d.encode("ascii") + b"\n")
    return len(files), total_bytes, agg.hexdigest()


def git_snapshot_check() -> dict[str, Any]:
    out: dict[str, Any] = {"base_commit": BASE_COMMIT, "trees": {}}
    try:
        head = subprocess.check_output(
            ["git", "rev-parse", "HEAD"], cwd=REPO_ROOT, text=True
        ).strip()
        out["head"] = head
        out["is_descendant_of_base"] = (
            subprocess.run(
                ["git", "merge-base", "--is-ancestor", BASE_COMMIT, "HEAD"],
                cwd=REPO_ROOT,
                check=False,
            ).returncode
            == 0
        )
        for name, expected_oid in SNAPSHOT_TREES.items():
            base_oid = subprocess.check_output(
                ["git", "rev-parse", f"{BASE_COMMIT}:{name}"], cwd=REPO_ROOT, text=True
            ).strip()
            head_oid = subprocess.check_output(
                ["git", "rev-parse", f"HEAD:{name}"], cwd=REPO_ROOT, text=True
            ).strip()
            diff = subprocess.check_output(
                ["git", "diff", "--name-only", BASE_COMMIT, "--", name],
                cwd=REPO_ROOT,
                text=True,
            ).strip()
            status = subprocess.check_output(
                ["git", "status", "--porcelain", "--", name],
                cwd=REPO_ROOT,
                text=True,
            ).strip()
            out["trees"][name] = {
                "expected_tree_oid": expected_oid,
                "base_tree_oid": base_oid,
                "head_tree_oid": head_oid,
                "unchanged_since_base": (
                    base_oid == expected_oid == head_oid and not diff and not status
                ),
                "dirty_paths": [l for l in (diff + "\n" + status).splitlines() if l][:10],
            }
    except (subprocess.CalledProcessError, FileNotFoundError) as exc:
        out["error"] = str(exc)
    return out


def analyze_java_file(path_str: str) -> dict[str, Any]:
    p = pathlib.Path(path_str)
    text = p.read_text(encoding="utf-8", errors="replace")
    res: dict[str, Any] = {
        "path": p.relative_to(SNAPSHOT_ROOT / "sources").as_posix(),
        "size": p.stat().st_size,
        "stubs": STUB_TEXT_RE.findall(text),
        "warns": [w.strip() for w in WARN_RE.findall(text)],
        "lambdas": text.count("->"),
        "parse_ok": True,
        "err": None,
        "pkg": "",
        "top_names": [],
        "types": [],
        "imports": [],
        "c_decls": [],
        "c_uses": sorted(set(re.findall(r"\bC\$+[A-Za-z0-9_$]+\b", text))),
        "renamed_from": [
            (m.group(1).strip(), m.group(2).strip())
            for m in re.finditer(
                r"/\* renamed from: ([^*]+?)\s+reason: ([^*]+?)\*/", text
            )
        ],
    }
    try:
        tree = javalang.parse.parse(text)
        res["pkg"] = tree.package.name if tree.package else ""
        res["top_names"] = [t.name for t in tree.types]
        res["imports"] = [(i.path, bool(i.static), bool(i.wildcard)) for i in tree.imports]
        types = set()
        for ast_path, node in walk_tree(tree):
            if isinstance(node, TypeDeclaration):
                enclosing = [n.name for n in ast_path if isinstance(n, TypeDeclaration)]
                parts = ([res["pkg"]] if res["pkg"] else []) + enclosing + [node.name]
                types.add(".".join(parts))
                if node.name.startswith("C$"):
                    res["c_decls"].append(node.name)
        res["types"] = sorted(types)
    except JavaSyntaxError as exc:
        res["parse_ok"] = False
        pos = getattr(exc.at, "position", None)
        lineno = pos.line if pos else 0
        lines = text.splitlines()
        res["err"] = {
            "description": exc.description,
            "line": lineno,
            "token": str(getattr(exc.at, "value", exc.at)),
            "snippet": lines[lineno - 1].strip()[:160] if 0 < lineno <= len(lines) else "",
        }
    except Exception as exc:  # pragma: no cover - defensive
        res["parse_ok"] = False
        res["err"] = {"description": f"{type(exc).__name__}: {exc}", "line": 0}
    return res


def load_dex(apk_path: pathlib.Path) -> dict[str, Any]:
    supers: dict[str, str] = {}
    classes_by_dex: dict[str, int] = {}
    methods_by_dex: dict[str, int] = {}
    app_classes_by_dex: dict[str, int] = {}
    method_index: dict[str, list[tuple[str, str, str, int, bool]]] = collections.defaultdict(list)

    def norm_desc(desc: str) -> str:
        return re.sub(
            r"L([^;]+);",
            lambda m: "L"
            + m.group(1)
            .replace("/", ".")
            .replace("$", ".")
            .replace(".C.", ".")
            + ";",
            desc.replace(" ", ""),
        )

    with zipfile.ZipFile(apk_path) as z:
        for dn in ("classes.dex", "classes2.dex"):
            raw = z.read(dn)
            d = DEX(raw)
            cls_list = list(d.get_classes())
            classes_by_dex[dn] = len(cls_list)
            methods_by_dex[dn] = len(list(d.get_methods()))
            app_n = 0
            for c in cls_list:
                cn = c.get_name()
                supers[cn] = c.get_superclassname()
                dot_cn = cn[1:-1].replace("/", ".")
                if dot_cn.startswith(("com.google.android.music.", "com.android.music.")):
                    app_n += 1
                for m in c.get_methods():
                    code = m.get_code()
                    n_insns = (
                        sum(1 for _ in code.get_bc().get_instructions())
                        if code is not None
                        else 0
                    )
                    method_index[m.get_name()].append(
                        (dot_cn, norm_desc(m.get_descriptor()), dn, n_insns, code is not None)
                    )
            app_classes_by_dex[dn] = app_n
    return {
        "supers": supers,
        "classes_by_dex": classes_by_dex,
        "methods_by_dex": methods_by_dex,
        "app_classes_by_dex": app_classes_by_dex,
        "method_index": method_index,
    }


PRIM = {
    "void": "V",
    "boolean": "Z",
    "byte": "B",
    "short": "S",
    "char": "C",
    "int": "I",
    "long": "J",
    "float": "F",
    "double": "D",
}
STUB_SIG_RE = re.compile(
    r"^(?P<cls>.+)\.(?P<meth>[^.(]+)\((?P<args>.*)\):(?P<ret>.+)$"
)


def erase_generics(s: str) -> str:
    out: list[str] = []
    depth = 0
    for ch in s:
        if ch == "<":
            depth += 1
        elif ch == ">":
            depth -= 1
        elif depth == 0:
            out.append(ch)
    return "".join(out)


def to_desc_type(t: str) -> str:
    t = erase_generics(t).strip()
    dims = 0
    while t.endswith("[]"):
        dims += 1
        t = t[:-2]
    if t in PRIM:
        return "[" * dims + PRIM[t]
    return "[" * dims + "L" + t.replace("/", ".").replace("$", ".") + ";"


def split_args(s: str) -> list[str]:
    if not s:
        return []
    out, cur = [], ""
    depth = 0
    for ch in s:
        if ch == "<":
            depth += 1
        elif ch == ">":
            depth -= 1
        if ch == "," and depth == 0:
            out.append(cur.strip())
            cur = ""
        else:
            cur += ch
    if cur.strip():
        out.append(cur.strip())
    return out


def match_stub_to_dex(sig: str, method_index: dict[str, list]) -> dict[str, Any] | None:
    m = STUB_SIG_RE.match(sig)
    if not m:
        return None
    cls = re.sub(r"\.AnonymousClass(\d+)", r".\1", m.group("cls")).replace("$", ".")
    cls_raw = re.sub(
        r"\.AnonymousClass\d+", ".ANON", m.group("cls").replace(".C$", ".$")
    ).replace("$", ".")
    meth = m.group("meth")
    want = (
        "("
        + "".join(to_desc_type(a) for a in split_args(m.group("args")))
        + ")"
        + to_desc_type(m.group("ret"))
    )
    for dot_cn, desc, dn, n_insns, has_code in method_index.get(meth, []):
        norm_cn = dot_cn.replace("$", ".")
        norm_cn_anon = re.sub(
            r"\$\d+", ".ANON", dot_cn.replace(".C$", ".$")
        ).replace("$", ".")
        # Ignore trailing return type when matching erased generic bridges (e.g. Callable.call).
        desc_params = desc.split(")")[0] + ")"
        want_params = want.split(")")[0] + ")"
        class_ok = (
            norm_cn == cls
            or norm_cn_anon == cls_raw
            or norm_cn.rsplit(".", 1)[0] == cls.rsplit(".", 1)[0]
            and norm_cn.rsplit(".", 1)[-1] in cls
        )
        if class_ok and (desc == want or (desc_params == want_params and want.endswith("Ljava.lang.Object;"))):
            return {
                "dex": dn,
                "dex_class": dot_cn,
                "instructions": n_insns,
                "has_code": has_code,
                "erased_return_bridge": desc != want,
            }
    return None


def audit_java(dex_info: dict[str, Any], android_jar: pathlib.Path | None) -> dict[str, Any]:
    files = sorted(str(p) for p in (SNAPSHOT_ROOT / "sources").rglob("*.java"))
    with mp.Pool() as pool:
        results = pool.map(analyze_java_file, files, chunksize=25)

    android_classes: set[str] = set()
    if android_jar and android_jar.is_file():
        with zipfile.ZipFile(android_jar) as z:
            raw_names = {
                n[:-6].replace("/", ".") for n in z.namelist() if n.endswith(".class")
            }
            android_classes = raw_names | {c.replace("$", ".") for c in raw_names}
    else:
        # Minimal framework surface used only when --android-jar is omitted:
        # all android.* classes present in the APK are already resolved via all_declared.
        pass

    all_declared = {t for r in results for t in r["types"]}
    all_c_decls = {c for r in results for c in r["c_decls"]}

    syntax_errors = []
    collisions = []
    unresolved_imports: dict[str, list[str]] = collections.defaultdict(list)
    missing_c_tokens: dict[str, list[str]] = collections.defaultdict(list)
    warn_counter: collections.Counter[str] = collections.Counter()
    rename_reasons: collections.Counter[str] = collections.Counter()
    r_java_files: list[str] = []
    r_imports: collections.Counter[str] = collections.Counter()
    buildconfig_files: list[str] = []
    groups: dict[str, dict[str, int]] = {
        name: {"files": 0, "bytes": 0, "stubs": 0, "syntax_errors": 0}
        for name, _ in LIBRARY_GROUPS
    }
    groups["other_obfuscated_misc"] = {"files": 0, "bytes": 0, "stubs": 0, "syntax_errors": 0}

    app_api_usage = {
        "setUserVisibleHint": (re.compile(r"\bsetUserVisibleHint\s*\("), 0, 0),
        "PendingIntent_get": (
            re.compile(r"\bPendingIntent\.get(?:Activity|Broadcast|Service|ForegroundService)\s*\("),
            0,
            0,
        ),
        "registerReceiver": (re.compile(r"\bregisterReceiver\s*\("), 0, 0),
        "startForegroundService": (re.compile(r"\bstartForegroundService\s*\("), 0, 0),
        "Html_fromHtml": (re.compile(r"\bHtml\.fromHtml\s*\("), 0, 0),
    }

    for r in results:
        rel = r["path"]
        is_app = rel.startswith(("com/google/android/music/", "com/android/music/"))
        gname = "other_obfuscated_misc"
        for name, prefixes in LIBRARY_GROUPS:
            if rel.startswith(prefixes):
                gname = name
                break
        g = groups[gname]
        g["files"] += 1
        g["bytes"] += r["size"]
        g["stubs"] += len(r["stubs"])
        if not r["parse_ok"]:
            g["syntax_errors"] += 1
            syntax_errors.append({"path": rel, **(r["err"] or {})})
        for w in r["warns"]:
            warn_counter[w] += 1
        for _, reason in r["renamed_from"]:
            rename_reasons[reason] += 1
        if pathlib.Path(rel).name == "R.java":
            r_java_files.append(rel)
        if re.search(r"\bBuildConfig\b", (SNAPSHOT_ROOT / "sources" / rel).read_text(encoding="utf-8", errors="replace")):
            buildconfig_files.append(rel)

        if is_app:
            code = re.sub(
                r"/\*.*?\*/|//[^\n]*",
                "",
                (SNAPSHOT_ROOT / "sources" / rel).read_text(encoding="utf-8", errors="replace"),
                flags=re.S,
            )
            for key, (rx, cnt, fcnt) in app_api_usage.items():
                n = len(rx.findall(code))
                if n:
                    app_api_usage[key] = (rx, cnt + n, fcnt + 1)

        for tok in r["c_uses"]:
            if tok not in all_c_decls:
                missing_c_tokens[tok].append(rel)

        if not r["parse_ok"]:
            continue

        top = set(r["top_names"])
        seen_simple: dict[str, str] = {}
        for imp, is_static, wildcard in r["imports"]:
            simple = imp.rsplit(".", 1)[-1] if not wildcard else "*"
            if simple in top and not is_static:
                collisions.append({"path": rel, "import": imp, "conflict": "top-level type in same file"})
            elif simple in seen_simple and seen_simple[simple] != imp:
                collisions.append({"path": rel, "import": imp, "conflict": seen_simple[simple]})
            seen_simple[simple] = imp
            if simple == "R" and not is_static:
                r_imports[imp] += 1
            if is_static or wildcard:
                continue
            if imp in all_declared or imp in android_classes:
                continue
            if imp.startswith(JAVA_STDLIB_PREFIXES):
                continue
            if not android_classes and (
                imp.startswith(("android.", "dalvik.", "libcore.", "sun.misc."))
                and imp
                not in {
                    "android.net.http.AndroidHttpClient",
                    "android.content.pm.IPackageStatsObserver",
                    "dalvik.system.VMStack",
                    "libcore.io.Memory",
                    "sun.misc.Unsafe",
                }
            ):
                continue
            unresolved_imports[imp].append(rel)

    # Stub -> DEX bytecode resolution
    stub_records = []
    for r in results:
        for sig in r["stubs"]:
            m = match_stub_to_dex(sig, dex_info["method_index"])
            stub_records.append({"path": r["path"], "signature": sig, "dex_match": m})

    hardcoded_res_ids = []
    res_id_rx = re.compile(r"\b0x7f[0-9a-fA-F]{6}\b")
    for r in results:
        if pathlib.Path(r["path"]).name == "R.java":
            continue
        code = re.sub(
            r"/\*.*?\*/|//[^\n]*",
            "",
            (SNAPSHOT_ROOT / "sources" / r["path"]).read_text(encoding="utf-8", errors="replace"),
            flags=re.S,
        )
        # 0x7fffffff is Integer.MAX_VALUE, not a resource ID (package 0x7f, type 0xff).
        ms = [x for x in res_id_rx.findall(code) if x.lower() != "0x7fffffff"]
        if ms:
            hardcoded_res_ids.append({"path": r["path"], "count": len(ms), "literals": ms[:5]})

    return {
        "file_count": len(results),
        "parse_ok": sum(1 for r in results if r["parse_ok"]),
        "parse_fail": sum(1 for r in results if not r["parse_ok"]),
        "syntax_errors": syntax_errors,
        "declared_types_including_nested": len(all_declared),
        "stub_total": len(stub_records),
        "stub_files": sum(1 for r in results if r["stubs"]),
        "app_stub_total": sum(
            1 for s in stub_records if s["path"].startswith(("com/google/android/music/", "com/android/music/"))
        ),
        "stub_dex_resolved": sum(1 for s in stub_records if s["dex_match"] is not None),
        "stub_dex_concrete_code": sum(
            1 for s in stub_records if s["dex_match"] is not None and s["dex_match"]["has_code"]
        ),
        "app_stubs": [
            s for s in stub_records if s["path"].startswith(("com/google/android/music/", "com/android/music/"))
        ],
        "jadx_warn_counts": dict(warn_counter.most_common()),
        "jadx_rename_reasons": dict(rename_reasons.most_common()),
        "import_collisions_count": len(collisions),
        "import_collisions": collisions,
        "unresolved_imports": {
            k: {"count": len(v), "example_files": sorted(set(v))[:5]}
            for k, v in sorted(unresolved_imports.items())
        },
        "unresolved_c_dollar_tokens": {
            k: sorted(v) for k, v in sorted(missing_c_tokens.items())
        },
        "r_java_files": r_java_files,
        "r_import_counts": dict(r_imports.most_common()),
        "buildconfig_mention_files": buildconfig_files,
        "lambda_arrow_occurrences": sum(r["lambdas"] for r in results),
        "lambda_arrow_files": sum(1 for r in results if r["lambdas"]),
        "library_groups": groups,
        "app_api_usage": {k: {"occurrences": v[1], "files": v[2]} for k, v in app_api_usage.items()},
        "hardcoded_resource_ids_outside_r": hardcoded_res_ids,
    }


def audit_resources_and_manifest(apk_path: pathlib.Path) -> dict[str, Any]:
    res_root = SNAPSHOT_ROOT / "resources"
    xml_files = sorted(res_root.rglob("*.xml"))
    trees: dict[pathlib.Path, Any] = {}
    malformed = []
    for p in xml_files:
        try:
            trees[p] = ET.parse(str(p)).getroot()
        except Exception as exc:
            malformed.append({"path": p.relative_to(res_root).as_posix(), "error": str(exc)})

    defined: dict[str, dict[str, list[str]]] = collections.defaultdict(lambda: collections.defaultdict(list))
    default_ok: dict[str, set[str]] = collections.defaultdict(set)
    bad_filenames = []
    duplicate_value_defs = []
    locale_re = re.compile(r"^(b\+.+|[a-z]{2,3}(-r[A-Z]{2})?)$")
    ui_modes = {"night", "notnight", "car", "desk", "television", "appliance", "watch", "vrheadset"}

    def is_default_compatible(folder: str) -> bool:
        for q in folder.split("-")[1:]:
            if (q.startswith("v") and q[1:].isdigit()) or q in ui_modes or locale_re.match(q):
                return False
        return True

    for p in sorted((res_root / "res").rglob("*")):
        if not p.is_file():
            continue
        rel = p.relative_to(res_root / "res")
        folder = rel.parts[0]
        rtype = folder.split("-")[0]
        def_ok = is_default_compatible(folder)
        if rtype == "values":
            if p not in trees or p.name == "public.xml":
                continue
            seen = set()
            for el in trees[p]:
                tag = ET.QName(el).localname if isinstance(el.tag, str) else ""
                if tag in ("eat-comment", "skip", "public"):
                    continue
                if tag == "declare-styleable":
                    name = el.get("name", "")
                    defined["styleable"][name].append(rel.as_posix())
                    for ch in el:
                        if ET.QName(ch).localname == "attr" and ch.get("name"):
                            aname = ch.get("name")
                            if ("attr", aname) in seen:
                                duplicate_value_defs.append((rel.as_posix(), "attr", aname))
                            seen.add(("attr", aname))
                            defined["attr"][aname].append(rel.as_posix())
                            if def_ok:
                                default_ok["attr"].add(aname)
                    continue
                name = el.get("name")
                t = el.get("type") if tag == "item" else tag
                if not name or not t:
                    continue
                if (t, name) in seen:
                    duplicate_value_defs.append((rel.as_posix(), t, name))
                seen.add((t, name))
                defined[t][name].append(rel.as_posix())
                if def_ok:
                    default_ok[t].add(name)
        else:
            fname = rel.name
            base = fname[:-6] if fname.endswith(".9.png") else fname.rsplit(".", 1)[0]
            if not VALID_FILE_RES_NAME.match(base):
                bad_filenames.append(rel.as_posix())
            defined[rtype][base].append(rel.as_posix())
            if def_ok:
                default_ok[rtype].add(base)

    defined_sets = {t: set(names.keys()) for t, names in defined.items()}
    defined_sets.setdefault("id", set())
    defined_sets.setdefault("attr", set())
    defined_sets.setdefault("style", set())

    for p, root in trees.items():
        if p.parent.name.startswith("values"):
            for el in root:
                if ET.QName(el).localname == "style":
                    sname = el.get("name", "")
                    while "." in sname:
                        sname = sname.rsplit(".", 1)[0]
                        defined_sets["style"].add(sname)
        for el in root.iter():
            for v in list(el.attrib.values()) + ([el.text.strip()] if el.text else []):
                if v.startswith("@+id/"):
                    defined_sets["id"].add(v[len("@+id/") :])

    missing_refs: dict[str, list[str]] = collections.defaultdict(list)
    missing_default = []
    total_checked_refs = 0
    unescaped_apostrophes = []
    strict_format_errors = []
    multi_unindexed_format = []

    def check_apostrophe(raw: str) -> bool:
        in_dq = False
        i = 0
        while i < len(raw):
            c = raw[i]
            if c == "\\":
                i += 2
                continue
            if c == '"':
                in_dq = not in_dq
            elif c == "'" and not in_dq:
                return True
            i += 1
        return False

    for p, root in sorted(trees.items(), key=lambda kv: str(kv[0])):
        rel = p.relative_to(res_root).as_posix()
        is_values = p.parent.name.startswith("values")
        for el in root.iter():
            tag = ET.QName(el).localname if isinstance(el.tag, str) else ""
            if is_values and tag == "style" and el.get("parent"):
                par = el.get("parent", "")
                if not par.startswith("@android:"):
                    pname = par[len("@style/") :] if par.startswith("@style/") else par
                    total_checked_refs += 1
                    if pname not in defined_sets["style"] and not pname.startswith("android:"):
                        missing_refs[f"style(parent)/{pname}"].append(rel)
            if is_values and tag == "item" and el.get("name"):
                nm = el.get("name", "")
                if not nm.startswith("android:") and "/" not in nm:
                    total_checked_refs += 1
                    if nm not in defined_sets["attr"]:
                        missing_refs[f"attr(style-item)/{nm}"].append(rel)
            if is_values and tag in ("string", "plurals", "array", "string-array"):
                items = [el] if tag == "string" else list(el)
                for idx, item in enumerate(items):
                    if item.get("formatted") == "false" or el.get("formatted") == "false":
                        continue
                    item_name = el.get("name", "") if tag == "string" else f"{el.get('name')}[{idx}]"
                    segments = list(item.itertext())
                    if any(check_apostrophe(s) for s in segments):
                        unescaped_apostrophes.append(
                            {"file": rel, "item": item_name, "text": "".join(segments)[:120]}
                        )
                    s = "".join(segments).strip()
                    if len(s) >= 2 and s.startswith('"') and s.endswith('"'):
                        s = s[1:-1]
                    i = 0
                    specs = []
                    while i < len(s):
                        if s[i] == "\\":
                            i += 2
                            continue
                        if s[i] != "%":
                            i += 1
                            continue
                        m = FORMAT_SPEC_RE.match(s, i)
                        if (
                            not m
                            or m.group(6) not in VALID_CONVERSIONS
                            or (m.group(5) and m.group(6).lower() not in "hiklmsetsz")
                        ):
                            strict_format_errors.append(
                                {"file": rel, "item": item_name, "near": s[max(0, i) : i + 24]}
                            )
                            i += 1
                        else:
                            if m.group(6) != "%":
                                specs.append(m.group(1))
                            i = m.end()
                    if len(specs) > 1 and any(x is None for x in specs):
                        multi_unindexed_format.append({"file": rel, "item": item_name})

            vals = list(el.attrib.values()) + ([el.text.strip()] if el.text else [])
            for v in vals:
                if not v or v in ("@null", "@empty", "@undefined") or v.startswith("@*"):
                    continue
                bm = BARE_ATTR_RE.match(v)
                if bm:
                    total_checked_refs += 1
                    if bm.group("name") not in defined_sets["attr"]:
                        missing_refs[f"attr(bare)/?{bm.group('name')}"].append(rel)
                    continue
                m = REF_RE.match(v)
                if not m:
                    continue
                pkg, t, name = m.group("pkg"), m.group("type"), m.group("name")
                if pkg == "android" or name.startswith("android:"):
                    continue
                total_checked_refs += 1
                if name not in defined_sets.get(t, set()):
                    missing_refs[f"{t}/{name}"].append(rel)

    for t, names in defined.items():
        if t in ("attr", "style", "styleable", "id"):
            continue
        for n in names:
            if n and n not in default_ok[t]:
                missing_default.append({"type": t, "name": n, "folders": sorted({f.split("/")[0] for f in names[n]})})

    # Manifest structural & semantic checks
    mroot = trees[res_root / "AndroidManifest.xml"]
    top_tags = collections.Counter(ET.QName(e).localname for e in mroot)
    duplicate_top_level = {
        t: c
        for t, c in top_tags.items()
        if c > 1 and t not in ("uses-permission", "uses-feature", "uses-permission-sdk-23")
    }
    app = mroot.find("application")
    assert app is not None
    counts: collections.Counter[str] = collections.Counter()
    proc_counts: collections.Counter[str] = collections.Counter()
    names_seen: dict[str, list[str]] = collections.defaultdict(list)
    implicit_exported = []
    authorities: collections.Counter[str] = collections.Counter()
    manifest_refs = []
    for el in app:
        tag = ET.QName(el).localname
        if tag not in ("activity", "activity-alias", "service", "receiver", "provider"):
            continue
        counts[tag] += 1
        name = el.get(ANDROID_NS + "name", "")
        proc = el.get(ANDROID_NS + "process") or app.get(ANDROID_NS + "process") or "(default)"
        proc_counts[f"{tag}:{proc}"] += 1
        names_seen[tag].append(name)
        filters = el.findall("intent-filter")
        if filters and el.get(ANDROID_NS + "exported") is None:
            implicit_exported.append(
                {
                    "type": tag,
                    "name": name,
                    "enabled": el.get(ANDROID_NS + "enabled"),
                    "actions": [
                        a.get(ANDROID_NS + "name")
                        for f in filters
                        for a in f.findall("action")
                    ],
                }
            )
        if tag == "provider" and el.get(ANDROID_NS + "authorities"):
            authorities[el.get(ANDROID_NS + "authorities", "")] += 1
    for el in mroot.iter():
        for v in el.attrib.values():
            if v.startswith("@") and not v.startswith("@android:") and "/" in v:
                manifest_refs.append(v[1:])

    duplicate_components = {
        k: sorted(n for n, c in collections.Counter(v).items() if c > 1)
        for k, v in names_seen.items()
        if any(c > 1 for c in collections.Counter(v).values())
    }

    # Compare binary APK manifest structure against JADX text manifest
    with zipfile.ZipFile(apk_path) as z:
        apk_mroot = ET.fromstring(AXMLPrinter(z.read("AndroidManifest.xml")).get_xml())
    apk_element_count = sum(1 for _ in apk_mroot.iter())
    jadx_element_count = sum(1 for _ in mroot.iter())

    return {
        "xml_file_count": len(xml_files),
        "malformed_xml": malformed,
        "res_dir_count": sum(1 for d in (res_root / "res").iterdir() if d.is_dir()),
        "defined_resource_counts": {t: len(names) for t, names in sorted(defined.items())},
        "declared_plus_ids": len(defined_sets["id"]),
        "invalid_file_resource_names": bad_filenames,
        "duplicate_value_definitions_same_file": duplicate_value_defs,
        "checked_app_resource_references": total_checked_refs,
        "missing_app_resource_refs": {k: sorted(set(v)) for k, v in sorted(missing_refs.items())},
        "resources_without_default_compatible_config": missing_default,
        "unescaped_apostrophes_count": len(unescaped_apostrophes),
        "unescaped_apostrophes": unescaped_apostrophes,
        "strict_format_errors": strict_format_errors,
        "multi_unindexed_format_errors": multi_unindexed_format,
        "manifest": {
            "apk_element_count": apk_element_count,
            "jadx_element_count": jadx_element_count,
            "duplicate_top_level_tags": duplicate_top_level,
            "component_counts": dict(sorted(counts.items())),
            "component_process_counts": dict(sorted(proc_counts.items())),
            "duplicate_component_names": duplicate_components,
            "duplicate_provider_authorities": {k: c for k, c in authorities.items() if c > 1},
            "implicit_exported_with_intent_filters": implicit_exported,
            "resource_refs_count": len(manifest_refs),
            "resource_refs_missing_default": [
                ref for ref in manifest_refs
                if (lambda t, n: n not in default_ok.get(t, set()) and t != "style")(*ref.split("/", 1))
            ],
            "uses_permissions": [
                e.get(ANDROID_NS + "name") for e in mroot.findall("uses-permission")
            ],
        },
    }


def audit_manifest_classes(mroot_root: pathlib.Path, supers: dict[str, str]) -> dict[str, Any]:
    fw = {
        "Landroid/app/backup/BackupAgentHelper;": "Landroid/app/backup/BackupAgent;",
        "Landroid/appwidget/AppWidgetProvider;": "Landroid/content/BroadcastReceiver;",
        "Landroid/app/ListActivity;": "Landroid/app/Activity;",
        "Landroid/preference/PreferenceActivity;": "Landroid/app/ListActivity;",
        "Landroid/app/ExpandableListActivity;": "Landroid/app/Activity;",
        "Landroid/app/job/JobService;": "Landroid/app/Service;",
        "Landroid/app/IntentService;": "Landroid/app/Service;",
        "Landroid/media/browse/MediaBrowserService;": "Landroid/app/Service;",
    }
    table = dict(supers)
    table.update(fw)

    def to_dex(name: str) -> str:
        parts = name.split(".")
        for i in range(len(parts) - 1, 0, -1):
            cand = "L" + "/".join(parts[:i]) + "/" + "$".join(parts[i:]) + ";"
            if cand in table:
                return cand
        return "L" + name.replace(".", "/") + ";"

    def is_subclass(cls: str, target: str) -> bool:
        seen = set()
        cur: str | None = cls
        while cur and cur not in seen:
            if cur == target:
                return True
            seen.add(cur)
            cur = table.get(cur)
        return cur == target

    root = ET.parse(str(mroot_root)).getroot()
    app = root.find("application")
    assert app is not None
    problems = []
    for attr, base in (
        ("name", "Landroid/app/Application;"),
        ("backupAgent", "Landroid/app/backup/BackupAgent;"),
    ):
        n = app.get(ANDROID_NS + attr)
        if n:
            dn = to_dex(n)
            if dn not in table:
                problems.append({"where": f"application@{attr}", "class": n, "issue": "not in DEX"})
            elif not is_subclass(dn, base):
                problems.append({"where": f"application@{attr}", "class": n, "issue": "wrong superclass"})
    expected = {
        "activity": "Landroid/app/Activity;",
        "service": "Landroid/app/Service;",
        "receiver": "Landroid/content/BroadcastReceiver;",
        "provider": "Landroid/content/ContentProvider;",
        "activity-alias": "Landroid/app/Activity;",
    }
    for el in app:
        tag = ET.QName(el).localname
        if tag not in expected:
            continue
        attr = "targetActivity" if tag == "activity-alias" else "name"
        n = el.get(ANDROID_NS + attr, "")
        dn = to_dex(n)
        if dn not in table:
            problems.append({"where": tag, "class": n, "issue": "not in DEX"})
        elif not is_subclass(dn, expected[tag]):
            problems.append({"where": tag, "class": n, "issue": "wrong superclass"})
    return {"problems": problems}


def audit_apk_vs_resources(apk_path: pathlib.Path) -> dict[str, Any]:
    res_root = SNAPSHOT_ROOT / "resources"
    disk_files = {
        p.relative_to(res_root).as_posix(): p for p in res_root.rglob("*") if p.is_file()
    }
    with zipfile.ZipFile(apk_path) as z:
        apk_entries = {
            i.filename: i for i in z.infolist() if not i.is_dir()
        }
        common = sorted(set(apk_entries) & set(disk_files))
        identical = []
        crlf_only = []
        decoded_xml = []
        other_diff = []
        for name in common:
            raw = z.read(name)
            disk = disk_files[name].read_bytes()
            if raw == disk:
                identical.append(name)
            elif raw.replace(b"\r\n", b"\n") == disk:
                crlf_only.append(name)
            elif name.endswith(".xml"):
                decoded_xml.append(name)
            else:
                other_diff.append(name)

        apk_only = sorted(set(apk_entries) - set(disk_files))
        disk_only = sorted(set(disk_files) - set(apk_entries))
        apk_file_hashes = {
            sha256_bytes(z.read(i.filename))
            for i in z.infolist()
            if i.filename.startswith("res/") and "/" not in i.filename[4:]
        }
        apk_non_xml_hashes = {
            sha256_bytes(z.read(i.filename))
            for i in z.infolist()
            if i.filename.startswith("res/")
            and "/" not in i.filename[4:]
            and not i.filename.endswith(".xml")
        }
        jadx_file_res = [
            p
            for p in (res_root / "res").rglob("*")
            if p.is_file() and not p.parent.name.startswith("values")
        ]
        jadx_hashes = {sha256_file(p): p for p in jadx_file_res}
        non_xml_mismatch = [
            p.relative_to(res_root).as_posix()
            for p in jadx_file_res
            if not p.name.endswith(".xml") and sha256_file(p) not in apk_non_xml_hashes
        ]

        arsc = ARSCParser(z.read("resources.arsc"))
        pkg = arsc.get_packages_names()[0]
        arsc_pub = {
            (e.get("type"), e.get("name")): int(e.get("id"), 16)
            for e in ET.fromstring(arsc.get_public_resources(pkg))
        }
        pub_map = {
            (e.get("type"), e.get("name")): int(e.get("id"), 16)
            for e in ET.parse(str(res_root / "res/values/public.xml")).getroot()
            if ET.QName(e).localname == "public" and e.get("id")
        }
        pub_vs_arsc_diff = sorted(
            k for k in set(pub_map) | set(arsc_pub) if pub_map.get(k) != arsc_pub.get(k)
        )

        native_libs = [i.filename for i in z.infolist() if i.filename.startswith("lib/") and not i.is_dir()]
        timestamps = sorted({i.date_time for i in z.infolist()})

    a = APK(str(apk_path))
    certs = []
    for c in a.get_certificates():
        certs.append(
            {
                "subject": c.subject.human_friendly,
                "issuer": c.issuer.human_friendly,
                "serial": str(c.serial_number),
                "not_valid_before": str(c.not_valid_before),
                "not_valid_after": str(c.not_valid_after),
                "sha1": c.sha1.hex(),
                "sha256": c.sha256.hex(),
                "md5": hashlib.md5(c.dump()).hexdigest(),
            }
        )
    return {
        "apk_size_bytes": apk_path.stat().st_size,
        "apk_sha256": sha256_file(apk_path),
        "package": a.get_package(),
        "version_code": a.get_androidversion_code(),
        "version_name": a.get_androidversion_name(),
        "min_sdk": a.get_min_sdk_version(),
        "target_sdk": a.get_target_sdk_version(),
        "compile_sdk": a.get_attribute_value("manifest", "platformBuildVersionCode"),
        "signatures": {"v1": a.is_signed_v1(), "v2": a.is_signed_v2(), "v3": a.is_signed_v3()},
        "certificates": certs,
        "native_lib_entries": native_libs,
        "zip_entry_timestamps": [list(t) for t in timestamps],
        "apk_non_dir_entries": len(apk_entries),
        "resources_files": len(disk_files),
        "common_paths": len(common),
        "byte_identical_common": identical,
        "crlf_normalized_only": crlf_only,
        "jadx_decoded_xml_common_count": len(decoded_xml),
        "other_differing_common": other_diff,
        "apk_only_entries_count": len(apk_only),
        "jadx_only_entries_count": len(disk_only),
        "jadx_file_based_resources": len(jadx_file_res),
        "jadx_file_based_resources_byte_identical_to_apk": sum(
            1 for h in jadx_hashes if h in apk_file_hashes
        ),
        "non_xml_file_resources_missing_from_apk": non_xml_mismatch,
        "arsc_public_entries": len(arsc_pub),
        "public_xml_entries": len(pub_map),
        "public_xml_vs_arsc_diff_keys": [[t, n] for t, n in pub_vs_arsc_diff],
    }


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--write-report", action="store_true", help="Write docs/baseline/generated/snapshot-audit.json")
    parser.add_argument(
        "--android-jar",
        type=pathlib.Path,
        default=None,
        help="Optional path to android-29 android.jar for stricter framework import resolution",
    )
    parser.add_argument(
        "--verify-snapshot-commit",
        default=None,
        metavar="COMMIT",
        help="Extract bin/, resources/, sources/ from COMMIT into a temp dir and verify them "
        "against the recorded Phase 00 content digests (usable even after Phase 01 moves files).",
    )
    args = parser.parse_args()

    if args.verify_snapshot_commit:
        import tempfile
        import tarfile
        import io

        archive = subprocess.check_output(
            ["git", "archive", args.verify_snapshot_commit, "bin", "resources", "sources"],
            cwd=REPO_ROOT,
        )
        with tempfile.TemporaryDirectory(prefix="phase00-snapshot-") as tmp:
            global SNAPSHOT_ROOT
            SNAPSHOT_ROOT = pathlib.Path(tmp)
            with tarfile.open(fileobj=io.BytesIO(archive), mode="r:") as tf:
                for member in tf.getmembers():
                    dest = (SNAPSHOT_ROOT / member.name).resolve()
                    if not str(dest).startswith(str(SNAPSHOT_ROOT.resolve()) + "/"):
                        raise ValueError(f"Unsafe archive member: {member.name}")
                tf.extractall(SNAPSHOT_ROOT)
            return run_audit(args, from_commit=args.verify_snapshot_commit)

    return run_audit(args, from_commit=None)


def run_audit(args: argparse.Namespace, from_commit: str | None) -> int:
    apk_path = SNAPSHOT_ROOT / APK_REL
    if not apk_path.is_file():
        print(f"ERROR: original APK missing: {apk_path}", file=sys.stderr)
        return 2

    print("[1/6] Checking Git snapshot trees and working-tree digests...")
    git_info = {"mode": "archived-commit", "verified_commit": from_commit} if from_commit else git_snapshot_check()
    working_trees = {}
    for name in ("bin", "resources", "sources"):
        n, b, d = tree_digest(SNAPSHOT_ROOT / name)
        working_trees[name] = {
            "files": n,
            "bytes": b,
            "content_sha256": d,
            "matches_phase00_digest": d == WORKING_TREE_SHA256[name],
        }

    print("[2/6] Comparing APK against resources/ and verifying signing metadata...")
    apk_cmp = audit_apk_vs_resources(apk_path)
    if apk_cmp["apk_sha256"] != EXPECTED_APK_SHA256:
        print("ERROR: original APK SHA-256 mismatch!", file=sys.stderr)
        return 2

    print("[3/6] Parsing DEX files (classes.dex, classes2.dex)...")
    dex_info = load_dex(apk_path)

    print("[4/6] Auditing resources/ and AndroidManifest.xml...")
    res_audit = audit_resources_and_manifest(apk_path)
    manifest_classes = audit_manifest_classes(
        SNAPSHOT_ROOT / "resources/AndroidManifest.xml", dex_info["supers"]
    )
    res_audit["manifest"]["class_hierarchy_problems"] = manifest_classes["problems"]

    print("[5/6] Parsing Java sources (javalang) and cross-checking imports/stubs against DEX...")
    java_audit = audit_java(dex_info, args.android_jar)

    print("[6/6] Validating against recorded Phase 00 baseline...")
    observed = {
        "java_files": java_audit["file_count"],
        "java_parse_ok": java_audit["parse_ok"],
        "java_parse_fail": java_audit["parse_fail"],
        "stub_total": java_audit["stub_total"],
        "app_stub_total": java_audit["app_stub_total"],
        "import_collisions": java_audit["import_collisions_count"],
        "unescaped_apostrophes": res_audit["unescaped_apostrophes_count"],
        "malformed_xml": len(res_audit["malformed_xml"]),
        "missing_app_xml_resource_refs": len(res_audit["missing_app_resource_refs"]),
        "duplicate_component_names": sum(
            len(v) for v in res_audit["manifest"]["duplicate_component_names"].values()
        ),
        "manifest_components_missing_from_dex": sum(
            1 for p in manifest_classes["problems"] if p["issue"] == "not in DEX"
        ),
        "non_xml_file_res_missing_from_apk": len(apk_cmp["non_xml_file_resources_missing_from_apk"]),
        "hardcoded_app_resource_ids_outside_r": sum(
            h["count"]
            for h in java_audit["hardcoded_resource_ids_outside_r"]
            if h["path"].startswith(("com/google/android/music/", "com/android/music/"))
        ),
    }

    failures = []
    for key, expected in EXPECTED_COUNTS.items():
        if observed[key] != expected:
            failures.append(f"{key}: expected {expected}, got {observed[key]}")
    for name, t in git_info.get("trees", {}).items():
        if not t["unchanged_since_base"]:
            failures.append(f"git tree '{name}' modified since base commit {BASE_COMMIT}")
    for name, wt in working_trees.items():
        if not wt["matches_phase00_digest"]:
            failures.append(
                f"working-tree content digest mismatch for '{name}': "
                f"expected {WORKING_TREE_SHA256[name]}, got {wt['content_sha256']}"
            )

    report = {
        "schema_version": 1,
        "phase": "PHASE 00",
        "base_commit": BASE_COMMIT,
        "git": git_info,
        "working_trees": working_trees,
        "apk": apk_cmp,
        "dex": {
            "classes_by_dex": dex_info["classes_by_dex"],
            "methods_by_dex": dex_info["methods_by_dex"],
            "app_classes_by_dex": dex_info["app_classes_by_dex"],
            "total_classes": sum(dex_info["classes_by_dex"].values()),
            "total_methods": sum(dex_info["methods_by_dex"].values()),
            "total_app_classes": sum(dex_info["app_classes_by_dex"].values()),
        },
        "java": java_audit,
        "resources": res_audit,
        "baseline_expectations": EXPECTED_COUNTS,
        "observed_expectations": observed,
        "failures": failures,
        "passed": not failures,
    }

    if args.write_report:
        out_dir = REPO_ROOT / "docs/baseline/generated"
        out_dir.mkdir(parents=True, exist_ok=True)
        out_path = out_dir / "snapshot-audit.json"
        out_path.write_text(json.dumps(report, indent=2, sort_keys=False) + "\n", encoding="utf-8")
        print(f"Wrote {out_path.relative_to(REPO_ROOT)}")

    print("\n=== Phase 00 Baseline Summary ===")
    print(f"APK: {apk_cmp['package']} v{apk_cmp['version_name']} ({apk_cmp['version_code']}) "
          f"minSdk={apk_cmp['min_sdk']} targetSdk={apk_cmp['target_sdk']} compileSdk={apk_cmp['compile_sdk']}")
    print(f"DEX classes={report['dex']['total_classes']} (app={report['dex']['total_app_classes']}), "
          f"methods={report['dex']['total_methods']}")
    print(f"Java files={java_audit['file_count']} (parse OK={java_audit['parse_ok']}, syntax errors={java_audit['parse_fail']})")
    print(f"Method not decompiled stubs={java_audit['stub_total']} (app={java_audit['app_stub_total']}), "
          f"resolved in DEX={java_audit['stub_dex_resolved']}")
    print(f"Import collisions={java_audit['import_collisions_count']}, "
          f"C$ rename mismatches={len(java_audit['unresolved_c_dollar_tokens'])}")
    print(f"XML files={res_audit['xml_file_count']} (malformed={len(res_audit['malformed_xml'])}), "
          f"missing app refs={list(res_audit['missing_app_resource_refs'])}, "
          f"unescaped apostrophes={res_audit['unescaped_apostrophes_count']}, "
          f"format errors={len(res_audit['strict_format_errors'])}")
    print(f"Manifest components={sum(res_audit['manifest']['component_counts'].values())}, "
          f"class problems={len(manifest_classes['problems'])}, "
          f"implicit exported={len(res_audit['manifest']['implicit_exported_with_intent_filters'])}")
    print(f"Snapshot content digests match Phase 00: "
          f"{all(wt['matches_phase00_digest'] for wt in working_trees.values())}")
    if not from_commit:
        print(f"Snapshot Git trees unchanged since {BASE_COMMIT[:7]}: "
              f"{all(t['unchanged_since_base'] for t in git_info.get('trees', {}).values())}")

    if failures:
        print("\nFAILURES:")
        for f in failures:
            print(f"  - {f}")
        return 1
    print("\nPASS: All Phase 00 baseline checks match the recorded snapshot.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
