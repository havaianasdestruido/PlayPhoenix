#!/usr/bin/env python3
"""Reproduce the read-only PHASE 00 inventory for the PlayPhoenix snapshot.

The script never modifies sources/, resources/, bin/, or PLAN.md.  It writes a
deterministic JSON report only when --output is supplied.
"""

from __future__ import annotations

import argparse
import collections
import difflib
import hashlib
import importlib.metadata
import json
import re
import subprocess
import sys
import xml.etree.ElementTree as ET
import zipfile
from pathlib import Path
from typing import Any, Iterable

try:
    import javalang
    import tree_sitter_java
    from loguru import logger
    from androguard.core.apk import APK
    from androguard.core.dex import DEX
    from tree_sitter import Language, Parser
except ImportError as exc:  # pragma: no cover - dependency guard
    raise SystemExit(
        "Missing PHASE 00 analysis dependency. Install with:\n"
        "  python3 -m pip install -r scripts/requirements-phase00.txt\n"
        f"Original import error: {exc}"
    ) from exc

logger.remove()

ANDROID_NS = "{http://schemas.android.com/apk/res/android}"
CLASS_NODE_TYPES = {
    "class_declaration",
    "interface_declaration",
    "enum_declaration",
    "annotation_type_declaration",
}
RESOURCE_REF_RE = re.compile(
    r"@(\+?)(?:([A-Za-z_][\w.]*):)?([A-Za-z_][\w]*)/([A-Za-z0-9_.$]+)"
)
RENAME_RE = re.compile(r"renamed from:\s*([A-Za-z0-9_.$]+)")
STUB_RE = re.compile(r'Method not decompiled:\s*([^"\n]+)')
IMPORT_RE = re.compile(r"import\s+(?:static\s+)?([\w.$*]+)\s*;")
GOOGLE_API_KEY_RE = re.compile(r"AIza[0-9A-Za-z_-]{35}")
AWS_KEY_RE = re.compile(r"AKIA[0-9A-Z]{16}")
PRIVATE_KEY_RE = re.compile(r"-----BEGIN (?:RSA |EC |OPENSSH )?PRIVATE KEY-----")


def sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def sha256_file(path: Path) -> str:
    return sha256_bytes(path.read_bytes())


def read_text(path: Path) -> str:
    return path.read_text(encoding="utf-8", errors="replace")


def rel(root: Path, path: Path) -> str:
    return path.relative_to(root).as_posix()


def git_output(root: Path, *args: str) -> str:
    return subprocess.run(
        ["git", *args],
        cwd=root,
        check=True,
        text=True,
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
    ).stdout.strip()


def descriptor_to_binary(descriptor: str) -> str:
    return descriptor[1:-1].replace("/", ".")


def binary_to_descriptor(binary: str) -> str:
    return "L" + binary.replace(".", "/") + ";"


def sorted_counts(values: Iterable[str]) -> dict[str, int]:
    return dict(sorted(collections.Counter(values).items()))


def parse_manifest(path: Path) -> ET.Element:
    return ET.parse(path).getroot()


def android_attr(element: ET.Element, name: str) -> str | None:
    return element.get(ANDROID_NS + name)


def component_elements(application: ET.Element, kind: str) -> list[ET.Element]:
    return application.findall(kind)


def class_exists_in_dex(name: str, defined_binary: set[str]) -> bool:
    """Resolve manifest dotted nested names such as Outer.Inner to Outer$Inner."""
    if name in defined_binary:
        return True
    parts = name.split(".")
    for split in range(len(parts) - 1, 0, -1):
        candidate = ".".join(parts[:split]) + "$" + "$".join(parts[split:])
        if candidate in defined_binary:
            return True
    return False


def tool_versions() -> dict[str, str]:
    names = ("androguard", "javalang", "tree-sitter", "tree-sitter-java", "loguru")
    return {name: importlib.metadata.version(name) for name in names}


def scan_repository(root: Path) -> dict[str, Any]:
    tracked = git_output(root, "ls-files", "--", "PLAN.md", "bin", "resources", "sources")
    tracked_paths = [line for line in tracked.splitlines() if line]
    source_files = sorted((root / "sources").rglob("*.java"))
    resource_files = sorted(path for path in (root / "resources").rglob("*") if path.is_file())
    res_files = sorted(path for path in (root / "resources" / "res").rglob("*") if path.is_file())
    xml_files = sorted((root / "resources").rglob("*.xml"))
    res_xml_files = sorted((root / "resources" / "res").rglob("*.xml"))
    package_counts = collections.Counter(
        path.relative_to(root / "sources").parts[0] for path in source_files
    )
    extension_counts = collections.Counter(
        path.suffix.lower() or "[no extension]" for path in resource_files
    )
    return {
        "tracked_snapshot_inputs": {
            "total": len(tracked_paths),
            "plan": sum(path == "PLAN.md" for path in tracked_paths),
            "bin": sum(path.startswith("bin/") for path in tracked_paths),
            "resources": sum(path.startswith("resources/") for path in tracked_paths),
            "sources": sum(path.startswith("sources/") for path in tracked_paths),
        },
        "files": {
            "source_java": len(source_files),
            "resource_files": len(resource_files),
            "decoded_res_files": len(res_files),
            "xml_files": len(xml_files),
            "decoded_res_xml_files": len(res_xml_files),
        },
        "resource_extensions": dict(sorted(extension_counts.items())),
        "source_top_level_packages": dict(sorted(package_counts.items())),
        "build_system_files_present": {
            "settings_gradle": (root / "settings.gradle").exists(),
            "root_build_gradle": (root / "build.gradle").exists(),
            "gradle_wrapper": (root / "gradlew").exists(),
            "gradle_wrapper_jar": (root / "gradle/wrapper/gradle-wrapper.jar").exists(),
        },
    }


