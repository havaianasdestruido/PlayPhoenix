package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class RadioCanonicalIdGenerator extends CanonicalIdGenerator {
    public RadioCanonicalIdGenerator(Context context, TagNormalizer tagNormalizer) {
        super(context, tagNormalizer);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdGenerator
    public Uri getCanonicalIdUri(long localId, String extId, String extData) {
        if (TextUtils.isEmpty(extId) || TextUtils.isEmpty(extData)) {
            if (!isValidLocalId(localId)) {
                Log.w("CanonicalIdGenerator", "Could not create canonical container descriptor for radio with empty ID");
                return null;
            }
            return newCanonicalRadioId(localId);
        }
        return newCanonicalRadioId(extId, Integer.parseInt(extData));
    }

    private Uri newCanonicalRadioId(long localId) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(MusicContent.RadioStations.getRadioStationUri(localId), new String[]{"radio_seed_source_type", "radio_seed_source_id"}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (!performSafeQuery.moveToNext()) {
                return null;
            }
            return newCanonicalRadioId(performSafeQuery.getString("radio_seed_source_id"), performSafeQuery.getInt("radio_seed_source_type"));
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    private static Uri newCanonicalRadioId(String seedId, int seedType) {
        if (TextUtils.isEmpty(seedId)) {
            throw new IllegalArgumentException("seed ID cannot be null");
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("radio").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("seedId", seedId).appendQueryParameter("seedType", String.valueOf(seedType)).build();
    }
}
