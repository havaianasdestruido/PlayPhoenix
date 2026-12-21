import unittest
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ANDROID = "{http://schemas.android.com/apk/res/android}"


class PermissionManifestTest(unittest.TestCase):
    def setUp(self):
        root = ET.parse(ROOT / "app/src/main/AndroidManifest.xml").getroot()
        self.permissions = {
            element.attrib.get(ANDROID + "name"): element
            for element in root.findall("uses-permission")
        }

    def test_legacy_audio_permission_is_limited_to_api_32(self):
        permission = self.permissions["android.permission.READ_EXTERNAL_STORAGE"]
        self.assertEqual("32", permission.attrib.get(ANDROID + "maxSdkVersion"))

    def test_modern_audio_permission_is_declared_without_legacy_cap(self):
        permission = self.permissions["android.permission.READ_MEDIA_AUDIO"]
        self.assertNotIn(ANDROID + "maxSdkVersion", permission.attrib)


if __name__ == "__main__":
    unittest.main()