def scan_apk(root: Path) -> tuple[dict[str, Any], APK, ET.Element]:
    apk_paths = sorted((root / "bin" / "og").glob("*.apk"))
    if len(apk_paths) != 1:
        raise RuntimeError(f"Expected exactly one original APK, found {len(apk_paths)}")
    apk_path = apk_paths[0]
    apk = APK(str(apk_path))
    manifest = ET.fromstring(apk.get_android_manifest_axml().get_xml())
    application = manifest.find("application")
    if application is None:
        raise RuntimeError("APK manifest has no application element")

    certificates = apk.get_certificates()
    certs = [
        {
            "subject": cert.subject.human_friendly,
            "issuer": cert.issuer.human_friendly,
            "sha1": cert.sha1.hex(),
            "sha256": cert.sha256.hex(),
        }
        for cert in certificates
    ]
    launcher_aliases = []
    for alias in application.findall("activity-alias"):
        if any(
            action.get(ANDROID_NS + "name") == "android.intent.action.MAIN"
            for action in alias.findall("intent-filter/action")
        ):
            launcher_aliases.append(
                {
                    "name": android_attr(alias, "name"),
                    "target_activity": android_attr(alias, "targetActivity"),
                    "exported": android_attr(alias, "exported"),
                    "process": android_attr(alias, "process"),
                }
            )

    with zipfile.ZipFile(apk_path) as archive:
        names = archive.namelist()
        dex_entries = [name for name in names if re.fullmatch(r"classes\d*\.dex", name)]
        native_libraries = sorted(name for name in names if name.endswith(".so"))

    report = {
        "path": rel(root, apk_path),
        "size_bytes": apk_path.stat().st_size,
        "sha256": sha256_file(apk_path),
        "zip_entries": len(names),
        "package": apk.get_package(),
        "version_name": apk.get_androidversion_name(),
        "version_code": apk.get_androidversion_code(),
        "min_sdk": apk.get_min_sdk_version(),
        "target_sdk": apk.get_target_sdk_version(),
        "compile_sdk": android_attr(manifest, "compileSdkVersion"),
        "compile_sdk_codename": android_attr(manifest, "compileSdkVersionCodename"),
        "application": android_attr(application, "name"),
        "application_process": android_attr(application, "process"),
        "launcher_aliases": launcher_aliases,
        "dex_entries": sorted(dex_entries),
        "native_libraries": native_libraries,
        "signatures": {
            "v1": apk.is_signed_v1(),
            "v2": apk.is_signed_v2(),
            "v3": apk.is_signed_v3(),
            "certificate_count": len(certs),
            "certificates": certs,
        },
    }
    return report, apk, manifest


def scan_dex(root: Path, apk: APK, apk_report: dict[str, Any]) -> dict[str, Any]:
    dex_reports = []
    defined_descriptors: set[str] = set()
    defined_binary: set[str] = set()
    referenced_types: set[str] = set()
    duplicate_counter: collections.Counter[str] = collections.Counter()

    with zipfile.ZipFile(root / apk_report["path"]) as archive:
        for name in apk_report["dex_entries"]:
            path = root / "resources" / name
            data = path.read_bytes()
            dex = DEX(data)
            classes = dex.get_classes()
            class_names = [cls.get_name() for cls in classes]
            duplicate_counter.update(class_names)
            defined_descriptors.update(class_names)
            referenced_types.update(
                dex.get_class_manager().get_type(index)
                for index in range(dex.header.type_ids_size)
            )
            dex_reports.append(
                {
                    "name": name,
                    "size_bytes": len(data),
                    "sha256": sha256_bytes(data),
                    "matches_apk_entry": data == archive.read(name),
                    "defined_classes": len(classes),
                    "defined_methods": sum(len(cls.get_methods()) for cls in classes),
                    "defined_fields": sum(len(cls.get_fields()) for cls in classes),
                }
            )

    defined_binary = {descriptor_to_binary(value) for value in defined_descriptors}
    external = referenced_types - defined_descriptors
    primitives = {"Z", "B", "S", "C", "I", "J", "F", "D", "V"}
    external_objects = sorted(value for value in external if value.startswith("L"))
    external_arrays = sorted(value for value in external if value.startswith("["))
    external_primitives = sorted(value for value in external if value in primitives)

    def object_category(descriptor: str) -> str:
        name = descriptor[1:-1]
        if name.startswith("android/") and not name.startswith(
            ("android/support/", "android/arch/")
        ):
            return "android_framework"
        if name.startswith(("android/support/", "android/arch/", "androidx/")):
            return "support_androidx"
        if name.startswith("java/"):
            return "java_se"
        if name.startswith("javax/"):
            return "javax"
        if name.startswith(
            ("org/apache/http/", "org/xmlpull/", "org/json/", "org/w3c/", "org/xml/")
        ):
            return "android_bundled_org"
        if name.startswith(("dalvik/", "sun/", "libcore/")):
            return "runtime_internal"
        return "app_or_vendor"

    categories = sorted_counts(object_category(value) for value in external_objects)
    duplicates = sorted(name for name, count in duplicate_counter.items() if count > 1)
    return {
        "files": dex_reports,
        "totals": {
            "defined_classes": len(defined_descriptors),
            "defined_methods": sum(item["defined_methods"] for item in dex_reports),
            "defined_fields": sum(item["defined_fields"] for item in dex_reports),
            "duplicate_class_definitions": len(duplicates),
        },
        "referenced_types": {
            "unique_descriptors": len(referenced_types),
            "defined_descriptors": len(defined_descriptors),
            "external_descriptors": len(external),
            "external_object_types": len(external_objects),
            "external_array_types": len(external_arrays),
            "external_primitive_types": len(external_primitives),
            "external_object_categories": categories,
        },
        "duplicate_class_descriptors": duplicates,
        "defined_binary_names": defined_binary,
    }


