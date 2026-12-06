package com.google.android.music.cache;

import com.google.protobuf.MessageLite;

/* loaded from: classes.dex */
public interface Cache {
    <T extends MessageLite> Entry<T> getProtoLiteEntry(String key, T defaultInstance, ReadPolicy readPolicy);

    Entry<String> getStringEntry(String key, ReadPolicy readPolicy);

    void putProtoLite(String key, MessageLite value, long expirationMillis);

    void putString(String key, String value, long expirationMillis);

    void removeAll();

    void setExpirationForKey(String key, long expirationMillis);
}
