package com.google.android.gms.common.stats;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class zza {
    private static final Object zzaSe = new Object();
    private static zza zzaUc;
    private final List<String> zzaUd = Collections.EMPTY_LIST;
    private final List<String> zzaUe = Collections.EMPTY_LIST;
    private final List<String> zzaUf = Collections.EMPTY_LIST;
    private final List<String> zzaUg = Collections.EMPTY_LIST;

    private zza() {
    }

    public static zza zzAu() {
        synchronized (zzaSe) {
            if (zzaUc == null) {
                zzaUc = new zza();
            }
        }
        return zzaUc;
    }

    private boolean zzc(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            return false;
        }
        return com.google.android.gms.common.util.zzd.zzG(context, component.getPackageName());
    }

    public void zza(Context context, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }

    public void zza(Context context, ServiceConnection serviceConnection, String str, Intent intent) {
    }

    public boolean zza(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return zza(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    public boolean zza(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        if (zzc(context, intent)) {
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
            return false;
        }
        return context.bindService(intent, serviceConnection, i);
    }

    public void zzb(Context context, ServiceConnection serviceConnection) {
    }
}