def scan_manifest(root: Path, decoded_manifest: ET.Element, dex_binary: set[str]) -> dict[str, Any]:
    application = decoded_manifest.find("application")
    if application is None:
        raise RuntimeError("Decoded manifest has no application element")
    normal_permissions = [
        element.get(ANDROID_NS + "name")
        for element in decoded_manifest.findall("uses-permission")
    ]
    sdk23_permissions = [
        element.get(ANDROID_NS + "name")
        for element in decoded_manifest.findall("uses-permission-sdk-23")
    ]
    declared_permissions = [
        {
            "name": element.get(ANDROID_NS + "name"),
            "protection_level": element.get(ANDROID_NS + "protectionLevel"),
        }
        for element in decoded_manifest.findall("permission")
    ]
    component_counts = {}
    process_counts = {}
    exported_without_permission = []
    missing_classes = []
    for kind in ("activity", "service", "receiver", "provider", "activity-alias"):
        elements = component_elements(application, kind)
        component_counts[kind] = len(elements)
        process_counts[kind] = dict(
            sorted(
                collections.Counter(
                    android_attr(element, "process") or "[application default]"
                    for element in elements
                ).items()
            )
        )
        for element in elements:
            name = android_attr(element, "name")
            if not name:
                continue
            if (
                android_attr(element, "exported") == "true"
                and not android_attr(element, "permission")
            ):
                exported_without_permission.append(
                    {"kind": kind, "name": name, "process": android_attr(element, "process")}
                )
            if kind != "activity-alias" and not class_exists_in_dex(name, dex_binary):
                missing_classes.append({"kind": kind, "name": name})

    launcher = []
    for alias in application.findall("activity-alias"):
        actions = {
            action.get(ANDROID_NS + "name")
            for action in alias.findall("intent-filter/action")
        }
        categories = {
            category.get(ANDROID_NS + "name")
            for category in alias.findall("intent-filter/category")
        }
        if "android.intent.action.MAIN" in actions and "android.intent.category.LAUNCHER" in categories:
            launcher.append(
                {
                    "alias": android_attr(alias, "name"),
                    "target_activity": android_attr(alias, "targetActivity"),
                    "process": android_attr(alias, "process"),
                }
            )

    return {
        "package": decoded_manifest.get("package"),
        "original_packages": [
            element.get(ANDROID_NS + "name")
            for element in decoded_manifest.findall("original-package")
        ],
        "version_name": decoded_manifest.get("versionName"),
        "version_code": decoded_manifest.get("versionCode"),
        "compile_sdk": android_attr(decoded_manifest, "compileSdkVersion"),
        "compile_sdk_codename": android_attr(decoded_manifest, "compileSdkVersionCodename"),
        "uses_sdk": {
            "min_sdk": android_attr(decoded_manifest.find("uses-sdk"), "minSdkVersion"),
            "target_sdk": android_attr(decoded_manifest.find("uses-sdk"), "targetSdkVersion"),
        },
        "permissions": {
            "uses_permission": sorted(normal_permissions),
            "uses_permission_sdk_23": sorted(sdk23_permissions),
            "declared_permissions": declared_permissions,
            "read_external_storage_declared": (
                "android.permission.READ_EXTERNAL_STORAGE" in normal_permissions
                or "android.permission.READ_EXTERNAL_STORAGE" in sdk23_permissions
            ),
            "write_external_storage_declared": (
                "android.permission.WRITE_EXTERNAL_STORAGE" in normal_permissions
                or "android.permission.WRITE_EXTERNAL_STORAGE" in sdk23_permissions
            ),
        },
        "application": {
            "name": android_attr(application, "name"),
            "process": android_attr(application, "process"),
            "backup_agent": android_attr(application, "backupAgent"),
            "uses_cleartext_traffic": android_attr(application, "usesCleartextTraffic"),
            "restricted_account_type": android_attr(application, "restrictedAccountType"),
        },
        "component_counts": component_counts,
        "component_process_counts": process_counts,
        "launcher": launcher,
        "exported_without_explicit_permission": exported_without_permission,
        "declared_component_classes_absent_from_dex": missing_classes,
    }


