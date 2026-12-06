package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.List;

/* loaded from: classes.dex */
public class zzbgh extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzbgh> CREATOR = new zzbgi();
    final int mVersionCode;
    final boolean zzcqF;
    final List<Scope> zzcqG;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbgh(int i, boolean z, List<Scope> list) {
        this.mVersionCode = i;
        this.zzcqF = z;
        this.zzcqG = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbgi.zza(this, parcel, i);
    }
}
