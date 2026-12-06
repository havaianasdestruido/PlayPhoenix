package com.google.android.libraries.performance.primes;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class NoPiiString {
    private final String value;

    public static NoPiiString fromClass(Class<?> clazz) {
        return fromClass(null, clazz);
    }

    public static NoPiiString fromClass(final String prefix, Class<?> clazz) {
        if (!TextUtils.isEmpty(prefix)) {
            String valueOf = String.valueOf(prefix);
            String valueOf2 = String.valueOf(clazz.getSimpleName());
            return new NoPiiString(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        }
        return new NoPiiString(clazz.getSimpleName());
    }

    private NoPiiString(String value) {
        this.value = value;
    }

    public String toString() {
        return this.value;
    }

    public static String safeToString(NoPiiString noPiiString) {
        if (noPiiString == null) {
            return null;
        }
        return noPiiString.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof NoPiiString) {
            return this.value.equals(((NoPiiString) obj).value);
        }
        return false;
    }

    public int hashCode() {
        return this.value.hashCode();
    }
}
