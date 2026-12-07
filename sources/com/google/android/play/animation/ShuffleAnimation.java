package com.google.android.play.animation;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AnimationUtils;

/* loaded from: classes2.dex */
public class ShuffleAnimation {
    private static final float SQRT_2;
    public static final boolean SUPPORTS_SHUFFLE_ANIMATION;
    private static int[] sContainerPos;
    private static int[] sViewPos;

    static {
        SUPPORTS_SHUFFLE_ANIMATION = Build.VERSION.SDK_INT >= 18;
        SQRT_2 = (float) Math.sqrt(2.0d);
        sViewPos = new int[2];
        sContainerPos = new int[2];
    }

    public static ViewPropertyAnimator shuffleAnimator(View view, ViewGroup container, boolean directionUp) {
        if (!SUPPORTS_SHUFFLE_ANIMATION) {
            return null;
        }
        View rootView = view.getRootView();
        view.getLocationInWindow(sViewPos);
        container.getLocationInWindow(sContainerPos);
        float height = (sViewPos[1] - sContainerPos[1]) / rootView.getHeight();
        float width = (sViewPos[0] - sContainerPos[0]) / rootView.getWidth();
        if (!directionUp) {
            height = 1.0f - height;
            width = 1.0f - width;
        }
        float width2 = (view.getWidth() * SQRT_2) / 2.0f;
        view.setTranslationY(directionUp ? container.getHeight() : 0.0f);
        view.setRotation(directionUp ? 16.0f : 0.0f);
        long min = Math.min((directionUp ? 250L : 350L) + Math.max(0L, (long) ((height * ((float) 350)) + (width * ((float) 150)))), 500L);
        ViewPropertyAnimator animate = view.animate();
        animate.cancel();
        animate.translationY(directionUp ? 0.0f : container.getHeight() + width2).rotation(directionUp ? 0.0f : 16.0f).setDuration(min);
        if (Build.VERSION.SDK_INT >= 21 && directionUp) {
            animate.setInterpolator(AnimationUtils.loadInterpolator(view.getContext(), 17563662));
        }
        return animate;
    }
}
