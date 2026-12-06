package com.google.android.gms.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.zzb;
import com.google.android.gms.internal.zzn;
import com.google.android.gms.internal.zzt;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class zzl<T> implements Comparable<zzl<T>> {
    private final zzt.zza zzB;
    private final int zzC;
    private final String zzD;
    private final int zzE;
    private final zzn.zza zzF;
    private Integer zzG;
    private zzm zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private zzp zzM;
    private zzb.zza zzN;

    /* loaded from: classes.dex */
    public enum zza {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public zzl(int i, String str, zzn.zza zzaVar) {
        this.zzB = zzt.zza.zzai ? new zzt.zza() : null;
        this.zzI = true;
        this.zzJ = false;
        this.zzK = false;
        this.zzL = false;
        this.zzN = null;
        this.zzC = i;
        this.zzD = str;
        this.zzF = zzaVar;
        zza((zzp) new zze());
        this.zzE = zzb(str);
    }

    private static int zzb(String str) {
        Uri parse;
        String host;
        if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || (host = parse.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    public Map<String, String> getHeaders() throws com.google.android.gms.internal.zza {
        return Collections.emptyMap();
    }

    public int getMethod() {
        return this.zzC;
    }

    public String getUrl() {
        return this.zzD;
    }

    public String toString() {
        return "[ ] " + getUrl() + " " + ("0x" + Integer.toHexString(zzf())) + " " + zzo() + " " + this.zzG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzl<?> zza(int i) {
        this.zzG = Integer.valueOf(i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzl<?> zza(zzb.zza zzaVar) {
        this.zzN = zzaVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzl<?> zza(zzm zzmVar) {
        this.zzH = zzmVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzl<?> zza(zzp zzpVar) {
        this.zzM = zzpVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract zzn<T> zza(zzj zzjVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void zza(T t);

    /* JADX INFO: Access modifiers changed from: protected */
    public zzs zzb(zzs zzsVar) {
        return zzsVar;
    }

    @Override // java.lang.Comparable
    /* renamed from: zzc */
    public int compareTo(zzl<T> zzlVar) {
        zza zzo = zzo();
        zza zzo2 = zzlVar.zzo();
        return zzo == zzo2 ? this.zzG.intValue() - zzlVar.zzG.intValue() : zzo2.ordinal() - zzo.ordinal();
    }

    public void zzc(zzs zzsVar) {
        zzn.zza zzaVar = this.zzF;
        if (zzaVar != null) {
            zzaVar.zze(zzsVar);
        }
    }

    public void zzc(String str) {
        if (zzt.zza.zzai) {
            this.zzB.zza(str, Thread.currentThread().getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzd(final String str) {
        zzm zzmVar = this.zzH;
        if (zzmVar != null) {
            zzmVar.zzf(this);
        }
        if (zzt.zza.zzai) {
            final long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zzl.this.zzB.zza(str, id);
                        zzl.this.zzB.zzd(toString());
                    }
                });
                return;
            }
            this.zzB.zza(str, id);
            this.zzB.zzd(toString());
        }
    }

    public int zzf() {
        return this.zzE;
    }

    public String zzg() {
        return getUrl();
    }

    public zzb.zza zzh() {
        return this.zzN;
    }

    @Deprecated
    public String zzi() {
        return zzl();
    }

    @Deprecated
    public byte[] zzj() throws com.google.android.gms.internal.zza {
        return null;
    }

    protected String zzk() {
        return "UTF-8";
    }

    public String zzl() {
        return "application/x-www-form-urlencoded; charset=" + zzk();
    }

    public byte[] zzm() throws com.google.android.gms.internal.zza {
        return null;
    }

    public final boolean zzn() {
        return this.zzI;
    }

    public zza zzo() {
        return zza.NORMAL;
    }

    public final int zzp() {
        return this.zzM.zzc();
    }

    public zzp zzq() {
        return this.zzM;
    }

    public void zzr() {
        this.zzK = true;
    }

    public boolean zzs() {
        return this.zzK;
    }
}
