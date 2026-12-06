package com.google.android.gms.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Future;

@zzlz
/* loaded from: classes.dex */
public final class zzmf extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzmf> CREATOR = new zzmg();
    public final ApplicationInfo applicationInfo;
    public final int versionCode;
    public final boolean zzKy;
    public final long zzRA;
    public final zzmm zzRB;
    public final String zzRC;
    public final float zzRD;
    public final int zzRE;
    public final int zzRF;
    public final boolean zzRG;
    public final boolean zzRH;
    public final String zzRI;
    public final boolean zzRJ;
    public final String zzRK;
    public final int zzRL;
    public final Bundle zzRM;
    public final String zzRN;
    public final boolean zzRO;
    public final Bundle zzRP;
    public final String zzRQ;
    public final String zzRR;
    public final String zzRS;
    public final boolean zzRT;
    public final Bundle zzRj;
    public final zzef zzRk;
    public final PackageInfo zzRl;
    public final String zzRm;
    public final String zzRn;
    public final String zzRo;
    public final Bundle zzRp;
    public final int zzRq;
    public final Bundle zzRr;
    public final boolean zzRs;
    public final int zzRt;
    public final int zzRu;
    public final String zzRv;
    public final long zzRw;
    public final String zzRx;
    public final List<String> zzRy;
    public final List<String> zzRz;
    public final String zzvD;
    public final String zzvE;
    public final zzqc zzvG;
    public final zzej zzvK;
    public final zzgx zzvY;
    public final zzff zzwa;
    public final List<String> zzwd;
    public final float zzxD;

    @zzlz
    /* loaded from: classes.dex */
    public static final class zza {
        public final ApplicationInfo applicationInfo;
        public final boolean zzKy;
        public final String zzRC;
        public final float zzRD;
        public final int zzRE;
        public final int zzRF;
        public final boolean zzRG;
        public final boolean zzRH;
        public final boolean zzRJ;
        public final String zzRK;
        public final int zzRL;
        public final Bundle zzRM;
        public final String zzRN;
        public final boolean zzRO;
        public final Bundle zzRP;
        public final boolean zzRT;
        public final Future<zzmm> zzRU;
        public final Future<String> zzRV;
        public final Future<String> zzRW;
        public final Bundle zzRj;
        public final zzef zzRk;
        public final PackageInfo zzRl;
        public final String zzRn;
        public final String zzRo;
        public final Bundle zzRp;
        public final int zzRq;
        public final Bundle zzRr;
        public final boolean zzRs;
        public final int zzRt;
        public final int zzRu;
        public final String zzRv;
        public final long zzRw;
        public final String zzRx;
        public final List<String> zzRy;
        public final List<String> zzRz;
        public final String zzvD;
        public final String zzvE;
        public final zzqc zzvG;
        public final zzej zzvK;
        public final zzgx zzvY;
        public final zzff zzwa;
        public final List<String> zzwd;
        public final float zzxD;

        public zza(Bundle bundle, zzef zzefVar, zzej zzejVar, String str, ApplicationInfo applicationInfo, PackageInfo packageInfo, String str2, String str3, zzqc zzqcVar, Bundle bundle2, List<String> list, List<String> list2, Bundle bundle3, boolean z, int i, int i2, float f, String str4, long j, String str5, List<String> list3, String str6, zzgx zzgxVar, Future<zzmm> future, String str7, float f2, boolean z2, int i3, int i4, boolean z3, boolean z4, Future<String> future2, String str8, boolean z5, int i5, Bundle bundle4, String str9, zzff zzffVar, boolean z6, Bundle bundle5, boolean z7, Future<String> future3) {
            List<String> list4;
            this.zzRj = bundle;
            this.zzRk = zzefVar;
            this.zzvK = zzejVar;
            this.zzvE = str;
            this.applicationInfo = applicationInfo;
            this.zzRl = packageInfo;
            this.zzRn = str2;
            this.zzRo = str3;
            this.zzvG = zzqcVar;
            this.zzRp = bundle2;
            this.zzRs = z;
            this.zzRt = i;
            this.zzRu = i2;
            this.zzxD = f;
            if (list == null || list.size() <= 0) {
                this.zzRq = 0;
                list4 = null;
                this.zzwd = null;
            } else {
                this.zzRq = 3;
                this.zzwd = list;
                list4 = list2;
            }
            this.zzRz = list4;
            this.zzRr = bundle3;
            this.zzRv = str4;
            this.zzRw = j;
            this.zzRx = str5;
            this.zzRy = list3;
            this.zzvD = str6;
            this.zzvY = zzgxVar;
            this.zzRU = future;
            this.zzRC = str7;
            this.zzRD = f2;
            this.zzRJ = z2;
            this.zzRE = i3;
            this.zzRF = i4;
            this.zzRG = z3;
            this.zzRH = z4;
            this.zzRV = future2;
            this.zzRK = str8;
            this.zzKy = z5;
            this.zzRL = i5;
            this.zzRM = bundle4;
            this.zzRN = str9;
            this.zzwa = zzffVar;
            this.zzRO = z6;
            this.zzRP = bundle5;
            this.zzRT = z7;
            this.zzRW = future3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmf(int i, Bundle bundle, zzef zzefVar, zzej zzejVar, String str, ApplicationInfo applicationInfo, PackageInfo packageInfo, String str2, String str3, String str4, zzqc zzqcVar, Bundle bundle2, int i2, List<String> list, Bundle bundle3, boolean z, int i3, int i4, float f, String str5, long j, String str6, List<String> list2, String str7, zzgx zzgxVar, List<String> list3, long j2, zzmm zzmmVar, String str8, float f2, boolean z2, int i5, int i6, boolean z3, boolean z4, String str9, String str10, boolean z5, int i7, Bundle bundle4, String str11, zzff zzffVar, boolean z6, Bundle bundle5, String str12, String str13, String str14, boolean z7) {
        this.versionCode = i;
        this.zzRj = bundle;
        this.zzRk = zzefVar;
        this.zzvK = zzejVar;
        this.zzvE = str;
        this.applicationInfo = applicationInfo;
        this.zzRl = packageInfo;
        this.zzRm = str2;
        this.zzRn = str3;
        this.zzRo = str4;
        this.zzvG = zzqcVar;
        this.zzRp = bundle2;
        this.zzRq = i2;
        this.zzwd = list;
        this.zzRz = list3 == null ? Collections.emptyList() : Collections.unmodifiableList(list3);
        this.zzRr = bundle3;
        this.zzRs = z;
        this.zzRt = i3;
        this.zzRu = i4;
        this.zzxD = f;
        this.zzRv = str5;
        this.zzRw = j;
        this.zzRx = str6;
        this.zzRy = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.zzvD = str7;
        this.zzvY = zzgxVar;
        this.zzRA = j2;
        this.zzRB = zzmmVar;
        this.zzRC = str8;
        this.zzRD = f2;
        this.zzRJ = z2;
        this.zzRE = i5;
        this.zzRF = i6;
        this.zzRG = z3;
        this.zzRH = z4;
        this.zzRI = str9;
        this.zzRK = str10;
        this.zzKy = z5;
        this.zzRL = i7;
        this.zzRM = bundle4;
        this.zzRN = str11;
        this.zzwa = zzffVar;
        this.zzRO = z6;
        this.zzRP = bundle5;
        this.zzRQ = str12;
        this.zzRR = str13;
        this.zzRS = str14;
        this.zzRT = z7;
    }

    public zzmf(Bundle bundle, zzef zzefVar, zzej zzejVar, String str, ApplicationInfo applicationInfo, PackageInfo packageInfo, String str2, String str3, String str4, zzqc zzqcVar, Bundle bundle2, int i, List<String> list, List<String> list2, Bundle bundle3, boolean z, int i2, int i3, float f, String str5, long j, String str6, List<String> list3, String str7, zzgx zzgxVar, long j2, zzmm zzmmVar, String str8, float f2, boolean z2, int i4, int i5, boolean z3, boolean z4, String str9, String str10, boolean z5, int i6, Bundle bundle4, String str11, zzff zzffVar, boolean z6, Bundle bundle5, String str12, String str13, String str14, boolean z7) {
        this(22, bundle, zzefVar, zzejVar, str, applicationInfo, packageInfo, str2, str3, str4, zzqcVar, bundle2, i, list, bundle3, z, i2, i3, f, str5, j, str6, list3, str7, zzgxVar, list2, j2, zzmmVar, str8, f2, z2, i4, i5, z3, z4, str9, str10, z5, i6, bundle4, str11, zzffVar, z6, bundle5, str12, str13, str14, z7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzmf(com.google.android.gms.internal.zzmf.zza r52, long r53, java.lang.String r55, java.lang.String r56, java.lang.String r57) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzmf.<init>(com.google.android.gms.internal.zzmf$zza, long, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzmg.zza(this, parcel, i);
    }
}
