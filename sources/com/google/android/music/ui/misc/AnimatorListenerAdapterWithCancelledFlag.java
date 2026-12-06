package com.google.android.music.ui.misc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class AnimatorListenerAdapterWithCancelledFlag extends AnimatorListenerAdapter {
    private final Map<Animator, Boolean> animatorCancelledMap = new HashMap();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        this.animatorCancelledMap.put(animation, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        this.animatorCancelledMap.put(animation, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean isCancelled(Animator animation) {
        return this.animatorCancelledMap.containsKey(animation) && this.animatorCancelledMap.get(animation).booleanValue();
    }
}
