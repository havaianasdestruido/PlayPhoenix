package com.google.android.material.shape;

/* loaded from: classes.dex */
public class CutCornerTreatment extends CornerTreatment {
    public CutCornerTreatment(float size) {
        super(size);
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public void getCornerPath(float angle, float interpolation, ShapePath shapePath) {
        shapePath.reset(0.0f, getCornerSize() * interpolation, 180.0f, 180.0f - angle);
        double sin = Math.sin(Math.toRadians(angle));
        double cornerSize = getCornerSize();
        Double.isNaN(cornerSize);
        double d = sin * cornerSize;
        double d2 = interpolation;
        Double.isNaN(d2);
        float f = (float) (d * d2);
        double sin2 = Math.sin(Math.toRadians(90.0f - angle));
        double cornerSize2 = getCornerSize();
        Double.isNaN(cornerSize2);
        Double.isNaN(d2);
        shapePath.lineTo(f, (float) (sin2 * cornerSize2 * d2));
    }

    @Override // com.google.android.material.shape.CornerTreatment
    public CutCornerTreatment withSize(float cornerSize) {
        return new CutCornerTreatment(cornerSize);
    }
}
