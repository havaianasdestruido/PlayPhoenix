package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.log.Log;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.TagNormalizer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class AutoPlaylistCanonicalIdGenerator extends CanonicalIdGenerator {
    public AutoPlaylistCanonicalIdGenerator(Context context, TagNormalizer tagNormalizer) {
        super(context, tagNormalizer);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdGenerator
    public Uri getCanonicalIdUri(long localId, String extId, String extData) {
        if (localId == 42) {
            Log.w("CanonicalIdGenerator", "Could not create canonical ID for auto playlist with empty ID");
            return null;
        }
        return newCanonicalAutoPlaylistId(localId);
    }

    private static Uri newCanonicalAutoPlaylistId(long localId) {
        if (ContainerDescriptor.getAutoPlaylistTypeFromId(localId) == null) {
            StringBuilder sb = new StringBuilder(44);
            sb.append("Invalid autoplaylist ID ");
            sb.append(localId);
            throw new IllegalArgumentException(sb.toString());
        }
        return CanonicalIdConstants.BASE_URI.buildUpon().appendPath("autoplaylist").appendQueryParameter("v", String.valueOf(1)).appendQueryParameter("localId", String.valueOf(localId)).build();
    }
}
