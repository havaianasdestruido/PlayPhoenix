package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public final class zzmi extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzmi> CREATOR = new zzmj();
    public String body;
    public final int errorCode;
    public final int orientation;
    public final int versionCode;
    public final long zzKA;
    public final List<String> zzKu;
    public final List<String> zzKv;
    public final List<String> zzKx;
    public final boolean zzKy;
    private zzmf zzLd;
    public final String zzNw;
    public final boolean zzRH;
    public String zzRI;
    public final boolean zzRT;
    public final long zzRY;
    public final boolean zzRZ;
    public final boolean zzRs;
    public final long zzSa;
    public final List<String> zzSb;
    public final String zzSc;
    public final long zzSd;
    public final String zzSe;
    public final boolean zzSf;
    public final String zzSg;
    public final String zzSh;
    public final boolean zzSi;
    public final boolean zzSj;
    public final boolean zzSk;
    public zzmq zzSl;
    public String zzSm;
    public final String zzSn;
    public final zzoj zzSo;
    public final List<String> zzSp;
    public final List<String> zzSq;
    public final boolean zzSr;
    public final zzmk zzSs;
    public final String zzSt;
    public final zzom zzSu;
    public final String zzSv;
    public final boolean zzSw;
    public final boolean zzzU;
    public final boolean zzzV;
    public final boolean zzzW;

    public zzmi(int i) {
        this(19, null, null, null, i, null, -1L, false, -1L, null, -1L, -1, null, -1L, null, false, null, null, false, false, false, true, false, null, null, null, false, false, null, null, null, false, null, false, null, null, false, null, null, null, true, false);
    }

    public zzmi(int i, long j) {
        this(19, null, null, null, i, null, -1L, false, -1L, null, j, -1, null, -1L, null, false, null, null, false, false, false, true, false, null, null, null, false, false, null, null, null, false, null, false, null, null, false, null, null, null, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmi(int i, String str, String str2, List<String> list, int i2, List<String> list2, long j, boolean z, long j2, List<String> list3, long j3, int i3, String str3, long j4, String str4, boolean z2, String str5, String str6, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, zzmq zzmqVar, String str7, String str8, boolean z8, boolean z9, zzoj zzojVar, List<String> list4, List<String> list5, boolean z10, zzmk zzmkVar, boolean z11, String str9, List<String> list6, boolean z12, String str10, zzom zzomVar, String str11, boolean z13, boolean z14) {
        zzmt zzmtVar;
        this.versionCode = i;
        this.zzNw = str;
        this.body = str2;
        this.zzKu = list != null ? Collections.unmodifiableList(list) : null;
        this.errorCode = i2;
        this.zzKv = list2 != null ? Collections.unmodifiableList(list2) : null;
        this.zzRY = j;
        this.zzRZ = z;
        this.zzSa = j2;
        this.zzSb = list3 != null ? Collections.unmodifiableList(list3) : null;
        this.zzKA = j3;
        this.orientation = i3;
        this.zzSc = str3;
        this.zzSd = j4;
        this.zzSe = str4;
        this.zzSf = z2;
        this.zzSg = str5;
        this.zzSh = str6;
        this.zzSi = z3;
        this.zzzU = z4;
        this.zzRs = z5;
        this.zzSj = z6;
        this.zzSw = z13;
        this.zzSk = z7;
        this.zzSl = zzmqVar;
        this.zzSm = str7;
        this.zzSn = str8;
        if (this.body == null && zzmqVar != null && (zzmtVar = (zzmt) zzmqVar.zza(zzmt.CREATOR)) != null && !TextUtils.isEmpty(zzmtVar.zzjz())) {
            this.body = zzmtVar.zzjz();
        }
        this.zzzV = z8;
        this.zzzW = z9;
        this.zzSo = zzojVar;
        this.zzSp = list4;
        this.zzSq = list5;
        this.zzSr = z10;
        this.zzSs = zzmkVar;
        this.zzRH = z11;
        this.zzRI = str9;
        this.zzKx = list6;
        this.zzKy = z12;
        this.zzSt = str10;
        this.zzSu = zzomVar;
        this.zzSv = str11;
        this.zzRT = z14;
    }

    public zzmi(zzmf zzmfVar, String str, String str2, List<String> list, List<String> list2, long j, boolean z, long j2, List<String> list3, long j3, int i, String str3, long j4, String str4, String str5, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str6, boolean z7, boolean z8, zzoj zzojVar, List<String> list4, List<String> list5, boolean z9, zzmk zzmkVar, boolean z10, String str7, List<String> list6, boolean z11, String str8, zzom zzomVar, String str9, boolean z12, boolean z13) {
        this(19, str, str2, list, -2, list2, j, z, j2, list3, j3, i, str3, j4, str4, false, null, str5, z2, z3, z4, z5, z6, null, null, str6, z7, z8, zzojVar, list4, list5, z9, zzmkVar, z10, str7, list6, z11, str8, zzomVar, str9, z12, z13);
        this.zzLd = zzmfVar;
    }

    public zzmi(zzmf zzmfVar, String str, String str2, List<String> list, List<String> list2, long j, boolean z, long j2, List<String> list3, long j3, int i, String str3, long j4, String str4, boolean z2, String str5, String str6, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str7, boolean z8, boolean z9, zzoj zzojVar, List<String> list4, List<String> list5, boolean z10, zzmk zzmkVar, boolean z11, String str8, List<String> list6, boolean z12, String str9, zzom zzomVar, String str10, boolean z13, boolean z14) {
        this(19, str, str2, list, -2, list2, j, z, j2, list3, j3, i, str3, j4, str4, z2, str5, str6, z3, z4, z5, z6, z7, null, null, str7, z8, z9, zzojVar, list4, list5, z10, zzmkVar, z11, str8, list6, z12, str9, zzomVar, str10, z13, z14);
        this.zzLd = zzmfVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzmf zzmfVar = this.zzLd;
        if (zzmfVar != null && zzmfVar.versionCode >= 9 && !TextUtils.isEmpty(this.body)) {
            this.zzSl = new zzmq(new zzmt(this.body));
            this.body = null;
        }
        zzmj.zza(this, parcel, i);
    }
}