def parse_java_sources(root: Path) -> dict[str, Any]:
    parser = Parser(Language(tree_sitter_java.language()))
    source_files = sorted((root / "sources").rglob("*.java"))
    direct_declarations: dict[str, set[str]] = collections.defaultdict(set)
    rename_aliases: dict[str, set[str]] = collections.defaultdict(set)
    imports: set[str] = set()
    marker_counts: collections.Counter[str] = collections.Counter()
    marker_files: dict[str, set[str]] = collections.defaultdict(set)
    marker_phrases = {
        "jadx_info": "JADX INFO",
        "jadx_warn": "JADX WARN",
        "jadx_error": "JADX ERROR",
        "method_stubs": "Method not decompiled",
        "collision_renames": "Can't rename method to resolve collision",
        "rename_aliases": "renamed from:",
        "multi_variable_inference": "Multi-variable type inference failed",
        "switch_order": "Can't fix incorrect switch cases order",
        "code_restructure": "Code restructure failed",
        "duplicated_region": "Removed duplicated region",
        "inconsistent_code": "Code decompiled incorrectly",
        "moved_super": "'super' call moved",
        "illegal_instructions": "Illegal instructions before constructor call",
    }
    stub_methods: list[str] = []
    javalang_failures = []
    tree_sitter_failures = []
    tree_sitter_error_nodes = 0

    for path in source_files:
        relative = rel(root, path)
        data = path.read_bytes()
        text = data.decode("utf-8", errors="replace")
        for key, phrase in marker_phrases.items():
            count = text.count(phrase)
            if count:
                marker_counts[key] += count
                marker_files[key].add(relative)
        stub_methods.extend(STUB_RE.findall(text))

        try:
            javalang.parse.parse(text)
        except Exception as exc:  # javalang exposes several parser exception types
            location = getattr(exc, "at", None)
            position = getattr(location, "position", None)
            javalang_failures.append(
                {
                    "file": relative,
                    "error": type(exc).__name__,
                    "description": getattr(exc, "description", str(exc)),
                    "line": getattr(position, "line", None),
                    "column": getattr(position, "column", None),
                }
            )

        tree = parser.parse(data)
        root_node = tree.root_node
        package_name = ""
        for child in root_node.named_children:
            if child.type == "package_declaration":
                for part in child.named_children:
                    if part.type in ("scoped_identifier", "identifier"):
                        package_name = (
                            data[part.start_byte : part.end_byte]
                            .decode("utf-8", errors="replace")
                            .replace(" ", "")
                        )
                break

        def walk(node: Any, enclosing_classes: list[str]) -> None:
            nonlocal tree_sitter_error_nodes
            if node.type == "ERROR" or node.is_missing:
                tree_sitter_error_nodes += 1
            if node.type in CLASS_NODE_TYPES:
                name_node = node.child_by_field_name("name")
                class_name = (
                    data[name_node.start_byte : name_node.end_byte].decode(
                        "utf-8", errors="replace"
                    )
                    if name_node is not None
                    else None
                )
                if class_name:
                    chain = enclosing_classes + [class_name]
                    binary = ".".join([package_name, "$".join(chain)]).strip(".")
                    direct_declarations[binary].add(relative)
                    enclosing_classes = chain
            if node.type == "import_declaration":
                match = IMPORT_RE.search(
                    data[node.start_byte : node.end_byte].decode(
                        "utf-8", errors="replace"
                    )
                )
                if match:
                    imports.add(match.group(1))
            for child in node.children:
                walk(child, enclosing_classes)

        file_error_start = tree_sitter_error_nodes
        walk(root_node, [])
        if tree_sitter_error_nodes != file_error_start:
            tree_sitter_failures.append(
                {
                    "file": relative,
                    "error_or_missing_nodes": tree_sitter_error_nodes - file_error_start,
                }
            )

        for match in RENAME_RE.finditer(text):
            rename_aliases[match.group(1)].add(relative)

    marker_report = {
        key: {
            "occurrences": marker_counts[key],
            "files": len(marker_files[key]),
        }
        for key in marker_phrases
    }
    marker_report["files_with_any_jadx_marker"] = len(
        set().union(*(marker_files[key] for key in ("jadx_info", "jadx_warn", "jadx_error")))
    )
    marker_report["jadx_error_files"] = sorted(marker_files["jadx_error"])

    return {
        "java_files": len(source_files),
        "direct_declarations": len(direct_declarations),
        "direct_declaration_map": direct_declarations,
        "rename_aliases": len(rename_aliases),
        "rename_alias_map": rename_aliases,
        "imports": imports,
        "markers": marker_report,
        "method_stubs": sorted(set(stub_methods)),
        "syntax": {
            "javalang_failure_count": len(javalang_failures),
            "javalang_failures": javalang_failures,
            "tree_sitter_failure_file_count": len(tree_sitter_failures),
            "tree_sitter_error_or_missing_nodes": tree_sitter_error_nodes,
            "tree_sitter_failures": tree_sitter_failures,
        },
    }


