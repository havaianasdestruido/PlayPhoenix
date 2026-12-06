package com.google.android.music.sync;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class SyncManager {
    public static void requestSyncConfig(MusicPreferences prefs) {
        Bundle bundle = new Bundle();
        bundle.putString("localRequestFeed", "config");
        bundle.putInt("music_sync_adapter_sync_type", 0);
        requestSync(prefs, bundle);
    }

    public static void requestSyncUserInitiated(MusicPreferences prefs) {
        requestSyncUserInitiated(prefs, new Bundle());
    }

    public static void requestSyncUserInitiatedWithReadStrategy(final MusicPreferences prefs, final String strategy) {
        prefs.setSyncConfigReadStrategy(strategy);
        requestSyncUserInitiated(prefs);
    }

    public static void requestSyncUserInitiatedWithCacheClear(MusicPreferences prefs) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("music_sync_adapter_clear_caches", true);
        requestSyncUserInitiated(prefs, bundle);
    }

    private static void requestSyncUserInitiated(MusicPreferences prefs, Bundle extras) {
        extras.putBoolean("expedited", true);
        extras.putBoolean("force", true);
        extras.putInt("music_sync_adapter_sync_type", 1);
        if (prefs.isNautilusOrWoodstockUser()) {
            ContentResolver.setSyncAutomatically(prefs.getSyncAccount(), "com.google.android.music.MusicContent", true);
        }
        requestSync(prefs, extras);
    }

    public static void requestSyncReactivateDormantUser(MusicPreferences prefs) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expedited", true);
        bundle.putBoolean("force", true);
        bundle.putBoolean("syncUserBecameActive", true);
        bundle.putInt("music_sync_adapter_sync_type", 1);
        requestSync(prefs, bundle);
    }

    public static void requestFullSyncFromScheduledTask(Account account) {
        Bundle bundle = new Bundle();
        bundle.putInt("music_sync_adapter_sync_type", 2);
        ContentResolver.requestSync(account, "com.google.android.music.MusicContent", bundle);
    }

    public static void requestSyncTickleInitiated(Account account, String feed, String jsonStringHint) {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(jsonStringHint)) {
            bundle.putString("hint", jsonStringHint);
        }
        bundle.putString("feed", feed);
        bundle.putInt("music_sync_adapter_sync_type", 3);
        ContentResolver.requestSync(account, "com.google.android.music.MusicContent", bundle);
    }

    public static void onApplicationCreated(MusicPreferences preferences, Context context) {
        long lastConfigSyncTimestampMillis = preferences.getLastConfigSyncTimestampMillis();
        Clock clock = Factory.getClock();
        long millis = TimeUnit.SECONDS.toMillis(Gservices.getLong(context.getContentResolver(), "music_inactive_user_config_sync_threshold_sec", MusicGservicesKeys.DEFAULT_INACTIVE_USER_CONFIG_SYNC_THRESHOLD_SEC));
        long time = clock.nowAsDate().getTime() - lastConfigSyncTimestampMillis;
        if (!preferences.isUserActiveForSync() && !preferences.isNautilusEnabled()) {
            requestSyncReactivateDormantUser(preferences);
        } else if (ConfigUtils.isConfigSyncInactiveUserEnabled() && time > millis) {
            requestSyncConfig(preferences);
        }
        preferences.setUserActiveForSyncTimestamp();
    }

    public static void onPackageReplaced(MusicPreferences prefs) {
        requestSyncConfig(prefs);
    }

    private static void requestSync(MusicPreferences prefs, Bundle extras) {
        Account syncAccount = prefs.getSyncAccount();
        if (syncAccount != null && ContentResolver.getIsSyncable(syncAccount, "com.google.android.music.MusicContent") > 0) {
            ContentResolver.requestSync(syncAccount, "com.google.android.music.MusicContent", extras);
        }
    }
}
