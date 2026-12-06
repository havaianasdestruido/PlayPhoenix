package com.google.android.gms.location.places.internal;

import com.google.android.gms.location.places.PlacePhotoMetadata;

/* loaded from: classes.dex */
public class zzab implements PlacePhotoMetadata {
    private int mIndex;
    private final int zzMo;
    private final int zzMp;
    private final String zzbGZ;
    private final CharSequence zzbHa;

    public zzab(String str, int i, int i2, CharSequence charSequence, int i3) {
        this.zzbGZ = str;
        this.zzMo = i;
        this.zzMp = i2;
        this.zzbHa = charSequence;
        this.mIndex = i3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzab) {
            zzab zzabVar = (zzab) obj;
            return zzabVar.zzMo == this.zzMo && zzabVar.zzMp == this.zzMp && com.google.android.gms.common.internal.zzaa.equal(zzabVar.zzbGZ, this.zzbGZ) && com.google.android.gms.common.internal.zzaa.equal(zzabVar.zzbHa, this.zzbHa);
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(Integer.valueOf(this.zzMo), Integer.valueOf(this.zzMp), this.zzbGZ, this.zzbHa);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* renamed from: zzKW */
    public PlacePhotoMetadata freeze() {
        return this;
    }
}