def map_dex_to_sources(
    root: Path, source_report: dict[str, Any], dex_binary: set[str]
) -> dict[str, Any]:
    direct = source_report["direct_declaration_map"]
    aliases = source_report["rename_alias_map"]
    direct_matches = dex_binary & direct.keys()
    alias_matches = (dex_binary & aliases.keys()) - direct_matches
    enclosing_matches: dict[str, str] = {}
    explained = {
        "com.google.android.music.mix.$AutoValue_MixDescriptor": (
            "sources/com/google/android/music/mix/AutoValue_MixDescriptor.java"
        )
    }

    for binary in sorted(dex_binary - direct_matches - alias_matches):
        # Keep the known JADX naming collision visible as the sole generic miss.
        if binary in explained:
            continue
        package, _, remainder = binary.rpartition(".")
        candidates: list[str] = []
        if remainder.startswith(("$AutoValue_", "$$AutoValue_")):
            candidates.append(remainder.lstrip("$").split("$", 1)[0])
        else:
            top_level = binary.split("$", 1)[0]
            package, _, top_name = top_level.rpartition(".")
            candidates.append(top_name)
        for class_name in candidates:
            candidate = Path("sources") / (package.replace(".", "/") + "/" + class_name + ".java")
            if (root / candidate).exists():
                enclosing_matches[binary] = candidate.as_posix()
                break

    used_files: set[str] = set()
    for binary in direct_matches:
        used_files.update(direct[binary])
    for binary in alias_matches:
        used_files.update(aliases[binary])
    used_files.update(enclosing_matches.values())
    all_source_files = {
        rel(root, path) for path in (root / "sources").rglob("*.java")
    }
    generic_matched = direct_matches | alias_matches | enclosing_matches.keys()
    return {
        "defined_classes": len(dex_binary),
        "direct_declaration_matches": len(direct_matches),
        "rename_alias_matches": len(alias_matches),
        "enclosing_source_matches": len(enclosing_matches),
        "generic_mapped_classes": len(generic_matched),
        "explained_synthetic_classes": explained,
        "accounted_classes": len(generic_matched) + len(explained),
        "unmatched_after_generic_mapping": sorted(dex_binary - generic_matched),
        "source_files_used": len(used_files),
        "source_files_unused": sorted(all_source_files - used_files),
        "naive_audit_caveat": (
            "An earlier naive declaration/path audit reported 869 apparent extra DEX "
            "classes. The alias-aware mapping supersedes that count; it is not a "
            "missing-source count."
        ),
    }


def resource_definitions(root: Path) -> tuple[set[tuple[str, str]], set[tuple[str, str]]]:
    ordinary: set[tuple[str, str]] = set()
    res_root = root / "resources" / "res"
    for path in res_root.rglob("*"):
        if not path.is_file():
            continue
        relative = path.relative_to(res_root)
        if len(relative.parts) < 2:
            continue
        resource_type = relative.parts[0].split("-", 1)[0]
        filename = path.name
        if filename.endswith(".9.png"):
            name = filename[:-6]
        elif "." in filename:
            name = filename.rsplit(".", 1)[0]
        else:
            name = filename
        ordinary.add((resource_type, name))
        if resource_type == "raw" and "." in filename:
            ordinary.add((resource_type, filename))

    for path in res_root.glob("values*/*.xml"):
        if path.name == "public.xml":
            continue
        try:
            document = ET.parse(path).getroot()
        except ET.ParseError:
            continue
        for element in document:
            name = element.get("name")
            if not name:
                continue
            resource_type = element.tag
            if resource_type == "item" and element.get("type"):
                resource_type = element.get("type")
            if resource_type == "declare-styleable":
                resource_type = "styleable"
            ordinary.add((resource_type, name))

    for path in (root / "resources").rglob("*.xml"):
        for match in re.finditer(r"@\+id/([A-Za-z0-9_.$]+)", read_text(path)):
            ordinary.add(("id", match.group(1)))
    return ordinary, res_root


