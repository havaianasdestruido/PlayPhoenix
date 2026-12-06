package com.google.android.music.ui.common;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes2.dex */
public class StatefulAlphaAnimation extends Animation {
    private float mCurrentAlpha;
    private final float mFromAlpha;
    private final float mToAlpha;

    public StatefulAlphaAnimation(float fromAlpha, float toAlpha) {
        this.mFromAlpha = fromAlpha;
        this.mToAlpha = toAlpha;
        this.mCurrentAlpha = fromAlpha;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float interpolatedTime, Transformation t) {
        float f = this.mFromAlpha;
        float f2 = f + ((this.mToAlpha - f) * interpolatedTime);
        this.mCurrentAlpha = f2;
        t.setAlpha(f2);
    }

    @Override // android.view.animation.Animation
    public boolean willChangeTransformationMatrix() {
        return false;
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return false;
    }
}
