package com.google.android.music.config.sync;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.BadRequestException;
import com.google.android.music.sync.api.ForbiddenException;
import com.google.android.music.sync.api.MusicApiClient;
import com.google.android.music.sync.api.NotModifiedException;
import com.google.android.music.sync.api.ResourceNotFoundException;
import com.google.android.music.sync.api.ServiceUnavailableException;
import com.google.android.music.sync.common.SyncHttpException;
import com.google.android.music.sync.google.ConfigAlarmBroadcastReceiver;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ConfigSyncHelper {
    private static boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);

    public static SyncConfigResult syncConfig(Context context, MusicApiClient musicApiClient, MusicPreferences preferences, Account account, boolean isManualSync, HashMap<String, Object> protocolState) throws ForbiddenException, BadRequestException, AuthenticatorException, IOException, ServiceUnavailableException, SyncHttpException, NotModifiedException, ResourceNotFoundException {
        return processConfigResult(context, preferences, musicApiClient.getConfig(account, protocolState));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:13:0x0095
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    private static com.google.android.music.config.sync.SyncConfigResult processConfigResult(android.content.Context r29, com.google.android.music.preferences.MusicPreferences r30, com.google.android.music.sync.api.MusicApiClient.GetResult<? extends com.google.android.music.sync.google.model.MusicQueueableSyncEntity> r31) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.config.sync.ConfigSyncHelper.processConfigResult(android.content.Context, com.google.android.music.preferences.MusicPreferences, com.google.android.music.sync.api.MusicApiClient$GetResult):com.google.android.music.config.sync.SyncConfigResult");
    }

    private static boolean resetSync(Context mContext, Account account) {
        boolean resetSyncState = Store.getInstance(mContext).resetSyncState();
        ContentResolver.requestSync(account, "com.google.android.music.MusicContent", new Bundle());
        return resetSyncState;
    }

    private static void scheduleNautilusExpirationSync(Context context, long expirationTime) {
        if (expirationTime > 0) {
            long j = expirationTime + (Gservices.getLong(context.getContentResolver(), MusicGservicesKeys.MUSIC_EXPIRATION_SYNC_ALARM_MINUTES, 60L) * 60 * 1000);
            if (j > System.currentTimeMillis()) {
                Intent intent = new Intent(context, ConfigAlarmBroadcastReceiver.class);
                intent.setAction("com.google.android.music.sync.EXP_ALARM");
                ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, j, PendingIntent.getBroadcast(context, 0, intent, 0));
            }
        }
    }

    private static void scheduleAdditionalSync(Context mContext, long nextConfigSyncDelayInSeconds) {
        if (nextConfigSyncDelayInSeconds <= 0) {
            return;
        }
        if (nextConfigSyncDelayInSeconds > 172800) {
            StringBuilder sb = new StringBuilder(88);
            sb.append("nextConfigSyncDelayInSeconds from server config response too large: ");
            sb.append(nextConfigSyncDelayInSeconds);
            Log.e("ConfigSyncHelper", sb.toString());
            return;
        }
        Intent intent = new Intent(mContext, ConfigAlarmBroadcastReceiver.class);
        intent.setAction("com.google.android.music.sync.SERVER_REQUEST_CONFIG_ALARM");
        ((AlarmManager) mContext.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, System.currentTimeMillis() + (nextConfigSyncDelayInSeconds * 1000), PendingIntent.getBroadcast(mContext, 0, intent, 0));
    }
}
