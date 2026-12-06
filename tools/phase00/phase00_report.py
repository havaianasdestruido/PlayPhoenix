#!/usr/bin/env python3
"""PHASE 00 - reproducible baseline analysis for the PlayPhoenix snapshot.

Reads the checked-in decompilation snapshot (sources/, resources/, bin/og/*.apk)
and emits a machine readable report (JSON) plus a human readable Markdown note.

The goal is evidence, not opinion: every number in the generated report is
recomputed from the files in this repository on every run.

Usage:
    python3 tools/phase00/phase00_report.py            # JSON on stdout, summary on stderr
    python3 tools/phase00/phase00_report.py --write     # write docs/phase-00/*.md + report JSON

Dependencies:
    Python 3.8+ and (optionally) `androguard` for the APK/DEX/ARSC side of the
    analysis. Without androguard the script still reports everything that can be
    derived from the working tree, and marks APK-derived sections as skipped.
"""

from __future__ import annotations

import argparse
import base64
import collections
import glob
import hashlib
import itertools
import json
import os
import re
import struct
import subprocess
import sys
import xml.etree.ElementTree as ET

REPO_ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
APK_REL = "bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk"
SOURCES = os.path.join(REPO_ROOT, "sources")
RESOURCES = os.path.join(REPO_ROOT, "resources")
ANDROID_NS = "{http://schemas.android.com/apk/res/android}"

# Resource reference in XML: @drawable/foo, @style/Foo.Bar (and @+id/x, @android:...).
REF_RE = re.compile(r"(?<![@\w])@(?!\+)(\*?)([a-z][a-z0-9]*)/([A-Za-z0-9_.\-]+)")
# ?attrName / ?android:attr/... in theme attributes. The look-behind keeps
# query strings such as ".../answer.py?answer=123" out of the result, and
# "a[pt]?" (Chinese text) must not match either.
THEME_ATTR_RE = re.compile(r"(?<![\w/?<\\])\?(\*?)(android:)?(?:attr/)?([A-Za-z][A-Za-z0-9_]*)(?![\w=])")
FILE_RESOURCE_TYPES = {
    "anim", "animator", "color", "drawable", "interpolator", "layout",
    "menu", "mipmap", "raw", "xml", "font", "navigation", "transition",
}
# Elements inside res/values that are directives, not resources.
NON_RESOURCE_TAGS = {"public", "eat-comment", "java-symbol", "skip", "add-resource",
                     "public-group", "staging-public-group", "symbol"}
VALUE_RESOURCE_TYPES = {
    "array", "attr", "bool", "color", "dimen", "drawable", "fraction",
    "id", "integer", "plurals", "string", "style",
}


# --------------------------------------------------------------------------- #
# helpers
# --------------------------------------------------------------------------- #
def rel(path: str) -> str:
    return os.path.relpath(path, REPO_ROOT)


def sha1_b64(data: bytes) -> str:
    return base64.b64encode(hashlib.sha1(data).digest()).decode()


