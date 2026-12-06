package com.google.android.gms.internal;

import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzak;
import com.google.android.gms.tagmanager.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class zzbph {

    /* loaded from: classes.dex */
    public static class zza {
        private final Map<String, zzak.zza> zzcAH;
        private final zzak.zza zzcwf;

        private zza(Map<String, zzak.zza> map, zzak.zza zzaVar) {
            this.zzcAH = map;
            this.zzcwf = zzaVar;
        }

        public static zzb zzaat() {
            return new zzb();
        }

        public String toString() {
            String valueOf = String.valueOf(zzZO());
            String valueOf2 = String.valueOf(this.zzcwf);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32 + String.valueOf(valueOf2).length());
            sb.append("Properties: ");
            sb.append(valueOf);
            sb.append(" pushAfterEvaluate: ");
            sb.append(valueOf2);
            return sb.toString();
        }

        public zzak.zza zzYm() {
            return this.zzcwf;
        }

        public Map<String, zzak.zza> zzZO() {
            return Collections.unmodifiableMap(this.zzcAH);
        }

        public void zza(String str, zzak.zza zzaVar) {
            this.zzcAH.put(str, zzaVar);
        }
    }

    /* loaded from: classes.dex */
    public static class zzb {
        private final Map<String, zzak.zza> zzcAH;
        private zzak.zza zzcwf;

        private zzb() {
            this.zzcAH = new HashMap();
        }

        public zza zzaau() {
            return new zza(this.zzcAH, this.zzcwf);
        }

        public zzb zzb(String str, zzak.zza zzaVar) {
            this.zzcAH.put(str, zzaVar);
            return this;
        }

        public zzb zzo(zzak.zza zzaVar) {
            this.zzcwf = zzaVar;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class zzc {
        private final String zzafX;
        private final List<zze> zzcAE;
        private final Map<String, List<zza>> zzcAF;
        private final int zzcAG;

        private zzc(List<zze> list, Map<String, List<zza>> map, String str, int i) {
            this.zzcAE = Collections.unmodifiableList(list);
            this.zzcAF = Collections.unmodifiableMap(map);
            this.zzafX = str;
            this.zzcAG = i;
        }

        public static zzd zzaav() {
            return new zzd();
        }

        public String getVersion() {
            return this.zzafX;
        }

        public String toString() {
            String valueOf = String.valueOf(zzZM());
            String valueOf2 = String.valueOf(this.zzcAF);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17 + String.valueOf(valueOf2).length());
            sb.append("Rules: ");
            sb.append(valueOf);
            sb.append("  Macros: ");
            sb.append(valueOf2);
            return sb.toString();
        }

        public List<zze> zzZM() {
            return this.zzcAE;
        }

        public Map<String, List<zza>> zzaaw() {
            return this.zzcAF;
        }
    }

    /* loaded from: classes.dex */
    public static class zzd {
        private String zzafX;
        private final List<zze> zzcAE;
        private final Map<String, List<zza>> zzcAF;
        private int zzcAG;

        private zzd() {
            this.zzcAE = new ArrayList();
            this.zzcAF = new HashMap();
            this.zzafX = "";
            this.zzcAG = 0;
        }

        public zzc zzaax() {
            return new zzc(this.zzcAE, this.zzcAF, this.zzafX, this.zzcAG);
        }

        public zzd zzb(zze zzeVar) {
            this.zzcAE.add(zzeVar);
            return this;
        }

        public zzd zzc(zza zzaVar) {
            String zze = com.google.android.gms.tagmanager.zzcw.zze(zzaVar.zzZO().get(zzai.INSTANCE_NAME.toString()));
            List<zza> list = this.zzcAF.get(zze);
            if (list == null) {
                list = new ArrayList<>();
                this.zzcAF.put(zze, list);
            }
            list.add(zzaVar);
            return this;
        }

        public zzd zzkK(String str) {
            this.zzafX = str;
            return this;
        }

        public zzd zzwA(int i) {
            this.zzcAG = i;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class zze {
        private final List<zza> zzcAJ;
        private final List<zza> zzcAK;
        private final List<zza> zzcAL;
        private final List<zza> zzcAM;
        private final List<zza> zzcBF;
        private final List<zza> zzcBG;
        private final List<String> zzcBH;
        private final List<String> zzcBI;
        private final List<String> zzcBJ;
        private final List<String> zzcBK;

        private zze(List<zza> list, List<zza> list2, List<zza> list3, List<zza> list4, List<zza> list5, List<zza> list6, List<String> list7, List<String> list8, List<String> list9, List<String> list10) {
            this.zzcAJ = Collections.unmodifiableList(list);
            this.zzcAK = Collections.unmodifiableList(list2);
            this.zzcAL = Collections.unmodifiableList(list3);
            this.zzcAM = Collections.unmodifiableList(list4);
            this.zzcBF = Collections.unmodifiableList(list5);
            this.zzcBG = Collections.unmodifiableList(list6);
            this.zzcBH = Collections.unmodifiableList(list7);
            this.zzcBI = Collections.unmodifiableList(list8);
            this.zzcBJ = Collections.unmodifiableList(list9);
            this.zzcBK = Collections.unmodifiableList(list10);
        }

        public static zzf zzaay() {
            return new zzf();
        }

        public String toString() {
            String valueOf = String.valueOf(zzZQ());
            String valueOf2 = String.valueOf(zzZR());
            String valueOf3 = String.valueOf(zzZS());
            String valueOf4 = String.valueOf(zzZT());
            String valueOf5 = String.valueOf(zzaaz());
            String valueOf6 = String.valueOf(zzaaA());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 102 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length());
            sb.append("Positive predicates: ");
            sb.append(valueOf);
            sb.append("  Negative predicates: ");
            sb.append(valueOf2);
            sb.append("  Add tags: ");
            sb.append(valueOf3);
            sb.append("  Remove tags: ");
            sb.append(valueOf4);
            sb.append("  Add macros: ");
            sb.append(valueOf5);
            sb.append("  Remove macros: ");
            sb.append(valueOf6);
            return sb.toString();
        }

        public List<zza> zzZQ() {
            return this.zzcAJ;
        }

        public List<zza> zzZR() {
            return this.zzcAK;
        }

        public List<zza> zzZS() {
            return this.zzcAL;
        }

        public List<zza> zzZT() {
            return this.zzcAM;
        }

        public List<zza> zzaaA() {
            return this.zzcBG;
        }

        public List<zza> zzaaz() {
            return this.zzcBF;
        }
    }

    /* loaded from: classes.dex */
    public static class zzf {
        private final List<zza> zzcAJ;
        private final List<zza> zzcAK;
        private final List<zza> zzcAL;
        private final List<zza> zzcAM;
        private final List<zza> zzcBF;
        private final List<zza> zzcBG;
        private final List<String> zzcBH;
        private final List<String> zzcBI;
        private final List<String> zzcBJ;
        private final List<String> zzcBK;

        private zzf() {
            this.zzcAJ = new ArrayList();
            this.zzcAK = new ArrayList();
            this.zzcAL = new ArrayList();
            this.zzcAM = new ArrayList();
            this.zzcBF = new ArrayList();
            this.zzcBG = new ArrayList();
            this.zzcBH = new ArrayList();
            this.zzcBI = new ArrayList();
            this.zzcBJ = new ArrayList();
            this.zzcBK = new ArrayList();
        }

        public zze zzaaB() {
            return new zze(this.zzcAJ, this.zzcAK, this.zzcAL, this.zzcAM, this.zzcBF, this.zzcBG, this.zzcBH, this.zzcBI, this.zzcBJ, this.zzcBK);
        }

        public zzf zzd(zza zzaVar) {
            this.zzcAJ.add(zzaVar);
            return this;
        }

        public zzf zze(zza zzaVar) {
            this.zzcAK.add(zzaVar);
            return this;
        }

        public zzf zzf(zza zzaVar) {
            this.zzcAL.add(zzaVar);
            return this;
        }

        public zzf zzg(zza zzaVar) {
            this.zzcAM.add(zzaVar);
            return this;
        }

        public zzf zzh(zza zzaVar) {
            this.zzcBF.add(zzaVar);
            return this;
        }

        public zzf zzi(zza zzaVar) {
            this.zzcBG.add(zzaVar);
            return this;
        }

        public zzf zzkL(String str) {
            this.zzcBJ.add(str);
            return this;
        }

        public zzf zzkM(String str) {
            this.zzcBK.add(str);
            return this;
        }

        public zzf zzkN(String str) {
            this.zzcBH.add(str);
            return this;
        }

        public zzf zzkO(String str) {
            this.zzcBI.add(str);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class zzg extends Exception {
        public zzg(String str) {
            super(str);
        }
    }

    private static zzak.zza zza(int i, zzaj.zzf zzfVar, zzak.zza[] zzaVarArr, Set<Integer> set) throws zzg {
        if (set.contains(Integer.valueOf(i))) {
            String valueOf = String.valueOf(set);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 90);
            sb.append("Value cycle detected.  Current value reference: ");
            sb.append(i);
            sb.append(".  Previous value references: ");
            sb.append(valueOf);
            sb.append(".");
            zzkw(sb.toString());
        }
        zzak.zza zzaVar = (zzak.zza) zza(zzfVar.zzkE, i, "values");
        if (zzaVarArr[i] != null) {
            return zzaVarArr[i];
        }
        zzak.zza zzaVar2 = null;
        set.add(Integer.valueOf(i));
        int i2 = 0;
        switch (zzaVar.type) {
            case 1:
            case 5:
            case 6:
            case 8:
                zzaVar2 = zzaVar;
                break;
            case 2:
                zzaj.zzh zzn = zzn(zzaVar);
                zzak.zza zzm = zzm(zzaVar);
                zzm.zzlt = new zzak.zza[zzn.zzlf.length];
                int[] iArr = zzn.zzlf;
                int length = iArr.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = i3 + 1;
                    zzm.zzlt[i3] = zza(iArr[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i3 = i4;
                }
                zzaVar2 = zzm;
                break;
            case 3:
                zzaVar2 = zzm(zzaVar);
                zzaj.zzh zzn2 = zzn(zzaVar);
                if (zzn2.zzlg.length != zzn2.zzlh.length) {
                    int length2 = zzn2.zzlg.length;
                    int length3 = zzn2.zzlh.length;
                    StringBuilder sb2 = new StringBuilder(58);
                    sb2.append("Uneven map keys (");
                    sb2.append(length2);
                    sb2.append(") and map values (");
                    sb2.append(length3);
                    sb2.append(")");
                    zzkw(sb2.toString());
                }
                zzaVar2.zzlu = new zzak.zza[zzn2.zzlg.length];
                zzaVar2.zzlv = new zzak.zza[zzn2.zzlg.length];
                int[] iArr2 = zzn2.zzlg;
                int length4 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length4) {
                    zzaVar2.zzlu[i6] = zza(iArr2[i5], zzfVar, zzaVarArr, set);
                    i5++;
                    i6++;
                }
                int[] iArr3 = zzn2.zzlh;
                int length5 = iArr3.length;
                int i7 = 0;
                while (i2 < length5) {
                    zzaVar2.zzlv[i7] = zza(iArr3[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i7++;
                }
                break;
            case 4:
                zzaVar2 = zzm(zzaVar);
                zzaVar2.zzlw = com.google.android.gms.tagmanager.zzcw.zze(zza(zzn(zzaVar).zzlk, zzfVar, zzaVarArr, set));
                break;
            case 7:
                zzaVar2 = zzm(zzaVar);
                zzaj.zzh zzn3 = zzn(zzaVar);
                zzaVar2.zzlA = new zzak.zza[zzn3.zzlj.length];
                int[] iArr4 = zzn3.zzlj;
                int length6 = iArr4.length;
                int i8 = 0;
                while (i2 < length6) {
                    zzaVar2.zzlA[i8] = zza(iArr4[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i8++;
                }
                break;
        }
        if (zzaVar2 == null) {
            String valueOf2 = String.valueOf(zzaVar);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 15);
            sb3.append("Invalid value: ");
            sb3.append(valueOf2);
            zzkw(sb3.toString());
        }
        zzaVarArr[i] = zzaVar2;
        set.remove(Integer.valueOf(i));
        return zzaVar2;
    }

    private static zza zza(zzaj.zzb zzbVar, zzaj.zzf zzfVar, zzak.zza[] zzaVarArr, int i) throws zzg {
        zzb zzaat = zza.zzaat();
        for (int i2 : zzbVar.zzkp) {
            zzaj.zze zzeVar = (zzaj.zze) zza(zzfVar.zzkF, Integer.valueOf(i2).intValue(), "properties");
            String str = (String) zza(zzfVar.zzkD, zzeVar.key, "keys");
            zzak.zza zzaVar = (zzak.zza) zza(zzaVarArr, zzeVar.value, "values");
            if (zzai.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzaat.zzo(zzaVar);
            } else {
                zzaat.zzb(str, zzaVar);
            }
        }
        return zzaat.zzaau();
    }

    private static zze zza(zzaj.zzg zzgVar, List<zza> list, List<zza> list2, List<zza> list3, zzaj.zzf zzfVar) {
        zzf zzaay = zze.zzaay();
        for (int i : zzgVar.zzkT) {
            zzaay.zzd(list3.get(Integer.valueOf(i).intValue()));
        }
        for (int i2 : zzgVar.zzkU) {
            zzaay.zze(list3.get(Integer.valueOf(i2).intValue()));
        }
        for (int i3 : zzgVar.zzkV) {
            zzaay.zzf(list.get(Integer.valueOf(i3).intValue()));
        }
        for (int i4 : zzgVar.zzkX) {
            zzaay.zzkL(zzfVar.zzkE[Integer.valueOf(i4).intValue()].string);
        }
        for (int i5 : zzgVar.zzkW) {
            zzaay.zzg(list.get(Integer.valueOf(i5).intValue()));
        }
        for (int i6 : zzgVar.zzkY) {
            zzaay.zzkM(zzfVar.zzkE[Integer.valueOf(i6).intValue()].string);
        }
        for (int i7 : zzgVar.zzkZ) {
            zzaay.zzh(list2.get(Integer.valueOf(i7).intValue()));
        }
        for (int i8 : zzgVar.zzlb) {
            zzaay.zzkN(zzfVar.zzkE[Integer.valueOf(i8).intValue()].string);
        }
        for (int i9 : zzgVar.zzla) {
            zzaay.zzi(list2.get(Integer.valueOf(i9).intValue()));
        }
        for (int i10 : zzgVar.zzlc) {
            zzaay.zzkO(zzfVar.zzkE[Integer.valueOf(i10).intValue()].string);
        }
        return zzaay.zzaaB();
    }

    private static <T> T zza(T[] tArr, int i, String str) throws zzg {
        if (i < 0 || i >= tArr.length) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45);
            sb.append("Index out of bounds detected: ");
            sb.append(i);
            sb.append(" in ");
            sb.append(str);
            zzkw(sb.toString());
        }
        return tArr[i];
    }

    public static zzc zzb(zzaj.zzf zzfVar) throws zzg {
        zzak.zza[] zzaVarArr = new zzak.zza[zzfVar.zzkE.length];
        for (int i = 0; i < zzfVar.zzkE.length; i++) {
            zza(i, zzfVar, zzaVarArr, new HashSet(0));
        }
        zzd zzaav = zzc.zzaav();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < zzfVar.zzkH.length; i2++) {
            arrayList.add(zza(zzfVar.zzkH[i2], zzfVar, zzaVarArr, i2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < zzfVar.zzkI.length; i3++) {
            arrayList2.add(zza(zzfVar.zzkI[i3], zzfVar, zzaVarArr, i3));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < zzfVar.zzkG.length; i4++) {
            zza zza2 = zza(zzfVar.zzkG[i4], zzfVar, zzaVarArr, i4);
            zzaav.zzc(zza2);
            arrayList3.add(zza2);
        }
        for (zzaj.zzg zzgVar : zzfVar.zzkJ) {
            zzaav.zzb(zza(zzgVar, arrayList, arrayList3, arrayList2, zzfVar));
        }
        zzaav.zzkK(zzfVar.version);
        zzaav.zzwA(zzfVar.zzkR);
        return zzaav.zzaax();
    }

    public static void zzb(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            }
            outputStream.write(bArr, 0, read);
        }
    }

    private static void zzkw(String str) throws zzg {
        Log.e(str);
        throw new zzg(str);
    }

    public static zzak.zza zzm(zzak.zza zzaVar) {
        zzak.zza zzaVar2 = new zzak.zza();
        zzaVar2.type = zzaVar.type;
        zzaVar2.zzlB = (int[]) zzaVar.zzlB.clone();
        if (zzaVar.zzlC) {
            zzaVar2.zzlC = zzaVar.zzlC;
        }
        return zzaVar2;
    }

    private static zzaj.zzh zzn(zzak.zza zzaVar) throws zzg {
        if (((zzaj.zzh) zzaVar.zza(zzaj.zzh.zzld)) == null) {
            String valueOf = String.valueOf(zzaVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 54);
            sb.append("Expected a ServingValue and didn't get one. Value is: ");
            sb.append(valueOf);
            zzkw(sb.toString());
        }
        return (zzaj.zzh) zzaVar.zza(zzaj.zzh.zzld);
    }
}
