package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;

/* loaded from: classes.dex */
public final class StreetViewPanoramaOptions extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new zzb();
    private Boolean zzbIO;
    private Boolean zzbIU;
    private LatLng zzbJA;
    private Integer zzbJB;
    private Boolean zzbJC;
    private Boolean zzbJD;
    private Boolean zzbJE;
    private StreetViewPanoramaCamera zzbJy;
    private String zzbJz;

    public StreetViewPanoramaOptions() {
        this.zzbJC = true;
        this.zzbIU = true;
        this.zzbJD = true;
        this.zzbJE = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StreetViewPanoramaOptions(StreetViewPanoramaCamera streetViewPanoramaCamera, String str, LatLng latLng, Integer num, byte b, byte b2, byte b3, byte b4, byte b5) {
        this.zzbJC = true;
        this.zzbIU = true;
        this.zzbJD = true;
        this.zzbJE = true;
        this.zzbJy = streetViewPanoramaCamera;
        this.zzbJA = latLng;
        this.zzbJB = num;
        this.zzbJz = str;
        this.zzbJC = com.google.android.gms.maps.internal.zza.zza(b);
        this.zzbIU = com.google.android.gms.maps.internal.zza.zza(b2);
        this.zzbJD = com.google.android.gms.maps.internal.zza.zza(b3);
        this.zzbJE = com.google.android.gms.maps.internal.zza.zza(b4);
        this.zzbIO = com.google.android.gms.maps.internal.zza.zza(b5);
    }

    public String getPanoramaId() {
        return this.zzbJz;
    }

    public LatLng getPosition() {
        return this.zzbJA;
    }

    public Integer getRadius() {
        return this.zzbJB;
    }

    public StreetViewPanoramaCamera getStreetViewPanoramaCamera() {
        return this.zzbJy;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLm() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIO);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLq() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIU);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLx() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbJC);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLy() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbJD);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLz() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbJE);
    }
}