def scan_resources(root: Path, apk: APK) -> dict[str, Any]:
    res_root = root / "resources" / "res"
    public_path = res_root / "values" / "public.xml"
    public_document = ET.parse(public_path).getroot()
    public_entries = [
        {
            "type": element.get("type"),
            "name": element.get("name"),
            "id": element.get("id"),
        }
        for element in public_document.findall("public")
    ]
    public_pairs = {(entry["type"], entry["name"]) for entry in public_entries}
    decoded_unique_ids = {int(entry["id"], 16) for entry in public_entries}
    arsc = apk.get_android_resources()
    compiled_public_document = ET.fromstring(
        arsc.get_public_resources("com.google.android.music")
    )
    compiled_public_entries = [
        {
            "type": element.get("type"),
            "name": element.get("name"),
            "id": element.get("id"),
        }
        for element in compiled_public_document.findall("public")
    ]
    unique_ids = {int(entry["id"], 16) for entry in compiled_public_entries}
    compiled_names_by_id = {
        int(entry["id"], 16): (entry["type"], entry["name"])
        for entry in compiled_public_entries
    }
    decoded_names_by_id = {
        int(entry["id"], 16): (entry["type"], entry["name"])
        for entry in public_entries
    }
    public_name_mismatches = [
        {
            "id": f"0x{resource_id:08x}",
            "compiled": {
                "type": compiled_names_by_id[resource_id][0],
                "name": compiled_names_by_id[resource_id][1],
            },
            "decoded": {
                "type": decoded_names_by_id[resource_id][0],
                "name": decoded_names_by_id[resource_id][1],
            },
        }
        for resource_id in sorted(unique_ids & decoded_unique_ids)
        if compiled_names_by_id[resource_id] != decoded_names_by_id[resource_id]
    ]
    configured_entries = 0
    ids_without_values = []
    for resource_id in sorted(unique_ids):
        configs = arsc.get_res_configs(resource_id, fallback=False)
        configured_entries += len(configs)
        if not configs:
            ids_without_values.append(f"0x{resource_id:08x}")

    ordinary, _ = resource_definitions(root)
    public_only = sorted(public_pairs - ordinary)
    public_only_ids = [pair for pair in public_only if pair[0] == "id"]
    ordinary_gaps = [pair for pair in public_only if pair[0] != "id"]

    app_r_path = root / "sources/com/google/android/music/R.java"
    app_r_text = read_text(app_r_path)
    r_field_occurrences = re.findall(r"public static final int\s+(\w+)\s*=", app_r_text)
    r_fields = set(r_field_occurrences)
    missing_r_fields = [
        name for resource_type, name in public_only_ids if name not in r_fields
    ]

    xml_files = sorted((root / "resources").rglob("*.xml"))
    xml_parse_errors = []
    references = []
    for path in xml_files:
        text = read_text(path)
        try:
            ET.fromstring(text)
        except ET.ParseError as exc:
            xml_parse_errors.append({"file": rel(root, path), "error": str(exc)})
        for match in RESOURCE_REF_RE.finditer(text):
            plus, package, resource_type, name = match.groups()
            if package == "android":
                continue
            references.append((rel(root, path), plus, resource_type, name))

    all_definitions = ordinary | public_pairs
    unresolved = sorted(
        {
            (resource_type, name)
            for _, _, resource_type, name in references
            if (resource_type, name) not in all_definitions
        }
    )

    nine_patch_files = []
    for path in res_root.rglob("*.png"):
        if b"npTc" in path.read_bytes():
            nine_patch_files.append(rel(root, path))

    alias_id = next(
        entry["id"]
        for entry in public_entries
        if entry["type"] == "layout" and entry["name"] == "nowplaying_art_page"
    )
    alias_configs = [
        value
        for _, value in arsc.get_resolved_res_configs(int(alias_id, 16))
    ]

    return {
        "public_declarations": len(compiled_public_entries),
        "decoded_public_xml_entries": len(public_entries),
        "unique_public_ids": len(unique_ids),
        "decoded_unique_public_ids": len(decoded_unique_ids),
        "public_id_sets_match": unique_ids == decoded_unique_ids,
        "public_name_mismatches": public_name_mismatches,
        "repeated_public_declarations": len(compiled_public_entries) - len(unique_ids),
        "public_declarations_by_type": sorted_counts(
            entry["type"] for entry in compiled_public_entries
        ),
        "arsc": {
            "unique_configured_entries": configured_entries,
            "locales": len(arsc.get_locales("com.google.android.music")),
            "public_ids_without_values": ids_without_values,
        },
        "ordinary_definition_audit": {
            "public_only_ids": len(public_only_ids),
            "public_only_ids_by_type": sorted_counts(kind for kind, _ in public_only_ids),
            "public_only_ids_with_generated_r_fields": len(public_only_ids) - len(missing_r_fields),
            "public_only_ids_missing_generated_r_fields": missing_r_fields,
            "ordinary_resource_gaps": [
                {"type": kind, "name": name} for kind, name in ordinary_gaps
            ],
        },
        "known_file_backed_exceptions": {
            "nine_patch_png_files_without_dot9_suffix": len(nine_patch_files),
            "values_files": len(list(res_root.glob("values*/*.xml"))),
            "renamed_synthetic_drawables": sorted(
                path.name for path in res_root.rglob("res_0x7f08000*.xml")
            ),
            "raw_licenses_decoded_as": "resources/res/raw/licenses.html",
            "nowplaying_art_page": {
                "id": alias_id,
                "arsc_values": alias_configs,
                "decoded_layout_candidates": [
                    "resources/res/layout/nowplaying_art_page_mutant.xml",
                    "resources/res/layout/nowplaying_art_page_regular.xml",
                ],
                "assessment": (
                    "Alias-like entry with ARSC values but no same-named decoded file; "
                    "reconstruct from the APK/ARSC during the Gradle port."
                ),
            },
        },
        "xml": {
            "files": len(xml_files),
            "parse_errors": xml_parse_errors,
        },
        "references": {
            "pattern": RESOURCE_REF_RE.pattern,
            "occurrences": len(references),
            "unique_type_name_pairs": len({(kind, name) for _, _, kind, name in references}),
            "unresolved_count": len(unresolved),
            "unresolved": [{"type": kind, "name": name} for kind, name in unresolved],
        },
        "generated_r": {
            "r_java_files": len(list((root / "sources").rglob("R.java"))),
            "app_r_integer_field_occurrences": len(r_field_occurrences),
            "app_r_unique_integer_fields": len(r_fields),
            "build_config_files": len(list((root / "sources").rglob("*BuildConfig*"))),
            "build_config_references": sum(
                read_text(path).count("BuildConfig")
                for path in (root / "sources").rglob("*.java")
            ),
            "files_referencing_app_r": sum(
                "com.google.android.music.R" in read_text(path)
                for path in (root / "sources").rglob("*.java")
            ),
        },
    }


