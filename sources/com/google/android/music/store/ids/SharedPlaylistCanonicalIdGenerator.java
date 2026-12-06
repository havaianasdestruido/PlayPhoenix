package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.store.TagNormalizer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class SharedPlaylistCanonicalIdGenerator extends PlaylistCanonicalIdGenerator {
    public SharedPlaylistCanonicalIdGenerator(Context context, TagNormalizer tagNormalizer) {
        super(context, tagNormalizer);
    }

    @Override // com.google.android.music.store.ids.PlaylistCanonicalIdGenerator, com.google.android.music.store.ids.CanonicalIdGenerator
    public Uri getCanonicalIdUri(long localId, String extId, String extData) {
        if (TextUtils.isEmpty(extId)) {
            if (localId == 42) {
                Log.w("CanonicalIdGenerator", "Could not create canonical container descriptor for shared with me playlist with empty ID");
                return null;
            }
            return newCanonicalPlaylistId(localId);
        }
        return newCanonicalShareTokenPlaylistId(extId);
    }
}
