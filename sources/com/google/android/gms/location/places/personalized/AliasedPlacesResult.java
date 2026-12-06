package com.google.android.gms.location.places.personalized;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* loaded from: classes.dex */
public class AliasedPlacesResult extends com.google.android.gms.common.internal.safeparcel.zza implements Result {
    public static final Parcelable.Creator<AliasedPlacesResult> CREATOR = new zzc();
    final int mVersionCode;
    private final Status zzaiT;
    private final List<AliasedPlace> zzbHo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AliasedPlacesResult(int i, Status status, List<AliasedPlace> list) {
        this.mVersionCode = i;
        this.zzaiT = status;
        this.zzbHo = list;
    }

    public List<AliasedPlace> getAliasedPlaces() {
        return this.zzbHo;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzaiT;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
