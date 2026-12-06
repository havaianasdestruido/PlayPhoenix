package com.google.android.play.animation;

import android.os.Build;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;

/* loaded from: classes2.dex */
public final class AnimationCompat {
    private final View mView;
    private float mAlpha = 1.0f;
    private float mTranslationY = 0.0f;
    private float mTranslationX = 0.0f;
    private float mScale = 1.0f;

    public AnimationCompat(View view) {
        this.mView = view;
    }

    public void setAlpha(float alpha) {
        if (this.mView == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            this.mView.setAlpha(alpha);
        } else if (this.mAlpha != alpha) {
            this.mAlpha = alpha;
            AlphaAnimation alphaAnimation = new AlphaAnimation(alpha, alpha);
            alphaAnimation.setDuration(0L);
            alphaAnimation.setFillAfter(true);
            this.mView.startAnimation(alphaAnimation);
        }
    }

    public float getAlpha() {
        if (this.mView == null) {
            return this.mAlpha;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            return this.mView.getAlpha();
        }
        return this.mAlpha;
    }

    public void animateAlpha(final float toAlpha, int duration) {
        if (this.mView == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 12) {
            this.mView.animate().alpha(toAlpha).setDuration(duration);
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(this.mAlpha, toAlpha);
        alphaAnimation.setDuration(duration);
        alphaAnimation.setFillAfter(true);
        if (Build.VERSION.SDK_INT < 12) {
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.google.android.play.animation.AnimationCompat.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    AnimationCompat.this.mAlpha = toAlpha;
                }
            });
        }
        this.mView.startAnimation(alphaAnimation);
    }

    public void animateZ(float z, int duration, int startDelay) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.mView.animate().z(z).setDuration(duration).setStartDelay(startDelay);
        }
    }

    public void setTranslationX(float translationX) {
        if (this.mView == null) {
            this.mTranslationX = translationX;
        } else if (Build.VERSION.SDK_INT >= 11) {
            this.mView.setTranslationX(translationX);
        } else if (this.mTranslationX != translationX) {
            this.mTranslationX = translationX;
            TranslateAnimation translateAnimation = new TranslateAnimation(translationX, translationX, 0.0f, 0.0f);
            translateAnimation.setDuration(0L);
            translateAnimation.setFillAfter(true);
            this.mView.startAnimation(translateAnimation);
        }
    }

    public float getTranslationY() {
        if (this.mView == null) {
            return this.mTranslationY;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            return this.mView.getTranslationY();
        }
        return this.mTranslationY;
    }

    public void setTranslationY(float translationY) {
        if (this.mView == null) {
            this.mTranslationY = translationY;
        } else if (Build.VERSION.SDK_INT >= 11) {
            this.mView.setTranslationY(translationY);
        } else if (this.mTranslationY != translationY) {
            this.mTranslationY = translationY;
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, translationY, translationY);
            translateAnimation.setDuration(0L);
            translateAnimation.setFillAfter(true);
            this.mView.startAnimation(translateAnimation);
        }
    }

    public void setScale(float scale) {
        if (this.mView == null) {
            this.mScale = scale;
        } else if (Build.VERSION.SDK_INT >= 11) {
            this.mView.setScaleX(scale);
            this.mView.setScaleY(scale);
        } else if (this.mScale != scale) {
            this.mScale = scale;
            float f = this.mScale;
            ScaleAnimation scaleAnimation = new ScaleAnimation(f, f, f, f);
            scaleAnimation.setDuration(0L);
            scaleAnimation.setFillAfter(true);
            this.mView.startAnimation(scaleAnimation);
        }
    }

    public void animateScale(final float toScale, int duration) {
        if (this.mView == null) {
            this.mScale = toScale;
        } else if (Build.VERSION.SDK_INT >= 12) {
            this.mView.animate().scaleX(toScale).scaleY(toScale).setDuration(duration);
        } else {
            float f = this.mScale;
            ScaleAnimation scaleAnimation = new ScaleAnimation(f, toScale, f, toScale);
            scaleAnimation.setDuration(duration);
            scaleAnimation.setFillAfter(true);
            if (Build.VERSION.SDK_INT < 12) {
                scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.google.android.play.animation.AnimationCompat.2
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        AnimationCompat.this.mScale = toScale;
                    }
                });
            }
            this.mView.startAnimation(scaleAnimation);
        }
    }
}
