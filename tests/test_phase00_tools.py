#!/usr/bin/env python3
"""Stdlib unit tests for PlayPhoenix Phase 00 tooling (no JDK / Android SDK needed).

Run with:
    python3 -m unittest discover -s tests -v
"""

from __future__ import annotations

import contextlib
import copy
import csv
import io
from pathlib import Path
import struct
import sys
import tempfile
import unittest
import wave
import xml.etree.ElementTree as ET
import zipfile

REPO_ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(REPO_ROOT / "scripts"))

import generate_fixture as fixture  # noqa: E402
import phase00_audit as audit  # noqa: E402


class GenerateFixtureTests(unittest.TestCase):
    def test_wav_header_and_deterministic_bytes(self):
        raw = fixture.build_wav_bytes()
        self.assertEqual(raw, fixture.build_wav_bytes(), "generator must be deterministic")
        self.assertEqual(len(raw), 176_444)
        self.assertEqual(
            audit.sha256_bytes(raw),
            "a7b6b3b123aedd12cf935cad0ae7a05bab3b5117b0702ae6e6b57e029559ef69",
        )
        info = fixture.describe_wav(raw)
        self.assertEqual(
            (info["channels"], info["sample_width_bytes"], info["sample_rate_hz"], info["frames"]),
            (1, 2, 44_100, 88_200),
        )
        with wave.open(io.BytesIO(raw), "rb") as reader:
            self.assertEqual(reader.getcomptype(), "NONE")
            self.assertEqual(reader.readframes(88_200), raw[44:])

    def test_click_free_fades_and_peak_amplitude(self):
        raw = fixture.build_wav_bytes()
        samples = struct.unpack("<88200h", raw[44:])
        self.assertEqual(samples[0], 0, "first sample must start at zero crossing (no click)")
        self.assertEqual(samples[-1], 0, "last sample must end at zero crossing (no click)")
        peak = max(abs(s) for s in samples)
        self.assertLessEqual(peak, 16_384, "0.5 full scale of 32767 must never clip")
        self.assertGreater(peak, 16_000, "tone must reach near-full intended amplitude")
        fade_n = int(round(fixture.SAMPLE_RATE * fixture.FADE_SECONDS))
        early_peak = max(abs(s) for s in samples[: fade_n // 4])
        mid_peak = max(abs(s) for s in samples[fixture.SAMPLE_RATE // 2 - 500 : fixture.SAMPLE_RATE // 2 + 500])
        self.assertLess(early_peak, mid_peak // 2, "raised-cosine fade-in must ramp amplitude")

    def test_dominant_frequency_is_440hz_via_zero_crossings(self):
        raw = fixture.build_wav_bytes()
        samples = struct.unpack("<88200h", raw[44:])
        # Count positive-going zero crossings in the steady-state middle second.
        window = samples[22_050:66_150]
        crossings = sum(1 for a, b in zip(window, window[1:]) if a <= 0 < b)
        self.assertTrue(
            438 <= crossings <= 442,
            f"expected ~440 positive zero crossings in 1.0s, got {crossings}",
        )

    def test_rejects_invalid_wav_parameters(self):
        bad = bytearray(fixture.build_wav_bytes())
        # Corrupt bits-per-sample field in the fmt chunk (offset 34).
        struct.pack_into("<H", bad, 34, 8)
        with self.assertRaises(ValueError):
            fixture.describe_wav(bytes(bad))


class AuditHelperTests(unittest.TestCase):
    def test_strip_java_comments_and_literals_keeps_line_count_and_quotes(self):
        src = (
            'int a = 1; // single comment\n'
            'String s = "http://x // not a comment";\n'
            "char c = '\"';\n"
            "/* multi\nline\ncomment */\n"
            "int b = 2;\n"
        )
        out, unterminated = audit.strip_java_comments_and_literals(src)
        self.assertFalse(unterminated)
        self.assertEqual(out.count("\n"), src.count("\n"), "line numbers must never shift")
        self.assertEqual(len(out), len(src), "character offsets must never shift")
        self.assertIn('String s = "                         ";', out)
        self.assertIn("char c = ' ';", out)
        self.assertIn("int a = 1;", out)
        self.assertIn("int b = 2;", out)
        self.assertNotIn("single comment", out)

        tail_src = "int x;\n/* unterminated tail\nstill comment"
        tail_out, tail_unterminated = audit.strip_java_comments_and_literals(tail_src)
        self.assertTrue(tail_unterminated, "unterminated block comment must be reported")
        self.assertEqual(tail_out.count("\n"), tail_src.count("\n"))
        self.assertNotIn("unterminated", tail_out)

    def test_manifest_diff_detects_attribute_flag_and_child_changes(self):
        ns = audit.ANDROID_NS
        a = ET.fromstring(
            '<manifest xmlns:android="http://schemas.android.com/apk/res/android" package="p">'
            '<application><activity android:name=".A" '
            'android:configChanges="orientation|keyboardHidden" android:theme="@style/Foo"/>'
            "</application></manifest>"
        )
        b = copy.deepcopy(a)
        act_b = b.find("application/activity")
        act_b.set(ns + "configChanges", "orientation")
        act_b.set(ns + "theme", "@style/Bar")
        ET.SubElement(b.find("application"), "service", {ns + "name": ".S"})

        diffs = audit.diff_manifest(
            audit.canonical_manifest_tree(a, {}),
            audit.canonical_manifest_tree(b, {}),
        )
        self.assertGreaterEqual(len(diffs), 3, f"expected flag, resource-ref, and child diffs: {diffs}")
        self.assertEqual(audit.diff_manifest(
            audit.canonical_manifest_tree(a, {}),
            audit.canonical_manifest_tree(copy.deepcopy(a), {}),
        ), [], "identical trees must produce zero diffs")

    def test_match_dex_concrete_method_resolves_all_match_kinds(self):
        concrete = {
            "com.example.Outer$Inner$1.run():void",
            "com.example.Outer$Inner.helper(int):int",
            # JADX renames colliding/obfuscated `$a` to `C0200a` (as in com.google.e.a.a).
            "com.example.Outer$a.<init>(int, int):void",
            "com.example.Outer$Inner.get():java.lang.Object",
        }
        idx = audit.build_concrete_call_index(concrete)
        self.assertEqual(
            audit.match_dex_concrete_method("com.example.Outer.Inner.helper(int):int", concrete, idx),
            "normalized_inner_class",
        )
        self.assertEqual(
            audit.match_dex_concrete_method("com.example.Outer.Inner.AnonymousClass1.run():void", concrete, idx),
            "normalized_inner_class",
        )
        self.assertEqual(
            audit.match_dex_concrete_method("com.example.Outer.C0200a.<init>(int, int):void", concrete, idx),
            "renamed_or_nested_dex_class",
        )
        self.assertEqual(
            audit.match_dex_concrete_method("com.example.Outer.Inner.get():java.lang.String", concrete, idx),
            "normalized_bridge_return",
        )
        self.assertEqual(
            audit.match_dex_concrete_method("com.example.Missing.nope():void", concrete, idx),
            "unmatched",
        )

    def test_stub_ratchet_rejects_new_stubs_in_non_strict_mode(self):
        recorded = (
            "file\tline\tbucket\tstartup_library_playback_candidate\tdex_verification\tmethod\n"
            "A.java\t10\tapp:com.google.android.music\tyes\texact\tcom.example.A.old():void\n"
        )
        current = [
            {
                "file": "B.java",
                "line": 5,
                "bucket": "app:com.google.android.music",
                "startup_library_playback_candidate": "yes",
                "dex_verification": "exact",
                "method": "com.example.B.brandNew():void",
            }
        ]
        with tempfile.TemporaryDirectory() as tmp:
            tsv = Path(tmp) / "stubs.tsv"
            tsv.write_text(recorded, encoding="utf-8")
            orig = audit.STUBS_TSV_PATH
            try:
                audit.STUBS_TSV_PATH = tsv
                rep = audit.Report()
                with contextlib.redirect_stdout(io.StringIO()):
                    audit.verify_stubs_tsv(rep, current, write_stubs=False, strict_snapshot=False)
                self.assertEqual(len(rep.failed), 1, "new stub beyond Phase 00 baseline must fail")
            finally:
                audit.STUBS_TSV_PATH = orig

    def test_stub_ratchet_allows_repaired_methods(self):
        recorded = (
            "file\tline\tbucket\tstartup_library_playback_candidate\tdex_verification\tmethod\n"
            "A.java\t10\tapp:com.google.android.music\tyes\texact\tcom.example.A.old():void\n"
        )
        with tempfile.TemporaryDirectory() as tmp:
            tsv = Path(tmp) / "stubs.tsv"
            tsv.write_text(recorded, encoding="utf-8")
            orig = audit.STUBS_TSV_PATH
            try:
                audit.STUBS_TSV_PATH = tsv
                rep = audit.Report()
                with contextlib.redirect_stdout(io.StringIO()):
                    audit.verify_stubs_tsv(rep, [], write_stubs=False, strict_snapshot=False)
                self.assertEqual(rep.failed, [], f"repaired stubs must pass ratchet: {rep.failed}")
            finally:
                audit.STUBS_TSV_PATH = orig


class RealApkParserTests(unittest.TestCase):
    """Parse the real APK once and verify binary format decoders against known counts."""

    @classmethod
    def setUpClass(cls):
        with zipfile.ZipFile(audit.APK_PATH) as zf:
            cls.arsc = audit.parse_arsc(zf.read("resources.arsc"))
            cls.manifest = audit.parse_axml_manifest(zf.read("AndroidManifest.xml"))
            d1 = audit.parse_dex("classes.dex", zf.read("classes.dex"))
            d2 = audit.parse_dex("classes2.dex", zf.read("classes2.dex"))
            cls.total_classes = len(d1["class_defs"]) + len(d2["class_defs"])
            cls.total_methods = len(d1["concrete_methods"]) + len(d2["concrete_methods"])
            cls.duplicate_defs = set(d1["class_defs"]) & set(d2["class_defs"])

    def test_dex_counts(self):
        self.assertEqual(self.total_classes, 16_684)
        self.assertEqual(self.total_methods, 88_174)
        self.assertEqual(self.duplicate_defs, set())

    def test_arsc_counts(self):
        self.assertEqual(len(self.arsc["entries_by_id"]), 7_203)
        self.assertEqual(self.arsc["packages"], [{"id": 0x7F, "name": "com.google.android.music"}])
        self.assertIn(("layout", "nowplaying_art_page"), self.arsc["values_by_key"])

    def test_manifest_root_and_sdk(self):
        self.assertEqual(self.manifest.tag, "manifest")
        self.assertEqual(self.manifest.attrib["package"], "com.google.android.music")
        uses_sdk = self.manifest.find("uses-sdk")
        self.assertIsNotNone(uses_sdk)
        self.assertEqual(uses_sdk.attrib[audit.ANDROID_NS + "minSdkVersion"], "16")
        self.assertEqual(uses_sdk.attrib[audit.ANDROID_NS + "targetSdkVersion"], "28")

    def test_public_only_symbols_tsv_has_exact_phase00_coverage(self):
        tsv_path = audit.PUBLIC_ONLY_TSV_PATH
        self.assertTrue(tsv_path.is_file())
        rows = list(csv.DictReader(io.StringIO(tsv_path.read_text(encoding="utf-8")), delimiter="\t"))
        self.assertEqual(len(rows), 297)
        kinds = {r["kind"] for r in rows}
        self.assertEqual(kinds, {"id_without_values_item_or_plus_id", "jadx_dropped_alias"})
        alias_rows = [r for r in rows if r["kind"] == "jadx_dropped_alias"]
        self.assertEqual(len(alias_rows), 1)
        self.assertEqual(alias_rows[0]["name"], "nowplaying_art_page")
        self.assertIn("land -> @layout/nowplaying_art_page_mutant", alias_rows[0]["arsc_targets"])


if __name__ == "__main__":
    unittest.main()
