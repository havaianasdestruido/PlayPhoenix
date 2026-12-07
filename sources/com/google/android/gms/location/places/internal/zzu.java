package com.google.android.gms.location.places.internal;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.places.PlaceLikelihood;

/* loaded from: classes.dex */
public class zzu extends com.google.android.gms.common.internal.safeparcel.zza implements PlaceLikelihood {
    public static final Parcelable.Creator<zzu> CREATOR = new zzv();
    final int mVersionCode;
    final PlaceEntity zzbGo;
    final float zzbGp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzu(int i, PlaceEntity placeEntity, float f) {
        this.mVersionCode = i;
        this.zzbGo = placeEntity;
        this.zzbGp = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzu) {
            zzu zzuVar = (zzu) obj;
            return this.zzbGo.equals(zzuVar.zzbGo) && this.zzbGp == zzuVar.zzbGp;
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.zzbGo, Float.valueOf(this.zzbGp));
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzaa.zzB(this).zzh("place", this.zzbGo).zzh("likelihood", Float.valueOf(this.zzbGp)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzv.zza(this, parcel, i);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* renamed from: zzKV */
    public PlaceLikelihood freeze() {
        return this;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzb extends ExtendableMessageNano<zzb> {
        public zzb clear() {
            return this;
        }

        @Override
        public zzb mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
