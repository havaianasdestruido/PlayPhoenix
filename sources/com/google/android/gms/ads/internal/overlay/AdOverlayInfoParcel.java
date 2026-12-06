package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzea;
import com.google.android.gms.internal.zzhu;
import com.google.android.gms.internal.zzia;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzqc;
import com.google.android.gms.internal.zzqr;

@zzlz
/* loaded from: classes.dex */
public final class AdOverlayInfoParcel extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new zzg();
    public final int orientation;
    public final String url;
    public final int zzNA;
    public final zzia zzNB;
    public final String zzNC;
    public final com.google.android.gms.ads.internal.zzn zzND;
    public final zzc zzNr;
    public final zzea zzNs;
    public final zzh zzNt;
    public final zzqr zzNu;
    public final zzhu zzNv;
    public final String zzNw;
    public final boolean zzNx;
    public final String zzNy;
    public final zzq zzNz;
    public final zzqc zzvG;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdOverlayInfoParcel(zzc zzcVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z, String str2, IBinder iBinder5, int i, int i2, String str3, zzqc zzqcVar, IBinder iBinder6, String str4, com.google.android.gms.ads.internal.zzn zznVar) {
        this.zzNr = zzcVar;
        this.zzNs = (zzea) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder));
        this.zzNt = (zzh) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder2));
        this.zzNu = (zzqr) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder3));
        this.zzNv = (zzhu) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder4));
        this.zzNw = str;
        this.zzNx = z;
        this.zzNy = str2;
        this.zzNz = (zzq) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder5));
        this.orientation = i;
        this.zzNA = i2;
        this.url = str3;
        this.zzvG = zzqcVar;
        this.zzNB = (zzia) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder6));
        this.zzNC = str4;
        this.zzND = zznVar;
    }

    public AdOverlayInfoParcel(zzc zzcVar, zzea zzeaVar, zzh zzhVar, zzq zzqVar, zzqc zzqcVar) {
        this.zzNr = zzcVar;
        this.zzNs = zzeaVar;
        this.zzNt = zzhVar;
        this.zzNu = null;
        this.zzNv = null;
        this.zzNw = null;
        this.zzNx = false;
        this.zzNy = null;
        this.zzNz = zzqVar;
        this.orientation = -1;
        this.zzNA = 4;
        this.url = null;
        this.zzvG = zzqcVar;
        this.zzNB = null;
        this.zzNC = null;
        this.zzND = null;
    }

    public AdOverlayInfoParcel(zzea zzeaVar, zzh zzhVar, zzq zzqVar, zzqr zzqrVar, int i, zzqc zzqcVar, String str, com.google.android.gms.ads.internal.zzn zznVar) {
        this.zzNr = null;
        this.zzNs = zzeaVar;
        this.zzNt = zzhVar;
        this.zzNu = zzqrVar;
        this.zzNv = null;
        this.zzNw = null;
        this.zzNx = false;
        this.zzNy = null;
        this.zzNz = zzqVar;
        this.orientation = i;
        this.zzNA = 1;
        this.url = null;
        this.zzvG = zzqcVar;
        this.zzNB = null;
        this.zzNC = str;
        this.zzND = zznVar;
    }

    public AdOverlayInfoParcel(zzea zzeaVar, zzh zzhVar, zzq zzqVar, zzqr zzqrVar, boolean z, int i, zzqc zzqcVar) {
        this.zzNr = null;
        this.zzNs = zzeaVar;
        this.zzNt = zzhVar;
        this.zzNu = zzqrVar;
        this.zzNv = null;
        this.zzNw = null;
        this.zzNx = z;
        this.zzNy = null;
        this.zzNz = zzqVar;
        this.orientation = i;
        this.zzNA = 2;
        this.url = null;
        this.zzvG = zzqcVar;
        this.zzNB = null;
        this.zzNC = null;
        this.zzND = null;
    }

    public AdOverlayInfoParcel(zzea zzeaVar, zzh zzhVar, zzhu zzhuVar, zzq zzqVar, zzqr zzqrVar, boolean z, int i, String str, zzqc zzqcVar, zzia zziaVar) {
        this.zzNr = null;
        this.zzNs = zzeaVar;
        this.zzNt = zzhVar;
        this.zzNu = zzqrVar;
        this.zzNv = zzhuVar;
        this.zzNw = null;
        this.zzNx = z;
        this.zzNy = null;
        this.zzNz = zzqVar;
        this.orientation = i;
        this.zzNA = 3;
        this.url = str;
        this.zzvG = zzqcVar;
        this.zzNB = zziaVar;
        this.zzNC = null;
        this.zzND = null;
    }

    public AdOverlayInfoParcel(zzea zzeaVar, zzh zzhVar, zzhu zzhuVar, zzq zzqVar, zzqr zzqrVar, boolean z, int i, String str, String str2, zzqc zzqcVar, zzia zziaVar) {
        this.zzNr = null;
        this.zzNs = zzeaVar;
        this.zzNt = zzhVar;
        this.zzNu = zzqrVar;
        this.zzNv = zzhuVar;
        this.zzNw = str2;
        this.zzNx = z;
        this.zzNy = str;
        this.zzNz = zzqVar;
        this.orientation = i;
        this.zzNA = 3;
        this.url = null;
        this.zzvG = zzqcVar;
        this.zzNB = zziaVar;
        this.zzNC = null;
        this.zzND = null;
    }

    public static void zza(Intent intent, AdOverlayInfoParcel adOverlayInfoParcel) {
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
    }

    public static AdOverlayInfoParcel zzb(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception e) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzhW() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzNs).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzhX() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzNt).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzhY() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzNu).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzhZ() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzNv).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzia() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzNB).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzib() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzNz).asBinder();
    }
}
