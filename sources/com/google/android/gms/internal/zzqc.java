package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

@zzlz
/* loaded from: classes.dex */
public final class zzqc extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzqc> CREATOR = new zzqd();
    public int zzYE;
    public int zzYF;
    public boolean zzYG;
    public boolean zzYH;
    public String zzaZ;

    public zzqc(int i, int i2, boolean z) {
        this(i, i2, z, false, false);
    }

    public zzqc(int i, int i2, boolean z, boolean z2) {
        this(i, i2, z, false, z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzqc(int r10, int r11, boolean r12, boolean r13, boolean r14) {
        /*
            r9 = this;
            java.lang.String r0 = "afma-sdk-a-v"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            if (r12 == 0) goto Lb
            java.lang.String r13 = "0"
            goto L12
        Lb:
            if (r13 == 0) goto L10
            java.lang.String r13 = "2"
            goto L12
        L10:
            java.lang.String r13 = "1"
        L12:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            int r1 = r1 + 24
            java.lang.String r2 = java.lang.String.valueOf(r13)
            int r2 = r2.length()
            int r1 = r1 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r0)
            r2.append(r10)
            java.lang.String r0 = "."
            r2.append(r0)
            r2.append(r11)
            r2.append(r0)
            r2.append(r13)
            java.lang.String r4 = r2.toString()
            r3 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzqc.<init>(int, int, boolean, boolean, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzqc(String str, int i, int i2, boolean z, boolean z2) {
        this.zzaZ = str;
        this.zzYE = i;
        this.zzYF = i2;
        this.zzYG = z;
        this.zzYH = z2;
    }

    public static zzqc zzlp() {
        return new zzqc(10298208, 10298208, true);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzqd.zza(this, parcel, i);
    }
}
