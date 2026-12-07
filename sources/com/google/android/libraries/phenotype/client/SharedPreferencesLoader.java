package com.google.android.libraries.phenotype.client;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v4.util.ArrayMap;
import com.google.android.libraries.directboot.DirectBootUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class SharedPreferencesLoader implements FlagLoader {
    private static final Map<String, SharedPreferencesLoader> loadersByName = new ArrayMap();
    private volatile Map<String, ?> cachedFlags;
    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.OnSharedPreferenceChangeListener changeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.libraries.phenotype.client.SharedPreferencesLoader$$Lambda$0
        private final SharedPreferencesLoader arg$1;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.arg$1 = SharedPreferencesLoader.this;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            this.arg$1.lambda$new$0$SharedPreferencesLoader(sharedPreferences, str);
        }
    };
    private final Object cacheLock = new Object();
    private final List<ConfigurationUpdatedListener> listeners = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$SharedPreferencesLoader(SharedPreferences sharedPreferences, String str) {
        invalidateCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SharedPreferencesLoader getLoader(Context context, String sharedPrefsName) {
        SharedPreferencesLoader sharedPreferencesLoader;
        if (!isSharedPreferencesAccessible(context, sharedPrefsName)) {
            return null;
        }
        synchronized (SharedPreferencesLoader.class) {
            sharedPreferencesLoader = loadersByName.get(sharedPrefsName);
            if (sharedPreferencesLoader == null) {
                sharedPreferencesLoader = new SharedPreferencesLoader(getSharedPreferences(context, sharedPrefsName));
                loadersByName.put(sharedPrefsName, sharedPreferencesLoader);
            }
        }
        return sharedPreferencesLoader;
    }

    private static boolean isSharedPreferencesAccessible(Context context, String sharedPrefsName) {
        if (!DirectBootUtils.supportsDirectBoot() || sharedPrefsName.startsWith("direct_boot:")) {
            return true;
        }
        return DirectBootUtils.isUserUnlocked(context);
    }

    private static SharedPreferences getSharedPreferences(Context context, String sharedPrefsName) {
        if (sharedPrefsName.startsWith("direct_boot:")) {
            if (DirectBootUtils.supportsDirectBoot()) {
                context = context.createDeviceProtectedStorageContext();
            }
            return context.getSharedPreferences(sharedPrefsName.substring("direct_boot:".length()), 0);
        }
        return context.getSharedPreferences(sharedPrefsName, 0);
    }

    private SharedPreferencesLoader(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
        sharedPreferences.registerOnSharedPreferenceChangeListener(this.changeListener);
    }

    @Override // com.google.android.libraries.phenotype.client.FlagLoader
    public Object getFlag(String flagName) {
        Map<String, ?> map = this.cachedFlags;
        if (map == null) {
            synchronized (this.cacheLock) {
                map = this.cachedFlags;
                if (map == null) {
                    map = this.sharedPreferences.getAll();
                    this.cachedFlags = map;
                }
            }
        }
        if (map != null) {
            return map.get(flagName);
        }
        return null;
    }

    private void invalidateCache() {
        synchronized (this.cacheLock) {
            this.cachedFlags = null;
            PhenotypeFlag.invalidateProcessCache();
        }
        notifyConfigurationUpdatedListeners();
    }

    private void notifyConfigurationUpdatedListeners() {
        synchronized (this) {
            for (ConfigurationUpdatedListener configurationUpdatedListener : this.listeners) {
                configurationUpdatedListener.onConfigurationUpdated();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void clearLoaderMap() {
        synchronized (SharedPreferencesLoader.class) {
            for (SharedPreferencesLoader sharedPreferencesLoader : loadersByName.values()) {
                sharedPreferencesLoader.sharedPreferences.unregisterOnSharedPreferenceChangeListener(sharedPreferencesLoader.changeListener);
            }
            loadersByName.clear();
        }
    }
}
