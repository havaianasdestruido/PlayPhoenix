package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class AlbumCanonicalIdGenerator extends CanonicalIdGenerator {
    public AlbumCanonicalIdGenerator(Context context, TagNormalizer tagNormalizer) {
        super(context, tagNormalizer);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdGenerator
    public Uri getCanonicalIdUri(long localId, String extId, String extData) {
        if (!isValidLocalId(localId) && TextUtils.isEmpty(extId)) {
            Log.w("CanonicalIdGenerator", "Could not create canonical ID for album with empty local ID and empty metajam ID");
            return null;
        } else if (!isValidLocalId(localId) || TextUtils.isEmpty(extId)) {
            return newCanonicalAlbumId(localId, extId);
        } else {
            return newCanonicalNautilusAlbumId(localId, extId);
        }
    }

    private Uri newCanonicalAlbumId(long localId, String metajamId) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(isValidLocalId(localId) ? AlbumContract.getAlbumsUri(localId) : AlbumContract.getNautilusAlbumsUri(metajamId), new String[]{"_id", "StoreAlbumId", "album_name", "album_artist"}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (performSafeQuery.moveToNext()) {
                long j = performSafeQuery.getLong("_id");
                String string = performSafeQuery.getString("StoreAlbumId");
                if (TextUtils.isEmpty(string)) {
                    return newCanonicalAlbumId(j);
                }
                if (!isValidLocalId(j)) {
                    j = NautilusContentProviderHelper.generateLocalIdForNautilusAlbum(this.mTagNormalizer, performSafeQuery.getString("album_name"), performSafeQuery.getString("album_artist"));
                }
                return newCanonicalNautilusAlbumId(j, string);
            }
            return null;
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    private static Uri newCanonicalAlbumId(long localId) {
        if (localId == 42) {
            throw new IllegalArgumentException("local ID cannot be empty");
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("album").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("localId", String.valueOf(localId)).build();
    }

    private static Uri newCanonicalNautilusAlbumId(long localId, String metajamId) {
        if (localId == 42) {
            throw new IllegalArgumentException("local ID cannot be empty");
        }
        if (TextUtils.isEmpty(metajamId)) {
            throw new IllegalArgumentException("metajam ID cannot be null");
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("metajamAlbum").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("localId", String.valueOf(localId)).appendQueryParameter("metajamId", metajamId).build();
    }
}
