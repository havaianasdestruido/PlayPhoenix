package com.google.android.music.config.provider;

import com.google.android.music.config.framework.ConfigEntry;

/* loaded from: classes.dex */
public abstract class NamespacedConfigEntry {
    public abstract ConfigEntry configEntry();

    public abstract int namespace();

    public static NamespacedConfigEntry create(int namespace, ConfigEntry configEntry) {
        return new AutoValue_NamespacedConfigEntry(namespace, configEntry);
    }

    public static NamespacedConfigEntry create(int namespace, String name, String value) {
        return create(namespace, ConfigEntry.create(name, value));
    }

    public static NamespacedConfigEntry create(int namespace, String name, int value) {
        return create(namespace, ConfigEntry.create(name, value));
    }

    public static NamespacedConfigEntry create(int namespace, String name, long value) {
        return create(namespace, ConfigEntry.create(name, value));
    }

    public static NamespacedConfigEntry create(int namespace, String name, boolean value) {
        return create(namespace, ConfigEntry.create(name, value));
    }
}
