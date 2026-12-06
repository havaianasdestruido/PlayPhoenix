package com.google.android.music.config;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.util.Log;
import com.google.android.music.config.framework.ConfigEntry;
import com.google.android.music.config.provider.ConfigContentProviderMutation;
import com.google.android.music.config.provider.NamespacedConfigEntry;
import com.google.android.music.config.provider.NamespacedConfigEntryMapper;
import com.google.android.music.provider.columns.ConfigColumns;
import com.google.android.music.store.ConfigContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Optional;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class ConfigManager {
    private static final String[] FULL_CONFIG_PROJECTION = (String[]) ConfigColumns.FULL_PROJECTION.toArray(new String[0]);
    private ContentResolver mContentResolver;
    private Context mContext;
    private ListeningExecutorService mExecutorService;
    private Map<String, ConfigEntry> mCache = new HashMap();
    private long mCacheVersion = 0;
    private final List<Listener> mListenerList = new ArrayList();
    private final Object mLock = new Object();
    private BroadcastReceiver mConfigContentProviderMutationBroadcastReceiver = new BroadcastReceiver() { // from class: com.google.android.music.config.ConfigManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConfigManager.this.processConfigContentProviderMutation(ConfigContentProviderMutation.fromIntent(intent));
        }
    };

    /* loaded from: classes.dex */
    public interface Listener {
        void onDelete(int namespace, String name);

        void onDeleteAll(int namespace);

        void onSet(int namespace, String name);

        void onSync(int namespace);
    }

    /* loaded from: classes.dex */
    public interface OperationCallback {
        void onCompleted();
    }

    public ConfigManager(Context context, ContentResolver contentResolver, ExecutorService executorService) {
        this.mContext = context;
        this.mContentResolver = contentResolver;
        this.mExecutorService = MoreExecutors.listeningDecorator(executorService);
        this.mContext.registerReceiver(this.mConfigContentProviderMutationBroadcastReceiver, new IntentFilter("com.google.android.music.CONFIG_CONTENT_PROVIDER_MUTATION"));
    }

    public void addListener(Listener listener) {
        synchronized (this.mListenerList) {
            this.mListenerList.add(listener);
        }
    }

    public void removeListener(Listener listener) {
        synchronized (this.mListenerList) {
            this.mListenerList.remove(listener);
        }
    }

    private ConfigEntry getRawValue(int namespace, String name) {
        String cacheKey = getCacheKey(namespace, name);
        synchronized (this.mLock) {
            long j = this.mCacheVersion;
            if (this.mCache.containsKey(cacheKey)) {
                return this.mCache.get(cacheKey);
            }
            Cursor query = this.mContentResolver.query(ConfigContent.getUriForKey(namespace, name), FULL_CONFIG_PROJECTION, null, null, null);
            ConfigEntry configEntry = null;
            if (query == null) {
                return null;
            }
            ColumnIndexableCursor newCursor = ColumnIndexableCursor.newCursor(query);
            try {
                if (newCursor.moveToFirst()) {
                    configEntry = NamespacedConfigEntryMapper.fromCursor(newCursor).configEntry();
                }
                synchronized (this.mLock) {
                    if (j == this.mCacheVersion) {
                        this.mCache.put(cacheKey, configEntry);
                    }
                }
                return configEntry;
            } finally {
                IOUtils.safeClose(newCursor);
            }
        }
    }

    public boolean getBoolean(int namespace, String name, boolean defaultValue) {
        ConfigEntry rawValue = getRawValue(namespace, name);
        if (rawValue != null && rawValue.dataType() == 3) {
            return rawValue.booleanValue();
        }
        if (rawValue != null) {
            int dataType = rawValue.dataType();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 57);
            sb.append("Stored value for ");
            sb.append(name);
            sb.append(" was of the wrong data type: ");
            sb.append(dataType);
            throw new ClassCastException(sb.toString());
        }
        return defaultValue;
    }

    public int getInt(int namespace, String name, int defaultValue) {
        ConfigEntry rawValue = getRawValue(namespace, name);
        if (rawValue != null && rawValue.dataType() == 1) {
            return rawValue.integerValue();
        }
        if (rawValue != null) {
            int dataType = rawValue.dataType();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 57);
            sb.append("Stored value for ");
            sb.append(name);
            sb.append(" was of the wrong data type: ");
            sb.append(dataType);
            throw new ClassCastException(sb.toString());
        }
        return defaultValue;
    }

    public long getLong(int namespace, String name, long defaultValue) {
        ConfigEntry rawValue = getRawValue(namespace, name);
        if (rawValue != null && rawValue.dataType() == 2) {
            return rawValue.longValue();
        }
        if (rawValue != null) {
            int dataType = rawValue.dataType();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 57);
            sb.append("Stored value for ");
            sb.append(name);
            sb.append(" was of the wrong data type: ");
            sb.append(dataType);
            throw new ClassCastException(sb.toString());
        }
        return defaultValue;
    }

    public String getString(int namespace, String name, String defaultValue) {
        ConfigEntry rawValue = getRawValue(namespace, name);
        if (rawValue != null && rawValue.dataType() == 0) {
            return rawValue.stringValue();
        }
        if (rawValue != null) {
            int dataType = rawValue.dataType();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 57);
            sb.append("Stored value for ");
            sb.append(name);
            sb.append(" was of the wrong data type: ");
            sb.append(dataType);
            throw new ClassCastException(sb.toString());
        }
        return defaultValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRaw(NamespacedConfigEntry namespacedConfigEntry) {
        maybeWriteToCache(namespacedConfigEntry);
        this.mContentResolver.insert(ConfigContent.getUriForAllKeysInNamespace(namespacedConfigEntry.namespace()), NamespacedConfigEntryMapper.toContentValues(namespacedConfigEntry));
    }

    private ListenableFuture<Void> setRawAsync(final NamespacedConfigEntry namespacedConfigEntry, final Optional<OperationCallback> operationCallback) {
        maybeWriteToCache(namespacedConfigEntry);
        return this.mExecutorService.submit((Callable) new Callable<Void>() { // from class: com.google.android.music.config.ConfigManager.2
            @Override // java.util.concurrent.Callable
            public Void call() {
                ConfigManager.this.setRaw(namespacedConfigEntry);
                if (operationCallback.isPresent()) {
                    ((OperationCallback) operationCallback.get()).onCompleted();
                    return null;
                }
                return null;
            }
        });
    }

    public void set(int namespace, String name, String value) {
        setRaw(NamespacedConfigEntry.create(namespace, name, value));
    }

    public Map<String, Object> getAllPreferencesInNamespace(int namespace) {
        Cursor query = this.mContentResolver.query(ConfigContent.getUriForAllKeysInNamespace(namespace), FULL_CONFIG_PROJECTION, null, null, null);
        HashMap hashMap = new HashMap();
        if (query == null) {
            return hashMap;
        }
        ColumnIndexableCursor newCursor = ColumnIndexableCursor.newCursor(query);
        while (newCursor.moveToNext()) {
            try {
                ConfigEntry configEntry = NamespacedConfigEntryMapper.fromCursor(newCursor).configEntry();
                int dataType = configEntry.dataType();
                if (dataType == 0) {
                    hashMap.put(configEntry.name(), configEntry.stringValue());
                } else if (dataType == 1) {
                    hashMap.put(configEntry.name(), Integer.valueOf(configEntry.integerValue()));
                } else if (dataType == 2) {
                    hashMap.put(configEntry.name(), Long.valueOf(configEntry.longValue()));
                } else if (dataType == 3) {
                    hashMap.put(configEntry.name(), Boolean.valueOf(configEntry.booleanValue()));
                } else {
                    int dataType2 = configEntry.dataType();
                    StringBuilder sb = new StringBuilder(40);
                    sb.append("Unsupported config data type ");
                    sb.append(dataType2);
                    Log.i("ConfigContentManager", sb.toString());
                }
            } finally {
                IOUtils.safeClose(newCursor);
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processConfigContentProviderMutation(ConfigContentProviderMutation mutation) {
        invalidateCache(mutation);
        notifyListeners(mutation);
    }

    private void invalidateCache(ConfigContentProviderMutation mutation) {
        synchronized (this.mLock) {
            this.mCacheVersion++;
            if (mutation.getName() != null) {
                this.mCache.remove(getCacheKey(mutation.getNamespace(), mutation.getName()));
            } else {
                String cacheKeyPrefixForNamespace = getCacheKeyPrefixForNamespace(mutation.getNamespace());
                Iterator<Map.Entry<String, ConfigEntry>> it = this.mCache.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getKey().startsWith(cacheKeyPrefixForNamespace)) {
                        it.remove();
                    }
                }
            }
        }
    }

    private void notifyListeners(ConfigContentProviderMutation mutation) {
        synchronized (this.mListenerList) {
            for (Listener listener : this.mListenerList) {
                if (mutation.getMutationType() == 0 && mutation.getName() != null) {
                    listener.onSet(mutation.getNamespace(), mutation.getName());
                } else if (mutation.getMutationType() == 1) {
                    if (mutation.getName() != null) {
                        listener.onDelete(mutation.getNamespace(), mutation.getName());
                    } else {
                        listener.onDeleteAll(mutation.getNamespace());
                    }
                } else if (mutation.getMutationType() == 2) {
                    listener.onSync(mutation.getNamespace());
                } else {
                    String valueOf = String.valueOf(mutation);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 43);
                    sb.append("Unsupported ConfigContentProviderMutation: ");
                    sb.append(valueOf);
                    Log.e("ConfigContentManager", sb.toString());
                }
            }
        }
    }

    public ListenableFuture<Void> setAsync(int namespace, String name, boolean value, final Optional<OperationCallback> operationCallback) {
        return setRawAsync(NamespacedConfigEntry.create(namespace, name, value), operationCallback);
    }

    public ListenableFuture<Void> setAsync(int namespace, String name, int value, final Optional<OperationCallback> operationCallback) {
        return setRawAsync(NamespacedConfigEntry.create(namespace, name, value), operationCallback);
    }

    public ListenableFuture<Void> setAsync(int namespace, String name, long value, final Optional<OperationCallback> operationCallback) {
        return setRawAsync(NamespacedConfigEntry.create(namespace, name, value), operationCallback);
    }

    public ListenableFuture<Void> setAsync(int namespace, String name, String value, final Optional<OperationCallback> operationCallback) {
        return setRawAsync(NamespacedConfigEntry.create(namespace, name, value), operationCallback);
    }

    public void delete(int namespace, String name) {
        maybeNullifyInCache(namespace, name);
        this.mContentResolver.delete(ConfigContent.getUriForKey(namespace, name), null, null);
    }

    public ListenableFuture<Void> deleteAsync(final int namespace, final String name, final Optional<OperationCallback> operationCallback) {
        maybeNullifyInCache(namespace, name);
        return this.mExecutorService.submit((Callable) new Callable<Void>() { // from class: com.google.android.music.config.ConfigManager.3
            @Override // java.util.concurrent.Callable
            public Void call() {
                ConfigManager.this.delete(namespace, name);
                if (operationCallback.isPresent()) {
                    ((OperationCallback) operationCallback.get()).onCompleted();
                    return null;
                }
                return null;
            }
        });
    }

    public void deleteAll(int namespace) {
        this.mContentResolver.delete(ConfigContent.getUriForAllKeysInNamespace(namespace), null, null);
    }

    private String getCacheKey(int namespace, String name) {
        return String.format("%d:%s", Integer.valueOf(namespace), name);
    }

    private String getCacheKeyPrefixForNamespace(int namespace) {
        return String.format("%d:", Integer.valueOf(namespace));
    }

    public void clearCache() {
        this.mCache.clear();
    }

    private boolean shouldWriteToCache(int namespace) {
        return namespace == 3 || namespace == 1;
    }

    private void maybeWriteToCache(NamespacedConfigEntry namespacedConfigEntry) {
        if (shouldWriteToCache(namespacedConfigEntry.namespace())) {
            synchronized (this.mLock) {
                ConfigEntry configEntry = namespacedConfigEntry.configEntry();
                this.mCache.put(getCacheKey(namespacedConfigEntry.namespace(), configEntry.name()), configEntry);
                this.mCacheVersion++;
            }
        }
    }

    private void maybeNullifyInCache(int namespace, String name) {
        if (shouldWriteToCache(namespace)) {
            synchronized (this.mLock) {
                this.mCache.put(getCacheKey(namespace, name), null);
                this.mCacheVersion++;
            }
        }
    }
}
