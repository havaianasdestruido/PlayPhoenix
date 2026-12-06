package com.google.api.client.util;

/* loaded from: classes2.dex */
public final class Preconditions {
    public static void checkArgument(boolean z) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkArgument(z);
    }

    public static void checkArgument(boolean z, Object obj) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkArgument(z, obj);
    }

    public static void checkArgument(boolean z, String str, Object... objArr) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkArgument(z, str, objArr);
    }

    public static void checkState(boolean z) {
        com.google.api.client.repackaged.com.google.common.base.Preconditions.checkState(z);
    }

    public static <T> T checkNotNull(T t) {
        return (T) com.google.api.client.repackaged.com.google.common.base.Preconditions.checkNotNull(t);
    }

    public static <T> T checkNotNull(T t, Object obj) {
        return (T) com.google.api.client.repackaged.com.google.common.base.Preconditions.checkNotNull(t, obj);
    }

    public static <T> T checkNotNull(T t, String str, Object... objArr) {
        return (T) com.google.api.client.repackaged.com.google.common.base.Preconditions.checkNotNull(t, str, objArr);
    }
}