def scan_imports(source_report: dict[str, Any], dex_binary: set[str]) -> dict[str, Any]:
    platform_prefixes = (
        "java.",
        "javax.",
        "android.",
        "org.w3c.",
        "org.xml.",
        "org.xmlpull.",
        "sun.",
        "libcore.",
    )

    def resolves(name: str) -> bool:
        if name in dex_binary:
            return True
        parts = name.split(".")
        for split in range(1, len(parts)):
            candidate = ".".join(parts[:split]) + "$" + "$".join(parts[split:])
            if candidate in dex_binary:
                return True
        return False

    missing = []
    for name in sorted(source_report["imports"]):
        if name.endswith(".*") or name.startswith(platform_prefixes):
            continue
        if not resolves(name):
            missing.append(name)

    def category(name: str) -> str:
        if "C$AutoValue_" in name or "C$$AutoValue_" in name:
            return "jadx_renamed_class"
        if name.startswith("org.apache.http."):
            return "legacy_android_http"
        if name.startswith("org.json."):
            return "android_bundled_org_json"
        if name.startswith("dalvik."):
            return "android_runtime"
        if name in {
            "com.google.common.flogger.backend.google.GooglePlatform",
            "com.google.common.flogger.backend.system.DefaultPlatform",
        }:
            return "optional_flogger_backend"
        return "other"

    return {
        "unique_imports": len(source_report["imports"]),
        "apparent_missing_exact_imports": len(missing),
        "apparent_missing_by_category": sorted_counts(category(name) for name in missing),
        "apparent_missing_imports": missing,
        "note": (
            "Imports are resolved against DEX definitions. JADX-renamed C$AutoValue "
            "classes and legacy platform packages therefore appear missing even though "
            "the source tree contains aliases or Android provides the classes."
        ),
    }


def scan_runtime_assets(root: Path) -> dict[str, Any]:
    assets = sorted(
        rel(root, path)
        for path in (root / "resources" / "assets").rglob("*")
        if path.is_file()
    )
    raw_files = sorted(
        rel(root, path) for path in (root / "resources" / "res" / "raw").rglob("*") if path.is_file()
    )
    service_loaders = {}
    for path in sorted((root / "resources" / "META-INF" / "services").rglob("*")):
        if path.is_file():
            service_loaders[rel(root, path)] = [
                line.strip() for line in read_text(path).splitlines() if line.strip()
            ]
    integer_xml = root / "resources/res/values/integers.xml"
    gms_version = None
    if integer_xml.exists():
        document = ET.parse(integer_xml).getroot()
        for element in document.findall("integer"):
            if element.get("name") == "google_play_services_version":
                gms_version = element.text
    return {
        "assets": assets,
        "raw_files": raw_files,
        "service_loaders": service_loaders,
        "bundled_public_trust_store": "resources/com/google/api/client/googleapis/google.jks",
        "google_play_services_version": gms_version,
        "native_libraries": sorted(
            rel(root, path) for path in (root / "resources").rglob("*.so")
        ),
        "reflection": {
            "class_for_name_or_load_class_occurrences": sum(
                len(re.findall(r"Class\.forName|loadClass", read_text(path)))
                for path in (root / "sources").rglob("*.java")
            )
        },
    }


def scan_security_markers(root: Path) -> dict[str, Any]:
    text_suffixes = {".java", ".xml", ".properties", ".txt", ".json", ".html", ".mf", ".sf"}
    candidates = [
        path
        for path in root.rglob("*")
        if path.is_file()
        and ".git" not in path.relative_to(root).parts
        and path.suffix.lower() in text_suffixes
    ]
    google_keys = []
    aws_keys = []
    private_keys = []
    for path in candidates:
        text = read_text(path)
        relative = rel(root, path)
        if GOOGLE_API_KEY_RE.search(text):
            google_keys.append(relative)
        if AWS_KEY_RE.search(text):
            aws_keys.append(relative)
        if PRIVATE_KEY_RE.search(text):
            private_keys.append(relative)
    return {
        "google_api_key_pattern_files": sorted(google_keys),
        "aws_access_key_pattern_files": sorted(aws_keys),
        "private_key_marker_files": sorted(private_keys),
        "note": (
            "Pattern matches are review markers, not proof of live credentials. No "
            "private key marker was confirmed; historical API keys must not be reused."
        ),
    }


