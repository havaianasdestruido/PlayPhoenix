package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
abstract class CanonicalIdGenerator {
    private final Context mContext;
    final TagNormalizer mTagNormalizer;

    public abstract Uri getCanonicalIdUri(long localId, String extId, String extData);

    public CanonicalIdGenerator(Context context, TagNormalizer tagNormalizer) {
        this.mContext = context;
        this.mTagNormalizer = tagNormalizer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColumnIndexableCursor performSafeQuery(Uri uri, String[] projection, boolean inculdeExternal) {
        return MusicUtils.query(this.mContext, uri, projection, null, null, null, false, inculdeExternal);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isValidLocalId(long localId) {
        return localId != 42 && localId > 0;
    }
}
