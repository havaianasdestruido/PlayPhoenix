package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* loaded from: classes.dex */
public abstract class zzn {
    private static final Object zzaSe = new Object();
    private static zzn zzaSf;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class zza {
        private final String mAction;
        private final String zzaSg;
        private final ComponentName zzauU;

        public zza(ComponentName componentName) {
            this.mAction = null;
            this.zzaSg = null;
            this.zzauU = (ComponentName) zzac.zzC(componentName);
        }

        public zza(String str, String str2) {
            this.mAction = zzac.zzdc(str);
            this.zzaSg = zzac.zzdc(str2);
            this.zzauU = null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                return zzaa.equal(this.mAction, zzaVar.mAction) && zzaa.equal(this.zzauU, zzaVar.zzauU);
            }
            return false;
        }

        public ComponentName getComponentName() {
            return this.zzauU;
        }

        public String getPackage() {
            return this.zzaSg;
        }

        public int hashCode() {
            return zzaa.hashCode(this.mAction, this.zzauU);
        }

        public String toString() {
            String str = this.mAction;
            return str == null ? this.zzauU.flattenToString() : str;
        }

        public Intent zzzT() {
            return this.mAction != null ? new Intent(this.mAction).setPackage(this.zzaSg) : new Intent().setComponent(this.zzauU);
        }
    }

    public static zzn zzbb(Context context) {
        synchronized (zzaSe) {
            if (zzaSf == null) {
                zzaSf = new zzo(context.getApplicationContext());
            }
        }
        return zzaSf;
    }

    public boolean zza(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return zza(new zza(componentName), serviceConnection, str);
    }

    protected abstract boolean zza(zza zzaVar, ServiceConnection serviceConnection, String str);

    public boolean zza(String str, String str2, ServiceConnection serviceConnection, String str3) {
        return zza(new zza(str, str2), serviceConnection, str3);
    }

    public void zzb(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        zzb(new zza(componentName), serviceConnection, str);
    }

    protected abstract void zzb(zza zzaVar, ServiceConnection serviceConnection, String str);

    public void zzb(String str, String str2, ServiceConnection serviceConnection, String str3) {
        zzb(new zza(str, str2), serviceConnection, str3);
    }
}