def build_report(root: Path) -> dict[str, Any]:
    repository = scan_repository(root)
    apk_report, apk, apk_manifest = scan_apk(root)
    dex_report = scan_dex(root, apk, apk_report)
    decoded_manifest = parse_manifest(root / "resources/AndroidManifest.xml")
    manifest_report = scan_manifest(root, decoded_manifest, dex_report["defined_binary_names"])
    source_report = parse_java_sources(root)
    mapping_report = map_dex_to_sources(root, source_report, dex_report["defined_binary_names"])
    resource_report = scan_resources(root, apk)
    import_report = scan_imports(source_report, dex_report["defined_binary_names"])

    # Internal lookup maps are intentionally omitted from the serialized report.
    source_summary = {
        key: value
        for key, value in source_report.items()
        if key not in {"direct_declaration_map", "rename_alias_map", "imports"}
    }
    source_summary["class_mapping"] = mapping_report
    dex_summary = {
        key: value for key, value in dex_report.items() if key != "defined_binary_names"
    }
    build_data_path = root / "resources/build-data.properties"
    build_data = {}
    for line in read_text(build_data_path).splitlines():
        if "=" in line:
            key, value = line.split("=", 1)
            build_data[key] = value

    permission_utils = read_text(root / "sources/com/google/android/music/utils/PermissionUtils.java")
    import_helper = read_text(root / "sources/com/google/android/music/store/MediaStoreImportHelper.java")
    permission_risk = {
        "manifest_declares_read_external_storage": manifest_report["permissions"][
            "read_external_storage_declared"
        ],
        "permission_utils_requests_read_external_storage": (
            "android.permission.READ_EXTERNAL_STORAGE" in permission_utils
        ),
        "import_helper_skips_without_read_permission": (
            "Skipping media store import due to missing read permission" in import_helper
        ),
    }

    return {
        "schema_version": 1,
        "analysis_tools": tool_versions(),
        "repository": repository,
        "provenance": {
            "decompiler_style": "JADX",
            "exact_jadx_version_recoverable": False,
            "source_markers_show_classes_dex_and_classes2_dex": True,
            "build_data": {
                key: build_data.get(key)
                for key in ("build.tool", "build.time", "build.label", "build.versionmap")
            },
            "build_data_is_music_app_toolchain": False,
            "decoded_resources_arsc_present": (root / "resources/resources.arsc").exists(),
        },
        "apk": apk_report,
        "dex": dex_summary,
        "manifest": manifest_report,
        "resources": resource_report,
        "sources": source_summary,
        "dependencies": {
            "imports": import_report,
            "external_object_categories": dex_report["referenced_types"][
                "external_object_categories"
            ],
            "runtime_assets": scan_runtime_assets(root),
        },
        "permission_risk": permission_risk,
        "security_scan": scan_security_markers(root),
    }


def print_summary(report: dict[str, Any]) -> None:
    repository = report["repository"]
    apk = report["apk"]
    dex = report["dex"]
    resources = report["resources"]
    sources = report["sources"]
    print(
        json.dumps(
            {
                "package": apk["package"],
                "version": apk["version_name"],
                "apk_sha256": apk["sha256"],
                "source_java_files": repository["files"]["source_java"],
                "resource_files": repository["files"]["resource_files"],
                "defined_classes": dex["totals"]["defined_classes"],
                "generic_mapped_classes": sources["class_mapping"]["generic_mapped_classes"],
                "accounted_classes": sources["class_mapping"]["accounted_classes"],
                "method_stubs": sources["markers"]["method_stubs"]["occurrences"],
                "public_ids": resources["unique_public_ids"],
                "configured_resource_entries": resources["arsc"]["unique_configured_entries"],
                "unresolved_resource_references": resources["references"]["unresolved_count"],
                "read_external_storage_declared": report["manifest"]["permissions"][
                    "read_external_storage_declared"
                ],
            },
            indent=2,
            sort_keys=True,
        )
    )


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--root",
        type=Path,
        default=Path(__file__).resolve().parents[1],
        help="Repository root (default: parent of scripts/)",
    )
    parser.add_argument("--output", type=Path, help="Write the deterministic JSON report")
    parser.add_argument("--check", type=Path, help="Compare against a checked-in JSON report")
    args = parser.parse_args()
    root = args.root.resolve()
    if not (root / "PLAN.md").exists():
        parser.error(f"Not a PlayPhoenix repository root: {root}")

    report = build_report(root)
    rendered = json.dumps(report, indent=2, sort_keys=True) + "\n"
    if args.check:
        expected_path = args.check if args.check.is_absolute() else root / args.check
        expected = read_text(expected_path)
        if expected != rendered:
            diff = difflib.unified_diff(
                expected.splitlines(),
                rendered.splitlines(),
                fromfile=str(expected_path),
                tofile="generated",
                lineterm="",
            )
            sys.stdout.write("\n".join(diff) + "\n")
            return 1
        print(f"PHASE 00 inventory matches {expected_path.relative_to(root)}")
        return 0
    if args.output:
        output_path = args.output if args.output.is_absolute() else root / args.output
        output_path.parent.mkdir(parents=True, exist_ok=True)
        output_path.write_text(rendered, encoding="utf-8")
        print(f"Wrote {output_path.relative_to(root)}")
    print_summary(report)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
