package com.google.android.music.provider.framework.types;

import android.net.Uri;

/* loaded from: classes2.dex */
public class StringTypeAdapter implements TypeAdapter<String> {
    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public String getFromUriQueryParameters(Uri uri, String key) {
        return uri.getQueryParameter(key);
    }

    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public void setInUriQueryParameters(Uri.Builder uriBuilder, String key, String value) {
        if (value != null) {
            uriBuilder.appendQueryParameter(key, value);
        }
    }
}
