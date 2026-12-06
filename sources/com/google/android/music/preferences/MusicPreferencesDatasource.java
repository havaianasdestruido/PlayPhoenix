package com.google.android.music.preferences;

import android.content.SharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface MusicPreferencesDatasource {
    void bindToPreferenceService();

    Map<String, Object> getAllPreferences();

    boolean getBooleanPreference(String key, boolean defValue);

    int getIntPreference(String key, int defValue);

    long getLongPreference(String key, long defValue);

    String getStringPreference(String key, String defValue);

    void notifyPreferenceChangeListeners(String key);

    void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener l);

    void resetCacheFromDatasource();

    void runSavedServiceTasks();

    void runWithPreferenceService(Runnable task);

    ListenableFuture<Void> setPreference(String key, Object value);

    ListenableFuture<Void> setPreferenceWithExtraTask(String key, Object value, Runnable extraTask);

    ListenableFuture<List<Void>> setPreferences(Map<String, Object> prefs);

    void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener l);

    boolean waitForServiceConnection();
}
