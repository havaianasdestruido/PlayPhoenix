package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.medialist.NautilusRadioStationSongList;
import com.google.android.music.medialist.RadioStationSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class RadioCanonicalIdParser extends CanonicalIdParser {
    public RadioCanonicalIdParser(Context context, MusicPreferences musicPreferences) {
        super(context, musicPreferences);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdParser
    public SongList getSongList(Uri canonicalId, boolean shouldFilter) {
        String seedId = getSeedId(canonicalId);
        int seedType = getSeedType(canonicalId);
        SongList radioStationSongList = getRadioStationSongList(seedId, seedType);
        if (radioStationSongList == null) {
            return getExternalRadioStationSongList(seedId, seedType);
        }
        return radioStationSongList;
    }

    private SongList getRadioStationSongList(String seedId, int seedType) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(MusicContent.RadioStations.getRadioStationUri(seedId, seedType), new String[]{"_id", "radio_name", "radio_seed_source_type", "radio_seed_source_id", "radio_content_category"}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (performSafeQuery.moveToNext()) {
                long j = performSafeQuery.getInt("_id");
                String string = performSafeQuery.getString("radio_name");
                String string2 = performSafeQuery.getString("radio_seed_source_id");
                int i = performSafeQuery.getInt("radio_seed_source_type");
                String string3 = performSafeQuery.getString("radio_content_category");
                return j == 42 ? new NautilusRadioStationSongList(string2, i, string, null, null, null, string3) : new RadioStationSongList(j, string2, string, null, null, null, string3);
            }
            return null;
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    private SongList getExternalRadioStationSongList(String seedId, int seedType) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(MusicContent.RadioStations.getRadioStationAnnotationUri(seedId, MusicContent.RadioStations.getMixDescriptorSeedType(seedType)), new String[]{"radio_name", "radio_description"}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (!performSafeQuery.moveToFirst()) {
                return null;
            }
            return new NautilusRadioStationSongList(seedId, seedType, performSafeQuery.getString("radio_name"), performSafeQuery.getString("radio_description"), null, null, null);
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }
}
