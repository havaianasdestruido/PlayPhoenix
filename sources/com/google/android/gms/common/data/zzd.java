package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* loaded from: classes.dex */
public class zzd<T extends SafeParcelable> extends AbstractDataBuffer<T> {
    private static final String[] zzaPJ = {"data"};
    private final Parcelable.Creator<T> zzaPK;

    public zzd(DataHolder dataHolder, Parcelable.Creator<T> creator) {
        super(dataHolder);
        this.zzaPK = creator;
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    /* renamed from: zzfM */
    public T get(int i) {
        byte[] byteArray = this.zzaML.getByteArray("data", i, this.zzaML.zzfN(i));
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(byteArray, 0, byteArray.length);
        obtain.setDataPosition(0);
        T createFromParcel = this.zzaPK.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }
}
