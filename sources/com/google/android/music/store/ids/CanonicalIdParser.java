package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.MusicUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class CanonicalIdParser {
    final Context mContext;
    final MusicPreferences mMusicPreferences;

    public abstract SongList getSongList(Uri canonicalId, boolean shouldFilter);

    public CanonicalIdParser(Context context, MusicPreferences musicPreferences) {
        this.mContext = context;
        this.mMusicPreferences = musicPreferences;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColumnIndexableCursor performSafeQuery(Uri uri, String[] projection, boolean inculdeExternal) {
        return MusicUtils.query(this.mContext, uri, projection, null, null, null, false, inculdeExternal);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long getLocalId(Uri canonicalId) {
        String queryParameter = canonicalId.getQueryParameter("localId");
        if (TextUtils.isEmpty(queryParameter)) {
            return 42L;
        }
        return Long.parseLong(queryParameter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getMetajamId(Uri canonicalId) {
        String queryParameter = canonicalId.getQueryParameter("metajamId");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return queryParameter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getShareToken(Uri canonicalId) {
        String queryParameter = canonicalId.getQueryParameter("shareToken");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return queryParameter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getSeedId(Uri canonicalId) {
        String queryParameter = canonicalId.getQueryParameter("seedId");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return queryParameter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getSeedType(Uri canonicalId) {
        String queryParameter = canonicalId.getQueryParameter("seedType");
        if (TextUtils.isEmpty(queryParameter)) {
            throw new IllegalArgumentException("Canonical ID does not have a seed type");
        }
        return Integer.parseInt(queryParameter);
    }
}
