package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class LocationSettingsRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new zzs();
    private final boolean zzbDX;
    private final boolean zzbDY;
    private LocationSettingsConfiguration zzbDZ;
    private final List<LocationRequest> zzbmB;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationSettingsRequest(List<LocationRequest> list, boolean z, boolean z2, LocationSettingsConfiguration locationSettingsConfiguration) {
        this.zzbmB = list;
        this.zzbDX = z;
        this.zzbDY = z2;
        this.zzbDZ = locationSettingsConfiguration;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzs.zza(this, parcel, i);
    }

    public List<LocationRequest> zzGb() {
        return Collections.unmodifiableList(this.zzbmB);
    }

    public boolean zzKk() {
        return this.zzbDX;
    }

    public boolean zzKl() {
        return this.zzbDY;
    }

    public LocationSettingsConfiguration zzKm() {
        return this.zzbDZ;
    }
}
