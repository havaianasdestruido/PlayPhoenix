package com.google.android.music.provider.framework.types;

import android.net.Uri;

/* loaded from: classes2.dex */
public class BooleanTypeAdapter implements TypeAdapter<Boolean> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public Boolean getFromUriQueryParameters(Uri uri, String key) {
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter == null) {
            return null;
        }
        if (queryParameter.equals("true")) {
            return true;
        }
        if (queryParameter.equals("false")) {
            return false;
        }
        throw new IllegalArgumentException(String.format("Unable to parse boolean value for %s: %s ", key, queryParameter));
    }

    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public void setInUriQueryParameters(Uri.Builder uriBuilder, String key, Boolean value) {
        if (value != null) {
            uriBuilder.appendQueryParameter(key, value.booleanValue() ? "true" : "false");
        }
    }
}
