package com.google.android.gms.maps;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<GoogleMapOptions> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GoogleMapOptions googleMapOptions, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 2, googleMapOptions.zzLl());
        zzc.zza(parcel, 3, googleMapOptions.zzLm());
        zzc.zzc(parcel, 4, googleMapOptions.getMapType());
        zzc.zza(parcel, 5, (Parcelable) googleMapOptions.getCamera(), i, false);
        zzc.zza(parcel, 6, googleMapOptions.zzLn());
        zzc.zza(parcel, 7, googleMapOptions.zzLo());
        zzc.zza(parcel, 8, googleMapOptions.zzLp());
        zzc.zza(parcel, 9, googleMapOptions.zzLq());
        zzc.zza(parcel, 10, googleMapOptions.zzLr());
        zzc.zza(parcel, 11, googleMapOptions.zzLs());
        zzc.zza(parcel, 12, googleMapOptions.zzLt());
        zzc.zza(parcel, 14, googleMapOptions.zzLu());
        zzc.zza(parcel, 15, googleMapOptions.zzLv());
        zzc.zza(parcel, 16, googleMapOptions.getMinZoomPreference(), false);
        zzc.zza(parcel, 17, googleMapOptions.getMaxZoomPreference(), false);
        zzc.zza(parcel, 18, (Parcelable) googleMapOptions.getLatLngBoundsForCameraTarget(), i, false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkL */
    public GoogleMapOptions createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        CameraPosition cameraPosition = null;
        Float f = null;
        Float f2 = null;
        LatLngBounds latLngBounds = null;
        byte b = -1;
        byte b2 = -1;
        int i = 0;
        byte b3 = -1;
        byte b4 = -1;
        byte b5 = -1;
        byte b6 = -1;
        byte b7 = -1;
        byte b8 = -1;
        byte b9 = -1;
        byte b10 = -1;
        byte b11 = -1;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    b = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 3:
                    b2 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 4:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CameraPosition.CREATOR);
                    break;
                case 6:
                    b3 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 7:
                    b4 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 8:
                    b5 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 9:
                    b6 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 10:
                    b7 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 11:
                    b8 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 12:
                    b9 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 13:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 14:
                    b10 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 15:
                    b11 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 16:
                    f = com.google.android.gms.common.internal.safeparcel.zzb.zzm(parcel, zzdz);
                    break;
                case 17:
                    f2 = com.google.android.gms.common.internal.safeparcel.zzb.zzm(parcel, zzdz);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, LatLngBounds.CREATOR);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GoogleMapOptions(b, b2, i, cameraPosition, b3, b4, b5, b6, b7, b8, b9, b10, b11, f, f2, latLngBounds);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpj */
    public GoogleMapOptions[] newArray(int i) {
        return new GoogleMapOptions[i];
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
