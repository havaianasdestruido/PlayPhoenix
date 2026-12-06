package com.google.android.gms.location.places;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class AddPlaceRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AddPlaceRequest> CREATOR = new zza();
    private final String mName;
    final int mVersionCode;
    private final LatLng zzbEX;
    private final List<Integer> zzbEY;
    private final String zzbEZ;
    private final Uri zzbFa;
    private final String zzbjh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AddPlaceRequest(int i, String str, LatLng latLng, String str2, List<Integer> list, String str3, Uri uri) {
        this.mVersionCode = i;
        this.mName = zzac.zzdc(str);
        this.zzbEX = (LatLng) zzac.zzC(latLng);
        this.zzbjh = zzac.zzdc(str2);
        ArrayList arrayList = new ArrayList((Collection) zzac.zzC(list));
        this.zzbEY = arrayList;
        boolean z = true;
        zzac.zzb(!arrayList.isEmpty(), "At least one place type should be provided.");
        if (TextUtils.isEmpty(str3) && uri == null) {
            z = false;
        }
        zzac.zzb(z, "One of phone number or URI should be provided.");
        this.zzbEZ = str3;
        this.zzbFa = uri;
    }

    public String getAddress() {
        return this.zzbjh;
    }

    public LatLng getLatLng() {
        return this.zzbEX;
    }

    public String getName() {
        return this.mName;
    }

    public String getPhoneNumber() {
        return this.zzbEZ;
    }

    public List<Integer> getPlaceTypes() {
        return this.zzbEY;
    }

    public Uri getWebsiteUri() {
        return this.zzbFa;
    }

    public String toString() {
        return zzaa.zzB(this).zzh("name", this.mName).zzh("latLng", this.zzbEX).zzh("address", this.zzbjh).zzh("placeTypes", this.zzbEY).zzh("phoneNumer", this.zzbEZ).zzh("websiteUri", this.zzbFa).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
