package com.google.android.gms.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.gms.awareness.AwarenessOptions;

/* loaded from: classes.dex */
public class zzaei extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzaei> CREATOR = new zzaej();
    public final String accountName;
    public final String moduleId;
    public final String packageName;
    public final int pid;
    public final int uid;
    public final int zzaXD;
    public final int zzaXE;
    public final String zzaXF;
    public final String zzaXG;
    public final int zzaXH;
    private zzcc zzaXI;

    public zzaei(String str, String str2, int i, String str3, int i2, int i3, String str4, String str5, int i4, int i5) {
        this.accountName = str;
        this.packageName = str2;
        this.uid = i;
        this.moduleId = str3;
        this.zzaXD = i2;
        this.zzaXE = i3;
        this.zzaXF = str4;
        this.zzaXG = str5;
        this.zzaXH = i4;
        this.pid = i5;
    }

    public static zzaei zzI(Context context, String str) {
        return new zzaei(str, context.getPackageName(), Process.myUid(), context.getPackageName(), com.google.android.gms.common.util.zzd.zzE(context, context.getPackageName()), 3, null, null, -1, Process.myPid());
    }

    public static zzaei zza(Context context, String str, AwarenessOptions awarenessOptions) {
        if (awarenessOptions.getAccount() != null) {
            str = awarenessOptions.getAccount().name;
        }
        return new zzaei(str, context.getPackageName(), Process.myUid(), awarenessOptions.getModuleId(), com.google.android.gms.common.util.zzd.zzE(context, context.getPackageName()), awarenessOptions.zzrl(), awarenessOptions.zzrm(), awarenessOptions.zzrn(), awarenessOptions.zzro(), Process.myPid());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzaei) {
            zzaei zzaeiVar = (zzaei) obj;
            return this.uid == zzaeiVar.uid && this.zzaXD == zzaeiVar.zzaXD && this.zzaXE == zzaeiVar.zzaXE && this.zzaXH == zzaeiVar.zzaXH && TextUtils.equals(this.accountName, zzaeiVar.accountName) && TextUtils.equals(this.packageName, zzaeiVar.packageName) && TextUtils.equals(this.moduleId, zzaeiVar.moduleId) && TextUtils.equals(this.zzaXF, zzaeiVar.zzaXF) && TextUtils.equals(this.zzaXG, zzaeiVar.zzaXG);
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.accountName, this.packageName, Integer.valueOf(this.uid), this.moduleId, Integer.valueOf(this.zzaXD), Integer.valueOf(this.zzaXE), this.zzaXF, this.zzaXG, Integer.valueOf(this.zzaXH));
    }

    public byte[] toByteArray() {
        return com.google.android.gms.common.internal.safeparcel.zzd.zza(this);
    }

    public String toString() {
        String valueOf = String.valueOf(zzCu());
        String str = this.packageName;
        int i = this.uid;
        String str2 = this.moduleId;
        int i2 = this.zzaXD;
        String valueOf2 = String.valueOf(zzCv());
        String str3 = this.zzaXF;
        String str4 = this.zzaXG;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 68 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(valueOf2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("(accnt=");
        sb.append(valueOf);
        sb.append(", ");
        sb.append(str);
        sb.append("(");
        sb.append(i);
        sb.append("):");
        sb.append(str2);
        sb.append(", vrsn=");
        sb.append(i2);
        sb.append(", ");
        sb.append(valueOf2);
        sb.append(", 3pPkg = ");
        sb.append(str3);
        sb.append(" ,  3pMdlId = ");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaej.zza(this, parcel, i);
    }

    public zzcc zzCu() {
        if (this.accountName == null) {
            return null;
        }
        if (this.zzaXI == null) {
            this.zzaXI = new zzcc(this.accountName);
        }
        return this.zzaXI;
    }

    public String zzCv() {
        return Integer.toString(this.zzaXE);
    }
}
