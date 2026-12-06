package com.google.android.material.shape;

import android.util.Log;

/* loaded from: classes.dex */
public class CornerTreatment {
    private final float cornerSize;

    public CornerTreatment() {
        this.cornerSize = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CornerTreatment(float cornerSize) {
        this.cornerSize = cornerSize;
    }

    public void getCornerPath(float angle, float interpolation, ShapePath shapePath) {
    }

    public float getCornerSize() {
        return this.cornerSize;
    }

    public CornerTreatment withSize(float cornerSize) {
        return new CornerTreatment(cornerSize);
    }

    public static CornerTreatment withSizeAndCornerClassCheck(CornerTreatment treatment, float cornerSize) {
        CornerTreatment withSize = treatment.withSize(cornerSize);
        if (!withSize.getClass().equals(treatment.getClass())) {
            Log.w("CornerTreatment", "CornerTreatments should override withSize() to return an instance of their class");
        }
        return withSize;
    }
}
