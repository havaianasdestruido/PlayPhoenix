package com.google.android.music.provider.framework.parameters;

import android.net.Uri;
import com.google.android.music.provider.framework.types.TypeAdapter;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class Parameter<T> {
    public abstract boolean isRequired();

    public abstract String name();

    public abstract TypeAdapter<T> typeAdapter();

    public static <T> Parameter<T> create(String name, boolean isRequired, TypeAdapter<T> typeAdapter) {
        return new AutoValue_Parameter(name, isRequired, typeAdapter);
    }

    public T getFromUriQueryParameters(Uri uri) {
        Preconditions.checkState(isRequired());
        T rawParameterFromUri = getRawParameterFromUri(uri);
        if (rawParameterFromUri == null) {
            throwIllegalArgumentExceptionForNullValue();
        }
        return rawParameterFromUri;
    }

    public void setInUriQueryParameters(Uri.Builder builder, T value) {
        if (isRequired() && value == null) {
            throwIllegalArgumentExceptionForNullValue();
        }
        typeAdapter().setInUriQueryParameters(builder, name(), value);
    }

    private T getRawParameterFromUri(Uri uri) {
        return typeAdapter().getFromUriQueryParameters(uri, name());
    }

    private void throwIllegalArgumentExceptionForNullValue() {
        throw new IllegalArgumentException(String.format("Value for required parameter %s was null", name()));
    }
}
