"""Unit and regression tests for scripts/generate_phase01_resources.py."""

from __future__ import annotations

import csv
from pathlib import Path
import sys
import tempfile
import unittest
from unittest import mock
import xml.etree.ElementTree as ET
import zipfile

REPO_ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(REPO_ROOT / "scripts"))
import generate_phase01_resources as gen  # noqa: E402
import phase00_audit as audit  # noqa: E402

ANDROID_NS = "{http://schemas.android.com/apk/res/android}"


class TestPhase01ResourceGenerator(unittest.TestCase):
    EXPECTED_FILES = {
        "app/src/main/AndroidManifest.xml",
        "app/src/main/res/values/ids.xml",
        "app/src/main/res/values/layouts_aliases.xml",
        "app/src/main/res/values-land/layouts_aliases.xml",
        "app/src/main/res/values-large-land/layouts_aliases.xml",
        "app/src/main/res/values/attrs_styleables.xml",
        "app/src/main/res/values-ldrtl-v17/styles.xml",
        "app/src/main/resources/META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader",
    }

    def test_xml_escape_attr(self) -> None:
        self.assertEqual(
            gen._xml_escape_attr('a&b"c<d>e'),
            "a&amp;b&quot;c&lt;d&gt;e",
        )

    def test_check_mode_passes_and_covers_expected_outputs(self) -> None:
        outputs = gen.compute_all_outputs()
        self.assertEqual(set(outputs.keys()), self.EXPECTED_FILES)
        self.assertEqual(gen.main(["--check"]), 0)

    def test_check_mode_detects_drift_and_missing_file(self) -> None:
        fake_outputs = {"app/src/main/res/values/ids.xml": b"<resources/>\n"}
        with mock.patch.object(gen, "compute_all_outputs", return_value=fake_outputs):
            self.assertEqual(gen.main(["--check"]), 1)

        with tempfile.TemporaryDirectory() as tmp:
            with mock.patch.object(gen, "REPO_ROOT", Path(tmp)), mock.patch.object(
                gen, "compute_all_outputs", return_value=fake_outputs
            ):
                self.assertEqual(gen.main(["--check"]), 1)
                self.assertEqual(gen.main([]), 0)
                self.assertEqual(gen.main(["--check"]), 0)
                self.assertEqual(
                    (Path(tmp) / "app/src/main/res/values/ids.xml").read_bytes(),
                    b"<resources/>\n",
                )

    def test_manifest_agp_adaptations_and_inner_class_names(self) -> None:
        manifest_text = gen.build_manifest_text()
        root = ET.fromstring(manifest_text)
        self.assertEqual(root.tag, "manifest")

        # Version/package/SDK attributes live in app/build.gradle, not AndroidManifest.xml.
        for forbidden_attr in (
            "package",
            "platformBuildVersionCode",
            "platformBuildVersionName",
            ANDROID_NS + "versionCode",
            ANDROID_NS + "versionName",
            ANDROID_NS + "compileSdkVersion",
            ANDROID_NS + "compileSdkVersionCodename",
        ):
            self.assertNotIn(forbidden_attr, root.attrib)
        self.assertIsNone(root.find("uses-sdk"))

        permissions = {
            el.attrib.get(ANDROID_NS + "name"): el.attrib.get(ANDROID_NS + "maxSdkVersion")
            for el in root.findall("uses-permission")
        }
        self.assertEqual(permissions.get("android.permission.READ_EXTERNAL_STORAGE"), "32")
        self.assertIsNone(permissions.get("android.permission.READ_MEDIA_AUDIO"))

        # Deduplicated <original-package android:name="com.android.music"/>.
        orig_pkgs = [
            el.attrib.get(ANDROID_NS + "name")
            for el in root.findall("original-package")
        ]
        self.assertEqual(orig_pkgs, ["com.android.music"])

        # All binary AXML '$' inner-class component names are restored verbatim.
        with zipfile.ZipFile(audit.APK_PATH) as zf:
            bin_root = audit.parse_axml_manifest(zf.read("AndroidManifest.xml"))
        bin_app = bin_root.find("application")
        gen_app = root.find("application")
        self.assertIsNotNone(bin_app)
        self.assertIsNotNone(gen_app)

        expected_dollar = set()
        actual_dollar = set()
        for tag in ("activity", "service", "receiver", "provider"):
            for el in bin_app.findall(tag):
                name = el.attrib.get(ANDROID_NS + "name", "")
                if "$" in name:
                    expected_dollar.add((tag, name))
            for el in gen_app.findall(tag):
                name = el.attrib.get(ANDROID_NS + "name", "")
                if "$" in name:
                    actual_dollar.add((tag, name))
        self.assertEqual(len(expected_dollar), 11)
        self.assertEqual(actual_dollar, expected_dollar)

        # Launcher activity-alias still targets HomeActivity.
        aliases = {
            el.attrib.get(ANDROID_NS + "name"): el.attrib.get(ANDROID_NS + "targetActivity")
            for el in gen_app.findall("activity-alias")
        }
        self.assertEqual(
            aliases.get("com.android.music.activitymanagement.TopLevelActivity"),
            "com.google.android.music.ui.HomeActivity",
        )

    def test_ids_and_layout_aliases_cover_all_public_only_symbols(self) -> None:
        outputs = gen.build_ids_and_layout_aliases()
        self.assertEqual(
            set(outputs.keys()),
            {
                "app/src/main/res/values/ids.xml",
                "app/src/main/res/values/layouts_aliases.xml",
                "app/src/main/res/values-land/layouts_aliases.xml",
                "app/src/main/res/values-large-land/layouts_aliases.xml",
            },
        )

        enum_flag_names = {
            child.attrib["name"]
            for el in ET.parse(gen.ATTRS_XML).getroot()
            if el.tag == "attr"
            for child in el
            if child.tag in ("enum", "flag") and "name" in child.attrib
        }

        ids_root = ET.fromstring(outputs["app/src/main/res/values/ids.xml"])
        id_names = [el.attrib["name"] for el in ids_root.findall("item")]
        self.assertEqual(len(id_names), 139)
        self.assertEqual(id_names, sorted(id_names))
        self.assertEqual(set(id_names) & enum_flag_names, set())

        tsv_ids = set()
        with gen.PUBLIC_ONLY_TSV.open(encoding="utf-8", newline="") as fh:
            for row in csv.DictReader(fh, delimiter="\t"):
                if row["type"] == "id":
                    tsv_ids.add(row["name"])
        self.assertEqual(set(id_names) | (tsv_ids & enum_flag_names), tsv_ids)

        for cfg_path in (
            "app/src/main/res/values/layouts_aliases.xml",
            "app/src/main/res/values-land/layouts_aliases.xml",
            "app/src/main/res/values-large-land/layouts_aliases.xml",
        ):
            root = ET.fromstring(outputs[cfg_path])
            items = {el.attrib["name"]: (el.text or "").strip() for el in root.findall("item")}
            self.assertIn("nowplaying_art_page", items)
            self.assertTrue(items["nowplaying_art_page"].startswith("@layout/"))

    def test_styleables_xml_completeness_and_no_format_redeclaration(self) -> None:
        root = ET.fromstring(gen.build_styleables_xml())
        blocks = root.findall("declare-styleable")
        names = [b.attrib["name"] for b in blocks]
        self.assertEqual(len(blocks), 148)
        self.assertEqual(names, sorted(names))
        # Empty-array styleables are preserved alongside non-empty ones.
        for required in ("ActionMenuView", "AppDataSearch", "BindingConstraintLayout"):
            self.assertIn(required, names)
        for block in blocks:
            for attr in block.findall("attr"):
                self.assertNotIn("format", attr.attrib)

    def test_merged_ldrtl_styles_preserves_all_29_styles(self) -> None:
        root = ET.fromstring(gen.build_merged_ldrtl_styles_xml())
        styles = root.findall("style")
        names = [s.attrib["name"] for s in styles]
        self.assertEqual(len(styles), 29)
        self.assertEqual(names, sorted(names))

        base_names = {
            el.attrib["name"]
            for el in ET.parse(
                REPO_ROOT / "resources/res/values-ldrtl/styles.xml"
            ).getroot()
        }
        v17_names = {
            el.attrib["name"]
            for el in ET.parse(
                REPO_ROOT / "resources/res/values-ldrtl-v17/styles.xml"
            ).getroot()
        }
        self.assertEqual(set(names), base_names | v17_names)

    def test_protobuf_spi_file_matches_snapshot(self) -> None:
        expected = gen.PROTO_SPI_SRC.read_bytes()
        actual = (
            REPO_ROOT
            / "app/src/main/resources/META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader"
        ).read_bytes()
        self.assertEqual(actual.replace(b"\r\n", b"\n"), expected.replace(b"\r\n", b"\n"))
        self.assertGreater(len(actual), 0)


if __name__ == "__main__":
    unittest.main()
