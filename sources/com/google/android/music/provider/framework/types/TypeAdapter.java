package com.google.android.music.provider.framework.types;

import android.net.Uri;

/* loaded from: classes2.dex */
public interface TypeAdapter<T> {
    T getFromUriQueryParameters(Uri uri, String key);

    void setInUriQueryParameters(Uri.Builder uriBuilder, String key, T value);
}
