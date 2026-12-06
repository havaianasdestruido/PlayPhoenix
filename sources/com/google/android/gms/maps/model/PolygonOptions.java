package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PolygonOptions extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new zzk();
    private int mFillColor;
    private int mStrokeColor;
    private float mStrokeWidth;
    private float zzbJW;
    private boolean zzbJX;
    private boolean zzbJY;
    private List<PatternItem> zzbJZ;
    private final List<List<LatLng>> zzbKA;
    private boolean zzbKB;
    private int zzbKC;
    private final List<LatLng> zzbKz;

    public PolygonOptions() {
        this.mStrokeWidth = 10.0f;
        this.mStrokeColor = -16777216;
        this.mFillColor = 0;
        this.zzbJW = 0.0f;
        this.zzbJX = true;
        this.zzbKB = false;
        this.zzbJY = false;
        this.zzbKC = 0;
        this.zzbJZ = null;
        this.zzbKz = new ArrayList();
        this.zzbKA = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PolygonOptions(List<LatLng> list, List list2, float f, int i, int i2, float f2, boolean z, boolean z2, boolean z3, int i3, List<PatternItem> list3) {
        this.mStrokeWidth = 10.0f;
        this.mStrokeColor = -16777216;
        this.mFillColor = 0;
        this.zzbJW = 0.0f;
        this.zzbJX = true;
        this.zzbKB = false;
        this.zzbJY = false;
        this.zzbKC = 0;
        this.zzbJZ = null;
        this.zzbKz = list;
        this.zzbKA = list2;
        this.mStrokeWidth = f;
        this.mStrokeColor = i;
        this.mFillColor = i2;
        this.zzbJW = f2;
        this.zzbJX = z;
        this.zzbKB = z2;
        this.zzbJY = z3;
        this.zzbKC = i3;
        this.zzbJZ = list3;
    }

    public int getFillColor() {
        return this.mFillColor;
    }

    public List<LatLng> getPoints() {
        return this.zzbKz;
    }

    public int getStrokeColor() {
        return this.mStrokeColor;
    }

    public int getStrokeJointType() {
        return this.zzbKC;
    }

    public List<PatternItem> getStrokePattern() {
        return this.zzbJZ;
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    public float getZIndex() {
        return this.zzbJW;
    }

    public boolean isClickable() {
        return this.zzbJY;
    }

    public boolean isGeodesic() {
        return this.zzbKB;
    }

    public boolean isVisible() {
        return this.zzbJX;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List zzLL() {
        return this.zzbKA;
    }
}
