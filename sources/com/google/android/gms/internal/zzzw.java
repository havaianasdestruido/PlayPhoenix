package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public final class zzzw<L> {
    private volatile L mListener;
    private final zza zzaOA;
    private final zzb<L> zzaOB;

    /* loaded from: classes.dex */
    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            com.google.android.gms.common.internal.zzac.zzaw(message.what == 1);
            zzzw.this.zzb((zzc) message.obj);
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb<L> {
        private final L mListener;
        private final String zzaOD;

        zzb(L l, String str) {
            this.mListener = l;
            this.zzaOD = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof zzb) {
                zzb zzbVar = (zzb) obj;
                return this.mListener == zzbVar.mListener && this.zzaOD.equals(zzbVar.zzaOD);
            }
            return false;
        }

        public int hashCode() {
            return (System.identityHashCode(this.mListener) * 31) + this.zzaOD.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public interface zzc<L> {
        void zzw(L l);

        void zzxO();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzzw(Looper looper, L l, String str) {
        this.zzaOA = new zza(looper);
        this.mListener = (L) com.google.android.gms.common.internal.zzac.zzb(l, "Listener must not be null");
        this.zzaOB = new zzb<>(l, com.google.android.gms.common.internal.zzac.zzdc(str));
    }

    public void clear() {
        this.mListener = null;
    }

    public void zza(zzc<? super L> zzcVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzcVar, "Notifier must not be null");
        this.zzaOA.sendMessage(this.zzaOA.obtainMessage(1, zzcVar));
    }

    void zzb(zzc<? super L> zzcVar) {
        Object obj = (L) this.mListener;
        if (obj == null) {
            zzcVar.zzxO();
            return;
        }
        try {
            ((zzc) zzcVar).zzw(obj);
        } catch (RuntimeException e) {
            zzcVar.zzxO();
            throw e;
        }
    }
}
