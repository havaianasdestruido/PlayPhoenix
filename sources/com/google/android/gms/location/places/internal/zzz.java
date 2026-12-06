package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class zzz extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzz> CREATOR = new zzaa();
    public final int mVersionCode;
    final List<zza> zzbGO;
    final List<zzb> zzbGP;

    /* loaded from: classes.dex */
    public static class zza extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<zza> CREATOR = new zzd();
        final int mVersionCode;
        final int zzbGQ;
        final int zzbGR;

        /* JADX INFO: Access modifiers changed from: package-private */
        public zza(int i, int i2, int i3) {
            this.mVersionCode = i;
            this.zzbGQ = i2;
            this.zzbGR = i3;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzd.zza(this, parcel, i);
        }
    }

    /* loaded from: classes.dex */
    public static class zzb extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<zzb> CREATOR = new zze();
        final int mVersionCode;
        final int zzbGS;
        final int zzbGT;
        final int zzbGU;
        final int zzbGV;
        final int zzbGW;
        final int zzbGX;
        final List<zza> zzbGY;

        /* JADX INFO: Access modifiers changed from: package-private */
        public zzb(int i, int i2, int i3, int i4, int i5, int i6, int i7, List<zza> list) {
            this.mVersionCode = i;
            this.zzbGS = i2;
            this.zzbGT = i3;
            this.zzbGU = i4;
            this.zzbGV = i5;
            this.zzbGW = i6;
            this.zzbGX = i7;
            this.zzbGY = Collections.unmodifiableList(list);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zze.zza(this, parcel, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzz(int i, List<zza> list, List<zzb> list2) {
        this.mVersionCode = i;
        this.zzbGO = Collections.unmodifiableList(list);
        this.zzbGP = Collections.unmodifiableList(list2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaa.zza(this, parcel, i);
    }
}
