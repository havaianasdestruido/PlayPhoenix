package com.google.android.wearable.datatransfer.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.support.v4.app.NotificationCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class DataSyncAlarmSchedulerImpl implements DataSyncAlarmScheduler {
    private final Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataSyncAlarmSchedulerImpl(Context context) {
        this.mContext = (Context) Preconditions.checkNotNull(context, "context");
    }

    @Override // com.google.android.wearable.datatransfer.internal.DataSyncAlarmScheduler
    public void setAlarm(long triggerAtMillis) {
        ((AlarmManager) this.mContext.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(0, triggerAtMillis, PendingIntent.getService(this.mContext, 1, DataSyncServiceHelper.getStartIntent(this.mContext), 0));
    }

    @Override // com.google.android.wearable.datatransfer.internal.DataSyncAlarmScheduler
    public void removeAlarm() {
        ((AlarmManager) this.mContext.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getService(this.mContext, 1, DataSyncServiceHelper.getStartIntent(this.mContext), 0));
    }
}
