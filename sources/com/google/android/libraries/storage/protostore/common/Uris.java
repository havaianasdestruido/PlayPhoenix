package com.google.android.libraries.storage.protostore.common;

import android.net.Uri;
import com.google.common.base.Strings;

/* loaded from: classes.dex */
public final class Uris {
    public static Uri addSuffix(Uri uri, String str) {
        Uri.Builder buildUpon = uri.buildUpon();
        String valueOf = String.valueOf(uri.getPath());
        String valueOf2 = String.valueOf(str);
        return buildUpon.path(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)).build();
    }

    public static String getExtension(Uri uri) {
        String nullToEmpty = Strings.nullToEmpty(uri.getLastPathSegment());
        int lastIndexOf = nullToEmpty.lastIndexOf(46);
        return lastIndexOf == -1 ? "" : nullToEmpty.substring(lastIndexOf + 1);
    }

    public static String getNameWithoutExtension(Uri uri) {
        String nullToEmpty = Strings.nullToEmpty(uri.getLastPathSegment());
        int lastIndexOf = nullToEmpty.lastIndexOf(46);
        return lastIndexOf == -1 ? nullToEmpty : nullToEmpty.substring(0, lastIndexOf);
    }
}
