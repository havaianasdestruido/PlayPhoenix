package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class zzv extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzv> CREATOR = new zzw();
    private final PendingIntent mPendingIntent;
    private final String mTag;
    private final List<String> zzbEi;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzv(List<String> list, PendingIntent pendingIntent, String str) {
        this.zzbEi = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.mPendingIntent = pendingIntent;
        this.mTag = str;
    }

    public PendingIntent getPendingIntent() {
        return this.mPendingIntent;
    }

    public String getTag() {
        return this.mTag;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzw.zza(this, parcel, i);
    }

    public List<String> zzKn() {
        return this.zzbEi;
    }
}
