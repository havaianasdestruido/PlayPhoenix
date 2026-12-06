package com.google.apps.tiktok.inject;

import android.content.Context;
import dagger.hilt.internal.GeneratedComponentManager;

/* loaded from: classes.dex */
public final class SingletonEntryPoints {
    public static <T> T getEntryPoint(Context context, Class<T> cls) {
        Context applicationContext = context.getApplicationContext();
        if (!(applicationContext instanceof GeneratedComponentManager)) {
            String valueOf = String.valueOf(applicationContext.getClass());
            throw new IllegalStateException(new StringBuilder(String.valueOf(valueOf).length() + 72).append("Given application context does not implement GeneratedComponentManager: ").append(valueOf).toString());
        }
        try {
            return cls.cast(((GeneratedComponentManager) applicationContext).generatedComponent());
        } catch (ClassCastException e) {
            throw new IllegalStateException("Failed to get an entry point. Did you mark your interface with @SingletonEntryPoint?", e);
        }
    }
}
