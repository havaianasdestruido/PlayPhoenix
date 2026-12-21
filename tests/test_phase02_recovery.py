"""Focused regression guards for Phase 02 Java stub recoveries."""

from pathlib import Path
import unittest


ROOT = Path(__file__).resolve().parents[1]


def method_body(path: str, marker: str) -> str:
    source = (ROOT / path).read_text(encoding="utf-8")
    start = source.index(marker)
    opening = source.index("{", start)
    depth = 0
    for index in range(opening, len(source)):
        if source[index] == "{":
            depth += 1
        elif source[index] == "}":
            depth -= 1
            if depth == 0:
                return source[opening + 1:index]
    raise AssertionError(f"Unclosed method body: {marker}")


class Phase02RecoveryTests(unittest.TestCase):
    def test_playback_command_receiver_delegates_to_service_dispatch(self):
        body = method_body(
            "sources/com/google/android/music/playback2/MusicPlaybackService.java",
            "public void onReceive(android.content.Context r6, android.content.Intent r7)",
        )
        self.assertIn("r7 == null", body)
        self.assertIn('"com.android.music.musicservicecommand".equals(action)', body)
        self.assertIn('r7.getStringExtra("command")', body)
        self.assertIn('"loadradio".equals(command)', body)
        self.assertIn("MusicPlaybackService.this.executeAction(r7, action)", body)
        self.assertNotIn("throw new UnsupportedOperationException", body)

    def test_local_autoplaylist_query_covers_every_supported_id_and_closes_cursor(self):
        body = method_body(
            "sources/com/google/android/music/store/Store.java",
            "public boolean getAutoPlayIsAllLocal(long r17)",
        )
        for playlist_id in ("-4", "-3", "-2", "-1"):
            self.assertRegex(body, rf"r17 == {playlist_id}")
        self.assertIn('"MAX(LocalCopyType) = 0"', body)
        self.assertIn("IOUtils.safeClose(cursor)", body)
        self.assertNotIn("throw new UnsupportedOperationException", body)

    def test_remote_song_probe_uses_offset_and_closes_cursor(self):
        body = method_body(
            "sources/com/google/android/music/store/MusicFileDatabaseRepository.java",
            "public boolean hasRemoteSongs(int r5)",
        )
        self.assertIn("SourceAccount!=0 LIMIT ?,1", body)
        self.assertIn("Integer.toString(r5)", body)
        self.assertIn("IOUtils.safeClose(cursor)", body)
        self.assertNotIn("throw new UnsupportedOperationException", body)

    def test_cloud_charts_feature_matches_entitlement_gates(self):
        body = method_body(
            "sources/com/google/android/music/Feature.java",
            "private boolean isTopChartsAndNewReleasesEnabled(android.content.Context context)",
        )
        self.assertIn("preferences.hasStreamingAccount() && preferences.isNautilusEnabled()", body)
        self.assertIn("preferences.hasStreamingAccount() && preferences.isWoodstockEnabled()", body)
        self.assertIn("canShowChartsAndReleasesToAllInSubscriptionCountries()", body)
        self.assertIn("MusicPreferences.releaseMusicPreferences(token)", body)
        self.assertNotIn("throw new UnsupportedOperationException", body)

    def test_music_filter_index_releases_preferences_and_maps_all_six_filters(self):
        wrapper = method_body(
            "sources/com/google/android/music/store/Filters.java",
            "public static int getMusicFilterIndex(android.content.Context context",
        )
        self.assertIn("preferences.isDownloadedOnlyMode()", wrapper)
        self.assertIn("MusicPreferences.releaseMusicPreferences(token)", wrapper)
        body = method_body(
            "sources/com/google/android/music/store/Filters.java",
            "static int getMusicFilterIndex(boolean localOnly",
        )
        self.assertIn("localOnly && downloadedOnly", body)
        for mapping in (
            "includeLocalCopies ? 3 : 0",
            "includeLocalCopies ? 5 : 2",
            "includeLocalCopies ? 4 : 1",
        ):
            self.assertIn(mapping, body)
        self.assertNotIn("throw new UnsupportedOperationException", body)


if __name__ == "__main__":
    unittest.main()
