package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

@zzlz
/* loaded from: classes.dex */
public class zzox {
    private boolean zzTL;
    private final LinkedList<zza> zzVV;
    private final String zzVW;
    private final String zzVX;
    private long zzVY;
    private long zzVZ;
    private long zzWa;
    private long zzWb;
    private long zzWc;
    private long zzWd;
    private final Object zzrU;
    private final zzoz zzvf;

    /* JADX INFO: Access modifiers changed from: private */
    @zzlz
    /* loaded from: classes.dex */
    public static final class zza {
        private long zzWe = -1;
        private long zzWf = -1;

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong("topen", this.zzWe);
            bundle.putLong("tclose", this.zzWf);
            return bundle;
        }

        public long zzke() {
            return this.zzWf;
        }

        public void zzkf() {
            this.zzWf = SystemClock.elapsedRealtime();
        }

        public void zzkg() {
            this.zzWe = SystemClock.elapsedRealtime();
        }
    }

    public zzox(zzoz zzozVar, String str, String str2) {
        this.zzrU = new Object();
        this.zzVY = -1L;
        this.zzVZ = -1L;
        this.zzTL = false;
        this.zzWa = -1L;
        this.zzWb = 0L;
        this.zzWc = -1L;
        this.zzWd = -1L;
        this.zzvf = zzozVar;
        this.zzVW = str;
        this.zzVX = str2;
        this.zzVV = new LinkedList<>();
    }

    public zzox(String str, String str2) {
        this(com.google.android.gms.ads.internal.zzw.zzdb(), str, str2);
    }

    public Bundle toBundle() {
        Bundle bundle;
        synchronized (this.zzrU) {
            bundle = new Bundle();
            bundle.putString("seq_num", this.zzVW);
            bundle.putString("slotid", this.zzVX);
            bundle.putBoolean("ismediation", this.zzTL);
            bundle.putLong("treq", this.zzWc);
            bundle.putLong("tresponse", this.zzWd);
            bundle.putLong("timp", this.zzVZ);
            bundle.putLong("tload", this.zzWa);
            bundle.putLong("pcc", this.zzWb);
            bundle.putLong("tfetch", this.zzVY);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator<zza> it = this.zzVV.iterator();
            while (it.hasNext()) {
                ((ArrayList) arrayList).add(it.next().toBundle());
            }
            bundle.putParcelableArrayList("tclick", arrayList);
        }
        return bundle;
    }

    public void zzD(boolean z) {
        synchronized (this.zzrU) {
            if (this.zzWd != -1) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.zzWa = elapsedRealtime;
                if (!z) {
                    this.zzVZ = elapsedRealtime;
                    this.zzvf.zza(this);
                }
            }
        }
    }

    public void zzE(boolean z) {
        synchronized (this.zzrU) {
            if (this.zzWd != -1) {
                this.zzTL = z;
                this.zzvf.zza(this);
            }
        }
    }

    public void zzkb() {
        synchronized (this.zzrU) {
            if (this.zzWd != -1 && this.zzVZ == -1) {
                this.zzVZ = SystemClock.elapsedRealtime();
                this.zzvf.zza(this);
            }
            this.zzvf.zzko().zzkb();
        }
    }

    public void zzkc() {
        synchronized (this.zzrU) {
            if (this.zzWd != -1) {
                zza zzaVar = new zza();
                zzaVar.zzkg();
                this.zzVV.add(zzaVar);
                this.zzWb++;
                this.zzvf.zzko().zzkc();
                this.zzvf.zza(this);
            }
        }
    }

    public void zzkd() {
        synchronized (this.zzrU) {
            if (this.zzWd != -1 && !this.zzVV.isEmpty()) {
                zza last = this.zzVV.getLast();
                if (last.zzke() == -1) {
                    last.zzkf();
                    this.zzvf.zza(this);
                }
            }
        }
    }

    public void zzr(long j) {
        synchronized (this.zzrU) {
            this.zzWd = j;
            if (j != -1) {
                this.zzvf.zza(this);
            }
        }
    }

    public void zzs(long j) {
        synchronized (this.zzrU) {
            if (this.zzWd != -1) {
                this.zzVY = j;
                this.zzvf.zza(this);
            }
        }
    }

    public void zzs(zzef zzefVar) {
        synchronized (this.zzrU) {
            this.zzWc = SystemClock.elapsedRealtime();
            this.zzvf.zzko().zzb(zzefVar, this.zzWc);
        }
    }
}
