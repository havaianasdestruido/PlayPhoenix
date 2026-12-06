package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzaj;
import com.google.android.gms.tagmanager.ContainerHolderLoader;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzci implements ContainerHolderLoader.zze {
    private boolean mClosed;
    private final Context mContext;
    private final String zzcaG;
    private String zzctz;
    private zzbe<zzaj.zzj> zzcvF;
    private CtfeHost zzcvG;
    private final ScheduledExecutorService zzcvI;
    private final zza zzcvJ;
    private ScheduledFuture<?> zzcvK;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zza {
        zzch zza(CtfeHost ctfeHost);
    }

    /* loaded from: classes.dex */
    interface zzb {
        ScheduledExecutorService zzYg();
    }

    public zzci(Context context, String str, CtfeHost ctfeHost) {
        this(context, str, ctfeHost, null, null);
    }

    zzci(Context context, String str, CtfeHost ctfeHost, zzb zzbVar, zza zzaVar) {
        this.zzcvG = ctfeHost;
        this.mContext = context;
        this.zzcaG = str;
        this.zzcvI = (zzbVar == null ? new zzb(this) { // from class: com.google.android.gms.tagmanager.zzci.1
            @Override // com.google.android.gms.tagmanager.zzci.zzb
            public ScheduledExecutorService zzYg() {
                return Executors.newSingleThreadScheduledExecutor();
            }
        } : zzbVar).zzYg();
        if (zzaVar == null) {
            this.zzcvJ = new zza() { // from class: com.google.android.gms.tagmanager.zzci.2
                @Override // com.google.android.gms.tagmanager.zzci.zza
                public zzch zza(CtfeHost ctfeHost2) {
                    return new zzch(zzci.this.mContext, zzci.this.zzcaG, ctfeHost2);
                }
            };
        } else {
            this.zzcvJ = zzaVar;
        }
    }

    private synchronized void zzYf() {
        if (this.mClosed) {
            throw new IllegalStateException("called method after closed");
        }
    }

    private zzch zzjU(String str) {
        zzch zza2 = this.zzcvJ.zza(this.zzcvG);
        zza2.zza(this.zzcvF);
        zza2.zzjG(this.zzctz);
        zza2.zzjT(str);
        return zza2;
    }

    @Override // com.google.android.gms.common.api.Releasable
    public synchronized void release() {
        zzYf();
        if (this.zzcvK != null) {
            this.zzcvK.cancel(false);
        }
        this.zzcvI.shutdown();
        this.mClosed = true;
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolderLoader.zze
    public synchronized void zza(zzbe<zzaj.zzj> zzbeVar) {
        zzYf();
        this.zzcvF = zzbeVar;
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolderLoader.zze
    public synchronized void zzf(long j, String str) {
        String str2 = this.zzcaG;
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 55);
        sb.append("loadAfterDelay: containerId=");
        sb.append(str2);
        sb.append(" delay=");
        sb.append(j);
        Log.v(sb.toString());
        zzYf();
        if (this.zzcvF == null) {
            throw new IllegalStateException("callback must be set before loadAfterDelay() is called.");
        }
        if (this.zzcvK != null) {
            this.zzcvK.cancel(false);
        }
        this.zzcvK = this.zzcvI.schedule(zzjU(str), j, TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.tagmanager.ContainerHolderLoader.zze
    public synchronized void zzjG(String str) {
        zzYf();
        this.zzctz = str;
    }
}
