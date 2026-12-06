package com.google.android.gms.ads.internal.purchase;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzky;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public final class GInAppPurchaseManagerInfoParcel extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<GInAppPurchaseManagerInfoParcel> CREATOR = new zza();
    public final zzky zzPa;
    public final Context zzPb;
    public final zzj zzPc;
    public final zzk zzwe;

    public GInAppPurchaseManagerInfoParcel(Context context, zzk zzkVar, zzky zzkyVar, zzj zzjVar) {
        this.zzPb = context;
        this.zzwe = zzkVar;
        this.zzPa = zzkyVar;
        this.zzPc = zzjVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GInAppPurchaseManagerInfoParcel(IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4) {
        this.zzwe = (zzk) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder));
        this.zzPa = (zzky) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder2));
        this.zzPb = (Context) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder3));
        this.zzPc = (zzj) com.google.android.gms.dynamic.zzd.zzI(IObjectWrapper.zza.zzdZ(iBinder4));
    }

    public static void zza(Intent intent, GInAppPurchaseManagerInfoParcel gInAppPurchaseManagerInfoParcel) {
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.internal.purchase.InAppPurchaseManagerInfo", gInAppPurchaseManagerInfoParcel);
        intent.putExtra("com.google.android.gms.ads.internal.purchase.InAppPurchaseManagerInfo", bundle);
    }

    public static GInAppPurchaseManagerInfoParcel zzc(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.internal.purchase.InAppPurchaseManagerInfo");
            bundleExtra.setClassLoader(GInAppPurchaseManagerInfoParcel.class.getClassLoader());
            return (GInAppPurchaseManagerInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.internal.purchase.InAppPurchaseManagerInfo");
        } catch (Exception e) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zziK() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzPc).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zziL() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzwe).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zziM() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzPa).asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zziN() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzPb).asBinder();
    }
}
