package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.wearable.internal.zzbw;
import com.google.android.gms.wearable.internal.zzcu;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbx<T> {
    private final Map<T, zzcw<T>> zzavB = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zza<T> extends zzcu.zzb<Status> {
        private WeakReference<Map<T, zzcw<T>>> ei;
        private WeakReference<T> ej;

        zza(Map<T, zzcw<T>> map, T t, zzyr.zzb<Status> zzbVar) {
            super(zzbVar);
            this.ei = new WeakReference<>(map);
            this.ej = new WeakReference<>(t);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzbu
        public void zzc(Status status) {
            Map<T, zzcw<T>> map = this.ei.get();
            T t = this.ej.get();
            if (!status.getStatus().isSuccess() && map != null && t != null) {
                synchronized (map) {
                    zzcw<T> remove = map.remove(t);
                    if (remove != null) {
                        remove.clear();
                    }
                }
            }
            zzak(status);
        }
    }

    public void zza(zzcv zzcvVar, zzyr.zzb<Status> zzbVar, T t, zzcw<T> zzcwVar) throws RemoteException {
        synchronized (this.zzavB) {
            if (this.zzavB.get(t) != null) {
                zzbVar.setResult(new Status(4001));
                return;
            }
            this.zzavB.put(t, zzcwVar);
            try {
                ((zzbw) zzcvVar.zzzw()).zza(new zza(this.zzavB, t, zzbVar), new zzc(zzcwVar));
            } catch (RemoteException e) {
                this.zzavB.remove(t);
                throw e;
            }
        }
    }

    public void zzjz(IBinder iBinder) {
        synchronized (this.zzavB) {
            zzbw zzjy = zzbw.zza.zzjy(iBinder);
            zzcu.zzt zztVar = new zzcu.zzt();
            for (Map.Entry<T, zzcw<T>> entry : this.zzavB.entrySet()) {
                zzcw<T> value = entry.getValue();
                try {
                    zzjy.zza(zztVar, new zzc(value));
                    if (Log.isLoggable("WearableClient", 2)) {
                        String valueOf = String.valueOf(entry.getKey());
                        String valueOf2 = String.valueOf(value);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27 + String.valueOf(valueOf2).length());
                        sb.append("onPostInitHandler: added: ");
                        sb.append(valueOf);
                        sb.append("/");
                        sb.append(valueOf2);
                        Log.d("WearableClient", sb.toString());
                    }
                } catch (RemoteException e) {
                    String valueOf3 = String.valueOf(entry.getKey());
                    String valueOf4 = String.valueOf(value);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 32 + String.valueOf(valueOf4).length());
                    sb2.append("onPostInitHandler: Didn't add: ");
                    sb2.append(valueOf3);
                    sb2.append("/");
                    sb2.append(valueOf4);
                    Log.d("WearableClient", sb2.toString());
                }
            }
        }
    }
}
