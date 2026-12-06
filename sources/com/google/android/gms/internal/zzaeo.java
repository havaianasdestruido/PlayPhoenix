package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzaeo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzaeo> CREATOR = new zzaep();
    public final ArrayList<zza> zzaWN;

    /* loaded from: classes.dex */
    public static class zza extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<zza> CREATOR = new zzaeq();
        public final int type;
        public final zzch zzaXX;
        public final String zzaXY;

        /* JADX INFO: Access modifiers changed from: package-private */
        public zza(int i, zzch zzchVar, String str) {
            this.type = i;
            this.zzaXX = zzchVar;
            this.zzaXY = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzaeq.zza(this, parcel, i);
        }
    }

    public zzaeo() {
        this.zzaWN = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaeo(ArrayList<zza> arrayList) {
        this.zzaWN = arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaep.zza(this, parcel, i);
    }
}
