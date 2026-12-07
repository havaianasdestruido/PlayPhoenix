package com.google.android.music.sync.common;

import android.accounts.Account;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SyncResult;
import android.database.SQLException;
import android.net.TrafficStats;
import android.os.Bundle;
import android.os.Process;
import android.util.EventLog;

/* loaded from: classes2.dex */
public abstract class LoggingThreadedSyncAdapter extends AbstractThreadedSyncAdapter {
    public abstract void onPerformLoggedSync(Account account, Bundle extras, String authority, ContentProviderClient provider, SyncResult syncResult);

    public LoggingThreadedSyncAdapter(Context context, boolean autoInitialize) {
        super(context, autoInitialize);
    }

    @Override // android.content.AbstractThreadedSyncAdapter
    public void onPerformSync(Account account, Bundle extras, String authority, ContentProviderClient provider, SyncResult syncResult) {
        int myUid = Process.myUid();
        long uidTxBytes = TrafficStats.getUidTxBytes(myUid);
        long uidRxBytes = TrafficStats.getUidRxBytes(myUid);
        try {
            onPerformLoggedSync(account, extras, authority, provider, syncResult);
            onLogSyncDetails(TrafficStats.getUidTxBytes(myUid) - uidTxBytes, TrafficStats.getUidRxBytes(myUid) - uidRxBytes, syncResult);
        } catch (SQLException e) {
            try {
                syncResult.stats.numParseExceptions++;
                onLogSyncDetails(TrafficStats.getUidTxBytes(myUid) - uidTxBytes, TrafficStats.getUidRxBytes(myUid) - uidRxBytes, syncResult);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                onLogSyncDetails(TrafficStats.getUidTxBytes(myUid) - uidTxBytes, TrafficStats.getUidRxBytes(myUid) - uidRxBytes, syncResult);
                if (th2 instanceof RuntimeException) { throw (RuntimeException) th2; } if (th2 instanceof Error) { throw (Error) th2; } throw new RuntimeException(th2);
            }
        } catch (Throwable th) {
            Throwable th22 = th;
            onLogSyncDetails(TrafficStats.getUidTxBytes(myUid) - uidTxBytes, TrafficStats.getUidRxBytes(myUid) - uidRxBytes, syncResult);
            if (th22 instanceof RuntimeException) { throw (RuntimeException) th22; } if (th22 instanceof Error) { throw (Error) th22; } throw new RuntimeException(th22);
        }
    }

    protected void onLogSyncDetails(long bytesSent, long bytesReceived, SyncResult result) {
        EventLog.writeEvent(203001, "Sync", Long.valueOf(bytesSent), Long.valueOf(bytesReceived), "");
    }
}
