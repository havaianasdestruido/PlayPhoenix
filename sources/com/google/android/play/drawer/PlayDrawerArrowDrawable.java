package com.google.android.play.drawer;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.support.v7.graphics.drawable.DrawerArrowDrawable;
import com.google.android.play.utils.BakedBezierInterpolator;

/* loaded from: classes2.dex */
public class PlayDrawerArrowDrawable extends DrawerArrowDrawable {
    protected static final boolean SUPPORTS_ANIMATIONS;
    private ValueAnimator mDrawerArrowAnimator;

    static {
        SUPPORTS_ANIMATIONS = Build.VERSION.SDK_INT >= 11;
    }

    public PlayDrawerArrowDrawable(Context context) {
        super(context);
    }

    public void setState(int state, int switchType) {
        long j;
        if (!SUPPORTS_ANIMATIONS) {
            setPosition(state != 0 ? 1.0f : 0.0f);
        } else if (switchType == 0) {
            setPosition(state != 0 ? 1.0f : 0.0f);
        } else if (switchType == 1) {
            setPosition(state != 0 ? 1.0f : 0.0f);
            ObjectAnimator duration = ObjectAnimator.ofInt(this, "alpha", 0, 255).setDuration(400L);
            duration.setInterpolator(BakedBezierInterpolator.INSTANCE);
            duration.start();
        } else if (switchType == 2) {
            ValueAnimator valueAnimator = this.mDrawerArrowAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float progress = getProgress();
            float[] fArr = new float[2];
            fArr[0] = progress;
            fArr[1] = state != 0 ? 1.0f : 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
            this.mDrawerArrowAnimator = ofFloat;
            if (state != 0) {
                j = (long) ((1.0f - progress) * 350.0f);
            } else {
                j = (long) (progress * 350.0f);
            }
            ofFloat.setDuration(j);
            this.mDrawerArrowAnimator.setInterpolator(BakedBezierInterpolator.INSTANCE);
            this.mDrawerArrowAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.play.drawer.PlayDrawerArrowDrawable.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator animation) {
                    PlayDrawerArrowDrawable.this.setPosition(((Float) animation.getAnimatedValue()).floatValue());
                }
            });
            this.mDrawerArrowAnimator.start();
        }
    }

    public void setPosition(float position) {
        if (position == 1.0f) {
            setVerticalMirror(true);
        } else if (position == 0.0f) {
            setVerticalMirror(false);
        }
        setProgress(position);
    }

    @Override // android.support.v7.graphics.drawable.DrawerArrowDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        super.setAlpha(alpha);
        invalidateSelf();
    }
}
