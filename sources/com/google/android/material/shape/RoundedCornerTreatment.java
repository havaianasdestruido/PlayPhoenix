package com.google.android.material.shape;

/* loaded from: classes.dex */
public class RoundedCornerTreatment extends CornerTreatment {
    public RoundedCornerTreatment(float radius) {
        super(radius);
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public void getCornerPath(float angle, float interpolation, ShapePath shapePath) {
        float cornerSize = getCornerSize();
        shapePath.reset(0.0f, cornerSize * interpolation, 180.0f, 180.0f - angle);
        float f = cornerSize * 2.0f * interpolation;
        shapePath.addArc(0.0f, 0.0f, f, f, 180.0f, angle);
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public RoundedCornerTreatment withSize(float cornerSize) {
        return new RoundedCornerTreatment(cornerSize);
    }
}
