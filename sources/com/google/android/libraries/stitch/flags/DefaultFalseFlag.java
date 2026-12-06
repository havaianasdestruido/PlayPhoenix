package com.google.android.libraries.stitch.flags;

/* loaded from: classes.dex */
public final class DefaultFalseFlag extends Flag {
    private boolean defaultValue;

    public DefaultFalseFlag(String name) {
        super(name);
    }

    public boolean getDefaultValue() {
        return this.defaultValue;
    }
}
