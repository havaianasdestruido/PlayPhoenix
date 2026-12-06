package com.google.android.music.provider.framework.types;

import android.net.Uri;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class ProtoLiteEnumTypeAdapter<T> implements TypeAdapter<T> {
    private final EnumConverter<T> mEnumConverter;

    /* loaded from: classes2.dex */
    public interface EnumConverter<T> {
        T fromInteger(int integerValue);

        int toInteger(T value);
    }

    public ProtoLiteEnumTypeAdapter(EnumConverter<T> enumConverter) {
        this.mEnumConverter = enumConverter;
    }

    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public T getFromUriQueryParameters(Uri uri, String key) {
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter == null) {
            return null;
        }
        return deserializeFromString(queryParameter);
    }

    @Override // com.google.android.music.provider.framework.types.TypeAdapter
    public void setInUriQueryParameters(Uri.Builder uriBuilder, String key, T value) {
        if (value != null) {
            uriBuilder.appendQueryParameter(key, serializeToString(value));
        }
    }

    private String serializeToString(T value) {
        Preconditions.checkNotNull(value);
        return Integer.toString(this.mEnumConverter.toInteger(value));
    }

    private T deserializeFromString(String serializedValue) {
        Preconditions.checkNotNull(serializedValue);
        try {
            T fromInteger = this.mEnumConverter.fromInteger(Integer.parseInt(serializedValue));
            if (fromInteger == null) {
                throw new IllegalArgumentException(String.format("Unrecognized enum value: %s", serializedValue));
            }
            return fromInteger;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format("Invalid integer value %s", serializedValue));
        }
    }
}
