package com.google.android.gms.internal;

import com.google.android.gms.internal.zzgv;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzow {
    public final int errorCode;
    public final int orientation;
    public final long zzKA;
    public final zzjl zzKX;
    public final zzjw zzKY;
    public final String zzKZ;
    public final List<String> zzKu;
    public final List<String> zzKv;
    public final List<String> zzKx;
    public final zzjo zzLa;
    public final zzqr zzNu;
    public final long zzRY;
    public final boolean zzRZ;
    public final zzef zzRk;
    public final String zzRn;
    public final long zzSa;
    public final List<String> zzSb;
    public final String zzSe;
    public final zzoj zzSo;
    public final List<String> zzSq;
    public final boolean zzSr;
    public final zzmk zzSs;
    public final String zzSv;
    public final JSONObject zzVI;
    public boolean zzVJ;
    public final zzjm zzVK;
    public final String zzVL;
    public final zzej zzVM;
    public final List<String> zzVN;
    public final long zzVO;
    public final long zzVP;
    public final zzgv.zza zzVQ;
    public boolean zzVR;
    public boolean zzVS;
    public boolean zzVT;

    @zzlz
    /* loaded from: classes.dex */
    public static final class zza {
        public final int errorCode;
        public final zzmf zzSU;
        public final JSONObject zzVI;
        public final zzjm zzVK;
        public final long zzVO;
        public final long zzVP;
        public final zzmi zzVU;
        public final zzej zzvK;

        public zza(zzmf zzmfVar, zzmi zzmiVar, zzjm zzjmVar, zzej zzejVar, int i, long j, long j2, JSONObject jSONObject) {
            this.zzSU = zzmfVar;
            this.zzVU = zzmiVar;
            this.zzVK = zzjmVar;
            this.zzvK = zzejVar;
            this.errorCode = i;
            this.zzVO = j;
            this.zzVP = j2;
            this.zzVI = jSONObject;
        }
    }

    public zzow(zzef zzefVar, zzqr zzqrVar, List<String> list, int i, List<String> list2, List<String> list3, int i2, long j, String str, boolean z, zzjl zzjlVar, zzjw zzjwVar, String str2, zzjm zzjmVar, zzjo zzjoVar, long j2, zzej zzejVar, long j3, long j4, long j5, String str3, JSONObject jSONObject, zzgv.zza zzaVar, zzoj zzojVar, List<String> list4, List<String> list5, boolean z2, zzmk zzmkVar, String str4, List<String> list6, String str5) {
        this.zzVR = false;
        this.zzVS = false;
        this.zzVT = false;
        this.zzRk = zzefVar;
        this.zzNu = zzqrVar;
        this.zzKu = zzm(list);
        this.errorCode = i;
        this.zzKv = zzm(list2);
        this.zzSb = zzm(list3);
        this.orientation = i2;
        this.zzKA = j;
        this.zzRn = str;
        this.zzRZ = z;
        this.zzKX = zzjlVar;
        this.zzKY = zzjwVar;
        this.zzKZ = str2;
        this.zzVK = zzjmVar;
        this.zzLa = zzjoVar;
        this.zzSa = j2;
        this.zzVM = zzejVar;
        this.zzRY = j3;
        this.zzVO = j4;
        this.zzVP = j5;
        this.zzSe = str3;
        this.zzVI = jSONObject;
        this.zzVQ = zzaVar;
        this.zzSo = zzojVar;
        this.zzVN = zzm(list4);
        this.zzSq = zzm(list5);
        this.zzSr = z2;
        this.zzSs = zzmkVar;
        this.zzVL = str4;
        this.zzKx = zzm(list6);
        this.zzSv = str5;
    }

    public zzow(zza zzaVar, zzqr zzqrVar, zzjl zzjlVar, zzjw zzjwVar, String str, zzjo zzjoVar, zzgv.zza zzaVar2, String str2) {
        this(zzaVar.zzSU.zzRk, zzqrVar, zzaVar.zzVU.zzKu, zzaVar.errorCode, zzaVar.zzVU.zzKv, zzaVar.zzVU.zzSb, zzaVar.zzVU.orientation, zzaVar.zzVU.zzKA, zzaVar.zzSU.zzRn, zzaVar.zzVU.zzRZ, zzjlVar, zzjwVar, str, zzaVar.zzVK, zzjoVar, zzaVar.zzVU.zzSa, zzaVar.zzvK, zzaVar.zzVU.zzRY, zzaVar.zzVO, zzaVar.zzVP, zzaVar.zzVU.zzSe, zzaVar.zzVI, zzaVar2, zzaVar.zzVU.zzSo, zzaVar.zzVU.zzSp, zzaVar.zzVU.zzSp, zzaVar.zzVU.zzSr, zzaVar.zzVU.zzSs, str2, zzaVar.zzVU.zzKx, zzaVar.zzVU.zzSv);
    }

    private static <T> List<T> zzm(List<T> list) {
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public boolean zzdO() {
        zzqr zzqrVar = this.zzNu;
        if (zzqrVar == null || zzqrVar.zzlA() == null) {
            return false;
        }
        return this.zzNu.zzlA().zzdO();
    }
}
