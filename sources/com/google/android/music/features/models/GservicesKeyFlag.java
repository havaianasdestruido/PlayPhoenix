package com.google.android.music.features.models;

import android.content.Context;
import com.google.android.gsf.Gservices;

/* loaded from: classes2.dex */
public abstract class GservicesKeyFlag {
    public abstract boolean defaultValue();

    public abstract String name();

    public static GservicesKeyFlag newFlag(String name, boolean defaultValue) {
        return new AutoValue_GservicesKeyFlag(name, defaultValue);
    }

    public boolean isEnabled(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), name(), defaultValue());
    }
}
