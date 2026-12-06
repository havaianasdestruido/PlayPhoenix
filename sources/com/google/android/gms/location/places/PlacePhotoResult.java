package com.google.android.gms.location.places;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class PlacePhotoResult extends com.google.android.gms.common.internal.safeparcel.zza implements Result {
    public static final Parcelable.Creator<PlacePhotoResult> CREATOR = new zzh();
    private final Bitmap mBitmap;
    final int mVersionCode;
    private final Status zzaiT;
    final BitmapTeleporter zzbFC;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlacePhotoResult(int i, Status status, BitmapTeleporter bitmapTeleporter) {
        this.mVersionCode = i;
        this.zzaiT = status;
        this.zzbFC = bitmapTeleporter;
        this.mBitmap = bitmapTeleporter != null ? bitmapTeleporter.get() : null;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzaiT;
    }

    public String toString() {
        return zzaa.zzB(this).zzh(NotificationCompat.CATEGORY_STATUS, this.zzaiT).zzh("bitmap", this.mBitmap).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
