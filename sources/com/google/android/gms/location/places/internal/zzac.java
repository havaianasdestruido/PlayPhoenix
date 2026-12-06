package com.google.android.gms.location.places.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.location.places.PlacePhotoMetadata;

/* loaded from: classes.dex */
public class zzac extends zzah implements PlacePhotoMetadata {
    private final String zzbGZ;

    public zzac(DataHolder dataHolder, int i) {
        super(dataHolder, i);
        this.zzbGZ = getString("photo_fife_url");
    }

    public CharSequence getAttributions() {
        return zzW("photo_attributions", null);
    }

    public int getMaxHeight() {
        return zzz("photo_max_height", 0);
    }

    public int getMaxWidth() {
        return zzz("photo_max_width", 0);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* renamed from: zzKW */
    public PlacePhotoMetadata freeze() {
        return new zzab(this.zzbGZ, getMaxWidth(), getMaxHeight(), getAttributions(), this.zzaPH);
    }
}
