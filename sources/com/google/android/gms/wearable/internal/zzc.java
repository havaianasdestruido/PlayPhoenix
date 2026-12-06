package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.internal.zzbv;

/* loaded from: classes.dex */
public class zzc extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzc> CREATOR = new zzd();
    public final zzbv cQ;
    public final IntentFilter[] cR;
    public final String cS;
    public final String cT;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzc(IBinder iBinder, IntentFilter[] intentFilterArr, String str, String str2) {
        this.cQ = iBinder != null ? zzbv.zza.zzjx(iBinder) : null;
        this.cR = intentFilterArr;
        this.cS = str;
        this.cT = str2;
    }

    public zzc(zzcw zzcwVar) {
        this.cQ = zzcwVar;
        this.cR = zzcwVar.zzaco();
        this.cS = zzcwVar.zzacp();
        this.cT = null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder zzCp() {
        zzbv zzbvVar = this.cQ;
        if (zzbvVar == null) {
            return null;
        }
        return zzbvVar.asBinder();
    }
}
