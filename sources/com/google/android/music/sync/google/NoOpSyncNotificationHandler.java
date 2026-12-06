package com.google.android.music.sync.google;

import android.accounts.Account;
import java.util.Map;

/* loaded from: classes2.dex */
public class NoOpSyncNotificationHandler implements SyncNotificationHandler {
    @Override // com.google.android.music.sync.google.SyncNotificationHandler
    public void showNotifications(Account account, Map<String, Object> protocolState) {
    }
}
