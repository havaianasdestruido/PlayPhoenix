package com.google.android.gms.internal;

import com.google.android.gms.ads.internal.config.Flags;
import java.util.ArrayList;
import java.util.Iterator;

@zzlz
/* loaded from: classes.dex */
public class zzde {
    private final int zzxI;
    private final int zzxJ;
    private final int zzxK;
    private final zzdk zzxL;
    private final zzdp zzxM;
    private int zzxT;
    private final Object zzrU = new Object();
    private ArrayList<String> zzxN = new ArrayList<>();
    private ArrayList<String> zzxO = new ArrayList<>();
    private ArrayList<zzdi> zzxP = new ArrayList<>();
    private int zzxQ = 0;
    private int zzxR = 0;
    private int zzxS = 0;
    private String zzxU = "";
    private String zzxV = "";
    private String zzxW = "";

    public zzde(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.zzxI = i;
        this.zzxJ = i2;
        this.zzxK = i3;
        this.zzxL = new zzdk(i4);
        this.zzxM = new zzdp(i5, i6, i7);
    }

    private String zza(ArrayList<String> arrayList, int i) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            stringBuffer.append(' ');
            if (stringBuffer.length() > i) {
                break;
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        String stringBuffer2 = stringBuffer.toString();
        return stringBuffer2.length() < i ? stringBuffer2 : stringBuffer2.substring(0, i);
    }

    private void zzc(String str, boolean z, float f, float f2, float f3, float f4) {
        if (str == null || str.length() < this.zzxK) {
            return;
        }
        synchronized (this.zzrU) {
            this.zzxN.add(str);
            this.zzxQ += str.length();
            if (z) {
                this.zzxO.add(str);
                this.zzxP.add(new zzdi(f, f2, f3, f4, this.zzxO.size() - 1));
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzde) {
            if (obj == this) {
                return true;
            }
            zzde zzdeVar = (zzde) obj;
            return zzdeVar.getSignature() != null && zzdeVar.getSignature().equals(getSignature());
        }
        return false;
    }

    public int getScore() {
        return this.zzxT;
    }

    public String getSignature() {
        return this.zzxU;
    }

    public int hashCode() {
        return getSignature().hashCode();
    }

    public String toString() {
        int i = this.zzxR;
        int i2 = this.zzxT;
        int i3 = this.zzxQ;
        String valueOf = String.valueOf(zza(this.zzxN, 100));
        String valueOf2 = String.valueOf(zza(this.zzxO, 100));
        String str = this.zzxU;
        String str2 = this.zzxV;
        String str3 = this.zzxW;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 165 + String.valueOf(valueOf2).length() + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("ActivityContent fetchId: ");
        sb.append(i);
        sb.append(" score:");
        sb.append(i2);
        sb.append(" total_length:");
        sb.append(i3);
        sb.append("\n text: ");
        sb.append(valueOf);
        sb.append("\n viewableText");
        sb.append(valueOf2);
        sb.append("\n signture: ");
        sb.append(str);
        sb.append("\n viewableSignture: ");
        sb.append(str2);
        sb.append("\n viewableSignatureForVertical: ");
        sb.append(str3);
        return sb.toString();
    }

    public void zza(String str, boolean z, float f, float f2, float f3, float f4) {
        zzc(str, z, f, f2, f3, f4);
        synchronized (this.zzrU) {
            if (this.zzxS < 0) {
                zzpf.d("ActivityContent: negative number of WebViews.");
            }
            zzeq();
        }
    }

    public void zzb(String str, boolean z, float f, float f2, float f3, float f4) {
        zzc(str, z, f, f2, f3, f4);
    }

    int zzc(int i, int i2) {
        return (i * this.zzxI) + (i2 * this.zzxJ);
    }

    public boolean zzek() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzxS == 0;
        }
        return z;
    }

    public String zzel() {
        return this.zzxV;
    }

    public String zzem() {
        return this.zzxW;
    }

    public void zzen() {
        synchronized (this.zzrU) {
            this.zzxT -= 100;
        }
    }

    public void zzeo() {
        synchronized (this.zzrU) {
            this.zzxS--;
        }
    }

    public void zzep() {
        synchronized (this.zzrU) {
            this.zzxS++;
        }
    }

    public void zzeq() {
        synchronized (this.zzrU) {
            int zzc = zzc(this.zzxQ, this.zzxR);
            if (zzc > this.zzxT) {
                this.zzxT = zzc;
                if (Flags.zzCy.get().booleanValue() && !com.google.android.gms.ads.internal.zzw.zzdb().zzkl()) {
                    this.zzxU = this.zzxL.zza(this.zzxN);
                    this.zzxV = this.zzxL.zza(this.zzxO);
                }
                if (Flags.zzCA.get().booleanValue() && !com.google.android.gms.ads.internal.zzw.zzdb().zzkm()) {
                    this.zzxW = this.zzxM.zza(this.zzxO, this.zzxP);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int zzer() {
        return this.zzxQ;
    }

    public void zzr(int i) {
        this.zzxR = i;
    }
}
