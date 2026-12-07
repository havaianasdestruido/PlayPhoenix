package com.google.android.gms.location.places.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzt implements Parcelable.Creator<PlaceEntity> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(PlaceEntity placeEntity, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 1, placeEntity.getId(), false);
        zzc.zza(parcel, 2, placeEntity.zzKQ(), false);
        zzc.zza(parcel, 3, (Parcelable) placeEntity.zzKS(), i, false);
        zzc.zza(parcel, 4, (Parcelable) placeEntity.getLatLng(), i, false);
        zzc.zza(parcel, 5, placeEntity.getLevelNumber());
        zzc.zza(parcel, 6, (Parcelable) placeEntity.getViewport(), i, false);
        zzc.zza(parcel, 7, placeEntity.zzKR(), false);
        zzc.zzc(parcel, 1000, placeEntity.mVersionCode);
        zzc.zza(parcel, 8, (Parcelable) placeEntity.getWebsiteUri(), i, false);
        zzc.zza(parcel, 9, placeEntity.isPermanentlyClosed());
        zzc.zza(parcel, 10, placeEntity.getRating());
        zzc.zzc(parcel, 11, placeEntity.getPriceLevel());
        zzc.zza(parcel, 13, placeEntity.zzKM(), false);
        zzc.zza(parcel, 14, (String) placeEntity.getAddress(), false);
        zzc.zza(parcel, 15, (String) placeEntity.getPhoneNumber(), false);
        zzc.zza(parcel, 16, placeEntity.zzKN(), false);
        zzc.zzb(parcel, 17, placeEntity.zzKO(), false);
        zzc.zza(parcel, 19, (String) placeEntity.getName(), false);
        zzc.zza(parcel, 20, placeEntity.getPlaceTypes(), false);
        zzc.zza(parcel, 21, (Parcelable) placeEntity.zzKP(), i, false);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkt */
    public PlaceEntity createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        ArrayList<Integer> arrayList = null;
        ArrayList<Integer> arrayList2 = null;
        Bundle bundle = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ArrayList<String> arrayList3 = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        String str6 = null;
        Uri uri = null;
        zzx zzxVar = null;
        zzz zzzVar = null;
        int i = 0;
        float f = 0.0f;
        boolean z = false;
        float f2 = 0.0f;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg != 1000) {
                switch (zzgg) {
                    case 1:
                        str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 2:
                        bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
                        continue;
                    case 3:
                        zzxVar = (zzx) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzx.CREATOR);
                        continue;
                    case 4:
                        latLng = (LatLng) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, LatLng.CREATOR);
                        continue;
                    case 5:
                        f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
                        continue;
                    case 6:
                        latLngBounds = (LatLngBounds) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, LatLngBounds.CREATOR);
                        continue;
                    case 7:
                        str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 8:
                        uri = (Uri) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Uri.CREATOR);
                        continue;
                    case 9:
                        z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 10:
                        f2 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
                        continue;
                    case 11:
                        i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    default:
                        switch (zzgg) {
                            case 13:
                                arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzD(parcel, zzdz);
                                continue;
                            case 14:
                                str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                                continue;
                            case 15:
                                str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                                continue;
                            case 16:
                                str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                                continue;
                            case 17:
                                arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                                continue;
                                // unreachable (Phase01): continue;
                            default:
                                switch (zzgg) {
                                    case 19:
                                        str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                                        continue;
                                    case 20:
                                        arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzD(parcel, zzdz);
                                        continue;
                                    case 21:
                                        zzzVar = (zzz) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzz.CREATOR);
                                        continue;
                                        // unreachable (Phase01): continue;
                                    default:
                                        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                                        continue;
                                }
                        }
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new PlaceEntity(i, str, arrayList, arrayList2, bundle, str2, str3, str4, str5, arrayList3, latLng, f, latLngBounds, str6, uri, z, f2, i2, zzxVar, zzzVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoK */
    public PlaceEntity[] newArray(int i) {
        return new PlaceEntity[i];
    }
}
