package com.google.android.music.features.models;

/* loaded from: classes2.dex */
public abstract class ConfigKeyFlag {
    public abstract boolean defaultValue();

    public abstract String name();

    public static ConfigKeyFlag newFlag(String name, boolean defaultValue) {
        return new AutoValue_ConfigKeyFlag(name, defaultValue);
    }
}
