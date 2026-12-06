package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes.dex */
public final class GoogleMapOptions extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new zza();
    private Boolean zzbIN;
    private Boolean zzbIO;
    private int zzbIP;
    private CameraPosition zzbIQ;
    private Boolean zzbIR;
    private Boolean zzbIS;
    private Boolean zzbIT;
    private Boolean zzbIU;
    private Boolean zzbIV;
    private Boolean zzbIW;
    private Boolean zzbIX;
    private Boolean zzbIY;
    private Boolean zzbIZ;
    private Float zzbJa;
    private Float zzbJb;
    private LatLngBounds zzbJc;

    public GoogleMapOptions() {
        this.zzbIP = -1;
        this.zzbJa = null;
        this.zzbJb = null;
        this.zzbJc = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleMapOptions(byte b, byte b2, int i, CameraPosition cameraPosition, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9, byte b10, byte b11, Float f, Float f2, LatLngBounds latLngBounds) {
        this.zzbIP = -1;
        this.zzbJa = null;
        this.zzbJb = null;
        this.zzbJc = null;
        this.zzbIN = com.google.android.gms.maps.internal.zza.zza(b);
        this.zzbIO = com.google.android.gms.maps.internal.zza.zza(b2);
        this.zzbIP = i;
        this.zzbIQ = cameraPosition;
        this.zzbIR = com.google.android.gms.maps.internal.zza.zza(b3);
        this.zzbIS = com.google.android.gms.maps.internal.zza.zza(b4);
        this.zzbIT = com.google.android.gms.maps.internal.zza.zza(b5);
        this.zzbIU = com.google.android.gms.maps.internal.zza.zza(b6);
        this.zzbIV = com.google.android.gms.maps.internal.zza.zza(b7);
        this.zzbIW = com.google.android.gms.maps.internal.zza.zza(b8);
        this.zzbIX = com.google.android.gms.maps.internal.zza.zza(b9);
        this.zzbIY = com.google.android.gms.maps.internal.zza.zza(b10);
        this.zzbIZ = com.google.android.gms.maps.internal.zza.zza(b11);
        this.zzbJa = f;
        this.zzbJb = f2;
        this.zzbJc = latLngBounds;
    }

    public CameraPosition getCamera() {
        return this.zzbIQ;
    }

    public LatLngBounds getLatLngBoundsForCameraTarget() {
        return this.zzbJc;
    }

    public int getMapType() {
        return this.zzbIP;
    }

    public Float getMaxZoomPreference() {
        return this.zzbJb;
    }

    public Float getMinZoomPreference() {
        return this.zzbJa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLl() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIN);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLm() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIO);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLn() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIR);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLo() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLp() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIT);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLq() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIU);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLr() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIV);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLs() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIW);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLt() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIX);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLu() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIY);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte zzLv() {
        return com.google.android.gms.maps.internal.zza.zze(this.zzbIZ);
    }
}
