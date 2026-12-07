package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Random;

/* loaded from: classes.dex */
public class ContainerRefreshPolicy {
    private final Context mContext;
    private final Random zzAp;
    private final String zzcaG;

    public ContainerRefreshPolicy(Context context, String str) {
        this(context, str, new Random());
    }

    ContainerRefreshPolicy(Context context, String str, Random random) {
        this.mContext = (Context) com.google.android.gms.common.internal.zzac.zzC(context);
        this.zzcaG = (String) com.google.android.gms.common.internal.zzac.zzC(str);
        this.zzAp = random;
    }

    private SharedPreferences zzXr() {
        Context context = this.mContext;
        String valueOf = String.valueOf("_gtmContainerRefreshPolicy_");
        String valueOf2 = String.valueOf(this.zzcaG);
        return context.getSharedPreferences(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), 0);
    }

    private long zzm(long j, long j2) {
        SharedPreferences zzXr = zzXr();
        long max = Math.max(0L, zzXr.getLong("FORBIDDEN_COUNT", 0L));
        return (long) (this.zzAp.nextFloat() * ((float) (j + (long) ((((float) max) / ((float) ((max + Math.max(0L, zzXr.getLong("SUCCESSFUL_COUNT", 0L))) + 1))) * ((float) (j2 - j))))));
    }

    public long getRefreshPeriodMilliseconds() {
        return zzm(7200000L, 259200000L) + 43200000;
    }

    public long getRetryPeriodMilliseconds() {
        return zzm(600000L, 86400000L) + 3600000;
    }

    public void reportContainerForbiddenError() {
        SharedPreferences zzXr = zzXr();
        long j = zzXr.getLong("FORBIDDEN_COUNT", 0L);
        long j2 = zzXr.getLong("SUCCESSFUL_COUNT", 0L);
        SharedPreferences.Editor edit = zzXr.edit();
        long min = j == 0 ? 3L : Math.min(10L, j + 1);
        long max = Math.max(0L, Math.min(j2, 10 - min));
        edit.putLong("FORBIDDEN_COUNT", min);
        edit.putLong("SUCCESSFUL_COUNT", max);
        zzcr.zza(edit);
    }

    public void reportContainerSuccessfulLoad() {
        SharedPreferences zzXr = zzXr();
        long j = zzXr.getLong("SUCCESSFUL_COUNT", 0L);
        long j2 = zzXr.getLong("FORBIDDEN_COUNT", 0L);
        long min = Math.min(10L, j + 1);
        long max = Math.max(0L, Math.min(j2, 10 - min));
        SharedPreferences.Editor edit = zzXr.edit();
        edit.putLong("SUCCESSFUL_COUNT", min);
        edit.putLong("FORBIDDEN_COUNT", max);
        zzcr.zza(edit);
    }
}
