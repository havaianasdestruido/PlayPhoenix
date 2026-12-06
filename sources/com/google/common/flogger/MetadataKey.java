package com.google.common.flogger;

import com.google.common.flogger.backend.KeyValueHandler;
import com.google.common.flogger.util.Checks;

/* loaded from: classes2.dex */
public class MetadataKey<T> {
    private final boolean canRepeat;
    private final Class<T> clazz;
    private final String label;

    public static <T> MetadataKey<T> single(String label, Class<T> clazz) {
        return new MetadataKey<>(label, clazz, false);
    }

    protected MetadataKey(String label, Class<T> clazz, boolean canRepeat) {
        this.label = Checks.checkMetadataIdentifier(label);
        this.clazz = (Class) Checks.checkNotNull(clazz, "class");
        this.canRepeat = canRepeat;
    }

    public final String getLabel() {
        return this.label;
    }

    public final T cast(Object value) {
        return this.clazz.cast(value);
    }

    public final boolean canRepeat() {
        return this.canRepeat;
    }

    public void emit(Object value, KeyValueHandler out) {
        out.handle(getLabel(), value);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final String toString() {
        String name = getClass().getName();
        String str = this.label;
        String name2 = this.clazz.getName();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 3 + String.valueOf(str).length() + String.valueOf(name2).length());
        sb.append(name);
        sb.append("/");
        sb.append(str);
        sb.append("[");
        sb.append(name2);
        sb.append("]");
        return sb.toString();
    }
}
