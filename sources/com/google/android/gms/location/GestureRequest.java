package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class GestureRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    private final List<Integer> zzbDI;
    private static final List<Integer> zzbDE = Collections.unmodifiableList(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19));
    private static final List<Integer> zzbDF = Collections.unmodifiableList(Arrays.asList(1));
    private static final List<Integer> zzbDG = Collections.unmodifiableList(Arrays.asList(2, 4, 6, 8, 10, 12, 14, 16, 18, 19));
    private static final List<Integer> zzbDH = Collections.unmodifiableList(Arrays.asList(3, 5, 7, 9, 11, 13, 15, 17));
    public static final Parcelable.Creator<GestureRequest> CREATOR = new zzl();

    public GestureRequest(List<Integer> list) {
        this.zzbDI = list;
    }

    public List<Integer> getGestureTypes() {
        return this.zzbDI;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzl.zza(this, parcel, i);
    }
}
