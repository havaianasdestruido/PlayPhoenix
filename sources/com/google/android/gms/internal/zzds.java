package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.InputStream;

@zzlz
/* loaded from: classes.dex */
public class zzds extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzds> CREATOR = new zzdt();
    private ParcelFileDescriptor zzzd;

    public zzds() {
        this(null);
    }

    public zzds(ParcelFileDescriptor parcelFileDescriptor) {
        this.zzzd = parcelFileDescriptor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzdt.zza(this, parcel, i);
    }

    public synchronized boolean zzeG() {
        return this.zzzd != null;
    }

    public synchronized InputStream zzeH() {
        if (this.zzzd == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.zzzd);
        this.zzzd = null;
        return autoCloseInputStream;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ParcelFileDescriptor zzeI() {
        return this.zzzd;
    }
}
