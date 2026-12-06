package com.google.android.music.config.framework;

import android.os.Parcelable;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public abstract class ConfigEntry implements Parcelable {
    public abstract int dataType();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean internalBooleanValue();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int internalIntegerValue();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract long internalLongValue();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String internalStringValue();

    public abstract String name();

    public static ConfigEntry create(String name, String value) {
        Preconditions.checkNotNull(value);
        return new AutoValue_ConfigEntry(name, 0, value, 0, 0L, false);
    }

    public static ConfigEntry create(String name, int value) {
        return new AutoValue_ConfigEntry(name, 1, "", value, 0L, false);
    }

    public static ConfigEntry create(String name, long value) {
        return new AutoValue_ConfigEntry(name, 2, "", 0, value, false);
    }

    public static ConfigEntry create(String name, boolean value) {
        return new AutoValue_ConfigEntry(name, 3, "", 0, 0L, value);
    }

    public String stringValue() {
        Preconditions.checkState(dataType() == 0);
        Preconditions.checkState(internalStringValue() != null);
        return internalStringValue();
    }

    public int integerValue() {
        Preconditions.checkState(dataType() == 1);
        return internalIntegerValue();
    }

    public long longValue() {
        Preconditions.checkState(dataType() == 2);
        return internalLongValue();
    }

    public boolean booleanValue() {
        Preconditions.checkState(dataType() == 3);
        return internalBooleanValue();
    }

    public static int castDataType(int rawDataType) {
        if (rawDataType == 0 || rawDataType == 1 || rawDataType == 2 || rawDataType == 3) {
            return rawDataType;
        }
        StringBuilder sb = new StringBuilder(34);
        sb.append("Unsupported data type: ");
        sb.append(rawDataType);
        throw new IllegalArgumentException(sb.toString());
    }
}
