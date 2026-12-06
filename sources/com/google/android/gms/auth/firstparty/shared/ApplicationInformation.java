package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class ApplicationInformation extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<ApplicationInformation> CREATOR = new zzc();
    String mPackageName;
    final int mVersionCode;
    String zzaoT;
    boolean zzaoU;
    boolean zzaoV;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ApplicationInformation(int i, String str, String str2, boolean z, boolean z2) {
        this.mVersionCode = i;
        this.mPackageName = str;
        this.zzaoT = str2;
        this.zzaoU = z;
        this.zzaoV = z2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ApplicationInformation) {
            ApplicationInformation applicationInformation = (ApplicationInformation) obj;
            return TextUtils.equals(this.mPackageName, applicationInformation.mPackageName) && TextUtils.equals(this.zzaoT, applicationInformation.zzaoT) && this.zzaoU == applicationInformation.zzaoU && this.zzaoV == applicationInformation.zzaoV;
        }
        return false;
    }

    public int hashCode() {
        return zzaa.hashCode(this.mPackageName, this.zzaoT, Boolean.valueOf(this.zzaoU), Boolean.valueOf(this.zzaoV));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
