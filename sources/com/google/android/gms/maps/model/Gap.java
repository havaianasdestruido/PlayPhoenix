package com.google.android.gms.maps.model;

/* loaded from: classes.dex */
public final class Gap extends PatternItem {
    public Gap(float len) {
        super(2, Float.valueOf(len));
        this.length = len;
    }
    public final float length;

    @Override // com.google.android.gms.maps.model.PatternItem
    public String toString() {
        float f = this.length;
        StringBuilder sb = new StringBuilder(29);
        sb.append("[Gap: length=");
        sb.append(f);
        sb.append("]");
        return sb.toString();
    }
}