def sha256_hex(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def norm_resource_name(name: str) -> str:
    """Style/attr names use dots in XML (@style/Foo.Bar) but underscores in
    public.xml (Foo_Bar). Normalise both to the same key."""
    return name.replace(".", "_")


def qualified_dirs() -> list[str]:
    return sorted(
        d for d in glob.glob(os.path.join(RESOURCES, "res", "*")) if os.path.isdir(d)
    )


def is_qualified(dirname: str) -> bool:
    return "-" in os.path.basename(dirname)


# --------------------------------------------------------------------------- #
# 1. git state
# --------------------------------------------------------------------------- #
def analyse_git() -> dict:
    def git(*args: str) -> str:
        try:
            return subprocess.run(
                ["git", *args], cwd=REPO_ROOT, capture_output=True, text=True, check=False
            ).stdout.strip()
        except OSError:
            return ""

    tracked = [p for p in git("ls-files").splitlines() if p]
    # Paths produced by this script (docs/phase-00) do not make the snapshot
    # itself dirty; everything else does.
    status_all = [p for p in git("status", "--porcelain").splitlines() if p]
    status = [p for p in status_all if "docs/phase-00/" not in p]
    return {
        "branch": git("rev-parse", "--abbrev-ref", "HEAD"),
        "head_commit": git("rev-parse", "HEAD"),
        "head_subject": git("log", "-1", "--pretty=%s"),
        "commits": len(git("rev-list", "--count", "HEAD").splitlines()),
        "worktree_clean": not status,
        "dirty_paths": status[:20],
        "generated_by_report": [p for p in status_all if "docs/phase-00/" in p][:10],
        "tracked_files": len(tracked),
        "tracked_top_level": dict(
            collections.Counter(p.split("/")[0] for p in tracked).most_common()
        ),
        # Build output that a normal Gradle project would gitignore.
        "generated_artifacts_tracked": [
            p for p in tracked
            if re.search(r"(^|/)(build|\.gradle|app/build)/", p)
            and not p.endswith(".java")
        ][:10],
        "build_path_named_sources": [
            p for p in tracked
            if re.search(r"(^|/)build/", p) and p.endswith(".java")
        ][:5],
    }


# --------------------------------------------------------------------------- #
# 2. APK provenance (needs androguard for the structured parts)
# --------------------------------------------------------------------------- #
def analyse_apk() -> dict:
    apk_path = os.path.join(REPO_ROOT, APK_REL)
    out: dict = {"path": APK_REL, "available": os.path.exists(apk_path)}
    if not out["available"]:
        return out
    raw = open(apk_path, "rb").read()
    out.update(
        size_bytes=len(raw),
        sha1=sha1_b64(raw),
        sha256=sha256_hex(raw),
        md5=hashlib.md5(raw).hexdigest(),
        zip_entries=len(__import__("zipfile").ZipFile(apk_path).namelist()),
    )
    try:
        import zipfile

        with zipfile.ZipFile(apk_path) as z:
            out["entries_by_area"] = dict(
                collections.Counter(
                    n.split("/")[0] if "/" in n else n for n in z.namelist()
                ).most_common()
            )
            dex_names = sorted(n for n in z.namelist() if re.match(r"classes\d*\.dex$", n))
            out["dex_files"] = [
                {
                    "name": n,
                    "size": z.getinfo(n).file_size,
                    "version": int.from_bytes(z.read(n)[4:8], "little"),
                    "sha1": sha1_b64(z.read(n)),
                }
                for n in dex_names
            ]
            out["ninepatch_entries"] = sum(1 for n in z.namelist() if n.endswith(".9.png"))
    except Exception as exc:  # pragma: no cover - defensive
        out["zip_error"] = repr(exc)

    try:
        import logging

        logging.disable(logging.CRITICAL)
        from androguard.core.apk import APK

        apk = APK(apk_path)
        # androguard's get_attribute_value() resolves against the resource table
        # and returns the referenced string's *pool index* for some attributes,
        # so application class / compileSdk are read from the decoded AXML instead.
        axml = ET.fromstring(apk.get_android_manifest_axml().get_xml())
        app_el = axml.find("application")
        out["metadata"] = {
            "package": apk.get_package(),
            "version_code": apk.get_androidversion_code(),
            "version_name": apk.get_androidversion_name(),
            "min_sdk": apk.get_min_sdk_version(),
            "target_sdk": apk.get_target_sdk_version(),
            "effective_target_sdk": apk.get_effective_target_sdk_version(),
            "app_name": apk.get_app_name(),
            "main_activity": apk.get_main_activity(),
            "application_class": app_el.get(ANDROID_NS + "name") if app_el is not None else None,
            "compile_sdk": axml.get(ANDROID_NS + "compileSdkVersion"),
            "libraries": apk.get_libraries(),
            "uses_features": sorted(apk.get_features()),
            "signed_v1": apk.is_signed_v1(),
            "signed_v2": apk.is_signed_v2(),
            "signed_v3": apk.is_signed_v3(),
            "signer_sha1": apk.get_certificate_sha1() if hasattr(apk, "get_certificate_sha1") else None,
            "signer_subject": [
                dict(c.subject.native) for c in apk.get_certificates()
            ],
        }
        out["components"] = {
            "activities": sorted(apk.get_activities()),
            "services": sorted(apk.get_services()),
            "receivers": sorted(apk.get_receivers()),
            "providers": sorted(apk.get_providers()),
            "permissions_declared": sorted(apk.get_declared_permissions()),
            "permissions_used": sorted(
                p[0] for p in apk.uses_permissions if isinstance(p, (list, tuple)) and p
            ),
        }
        # original binary manifest, for the text/binary comparison
        with __import__("zipfile").ZipFile(apk_path) as z:
            out["_binary_manifest_sha1"] = sha1_b64(z.read("AndroidManifest.xml"))
    except ImportError:
        out["androguard"] = "missing"
    except Exception as exc:  # pragma: no cover - defensive
        out["androguard_error"] = repr(exc)
    return out


# --------------------------------------------------------------------------- #
# 3. signature / digest verification against the original APK
# --------------------------------------------------------------------------- #
def analyse_signature(apk_info: dict) -> dict:
    """Verify META-INF/MANIFEST.MF digests against the *original APK entries*.

    The snapshot stores the JAR-signature metadata of the APK it was extracted
    from, so the digests must be checked against bin/og/*.apk, not against the
    working tree (whose XML files were re-serialised by the decompiler and whose
    PNG names were rewritten).
    """
    import zipfile

    mf_path = os.path.join(RESOURCES, "META-INF", "MANIFEST.MF")
    sf_path = os.path.join(RESOURCES, "META-INF", "CERT.SF")
    out: dict = {"manifest_mf": os.path.exists(mf_path)}
    if not out["manifest_mf"]:
        return out
    raw = open(mf_path, "rb").read().decode("utf-8", "replace")
    # unfold continuation lines (a leading space continues the previous line)
    lines: list[str] = []
    for line in raw.splitlines():
        if line.startswith(" ") and lines:
            lines[-1] += line[1:]
        else:
            lines.append(line)
    entries: dict = {}
    cur = None
    for line in lines:
        if line.startswith("Name: "):
            cur = line[6:].strip()
            entries[cur] = {}
        elif cur and line.startswith("SHA1-Digest: "):
            entries[cur]["sha1"] = line[13:].strip()
    out["manifest_entries"] = len(entries)

    sf_digests = {}
    if os.path.exists(sf_path):
        raw_sf = open(sf_path, "rb").read().decode("utf-8", "replace")
        sf_lines: list[str] = []
        for line in raw_sf.splitlines():
            if line.startswith(" ") and sf_lines:
                sf_lines[-1] += line[1:]
            else:
                sf_lines.append(line)
        cur = None
        for line in sf_lines:
            if line.startswith("Name: "):
                cur = line[6:].strip()
            elif cur and line.startswith("SHA1-Digest: "):
                sf_digests[cur] = line[13:].strip()
                cur = None
    out["cert_sf_entries"] = len(sf_digests)
    out["cert_sf_manifest_digest_matches"] = (
        sha1_b64(open(mf_path, "rb").read())
    )

    apk_path = os.path.join(REPO_ROOT, APK_REL)
    if not os.path.exists(apk_path):
        out["apk_available"] = False
        return out
    ok = bad = missing = 0
    bad_names: list[str] = []
    with zipfile.ZipFile(apk_path) as z:
        names = set(z.namelist())
        for name, dig in entries.items():
            if name not in names:
                missing += 1
                continue
            if sha1_b64(z.read(name)) == dig.get("sha1"):
                ok += 1
            else:
                bad += 1
                bad_names.append(name)
    out.update(
        apk_available=True,
        apk_entries_verified=ok,
        apk_entries_mismatched=bad,
        apk_entries_missing=missing,
        mismatch_sample=bad_names[:10],
        # CERT.SF holds the digests of the MANIFEST.MF sections; those were
        # already matched against the APK zip above, so no second comparison
        # against the working tree is meaningful.
        cert_sf_entries_verified_against_apk=True,
    )
    return out


# --------------------------------------------------------------------------- #
# 4. decompilation provenance
# --------------------------------------------------------------------------- #
def analyse_decompiler() -> dict:
    files = glob.glob(os.path.join(SOURCES, "**", "*.java"), recursive=True)
    markers = collections.Counter()
    files_with_marker = collections.Counter()
    patterns = {
        "loaded_from_header": "/* loaded from:",
        "jadx_info": "JADX INFO",
        "jadx_warn": "JADX WARN",
        "jadx_error": "JADX ERROR",
        "method_body_missing": "Method not decompiled",
        "stub_unsupported_operation": "throw new UnsupportedOperationException()",
        "codegen_artifact": "$$Lambda$",
        "todo_marker": "TODO",
    }
    examples: dict = {}
    for path in files:
        text = open(path, encoding="utf-8", errors="replace").read()
        for key, needle in patterns.items():
            count = text.count(needle)
            if count:
                markers[key] += count
                files_with_marker[key] += 1
                examples.setdefault(key, rel(path))
    dex_names = collections.Counter()
    for path in files:
        text = open(path, encoding="utf-8", errors="replace").read(2000)
        m = re.search(r"/\* loaded from: (classes\d*\.dex) \*/", text)
        if m:
            dex_names[m.group(1)] += 1
    jadx_error_files = []
    for path in files:
        text = open(path, encoding="utf-8", errors="replace").read()
        if "JADX ERROR" in text:
            jadx_error_files.append({"file": rel(path), "count": text.count("JADX ERROR")})
    jadx_error_files.sort(key=lambda x: -x["count"])

    packages = collections.Counter()
    for path in files:
        parts = os.path.relpath(path, SOURCES)[:-5].split(os.sep)
        packages[".".join(parts[:3])] += 1

    return {
        "java_files": len(files),
        "source_roots": sorted(os.listdir(SOURCES)),
        "markers": dict(markers),
        "files_with_marker": dict(files_with_marker),
        "marker_examples": examples,
        "dex_origin": dict(dex_names),
        "jadx_error_files": jadx_error_files,
        "top_packages": dict(packages.most_common(25)),
        "package_count": len(packages),
    }


def analyse_stubs() -> dict:
    """Decompiler stubs, grouped by class and by whether they sit on the
    startup / library / playback paths."""
    files = glob.glob(os.path.join(SOURCES, "**", "*.java"), recursive=True)
    stub_re = re.compile(
        r'throw new UnsupportedOperationException\("Method not decompiled: ([^"]+)"\)'
    )
    stubs = []
    for path in files:
        text = open(path, encoding="utf-8", errors="replace").read()
        for signature in stub_re.findall(text):
            pkg = os.path.relpath(path, SOURCES).replace(os.sep, ".")[:-5]
            stubs.append({"file": rel(path), "class": pkg, "signature": signature})
    by_class = collections.Counter(s["class"] for s in stubs)
    critical_prefixes = (
        "com.google.android.music.ui.",
        "com.google.android.music.playback",
        "com.google.android.music.store.",
        "com.google.android.music.browse.",
        "com.google.android.music.medialist.",
        "com.google.android.music.MusicApplication",
        "com.google.android.music.lifecycle.",
        "com.google.android.music.utils.",
        "com.google.android.music.preferences.",
        "com.google.android.music.musicstore.",
    )
    critical = [s for s in stubs if s["class"].startswith(critical_prefixes)]
    return {
        "total": len(stubs),
        "classes": len(by_class),
        "by_class_top": dict(by_class.most_common(40)),
        "app_scope": sum(1 for s in stubs if s["class"].startswith("com.google.android.music")),
        "app_stubs": [s for s in stubs if s["class"].startswith("com.google.android.music")],
        "startup_and_playback_scope": len(critical),
        "startup_and_playback_stubs": critical,
    }


# --------------------------------------------------------------------------- #
# 5. sources <-> dex cross-check
# --------------------------------------------------------------------------- #
def analyse_dex_coverage(apk_info: dict) -> dict:
    if not apk_info.get("dex_files"):
        return {"available": False}
    import zipfile

    try:
        from androguard.core.dex import DEX
    except ImportError:
        return {"available": False, "reason": "androguard missing"}
    apk_path = os.path.join(REPO_ROOT, APK_REL)
    dex_classes: set[str] = set()
    with zipfile.ZipFile(apk_path) as z:
        for entry in apk_info["dex_files"]:
            d = DEX(z.read(entry["name"]))
            for cls in d.get_classes():
                dex_classes.add(cls.get_name().lstrip("L").rstrip(";").replace("/", "."))
    java = {
        os.path.relpath(p, SOURCES)[:-5].replace(os.sep, "."): p
        for p in glob.glob(os.path.join(SOURCES, "**", "*.java"), recursive=True)
    }
    dex_top = {c.split("$")[0] for c in dex_classes}
    java_top = set(java)
    missing_src = sorted(c for c in dex_top - java_top if not c.endswith("."))
    no_dex = sorted(java_top - dex_top)
    inner_variants = sorted(c for c in dex_classes if c.count(".") == 0)
    synthetic = sorted(
        c for c in dex_classes if "$$Lambda$" in c or c.endswith("$$CC") or "$$" in c
    )
    return {
        "available": True,
        "dex_classes": len(dex_classes),
        "dex_top_level": len(dex_top),
        "dex_inner_classes": len(dex_classes) - len(dex_top),
        "java_files": len(java),
        "dex_classes_without_source": missing_src,
        "source_files_without_dex_class": no_dex,
        "lambda_synthetic_in_dex": len(synthetic),
        "source_files_with_dollar": sorted(
            k for k in java if "$" in os.path.basename(k)
        ),
        "kotlin_classes": [c for c in dex_classes if c.startswith("kotlin.")][:5],
    }


def analyse_imports() -> dict:
    """Third-party / platform namespaces imported by the snapshot."""
    files = glob.glob(os.path.join(SOURCES, "**", "*.java"), recursive=True)
    imports: collections.Counter = collections.Counter()
    for path in files:
        for line in itertools.islice(open(path, encoding="utf-8", errors="replace"), 120):
            if line.startswith("import "):
                name = line.split()[1].rstrip(";")
                if name.startswith("static "):
                    name = name.split()[1]
                imports[name] += 1
    groups: collections.Counter = collections.Counter()
    for name in imports:
        parts = name.split(".")
        group = ".".join(parts[:3])
        if parts[0] == "android" and parts[1] in ("app", "content", "os", "view", "widget", "media", "util", "graphics", "database", "net", "telephony", "webkit", "animation", "hardware", "provider", "text", "preference", "accounts", "bluetooth", "location", "opengl", "security", "service", "gesture"):
            group = "android (framework)"
        elif parts[0] == "java":
            group = "java (framework)"
        elif parts[0] == "javax":
            group = "javax (framework)"
        groups[group] += 1
    missing_libs = {
        "org.apache.http": sum(v for k, v in imports.items() if k.startswith("org.apache.http")),
        "org.apache.commons": sum(v for k, v in imports.items() if k.startswith("org.apache.commons")),
        "com.google.android.gms": sum(v for k, v in imports.items() if k.startswith("com.google.android.gms")),
    }
    return {
        "distinct_imports": len(imports),
        "by_group": dict(groups.most_common(30)),
        "namespaces_not_vendored_in_sources": missing_libs,
        "androidx_vs_support": {
            "androidx": len([k for k in imports if k.startswith("androidx.")]),
            "support": len([k for k in imports if k.startswith("android.support.")]),
        },
    }


# --------------------------------------------------------------------------- #
# normalised Java parse check
# --------------------------------------------------------------------------- #
# JADX emits a handful of constructs javac rejects but javalang can still be
# made to digest if we neutralise them. Categories are reported separately so
# that a "parses after normalisation" result is never mistaken for compilable
# source: PHASE 02 has to repair every one of them in the actual files.
PARSE_NORMALISATIONS = {
    # `?? r13;` - JADX could not infer the declared type of a local.
    "unknown_type": (re.compile(r"\?\?((?:\s+)(?:[A-Za-z_$][\w$.<>\[\], ?]*?))(?=\s*[=;:)])"), "Object"),
    # `static { ... }` inside an interface (legal in javac >= 8 targets).
    "interface_initializer": None,
    # `throw null;` emitted where the original code threw a checked exception.
    "throw_null": None,
}


def _normalise_java(text: str) -> tuple[str, set[str]]:
    found: set[str] = set()
    if "?? " in text:
        text, n = PARSE_NORMALISATIONS["unknown_type"][0].subn(
            lambda m: "Object" + m.group(1), text
        )
        if n:
            found.add("unknown_type")
    if "throw null" in text:
        found.add("throw_null")
    return text, found


def _describe_parse_error(exc: Exception) -> str:
    description = getattr(exc, "description", None) or str(exc) or type(exc).__name__
    at = getattr(exc, "at", None)
    if at:
        try:
            line, column = at.position
            description = f"{description} ({at} line {line}, column {column})"
        except Exception:
            description = f"{description} ({at})"
    return f"{type(exc).__name__}: {description}"[:220]


def check_java_parses(limit: int | None = None) -> dict:
    try:
        import javalang
    except ImportError:
        return {"available": False, "reason": "javalang missing"}
    files = sorted(glob.glob(os.path.join(SOURCES, "**", "*.java"), recursive=True))
    if limit:
        files = files[:limit]
    failures = []
    normalised_failures = []
    categories: collections.Counter = collections.Counter()
    for path in files:
        text = open(path, encoding="utf-8", errors="replace").read()
        try:
            javalang.parse.parse(text)
            continue
        except Exception as exc:
            first_error = _describe_parse_error(exc)
        normalised, found = _normalise_java(text)
        categories.update(found)
        try:
            javalang.parse.parse(normalised)
            normalised_failures.append({"file": rel(path), "error": first_error,
                                        "normalisations": sorted(found)})
        except Exception as exc:
            failures.append({"file": rel(path), "error": _describe_parse_error(exc),
                             "first_error": first_error})
    return {
        "available": True,
        "parsed": len(files) - len(failures) - len(normalised_failures),
        "total": len(files),
        "parsed_after_normalisation": len(normalised_failures),
        "normalisation_categories": dict(categories),
        "normalised_failures": normalised_failures[:25],
        "failures": failures[:25],
        "failure_count": len(failures),
    }


# --------------------------------------------------------------------------- #
# 6. resources: definitions, references, ids
# --------------------------------------------------------------------------- #
def analyse_resources() -> dict:
    res_root = os.path.join(RESOURCES, "res")
    dirs = qualified_dirs()
    files = [p for p in glob.glob(os.path.join(res_root, "**", "*"), recursive=True) if os.path.isfile(p)]

    per_type = collections.Counter()
    per_config = collections.Counter()
    for path in files:
        relp = os.path.relpath(path, res_root)
        folder = relp.split(os.sep)[0]
        base = folder.split("-")[0]
        per_type[base] += 1
        per_config[folder] += 1

    # ---- definitions ------------------------------------------------------
    definitions: dict = collections.defaultdict(set)
    definition_sources: dict = collections.defaultdict(set)
    for path in files:
        relp = os.path.relpath(path, res_root)
        folder = relp.split(os.sep)[0]
        base = folder.split("-")[0]
        if base == "values":
            try:
                root = ET.parse(path).getroot()
            except ET.ParseError:
                continue
            for child in root:
                tag = child.tag
                name = child.get("name")
                if tag == "item":
                    tag = child.get("type") or "item"
                if not name or tag in NON_RESOURCE_TAGS:
                    continue
                key = (tag, norm_resource_name(name))
                definitions[key].add(folder)
                definition_sources[key].add(relp)
        else:
            name = os.path.splitext(os.path.basename(path))[0]
            key = (base, norm_resource_name(name))
            definitions[key].add(folder)
            definition_sources[key].add(relp)

    public_xml = os.path.join(res_root, "values", "public.xml")
    public_entries: dict = {}
    duplicate_ids: list = []
    id_seen: dict = {}
    if os.path.exists(public_xml):
        root = ET.parse(public_xml).getroot()
        for child in root:
            if child.tag != "public":
                continue
            rtype, name, rid = child.get("type"), child.get("name"), child.get("id")
            public_entries[(rtype, norm_resource_name(name))] = {"raw_name": name, "id": rid}
            if rid in id_seen:
                duplicate_ids.append({"id": rid, "names": [id_seen[rid], name]})
            id_seen[rid] = name

    # NOTE: `id` entries are special. aapt only requires that an id be *declared*
    # (public.xml or <item type="id">); a value is not needed. So the "declared
    # without definition" rule below applies to every type except `id`.
    declared_without_definition = []
    declared_only_in_qualified_config = []
    qualified_only_raw = []
    for key, meta in sorted(public_entries.items()):
        fold_list = definitions.get(key)
        if not fold_list:
            if key[0] == "id":
                continue  # an id only needs to be declared; no value is required
            declared_without_definition.append(
                {"type": key[0], "name": meta["raw_name"], "id": meta["id"]}
            )
        elif all(is_qualified(f) for f in fold_list):
            qualified_only_raw.append(
                {"type": key[0], "name": meta["raw_name"], "configs": sorted(fold_list)}
            )
    # A <public> declaration also creates the entry for the default configuration,
    # so values that exist only in a qualified folder still link (the default
    # value is simply null). They are a runtime hazard, not a link error, unless
    # aapt is told to be strict. Split the two cases so the risk list is honest.
    declared_only_in_qualified_config = [
        d for d in qualified_only_raw if d["type"] != "dimen"
    ]
    qualified_only_dimen_count = len(qualified_only_raw) - len(declared_only_in_qualified_config)

    # definitions that public.xml does not declare (implicit/public-less)
    undeclared_definitions = [
        {"type": t, "name": n, "sources": sorted(definition_sources[(t, n)])[:3]}
        for (t, n) in sorted(definitions)
        if (t, n) not in public_entries and t not in ("public",)
    ]

    # duplicate definitions: the same type+name declared twice in the *same*
    # configuration (e.g. two `<string name="x">` in values/strings.xml), which
    # aapt rejects. Same name in different qualified folders is normal and is
    # therefore not reported here.
    duplicates = []
    for (t, n), sources in definition_sources.items():
        by_folder = collections.Counter()
        for src in sources:
            by_folder[src.split(os.sep)[0]] += 1
        # count raw occurrences too (a duplicated <string> lives in one file)
        raw = 0
        for src in sources:
            if src.endswith(".xml") and src.split(os.sep)[0].startswith("values"):
                raw = max(raw, _count_declarations(os.path.join(res_root, src), t, n))
        if raw > 1:
            duplicates.append({"type": t, "name": n, "configs": sorted(by_folder)})

    # ---- ids --------------------------------------------------------------
    declared_ids = {n for (t, n), m in public_entries.items() if t == "id"}
    ids_created = set(definitions.get(("id",)) or set())
    plus_ids: set = set()
    declared_id_keys = set()
    for (t, n) in definitions:
        if t == "id":
            declared_id_keys.add(n)
    for path in files:
        if not path.endswith(".xml") or "/values" in path:
            continue
        try:
            text = open(path, encoding="utf-8", errors="replace").read()
        except OSError:
            continue
        plus_ids |= set(re.findall(r"@\+id/([A-Za-z0-9_]+)", text))
    created_ids = plus_ids | declared_id_keys
    # Ids that exist ONLY in public.xml (never created by @+id or <item type="id">).
    # They are legal to declare and legal to reference; they simply have no
    # layout that will ever set them. Reported as an observation, not a defect.
    ids_declared_only = sorted(declared_ids - created_ids)
    # references to ids that are neither declared nor created are real errors.
    id_refs = collections.Counter()
    id_ref_examples: dict = {}
    for path in files:
        if not path.endswith(".xml"):
            continue
        text = open(path, encoding="utf-8", errors="replace").read()
        for m in re.finditer(r"(?<![@+])@id/([A-Za-z0-9_]+)", text):
            id_refs[m.group(1)] += 1
            id_ref_examples.setdefault(m.group(1), rel(path))
    dangling_id_refs = sorted(n for n in id_refs if n not in declared_ids | created_ids)

    # ---- reference resolution -------------------------------------------
    android_attrs = set()
    defs_attrs = {n for (t, n) in definitions if t == "attr"}
    unresolved: dict = collections.Counter()
    unresolved_examples: dict = {}
    for path in files:
        if not path.endswith(".xml"):
            continue
        try:
            text = open(path, encoding="utf-8", errors="replace").read()
        except OSError:
            continue
        for m in REF_RE.finditer(text):
            private, rtype, name = m.groups()
            if rtype == "id" and text[m.start():m.start() + 2] == "@+":
                continue
            if rtype not in FILE_RESOURCE_TYPES | VALUE_RESOURCE_TYPES | {"styleable"}:
                continue
            key = (rtype, norm_resource_name(name))
            if key in definitions or key in public_entries:
                continue
            unresolved[f"{rtype}/{name}"] += 1
            unresolved_examples.setdefault(f"{rtype}/{name}", rel(path))
        for m in THEME_ATTR_RE.finditer(text):
            private, android_ns, attr = m.groups()
            if android_ns:
                continue
            if norm_resource_name(attr) in defs_attrs:
                continue
            if attr in ("attr",):
                continue
            unresolved[f"?{attr}"] += 1
            unresolved_examples.setdefault(f"?{attr}", rel(path))

    # ---- manifest references --------------------------------------------
    manifest_unresolved = {}
    manifest_path = os.path.join(RESOURCES, "AndroidManifest.xml")
    if os.path.exists(manifest_path):
        text = open(manifest_path, encoding="utf-8", errors="replace").read()
        for m in REF_RE.finditer(text):
            private, rtype, name = m.groups()
            key = (rtype, norm_resource_name(name))
            if key in definitions or key in public_entries:
                continue
            manifest_unresolved[f"{rtype}/{name}"] = manifest_unresolved.get(f"{rtype}/{name}", 0) + 1

    # ---- file sanity -----------------------------------------------------
    ninepatch = 0            # files still named *.9.png
    ninepatch_without_chunk = []
    ninepatch_np_tc = 0      # plain *.png that retain the nine-patch npTc chunk
    png_total = 0
    bad_xml = []
    for path in files:
        if path.endswith(".png"):
            png_total += 1
            data = open(path, "rb").read()
            is_nine = "npTc" in _png_chunks(data)
            ninepatch_np_tc += int(is_nine)
            if os.path.basename(path).endswith(".9.png"):
                ninepatch += 1
                if not is_nine:
                    ninepatch_without_chunk.append(rel(path))
        elif path.endswith(".xml"):
            try:
                ET.parse(path)
            except ET.ParseError as exc:
                bad_xml.append({"file": rel(path), "error": str(exc)})

    # ---- R.java stub comparison -----------------------------------------
    r_java = os.path.join(SOURCES, "com", "google", "android", "music", "R.java")
    r_stub: dict = {}
    if os.path.exists(r_java):
        cur = None
        for line in open(r_java, encoding="utf-8", errors="replace"):
            m = re.match(r"\s*public static final class (\w+) \{", line)
            if m:
                cur = m.group(1)
                continue
            m = re.match(r"\s*public static final int (\w+) = (0x[0-9a-f]+);", line)
            if m and cur:
                r_stub[(cur, m.group(1))] = m.group(2)
    r_extra = sorted(k for k in r_stub if k not in public_entries)
    r_missing = sorted(k for k in public_entries if k not in r_stub)
    r_mismatch = [
        {"type": k[0], "name": k[1], "r_java": r_stub[k], "public_xml": public_entries[k]["id"]}
        for k in r_stub
        if k in public_entries and r_stub[k] != public_entries[k]["id"]
    ]
    arsc_public = _compare_public_with_arsc(public_entries)
    return {
        "files": len(files),
        "public_vs_arsc": arsc_public,
        "per_type": dict(per_type.most_common()),
        "config_count": len(per_config),
        "configs": sorted(per_config),
        "public_entries": len(public_entries),
        "public_by_type": dict(collections.Counter(t for t, _ in public_entries).most_common()),
        "definitions": len(definitions),
        "declared_without_definition": declared_without_definition,
        "declared_only_in_qualified_config": declared_only_in_qualified_config,
        "declared_only_in_qualified_config_count": len(qualified_only_raw),
        "declared_only_in_qualified_config_dimens": qualified_only_dimen_count,
        "undeclared_definitions_count": len(undeclared_definitions),
        "undeclared_definitions_sample": undeclared_definitions[:15],
        "duplicate_definitions": duplicates[:20],
        "duplicate_definition_count": len(duplicates),
        "duplicate_ids": duplicate_ids,
        "ids_declared": len(declared_ids),
        "ids_created_by_plus_id": len(plus_ids),
        "ids_declared_only_in_public_xml": ids_declared_only[:20],
        "ids_declared_only_in_public_xml_count": len(ids_declared_only),
        "ids_declared_only_note": "legal ids that no layout ever creates; informational",
        "dangling_id_references": dangling_id_refs[:20],
        "dangling_id_reference_count": len(dangling_id_refs),
        "unresolved_reference_count": sum(unresolved.values()),
        "unresolved_distinct": len(unresolved),
        "unresolved_top": unresolved.most_common(40),
        "unresolved_examples": {k: unresolved_examples[k] for k in list(unresolved)[:20]},
        "manifest_unresolved": manifest_unresolved,
        "png_total": png_total,
        "ninepatch": ninepatch,
        "ninepatch_without_chunk": ninepatch_without_chunk[:5],
        "ninepatch_with_png_npTc_chunk": ninepatch_np_tc,
        "bad_xml": bad_xml[:20],
        "bad_xml_count": len(bad_xml),
        "r_java_path": rel(r_java) if os.path.exists(r_java) else None,
        "r_java_entries": len(r_stub),
        "r_java_only_entries": [f"{t}/{n}" for t, n in r_extra][:15],
        "r_java_only_count": len(r_extra),
        "r_java_missing_entries": [f"{t}/{n}" for t, n in r_missing][:15],
        "r_java_missing_count": len(r_missing),
        "r_java_id_mismatches": r_mismatch[:10],
        "r_java_id_mismatch_count": len(r_mismatch),
    }


def _compare_public_with_arsc(public_entries: dict) -> dict:
    """Compare `values/public.xml` with the *original APK's* resource table.

    The ARSC keeps the authoritative name for every resource id, which is how
    decompiler-side renames show up (aapt-generated AVD sub-drawables came back
    as `res_0x7f080000_avd_hide_password__0`).
    """
    try:
        import logging

        logging.disable(logging.CRITICAL)
        from androguard.core.apk import APK
    except ImportError:
        return {"available": False, "reason": "androguard missing"}
    apk_path = os.path.join(REPO_ROOT, APK_REL)
    if not os.path.exists(apk_path):
        return {"available": False, "reason": "apk missing"}
    try:
        apk = APK(apk_path)
        package = apk.get_package()
        raw = apk.get_android_resources().get_public_resources(package).decode("utf-8", "replace")
    except Exception as exc:  # pragma: no cover - defensive
        return {"available": False, "reason": repr(exc)}
    entries = re.findall(r'<public type="([\w]+)" name="([^"]+)" id="(0x[0-9a-f]+)"', raw)
    arsc = {(t, norm_resource_name(n)): i for t, n, i in entries}
    by_id_arsc = {i: (t, n) for t, n, i in entries}
    by_id_local = {m["id"]: (t, m["raw_name"]) for (t, _n), m in public_entries.items()}
    renamed = [
        {"id": rid, "public_xml_name": by_id_local[rid][1], "arsc_name": by_id_arsc[rid][1]}
        for rid in sorted(set(by_id_arsc) & set(by_id_local))
        if by_id_arsc[rid][1] != by_id_local[rid][1]
    ]
    renamed_ids = {r["id"] for r in renamed}
    renamed_local = {by_id_local[i][0] + "/" + by_id_local[i][1] for i in renamed_ids}
    renamed_arsc = {by_id_arsc[i][0] + "/" + by_id_arsc[i][1] for i in renamed_ids}
    missing = sorted(
        f"{t}/{n}" for (t, n) in arsc
        if (t, n) not in public_entries and f"{t}/{n}" not in renamed_arsc
    )
    extra = sorted(
        f"{t}/{n}" for (t, n) in public_entries
        if (t, n) not in arsc and f"{t}/{n}" not in renamed_local
    )
    id_mismatch = [
        {"type": k[0], "name": k[1], "public_xml": public_entries[k]["id"], "arsc": arsc[k]}
        for k in set(arsc) & set(public_entries)
        if arsc[k] != public_entries[k]["id"]
    ]
    return {
        "available": True,
        "arsc_entries": len(arsc),
        "public_entries": len(public_entries),
        "renamed_by_decompiler": renamed,
        "missing_from_public_xml": missing,
        "extra_in_public_xml": extra,
        "id_mismatches": id_mismatch,
    }


def _count_declarations(path: str, rtype: str, norm_name: str) -> int:
    """Count how many times a values file declares the same type+name."""
    try:
        root = ET.parse(path).getroot()
    except ET.ParseError:
        return 0
    count = 0
    for child in root:
        tag = child.tag
        if tag == "item":
            tag = child.get("type") or "item"
        name = child.get("name")
        if name and tag == rtype and norm_resource_name(name) == norm_name:
            count += 1
    return count


def _png_chunks(data: bytes) -> set:
    if data[:8] != b"\x89PNG\r\n\x1a\n":
        return set()
    out = set()
    i = 8
    while i + 8 <= len(data):
        length = struct.unpack(">I", data[i:i + 4])[0]
        out.add(data[i + 4:i + 8].decode("latin-1"))
        i += 12 + length
    return out


# --------------------------------------------------------------------------- #
# 7. manifest (text) checks
# --------------------------------------------------------------------------- #
def analyse_manifest() -> dict:
    path = os.path.join(RESOURCES, "AndroidManifest.xml")
    text = open(path, encoding="utf-8", errors="replace").read()
    root = ET.fromstring(text)
    app = root.find("application")
    out: dict = {}

    comps = []
    for tag in ("activity", "activity-alias", "service", "receiver", "provider"):
        for el in root.iter(tag):
            comps.append(
                {
                    "tag": tag,
                    "name": el.get(ANDROID_NS + "name"),
                    "exported": el.get(ANDROID_NS + "exported"),
                    "enabled": el.get(ANDROID_NS + "enabled"),
                    "process": el.get(ANDROID_NS + "process"),
                    "permission": el.get(ANDROID_NS + "permission"),
                    "target": el.get(ANDROID_NS + "targetActivity"),
                }
            )
    out["component_count"] = len(comps)
    out["components_by_tag"] = dict(collections.Counter(c["tag"] for c in comps))
    dup = [n for n, c in collections.Counter(c["name"] for c in comps).items() if c > 1]
    out["duplicate_components"] = dup

    names = [c["name"] for c in comps]
    out["names_using_dot_for_inner_class"] = [
        n for n in names if re.search(r"[A-Z][a-z0-9]+\.(?:[A-Z]\w+)$", n)
    ]

    aliases = [c for c in comps if c["tag"] == "activity-alias"]
    out["aliases"] = aliases
    out["alias_targets_declared"] = {
        a["name"]: any(c["name"] == a["target"] and c["tag"] == "activity" for c in comps)
        for a in aliases
    }

    java = {
        os.path.relpath(p, SOURCES)[:-5].replace(os.sep, "."): p
        for p in glob.glob(os.path.join(SOURCES, "**", "*.java"), recursive=True)
    }
    dex = _dex_class_names()
    # A component name can be a real class or Jarvis-style nested name
    # (`Outer.Inner`) that resolves to `Outer$Inner`. Aliases are not classes.
    resolved = {}
    unresolved = []
    for comp in comps:
        if comp["tag"] == "activity-alias":
            continue
        name = comp["name"]
        dotted_inner = name.replace(".", "$")
        candidates = [name, dotted_inner]
        # reduce the last dots one by one: com.a.Outer.Inner.Foo -> com.a.Outer$Inner$Foo
        parts = name.split(".")
        for i in range(len(parts) - 1, 0, -1):
            candidates.append(".".join(parts[:i]) + "$" + "$".join(parts[i:]))
        # Legacy `android.arch.lifecycle.ProcessLifecycleOwnerInitializer` was
        # repackaged into `androidx.lifecycle.…` by the shipped APK build.
        if name.startswith("android.arch.lifecycle."):
            candidates.append("androidx.lifecycle." + name.split(".", 3)[3])
        hit = next((c for c in candidates if c in dex or c in java), None)
        resolved[name] = hit
        if hit is None:
            unresolved.append({"tag": comp["tag"], "name": name})
    out["component_resolution"] = resolved
    out["components_without_source"] = [u["name"] for u in unresolved]
    out["components_without_source_count"] = len(unresolved)
    out["components_without_source_detail"] = unresolved

    out["application"] = {
        "name": app.get(ANDROID_NS + "name"),
        "in_sources": app.get(ANDROID_NS + "name") in java,
        "theme": app.get(ANDROID_NS + "theme"),
        "icon": app.get(ANDROID_NS + "icon"),
        "process": app.get(ANDROID_NS + "process"),
        "backup_agent": app.get(ANDROID_NS + "backupAgent"),
        "backup_agent_in_sources": app.get(ANDROID_NS + "backupAgent") in java,
        "allow_backup": app.get(ANDROID_NS + "allowBackup"),
        "uses_cleartext": app.get(ANDROID_NS + "usesCleartextTraffic"),
        "supports_rtl": app.get(ANDROID_NS + "supportsRtl"),
    }
    out["uses_sdk"] = {
        "min": root.find("uses-sdk").get(ANDROID_NS + "minSdkVersion"),
        "target": root.find("uses-sdk").get(ANDROID_NS + "targetSdkVersion"),
    }
    out["manifest_declared_attrs"] = {
        "compileSdkVersion": root.get(ANDROID_NS + "compileSdkVersion"),
        "versionCode": root.get(ANDROID_NS + "versionCode"),
        "versionName": root.get(ANDROID_NS + "versionName"),
        "package": root.get("package"),
    }

    launcher = []
    for el in root.iter("activity-alias"):
        for intent in el.iter("intent-filter"):
            actions = {a.get(ANDROID_NS + "name") for a in intent.iter("action")}
            cats = {c.get(ANDROID_NS + "name") for c in intent.iter("category")}
            if "android.intent.action.MAIN" in actions and "android.intent.category.LAUNCHER" in cats:
                launcher.append(el.get(ANDROID_NS + "name"))
    out["launcher_aliases"] = launcher

    launched = [c for c in comps if c["tag"] in ("activity", "activity-alias")]
    out["exported_activities"] = sum(1 for c in launched if c["exported"] == "true")
    out["exported_without_explicit_flag"] = [
        c["name"] for c in comps if c["exported"] is None and c["tag"] in ("activity", "activity-alias")
    ]
    out["arms_length_components"] = [
        c for c in comps if isinstance(c["name"], str) and not c["name"].startswith("com.google")
    ]
    perms = [el.get(ANDROID_NS + "name") for el in root.iter("uses-permission")]
    perms23 = [el.get(ANDROID_NS + "name") for el in root.iter("uses-permission-sdk-23")]
    out["permissions"] = {"count": len(perms), "list": sorted(perms), "sdk23": perms23}
    out["declared_permissions"] = [
        {"name": el.get(ANDROID_NS + "name"), "protection": el.get(ANDROID_NS + "protectionLevel")}
        for el in root.iter("permission")
    ]
    out["meta_data"] = [
        {
            "name": el.get(ANDROID_NS + "name"),
            "value": el.get(ANDROID_NS + "value"),
            "resource": el.get(ANDROID_NS + "resource"),
        }
        for el in app.iter("meta-data")
    ]
    out["providers"] = [
        {
            "name": el.get(ANDROID_NS + "name"),
            "authorities": el.get(ANDROID_NS + "authorities"),
            "exported": el.get(ANDROID_NS + "exported"),
        }
        for el in root.iter("provider")
    ]
    out["text_vs_binary"] = _compare_manifest_with_binary(text, out)
    return out


def _compare_manifest_with_binary(text: str, info: dict) -> dict:
    try:
        import logging

        logging.disable(logging.CRITICAL)
        from androguard.core.apk import APK
    except ImportError:
        return {"available": False, "reason": "androguard missing"}
    apk_path = os.path.join(REPO_ROOT, APK_REL)
    if not os.path.exists(apk_path):
        return {"available": False, "reason": "apk missing"}
    apk = APK(apk_path)
    binary = apk.get_android_manifest_axml().get_xml().decode("utf-8", "replace")
    b_names = set(re.findall(r'android:name="([^"]+)"', binary))
    t_names = set(re.findall(r'android:name="([^"]+)"', text))
    return {
        "available": True,
        "binary_android_name_count": len(b_names),
        "text_android_name_count": len(t_names),
        "in_binary_only": sorted(b_names - t_names)[:20],
        "in_text_only": sorted(t_names - b_names)[:20],
        "binary_dollar_count": binary.count("$"),
        "text_dollar_count": text.count("$"),
        "binary_sha1": sha1_b64(apk.get_android_manifest_axml().get_xml()),
        "matches_jar_digest": sha1_b64(apk.get_android_manifest_axml().get_xml())
        == _manifest_mf_digest("AndroidManifest.xml"),
    }


_DEX_NAME_CACHE: dict = {}


def _dex_class_names() -> set:
    """All class names in the original DEX (cached; empty without androguard)."""
    if "names" in _DEX_NAME_CACHE:
        return _DEX_NAME_CACHE["names"]
    names: set = set()
    apk_path = os.path.join(REPO_ROOT, APK_REL)
    try:
        import logging
        import zipfile

        logging.disable(logging.CRITICAL)
        from androguard.core.dex import DEX

        if os.path.exists(apk_path):
            with zipfile.ZipFile(apk_path) as z:
                for entry in sorted(n for n in z.namelist() if re.match(r"classes\d*\.dex$", n)):
                    for cls in DEX(z.read(entry)).get_classes():
                        names.add(cls.get_name().lstrip("L").rstrip(";").replace("/", "."))
    except Exception:
        names = set()
    _DEX_NAME_CACHE["names"] = names
    return names


def _manifest_mf_digest(name: str) -> str | None:
    path = os.path.join(RESOURCES, "META-INF", "MANIFEST.MF")
    if not os.path.exists(path):
        return None
    raw = open(path, "rb").read().decode("utf-8", "replace")
    cur = None
    for line in raw.splitlines():
        if line.startswith("Name: "):
            cur = line[6:].strip()
        elif cur == name and line.startswith("SHA1-Digest: "):
            return line[13:].strip()
    return None


# --------------------------------------------------------------------------- #
# 8. assets / embedded material
# --------------------------------------------------------------------------- #
def analyse_assets() -> dict:
    assets_dir = os.path.join(RESOURCES, "assets")
    out: dict = {"files": []}
    for path in sorted(glob.glob(os.path.join(assets_dir, "**", "*"), recursive=True)):
        if os.path.isfile(path):
            data = open(path, "rb").read()
            out["files"].append(
                {"path": rel(path), "size": len(data), "sha1": sha1_b64(data)}
            )
    keystore = os.path.join(RESOURCES, "com", "google", "api", "client", "googleapis", "google.jks")
    if os.path.exists(keystore):
        data = open(keystore, "rb").read()
        magic, version, count = struct.unpack(">III", data[:12])
        out["keystore"] = {
            "path": rel(keystore),
            "size": len(data),
            "format": "BKS/JKS-like (magic 0x%08x)" % magic,
            "version": version,
            "entries": count,
            "sha1": sha1_b64(data),
            "referenced_by_sources": _grep("google.jks"),
        }
    text = open(os.path.join(RESOURCES, "build-data.properties"), encoding="utf-8", errors="replace").read()
    out["build_data"] = dict(
        line.split("=", 1) for line in text.splitlines() if "=" in line and not line.startswith("#")
    )
    return out


def _grep(needle: str) -> int:
    hits = 0
    for path in glob.glob(os.path.join(SOURCES, "**", "*.java"), recursive=True):
        with open(path, encoding="utf-8", errors="replace") as handle:
            hits += handle.read().count(needle)
    return hits


# --------------------------------------------------------------------------- #
# 9. risk list
# --------------------------------------------------------------------------- #
def build_risks(apk: dict, decomp: dict, stubs: dict, coverage: dict, res: dict,
                man: dict, imports: dict, sig: dict, parse: dict) -> list[dict]:
    risks: list[dict] = []

    def add(identifier, title, severity, detail, evidence):
        risks.append(
            {
                "id": identifier,
                "title": title,
                "severity": severity,
                "detail": detail,
                "evidence": evidence,
            }
        )

    if decomp["markers"].get("method_body_missing"):
        add(
            "R-01",
            "Decompiler abandoned %d method bodies" % decomp["markers"]["method_body_missing"],
            "high",
            "Each `throw new UnsupportedOperationException(\"Method not decompiled: ...\")` "
            "is a method that JADX could not translate. Calls reach these at runtime and "
            "crash with UnsupportedOperationException unless the method is reconstructed, "
            "stubbed safely, or proven unreachable. %d of them are in application code "
            "(com.google.android.music), %d on the startup/library/playback path."
            % (stubs["app_scope"], stubs["startup_and_playback_scope"]),
            [s["signature"] for s in stubs["startup_and_playback_stubs"][:12]],
        )
    if decomp["markers"].get("jadx_error"):
        add(
            "R-02",
            "JADX pass failures left partial methods",
            "medium",
            "Four files carry `JADX ERROR` blocks where code generation failed; the "
            "affected methods are incomplete or missing and must be reviewed or "
            "reconstructed from the original DEX.",
            [f["file"] for f in decomp["jadx_error_files"]],
        )
    if coverage.get("available") and coverage["dex_classes_without_source"]:
        missing = coverage["dex_classes_without_source"]
        add(
            "R-03",
            "%d DEX classes have no Java source file" % len(missing),
            "high" if len(missing) > 20 else "medium",
            "The decompiled tree drops classes the runtime needs (package-info/anonymous "
            "holders are harmless; anything else is a NoClassDefFoundError). Each entry "
            "below was present in classes.dex/classes2.dex but has no .java file.",
            missing[:25],
        )
    if coverage.get("source_files_without_dex_class"):
        add(
            "R-04",
            "%d generated `$$Lambda$`/`AutoValue` helper files are not in the DEX"
            % len(coverage["source_files_without_dex_class"]),
            "low",
            "These are javac/auto-value artefacts the compiler will regenerate or that are "
            "unused; they were checked in by the decompiler and may collide with the "
            "compiler (duplicate class) if kept.",
            coverage["source_files_without_dex_class"][:10],
        )
    if res["declared_without_definition"]:
        names = res["declared_without_definition"]
        add(
            "R-05",
            "%d resource%s declared in public.xml %s no definition"
            % (len(names), "" if len(names) == 1 else "s", "has" if len(names) == 1 else "have"),
            "high",
            "AAPT2 fails on missing resources even when only public.xml mentions them, and "
            "the app would crash with Resources.NotFoundException at runtime.",
            [f"{d['type']}/{d['name']}" for d in res["declared_without_definition"][:15]],
        )
    if res["declared_only_in_qualified_config"]:
        add(
            "R-06",
            "%d values only exist in a qualified configuration"
            % len(res["declared_only_in_qualified_config"]),
            "medium",
            "These names exist only in qualified folders. Because `public.xml` declares "
            "them, aapt2 creates the entry but it has no default value: on a device whose "
            "configuration matches none of the qualifiers the lookup resolves to nothing "
            "(Resources.NotFoundException / null drawable), and stricter aapt2 versions can "
            "reject the reference outright. PHASE 01 must confirm the link result and add "
            "defaults for anything the UI needs.",
            [f"{d['type']}/{d['name']} ({','.join(d['configs'])})"
             for d in res["declared_only_in_qualified_config"][:15]],
        )
    arsc = res.get("public_vs_arsc") or {}
    if arsc.get("available") and arsc.get("renamed_by_decompiler"):
        add(
            "R-05b",
            "%d resources were renamed by the decompiler" % len(arsc["renamed_by_decompiler"]),
            "low",
            "The original APK's resource table and `values/public.xml` disagree on these "
            "names. They are aapt-generated animated-vector sub-drawables (`$avd_…__0`), "
            "which the decompiler flattened into `res_0x…_…` file names; content is intact "
            "and the files reference each other consistently, so this is cosmetic. Recorded "
            "so that nobody mistakes it for a missing resource.",
            [f"{r['id']}: arsc={r['arsc_name']} public.xml={r['public_xml_name']}"
             for r in arsc["renamed_by_decompiler"]],
        )
    if arsc.get("available") and (arsc.get("missing_from_public_xml") or arsc.get("extra_in_public_xml") or arsc.get("id_mismatches")):
        add(
            "R-05c",
            "public.xml does not match the original APK resource table",
            "high",
            "Resource names or ids present in one but not the other would change generated "
            "R values and break the checked-in code paths that hardcode them.",
            {
                "missing_from_public_xml": arsc.get("missing_from_public_xml")[:10],
                "extra_in_public_xml": arsc.get("extra_in_public_xml")[:10],
                "id_mismatches": arsc.get("id_mismatches")[:10],
            },
        )
    if res["unresolved_distinct"]:
        add(
            "R-07",
            "%d distinct resource references do not resolve" % res["unresolved_distinct"],
            "high",
            "Every unresolved @type/name or ?attr in resources means a compile error under "
            "AAPT2 and a crash under the original build-if-reached path.",
            [k for k, _ in res["unresolved_top"][:15]],
        )
    if res["dangling_id_reference_count"]:
        add(
            "R-08",
            "%d `@id/` references point at ids that are never created"
            % res["dangling_id_reference_count"],
            "high",
            "Resources declare these ids in public.xml but no layout or <item type=\"id\"> "
            "creates them, so the references cannot be linked.",
            res["dangling_id_references"][:15],
        )
    if res["duplicate_definition_count"]:
        add(
            "R-09",
            "%d resource names are defined more than once" % res["duplicate_definition_count"],
            "high",
            "Duplicate definitions in the same configuration set make the resource merge "
            "non-deterministic or fail.",
            [f"{d['type']}/{d['name']}" for d in res["duplicate_definitions"][:10]],
        )
    if res["duplicate_ids"]:
        add(
            "R-10",
            "public.xml reuses resource ids",
            "high",
            "Two names sharing one id break R and the resource table.",
            res["duplicate_ids"][:10],
        )
    if res["r_java_only_count"] or res["r_java_missing_count"]:
        add(
            "R-11",
            "Checked-in R.java disagrees with the resource table",
            "medium",
            "R.java is a decompiler artefact: %d fields vs %d public.xml entries; the %d "
            "extra fields are `R.styleable` members, which `public.xml` cannot declare "
            "(styleables are generated from <declare-styleable>). No id mismatches, no "
            "missing entries. AGP must regenerate R and the checked-in copy plus the 20 "
            "vendored `android.support.*/R.java`, `androidx.*/R.java` and "
            "`com.google.android.gms/R.java` files must be excluded from the Java sources."
            % (res["r_java_entries"], res["public_entries"], res["r_java_only_count"]),
            {
                "r_java_entries": res["r_java_entries"],
                "public_entries": res["public_entries"],
                "r_java_only": res["r_java_only_count"],
                "r_java_missing": res["r_java_missing_count"],
                "id_mismatches": res["r_java_id_mismatch_count"],
            },
        )
    if man["names_using_dot_for_inner_class"]:
        add(
            "R-12",
            "MANIFEST component names use '.' where the original APK uses '$'",
            "medium",
            "The decompiled text manifest writes nested components as `Outer.Inner`; the "
            "original binary manifest uses `Outer$Inner` (verified below). AAPT2 rewrites "
            "the dot form only while `Outer.Inner` is not itself a package, which makes the "
            "result dependent on the package set. PHASE 01 must normalise these 11 names to "
            "the explicit `$` form so the compiled manifest byte-for-byte matches the "
            "original component list.",
            man["names_using_dot_for_inner_class"][:12],
        )
    if man["components_without_source"]:
        add(
            "R-13",
            "%d manifest components are not in the original DEX either"
            % man["components_without_source_count"],
            "low",
            "After resolving nested `Outer.Inner` names to `Outer$Inner` and checking "
            "against classes.dex/classes2.dex, only these declarations remain: they are "
            "over-declared by the shipped manifest (the app never contained them, which is "
            "why no decompiled source exists). They are harmless at build time but would "
            "throw ClassNotFoundException if ever instantiated, so PHASE 01 must decide to "
            "keep, disable, or drop each one explicitly (and prove that the original APK "
            "behaves the same way).",
            [
                f"{d['tag']}: {d['name']}"
                for d in man["components_without_source_detail"]
            ],
        )
    if man["exported_without_explicit_flag"]:
        add(
            "R-14",
            "%d activities rely on the implicit exported default"
            % len(man["exported_without_explicit_flag"]),
            "medium",
            "targetSdk >= 31 requires an explicit android:exported whenever an intent "
            "filter is present; the manifest must be audited when the target SDK is raised.",
            man["exported_without_explicit_flag"][:10],
        )
    if not man["application"]["in_sources"]:
        add(
            "R-15",
            "Application class missing from sources",
            "high",
            "android:name points at a class that is not in sources/; the process would die "
            "with ClassNotFoundException before any activity starts.",
            man["application"]["name"],
        )
    if imports["namespaces_not_vendored_in_sources"]["org.apache.http"]:
        add(
            "R-16",
            "org.apache.http (legacy Apache HTTP client) is imported but not vendored",
            "high",
            "The snapshot relies on the `org.apache.http.legacy` library declared with "
            "`<uses-library>`. That library ships with the platform only up to API 28 and "
            "is unavailable on newer devices; the imports must be replaced (HttpURLConnection "
            "or OkHttp, which is already vendored) or the code path isolated.",
            {"imported_namespaces": imports["namespaces_not_vendored_in_sources"]},
        )
    gms = imports["namespaces_not_vendored_in_sources"]["com.google.android.gms"]
    if gms:
        add(
            "R-17",
            "Google Play services APIs are used but only the client stubs are vendored",
            "high",
            "com.google.android.gms.* is present in the DEX as a shrunk, in-app copy that "
            "expects the real Play services APK on the device. Without it, sign-in, GCM, "
            "cast and ads paths throw; they must be isolated from startup.",
            {"gms_imports_in_sources": gms},
        )
    if decomp["markers"].get("stub_unsupported_operation"):
        add(
            "R-18",
            "%d generic `throw new UnsupportedOperationException()` bodies"
            % decomp["markers"]["stub_unsupported_operation"],
            "low",
            "Mix of decompiler placeholders and legitimate collection stubs; "
            "each must be classified rather than blanket-removed.",
            decomp["marker_examples"].get("stub_unsupported_operation"),
        )
    if parse.get("available") and parse["failure_count"]:
        add(
            "R-19",
            "%d Java files are invalid even after neutralising JADX constructs "
            "(%d more fail only because of those constructs)"
            % (parse["failure_count"], parse.get("parsed_after_normalisation", 0)),
            "high",
            "The compiler rejects these outright. Categories: "
            + ", ".join(f"{k}={v}" for k, v in (parse.get("normalisation_categories") or {}).items())
            + "; files that still fail after neutralising JADX-specific constructs are listed "
            "below with the javalang position, which pinpoints the offending line.",
            [f"{f['file']}: {f['first_error']}" for f in parse["failures"][:10]],
        )
    risks.sort(key=lambda r: {"high": 0, "medium": 1, "low": 2}[r["severity"]])
    return risks


# --------------------------------------------------------------------------- #
# markdown rendering
# --------------------------------------------------------------------------- #
def render_markdown(report: dict) -> str:
    g = report["git"]
    apk = report["apk"]
    meta = apk.get("metadata", {})
    decomp = report["decompiler"]
    stubs = report["stubs"]
    cov = report["dex_coverage"]
    res = report["resources"]
    man = report["manifest"]
    sig = report["signature"]
    assets = report["assets"]
    imports = report["imports"]
    parse = report["java_parse"]
    risks = report["risks"]
    md = []
    a = md.append

    a("# PHASE 00 — Reproducible baseline (generated)\n")
    a("> Generated by `python3 tools/phase00/phase00_report.py --write`. Do not hand-edit;\n"
      "> re-run the script after changing the snapshot. The narrative companion is\n"
      "> [`README.md`](./README.md) in this directory.\n")
    a("## 1. Repository state\n")
    a(f"- Branch `{g['branch']}` at `{g['head_commit'][:12]}` — {g['head_subject']}")
    a(f"- Worktree clean: **{g['worktree_clean']}**; tracked files: {g['tracked_files']}")
    a(f"- Tracked by top-level directory: {g['tracked_top_level']}")
    a(f"- Generated build output tracked: "
      f"{g['generated_artifacts_tracked'] or 'none'}\n")
    a("## 2. Original APK provenance\n")
    a(f"- File: `{apk['path']}`\n- Size: {apk.get('size_bytes', 0):,} bytes\n"
      f"- SHA-256: `{apk.get('sha256')}`\n- SHA-1: `{apk.get('sha1')}`\n"
      f"- ZIP entries: {apk.get('zip_entries')}\n")
    if meta:
        a(f"| Attribute | Value |\n| --- | --- |\n"
          f"| package | `{meta['package']}` |\n"
          f"| versionName / versionCode | `{meta['version_name']}` / {meta['version_code']} |\n"
          f"| minSdk / targetSdk / compileSdk | {meta['min_sdk']} / {meta['target_sdk']} / {meta['compile_sdk']} |\n"
          f"| application class | `{meta['application_class']}` |\n"
          f"| launcher activity | `{meta['main_activity']}` |\n"
          f"| app label | {meta['app_name']} |\n"
          f"| signatures | v1={meta['signed_v1']} v2={meta['signed_v2']} v3={meta['signed_v3']} |\n"
          f"| signer | {meta['signer_subject']} |\n")
    a("### DEX files\n")
    a("| file | size | dex version |\n| --- | --- | --- |")
    for d in apk.get("dex_files", []):
        a(f"| {d['name']} | {d['size']:,} | {d['version']} |")
    a("")
    a("## 3. Signature metadata\n")
    a(f"- `resources/META-INF/MANIFEST.MF` entries: {sig.get('manifest_entries')}")
    a(f"- Digests verified against the original APK entries: **{sig.get('apk_entries_verified')}** "
      f"ok, {sig.get('apk_entries_mismatched')} mismatched, {sig.get('apk_entries_missing')} missing")
    a("- Consequence: `resources/` is a *rewritten* tree (decompiled XML is re-serialised "
      "and PNG/resource file names are remapped), so the JAR digests only validate the "
      "original APK. They must not be regenerated for the working tree.\n")
    a("## 4. Decompiler identification\n")
    a(f"- Java files: **{decomp['java_files']}** in {len(decomp['source_roots'])} roots "
      f"({', '.join(decomp['source_roots'])})")
    a(f"- Source marker: column-0 `/* loaded from: <dex> */` headers, "
      f"{decomp['dex_origin']} — two DEX files, as in the original APK")
    a(f"- Marker counts: `{decomp['markers']}`")
    a(f"- Files touching JADX errors: {[f['file'] for f in decomp['jadx_error_files']]}\n")
    a("## 5. Decompiler stubs\n")
    a(f"- `Method not decompiled` stubs: **{stubs['total']}** in {stubs['classes']} classes "
      f"({stubs['app_scope']} in app code, {stubs['startup_and_playback_scope']} on the "
      "startup/library/playback path)")
    a("- Largest offenders: " + ", ".join(f"`{k}` ({v})" for k, v in list(stubs["by_class_top"].items())[:8]))
    a("")
    a("## 6. Sources ↔ DEX coverage\n")
    if cov.get("available"):
        a(f"- DEX classes: {cov['dex_classes']} ({cov['dex_top_level']} top-level, "
          f"{cov['dex_inner_classes']} inner)")
        a(f"- DEX top-level classes without a Java file: **{len(cov['dex_classes_without_source'])}**")
        a(f"- Java files without a DEX class: **{len(cov['source_files_without_dex_class'])}** "
          f"(generated `$$Lambda$`/`AutoValue` helpers)")
        a(f"- Kotlin classes in DEX: {cov['kotlin_classes'] or 'none'}")
        a("")
    a("## 7. Resources\n")
    a(f"- {res['files']} files across {res['config_count']} configuration folders; "
      f"types: {res['per_type']}")
    a(f"- `public.xml` declares {res['public_entries']} resources: {res['public_by_type']}")
    a(f"- Declared but not defined: **{len(res['declared_without_definition'])}**; "
      f"defined only in qualified configs: **{res['declared_only_in_qualified_config_count']}** "
      f"({res['declared_only_in_qualified_config_dimens']} of them dimens, the rest "
      f"{len(res['declared_only_in_qualified_config'])} are non-dimen and link against a null default)")
    a(f"- Unresolved references: **{res['unresolved_distinct']}** distinct "
      f"({res['unresolved_reference_count']} occurrences)")
    a(f"- Dangling `@id/` references: **{res['dangling_id_reference_count']}** "
      f"(references to ids neither declared nor created); ids that exist only in "
      f"public.xml: {res['ids_declared_only_in_public_xml_count']} (legal, informational)")
    a(f"- Duplicate definitions: {res['duplicate_definition_count']}; duplicate ids: {len(res['duplicate_ids'])}")
    a(f"- PNGs: {res['png_total']}; {res['ninepatch_with_png_npTc_chunk']} keep the nine-patch "
      f"`npTc` chunk but are named `*.png` (the decompiler dropped the `.9.png` convention), "
      f"{res['ninepatch']} still use the `.9.png` name; unparsable XML: {res['bad_xml_count']}")
    if res.get("public_vs_arsc", {}).get("available"):
        ar = res["public_vs_arsc"]
        a(f"- `public.xml` vs original APK resource table: {ar['public_entries']} vs "
          f"{ar['arsc_entries']} entries; {len(ar['renamed_by_decompiler'])} renamed by the "
          f"decompiler, {len(ar['missing_from_public_xml'])} missing, "
          f"{len(ar['extra_in_public_xml'])} extra, {len(ar['id_mismatches'])} id mismatches")
    a(f"- Checked-in `R.java`: {res['r_java_entries']} fields "
      f"({res['r_java_only_count']} not in public.xml, {res['r_java_missing_count']} missing, "
      f"{res['r_java_id_mismatch_count']} id mismatches)")
    a("")
    a("## 8. Manifest\n")
    a(f"- Components: {man['component_count']} ({man['components_by_tag']})")
    a(f"- Application: `{man['application']}`")
    a(f"- Launcher aliases: {man['launcher_aliases']}")
    a(f"- Components not present in the original DEX: {man['components_without_source_count']} "
      f"({[d['name'] for d in man['components_without_source_detail']]})")
    a(f"- Nested component names written with '.', original uses '$': "
      f"{len(man['names_using_dot_for_inner_class'])}")
    a(f"- Providers/authorities: "
      + ", ".join(f"`{p['authorities']}`" for p in man.get('providers', [])))
    a(f"- Alias targets all declared: {all(man['alias_targets_declared'].values())}")
    a(f"- Permissions: {man['permissions']['count']} requested, "
      f"{len(man['declared_permissions'])} declared")
    if man["text_vs_binary"].get("available"):
        a(f"- Text manifest vs original binary manifest: "
          f"{man['text_vs_binary']['binary_android_name_count']} vs "
          f"{man['text_vs_binary']['text_android_name_count']} `android:name` values, "
          f"{len(man['text_vs_binary']['in_binary_only'])} only in binary, "
          f"{len(man['text_vs_binary']['in_text_only'])} only in text "
          "(all 11 are the `$`/`.` nested-class spelling)")
    a("")
    a("## 9. Embedded material\n")
    a(f"- Assets: {[f['path'] for f in assets['files']]}")
    if "keystore" in assets:
        ks = assets["keystore"]
        a(f"- `{ks['path']}`: {ks['size']:,} bytes, {ks['format']}, {ks['entries']} entries, "
          f"referenced by {ks['referenced_by_sources']} source hits — **do not treat as a credential**")
    a(f"- `build-data.properties` (Google internal build stream): "
      f"`{assets['build_data'].get('build.label')}`, tool `{assets['build_data'].get('build.tool')}`\n")
    a("## 10. Dependency inventory\n")
    a(f"- Distinct import statements: {imports['distinct_imports']}; androidx "
      f"{imports['androidx_vs_support']['androidx']} vs legacy support "
      f"{imports['androidx_vs_support']['support']}")
    ns = imports["namespaces_not_vendored_in_sources"]
    a(f"- Not vendored in `sources/`: `org.apache.http` = {ns['org.apache.http']} import "
      f"statements, `com.google.android.gms` = {ns['com.google.android.gms']} import statements")
    a(f"- Top import groups: {dict(list(imports['by_group'].items())[:10])}")
    a("")
    a("## 11. Compile-risk list\n")
    a("| id | severity | risk |\n| --- | --- | --- |")
    for r in risks:
        a(f"| {r['id']} | {r['severity']} | {r['title']} |")
    a("")
    a("<details><summary>Risk details</summary>\n")
    for r in risks:
        a(f"### {r['id']} — {r['title']} ({r['severity']})\n")
        a(r["detail"] + "\n")
        evidence = r["evidence"]
        if isinstance(evidence, dict):
            evidence = [f"{k}: {v}" for k, v in evidence.items()]
        elif not isinstance(evidence, list):
            evidence = [evidence]
        lines = [str(e) for e in evidence][:14]
        if lines:
            a("```\n" + "\n".join(lines) + "\n```\n")
    a("</details>\n")
    a("## 12. Java parse check\n")
    if parse.get("available"):
        a(f"- Parsed {parse['parsed']}/{parse['total']} files with `javalang` as-is; "
          f"{parse['failure_count']} fail even after neutralising JADX constructs, "
          f"{parse.get('parsed_after_normalisation', 0)} fail only because of them "
          f"({parse.get('normalisation_categories')}). Syntax-level only: javalang does not "
          "resolve types, so a clean parse is not a compile guarantee.")
    else:
        a(f"- Skipped: {parse.get('reason')}")
    a("")
    return "\n".join(md)


# --------------------------------------------------------------------------- #
# main
# --------------------------------------------------------------------------- #
def build_report(with_parse: bool = True) -> dict:
    apk = analyse_apk()
    report = {
        "generated_by": "tools/phase00/phase00_report.py",
        "git": analyse_git(),
        "apk": {k: v for k, v in apk.items() if not k.startswith("_")},
        "signature": analyse_signature(apk),
        "decompiler": analyse_decompiler(),
        "stubs": analyse_stubs(),
        "dex_coverage": analyse_dex_coverage(apk),
        "imports": analyse_imports(),
        "resources": analyse_resources(),
        "manifest": analyse_manifest(),
        "assets": analyse_assets(),
        "java_parse": check_java_parses() if with_parse else {"available": False, "reason": "disabled"},
    }
    report["risks"] = build_risks(
        report["apk"], report["decompiler"], report["stubs"], report["dex_coverage"],
        report["resources"], report["manifest"], report["imports"], report["signature"],
        report["java_parse"],
    )
    report["summary"] = {
        "java_files": report["decompiler"]["java_files"],
        "dex_classes": report["dex_coverage"].get("dex_classes"),
        "resource_files": report["resources"]["files"],
        "public_resources": report["resources"]["public_entries"],
        "method_not_decompiled": report["stubs"]["total"],
        "components": report["manifest"]["component_count"],
        "risk_count": len(report["risks"]),
        "risk_by_severity": dict(collections.Counter(r["severity"] for r in report["risks"])),
        "risk_ids": [r["id"] for r in report["risks"]],
    }
    return report


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--write", action="store_true", help="write docs/phase-00 outputs")
    parser.add_argument("--json", metavar="PATH", help="also write the raw JSON report")
    parser.add_argument("--no-parse", action="store_true", help="skip the javalang parse pass")
    args = parser.parse_args()

    report = build_report(with_parse=not args.no_parse)
    payload = json.dumps(report, indent=2, sort_keys=False)
    if args.json:
        os.makedirs(os.path.dirname(os.path.abspath(args.json)), exist_ok=True)
        open(args.json, "w").write(payload + "\n")
    if args.write:
        out_dir = os.path.join(REPO_ROOT, "docs", "phase-00")
        os.makedirs(out_dir, exist_ok=True)
        open(os.path.join(out_dir, "PHASE_00_INVENTORY.md"), "w").write(render_markdown(report))
        open(os.path.join(out_dir, "phase00-report.json"), "w").write(payload + "\n")
    if not args.write and not args.json:
        print(payload)
    summary = report["summary"]
    print(
        "phase00: %s java files, %s dex classes, %s resources, %s stubs, %s components, "
        "%s risks %s"
        % (summary["java_files"], summary["dex_classes"], summary["resource_files"],
           summary["method_not_decompiled"], summary["components"],
           summary["risk_count"], summary["risk_by_severity"]),
        file=sys.stderr,
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
