package com.google.android.music.preferences;

import android.content.SharedPreferences;
import com.google.android.music.config.ConfigManager;
import com.google.common.base.Optional;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class MusicPreferencesConfigManagerDatasource implements MusicPreferencesDatasource {
    private ConfigManager mConfigManager;
    private final List<SharedPreferences.OnSharedPreferenceChangeListener> mPreferenceChangeListeners = Lists.newLinkedList();
    private ConfigManager.Listener mConfigManagerListener = new ConfigManager.Listener() { // from class: com.google.android.music.preferences.MusicPreferencesConfigManagerDatasource.1
        private void maybeNotify(int type, String name) {
            if (type == 1) {
                MusicPreferencesConfigManagerDatasource.this.notifyPreferenceChangeListeners(name);
            }
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onSet(int namespace, String name) {
            maybeNotify(namespace, name);
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onDelete(int namespace, String name) {
            maybeNotify(namespace, name);
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onDeleteAll(int namespace) {
            maybeNotify(namespace, null);
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onSync(int namespace) {
            maybeNotify(namespace, null);
        }
    };

    public MusicPreferencesConfigManagerDatasource(ConfigManager configManager) {
        this.mConfigManager = configManager;
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public void bindToPreferenceService() {
        this.mConfigManager.addListener(this.mConfigManagerListener);
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public void notifyPreferenceChangeListeners(String key) {
        synchronized (this.mPreferenceChangeListeners) {
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.mPreferenceChangeListeners) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(null, key);
            }
        }
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public void runWithPreferenceService(Runnable task) {
        task.run();
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public void runSavedServiceTasks() {
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public boolean waitForServiceConnection() {
        return true;
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public boolean getBooleanPreference(String key, boolean defValue) {
        return this.mConfigManager.getBoolean(1, key, defValue);
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public String getStringPreference(String key, String defValue) {
        return this.mConfigManager.getString(1, key, defValue);
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public long getLongPreference(String key, long defValue) {
        return this.mConfigManager.getLong(1, key, defValue);
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public int getIntPreference(String key, int defValue) {
        return this.mConfigManager.getInt(1, key, defValue);
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public ListenableFuture<Void> setPreference(String key, Object value) {
        return setPreferenceWithExtraTask(key, value, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public ListenableFuture<Void> setPreferenceWithExtraTask(String key, Object value, final Runnable extraTask) {
        Optional optional;
        Optional absent = Optional.absent();
        if (extraTask == null) {
            optional = absent;
        } else {
            optional = Optional.of(new ConfigManager.OperationCallback(this) { // from class: com.google.android.music.preferences.MusicPreferencesConfigManagerDatasource.2
                @Override // com.google.android.music.config.ConfigManager.OperationCallback
                public void onCompleted() {
                    extraTask.run();
                }
            });
        }
        if (value == null) {
            return this.mConfigManager.deleteAsync(1, key, optional);
        }
        if (value instanceof Boolean) {
            return this.mConfigManager.setAsync(1, key, ((Boolean) value).booleanValue(), optional);
        }
        if (value instanceof Integer) {
            return this.mConfigManager.setAsync(1, key, ((Integer) value).intValue(), (Optional<ConfigManager.OperationCallback>) optional);
        }
        if (value instanceof Long) {
            return this.mConfigManager.setAsync(1, key, ((Long) value).longValue(), optional);
        }
        if (value instanceof String) {
            return this.mConfigManager.setAsync(1, key, (String) value, optional);
        }
        String valueOf = String.valueOf(value);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
        sb.append("Unsupported preferences value: ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public Map<String, Object> getAllPreferences() {
        return this.mConfigManager.getAllPreferencesInNamespace(1);
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public ListenableFuture<List<Void>> setPreferences(Map<String, Object> prefs) {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<String, Object> entry : prefs.entrySet()) {
            linkedList.addLast(setPreferenceWithExtraTask(entry.getKey(), entry.getValue(), null));
        }
        return Futures.allAsList(linkedList);
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public void resetCacheFromDatasource() {
        this.mConfigManager.clearCache();
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener l) {
        synchronized (this.mPreferenceChangeListeners) {
            this.mPreferenceChangeListeners.add(l);
        }
    }

    @Override // com.google.android.music.preferences.MusicPreferencesDatasource
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener l) {
        synchronized (this.mPreferenceChangeListeners) {
            this.mPreferenceChangeListeners.remove(l);
        }
    }
}
