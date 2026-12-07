import csv
import sys
import unittest
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / "scripts"))
import materialize_phase01_resources as phase01  # noqa: E402


class Phase01ResourceTests(unittest.TestCase):
    def test_public_only_ids_are_materialized_exactly(self):
        tsv = ROOT / "docs/phase00/public_only_symbols.tsv"
        with tsv.open(encoding="utf-8", newline="") as f:
            expected = {r["name"] for r in csv.DictReader(f, delimiter="\t") if r["type"] == "id"}
        root = ET.parse(ROOT / "resources/res/values/phase01_public_ids.xml").getroot()
        actual = {node.attrib["name"] for node in root.findall("item") if node.attrib.get("type") == "id"}
        self.assertEqual(296, len(expected))
        self.assertEqual(expected, actual)
        self.assertFalse((ROOT / "resources/res/values/public.xml").exists())

    def test_layout_alias_is_present_in_each_required_qualifier(self):
        expected_targets = {
            "values/phase01_layout_alias.xml": "@layout/nowplaying_art_page_regular",
            "values-land/phase01_layout_alias.xml": "@layout/nowplaying_art_page_mutant",
            "values-large-land/phase01_layout_alias.xml": "@layout/nowplaying_art_page_regular",
        }
        for relative_path, target in expected_targets.items():
            with self.subTest(qualifier=relative_path):
                node = ET.parse(ROOT / "resources/res" / relative_path).getroot().find("item")
                self.assertEqual({"type": "layout", "name": "nowplaying_art_page"}, node.attrib)
                self.assertEqual(target, node.text)

    def test_all_app_owned_styleables_are_restored(self):
        root = ET.parse(ROOT / "resources/res/values/phase01_app_styleables.xml").getroot()
        names = {node.attrib["name"] for node in root.findall("declare-styleable")}
        self.assertEqual(phase01.STYLEABLE_NAMES, names)
        for styleable in root.findall("declare-styleable"):
            attrs = [n.attrib["name"] for n in styleable.findall("attr")]
            self.assertTrue(attrs, styleable.attrib["name"])
            self.assertEqual(len(attrs), len(set(attrs)), styleable.attrib["name"])

    def test_manifest_duplicate_original_package_was_removed(self):
        root = ET.parse(ROOT / "resources/AndroidManifest.xml").getroot()
        original_packages = root.findall("original-package")
        self.assertEqual(1, len(original_packages))
        self.assertEqual("com.android.music", original_packages[0].attrib[
            "{http://schemas.android.com/apk/res/android}name"
        ])

    def test_redundant_ldrtl_v17_styles_are_consolidated(self):
        base = ROOT / "resources/res/values-ldrtl/styles.xml"
        redundant = ROOT / "resources/res/values-ldrtl-v17/styles.xml"
        qualifier_marker = ROOT / "resources/res/values-ldrtl-v17/phase01_empty.xml"
        self.assertFalse(redundant.exists())
        self.assertEqual("resources", ET.parse(qualifier_marker).getroot().tag)
        self.assertEqual(0, len(ET.parse(qualifier_marker).getroot()))
        root = ET.parse(base).getroot()
        styles = [node.attrib["name"] for node in root.findall("style")]
        self.assertEqual(29, len(styles))
        self.assertEqual(len(styles), len(set(styles)))
        self.assertIn("PlayDrawerList", styles)
        self.assertIn("PlayCardViewGroup", styles)

    def test_committed_materialization_matches_generator(self):
        self.assertEqual([], phase01.stale_paths())


if __name__ == "__main__":
    unittest.main()
