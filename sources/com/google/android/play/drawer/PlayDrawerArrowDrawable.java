package com.google.android.play.drawer;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.support.v7.graphics.drawable.DrawerArrowDrawable;
import com.google.android.play.utils.BakedBezierInterpolator;

/* loaded from: classes.dex */
public class PlayDrawerArrowDrawable extends DrawerArrowDrawable {
    protected static final boolean SUPPORTS_ANIMATIONS;
    private ValueAnimator mDrawerArrowAnimator;

    static {
        SUPPORTS_ANIMATIONS = Build.VERSION.SDK_INT >= 11;
    }

    public PlayDrawerArrowDrawable(Context context) {
        super(context);
    }

    @Override // android.support.v7.graphics.drawable.DrawerArrowDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        invalidateSelf();
    }

    public void setPosition(float f) {
        boolean z;
        if (f != 1.0f) {
            z = f == 0.0f ? false : false;
            setProgress(f);
        }
        z = true;
        setVerticalMirror(z);
        setProgress(f);
    }

    public void setState(int i, int i2) {
        if (!SUPPORTS_ANIMATIONS) {
            setPosition(i != 0 ? 1.0f : 0.0f);
            return;
        }
        switch (i2) {
            case 0:
                setPosition(i != 0 ? 1.0f : 0.0f);
                return;
            case 1:
                setPosition(i != 0 ? 1.0f : 0.0f);
                ObjectAnimator duration = ObjectAnimator.ofInt(this, "alpha", 0, 255).setDuration(400L);
                duration.setInterpolator(BakedBezierInterpolator.INSTANCE);
                duration.start();
                return;
            case 2:
                ValueAnimator valueAnimator = this.mDrawerArrowAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float progress = getProgress();
                float[] fArr = new float[2];
                fArr[0] = progress;
                fArr[1] = i != 0 ? 1.0f : 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                this.mDrawerArrowAnimator = ofFloat;
                ofFloat.setDuration(i == 0 ? progress * 350.0f : (1.0f - progress) * 350.0f);
                this.mDrawerArrowAnimator.setInterpolator(BakedBezierInterpolator.INSTANCE);
                this.mDrawerArrowAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.play.drawer.PlayDrawerArrowDrawable.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        PlayDrawerArrowDrawable.this.setPosition(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                    }
                });
                this.mDrawerArrowAnimator.start();
                return;
            default:
                return;
        }
    }
}
