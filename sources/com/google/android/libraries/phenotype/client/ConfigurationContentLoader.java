package com.google.android.libraries.phenotype.client;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.libraries.phenotype.client.FlagLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ConfigurationContentLoader implements FlagLoader {
    private volatile Map<String, String> cachedFlags;
    private final ContentResolver resolver;
    private final Uri uri;
    private static final Map<Uri, ConfigurationContentLoader> loadersByUri = new ArrayMap();
    public static final String[] COLUMNS = {"key", "value"};
    private final ContentObserver observer = new ContentObserver(null) { // from class: com.google.android.libraries.phenotype.client.ConfigurationContentLoader.1
        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            ConfigurationContentLoader.this.invalidateCache();
        }
    };
    private final Object cacheLock = new Object();
    private final List<ConfigurationUpdatedListener> listeners = new ArrayList();

    private ConfigurationContentLoader(ContentResolver resolver, Uri uri) {
        this.resolver = resolver;
        this.uri = uri;
        resolver.registerContentObserver(uri, false, this.observer);
    }

    public static ConfigurationContentLoader getLoader(ContentResolver resolver, Uri uri) {
        ConfigurationContentLoader configurationContentLoader;
        synchronized (ConfigurationContentLoader.class) {
            configurationContentLoader = loadersByUri.get(uri);
            if (configurationContentLoader == null) {
                try {
                    ConfigurationContentLoader configurationContentLoader2 = new ConfigurationContentLoader(resolver, uri);
                    try {
                        loadersByUri.put(uri, configurationContentLoader2);
                        configurationContentLoader = configurationContentLoader2;
                    } catch (SecurityException e) {
                        configurationContentLoader = configurationContentLoader2;
                    }
                } catch (SecurityException e2) {
                }
            }
        }
        return configurationContentLoader;
    }

    public Map<String, String> getFlags() {
        Map<String, String> map = this.cachedFlags;
        if (map == null) {
            synchronized (this.cacheLock) {
                map = this.cachedFlags;
                if (map == null) {
                    map = readFlagsFromContentProvider();
                    this.cachedFlags = map;
                }
            }
        }
        return map != null ? map : Collections.emptyMap();
    }

    @Override // com.google.android.libraries.phenotype.client.FlagLoader
    public String getFlag(String flagName) {
        return getFlags().get(flagName);
    }

    public void invalidateCache() {
        synchronized (this.cacheLock) {
            this.cachedFlags = null;
            PhenotypeFlag.invalidateProcessCache();
        }
        notifyConfigurationUpdatedListeners();
    }

    private Map<String, String> readFlagsFromContentProvider() {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                return (Map) FlagLoader$$CC.executeBinderAware$$STATIC$$(new FlagLoader.BinderAwareFunction() { // from class: com.google.android.libraries.phenotype.client.ConfigurationContentLoader$$Lambda$0
                    private final ConfigurationContentLoader arg$1;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.arg$1 = ConfigurationContentLoader.this;
                    }

                    @Override // com.google.android.libraries.phenotype.client.FlagLoader.BinderAwareFunction
                    public Object execute() {
                        return this.arg$1.lambda$readFlagsFromContentProvider$0$ConfigurationContentLoader();
                    }
                });
            } catch (SQLiteException | IllegalStateException | SecurityException e) {
                Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                return null;
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Map lambda$readFlagsFromContentProvider$0$ConfigurationContentLoader() {
        Map hashMap;
        Cursor query = this.resolver.query(this.uri, COLUMNS, null, null, null);
        if (query == null) {
            return Collections.emptyMap();
        }
        try {
            int count = query.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            if (count <= 256) {
                hashMap = new ArrayMap(count);
            } else {
                hashMap = new HashMap(count, 1.0f);
            }
            while (query.moveToNext()) {
                hashMap.put(query.getString(0), query.getString(1));
            }
            return hashMap;
        } finally {
            query.close();
        }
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
        synchronized (ConfigurationContentLoader.class) {
            for (ConfigurationContentLoader configurationContentLoader : loadersByUri.values()) {
                configurationContentLoader.resolver.unregisterContentObserver(configurationContentLoader.observer);
            }
            loadersByUri.clear();
        }
    }
}
