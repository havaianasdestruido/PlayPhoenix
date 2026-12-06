package com.google.android.music.provider.framework.types;

import android.net.Uri;
import android.util.Base64;
import com.google.common.base.Preconditions;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;

/* loaded from: classes2.dex */
public class ProtoLiteTypeAdapter<T extends MessageLite> implements TypeAdapter<T> {
    private final T mDefaultInstance;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public /* bridge */ /* synthetic */ void setInUriQueryParameters(Uri.Builder uriBuilder, String key, Object value) {
        setInUriQueryParameters(uriBuilder, key, (String) ((MessageLite) value));
    }

    public ProtoLiteTypeAdapter(T defaultInstance) {
        this.mDefaultInstance = defaultInstance;
    }

    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public T getFromUriQueryParameters(Uri uri, String key) {
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter == null) {
            return null;
        }
        return deserializeFromString(queryParameter);
    }

    public void setInUriQueryParameters(Uri.Builder uriBuilder, String key, T value) {
        if (value != null) {
            uriBuilder.appendQueryParameter(key, serializeToString(value));
        }
    }

    private String serializeToString(T value) {
        Preconditions.checkNotNull(value);
        return Base64.encodeToString(value.toByteArray(), 8);
    }

    private T deserializeFromString(String serializedValue) {
        Preconditions.checkNotNull(serializedValue);
        try {
            return (T) this.mDefaultInstance.getParserForType().parseFrom(Base64.decode(serializedValue, 8));
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException("Unrecognized protolite value", e);
        }
    }
}
