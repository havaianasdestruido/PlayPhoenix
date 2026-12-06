package com.google.android.music.models;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }

    public static void throwIfEmpty(String name, String value) throws ValidationException {
        if (TextUtils.isEmpty(value)) {
            throw new ValidationException(String.valueOf(name).concat(" was either null or empty"));
        }
    }
}
