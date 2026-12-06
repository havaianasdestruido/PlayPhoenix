package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

/* loaded from: classes.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
    private float cradleVerticalOffset;
    private float fabDiameter;
    private float fabMargin;
    private float horizontalOffset;
    private float roundedCornerRadius;

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float length, float center, float interpolation, ShapePath shapePath) {
        float f = this.fabDiameter;
        if (f == 0.0f) {
            shapePath.lineTo(length, 0.0f);
            return;
        }
        float f2 = ((this.fabMargin * 2.0f) + f) / 2.0f;
        float f3 = interpolation * this.roundedCornerRadius;
        float f4 = center + this.horizontalOffset;
        float f5 = (this.cradleVerticalOffset * interpolation) + ((1.0f - interpolation) * f2);
        if (f5 / f2 >= 1.0f) {
            shapePath.lineTo(length, 0.0f);
            return;
        }
        float f6 = f2 + f3;
        float f7 = f5 + f3;
        float sqrt = (float) Math.sqrt((f6 * f6) - (f7 * f7));
        float f8 = f4 - sqrt;
        float f9 = f4 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f7));
        float f10 = 90.0f - degrees;
        shapePath.lineTo(f8, 0.0f);
        float f11 = f3 * 2.0f;
        shapePath.addArc(f8 - f3, 0.0f, f8 + f3, f11, 270.0f, degrees);
        shapePath.addArc(f4 - f2, (-f2) - f5, f4 + f2, f2 - f5, 180.0f - f10, (f10 * 2.0f) - 180.0f);
        shapePath.addArc(f9 - f3, 0.0f, f9 + f3, f11, 270.0f - degrees, degrees);
        shapePath.lineTo(length, 0.0f);
    }

    public float getFabDiameter() {
        return this.fabDiameter;
    }

    public void setFabDiameter(float fabDiameter) {
        this.fabDiameter = fabDiameter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setHorizontalOffset(float horizontalOffset) {
        this.horizontalOffset = horizontalOffset;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getCradleVerticalOffset() {
        return this.cradleVerticalOffset;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCradleVerticalOffset(float cradleVerticalOffset) {
        this.cradleVerticalOffset = cradleVerticalOffset;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getFabCradleMargin() {
        return this.fabMargin;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setFabCradleMargin(float fabMargin) {
        this.fabMargin = fabMargin;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getFabCradleRoundedCornerRadius() {
        return this.roundedCornerRadius;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setFabCradleRoundedCornerRadius(float roundedCornerRadius) {
        this.roundedCornerRadius = roundedCornerRadius;
    }
}
