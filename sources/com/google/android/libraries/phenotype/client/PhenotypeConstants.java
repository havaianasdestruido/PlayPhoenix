package com.google.android.libraries.phenotype.client;

import android.net.Uri;
import android.support.v4.util.ArrayMap;

/* loaded from: classes.dex */
public final class PhenotypeConstants {
    private static final ArrayMap<String, Uri> uriByConfigPackageName = new ArrayMap<>();

    public static synchronized Uri getContentProviderUri(String configPackageName) {
        Uri uri;
        synchronized (PhenotypeConstants.class) {
            uri = uriByConfigPackageName.get(configPackageName);
            if (uri == null) {
                String valueOf = String.valueOf(Uri.encode(configPackageName));
                uri = Uri.parse(valueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(valueOf) : new String("content://com.google.android.gms.phenotype/"));
                uriByConfigPackageName.put(configPackageName, uri);
            }
        }
        return uri;
    }
}
