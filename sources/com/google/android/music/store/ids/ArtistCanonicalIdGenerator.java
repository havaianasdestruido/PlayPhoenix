package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class ArtistCanonicalIdGenerator extends CanonicalIdGenerator {
    public ArtistCanonicalIdGenerator(Context context, TagNormalizer tagNormalizer) {
        super(context, tagNormalizer);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdGenerator
    public Uri getCanonicalIdUri(long localId, String extId, String extData) {
        if (!isValidLocalId(localId) && TextUtils.isEmpty(extId)) {
            Log.w("CanonicalIdGenerator", "Could not create canonical ID for album with empty local ID and empty metajam ID");
            return null;
        } else if (!isValidLocalId(localId) || TextUtils.isEmpty(extId)) {
            return newCanonicalArtistId(localId, extId);
        } else {
            return newCanonicalNautilusArtistId(localId, extId);
        }
    }

    private Uri newCanonicalArtistId(long artistId, String metajamId) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(isValidLocalId(artistId) ? ArtistContract.getArtistsUri(artistId) : ArtistContract.getNautilusArtistsUri(metajamId), new String[]{"_id", "ArtistMetajamId", "artist"}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (performSafeQuery.moveToNext()) {
                long j = performSafeQuery.getLong("_id");
                String string = performSafeQuery.getString("ArtistMetajamId");
                if (TextUtils.isEmpty(string)) {
                    return newCanonicalArtistIdUri(j);
                }
                if (!isValidArtistLocalId(j)) {
                    j = NautilusContentProviderHelper.generateLocalIdForNautilusArtist(this.mTagNormalizer, performSafeQuery.getString("artist"));
                }
                return newCanonicalNautilusArtistId(j, string);
            }
            return null;
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    private static Uri newCanonicalArtistIdUri(long localId) {
        if (localId == 42) {
            throw new IllegalArgumentException("local ID cannot be empty");
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("artist").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("localId", String.valueOf(localId)).build();
    }

    private static Uri newCanonicalNautilusArtistId(long localId, String metajamId) {
        if (localId == 42) {
            throw new IllegalArgumentException("local ID cannot be empty");
        }
        if (TextUtils.isEmpty(metajamId)) {
            throw new IllegalArgumentException("metajam ID cannot be null");
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("metajamArtist").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("localId", String.valueOf(localId)).appendQueryParameter("metajamId", metajamId).build();
    }

    private static boolean isValidArtistLocalId(long localId) {
        return localId != 42 && localId > 0;
    }
}
