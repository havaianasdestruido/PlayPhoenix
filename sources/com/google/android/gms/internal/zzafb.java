package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.contextmanager.ContextData;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzafb extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzafb> CREATOR = new zzafc();
    public ArrayList<ContextData> zzaYk;

    public zzafb() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzafb(ArrayList<ContextData> arrayList) {
        this.zzaYk = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzafc.zza(this, parcel, i);
    }
}
