package com.google.android.music.ui;

import android.animation.Animator;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
public class BaseTrackListScrollTransition extends Transition {
    private Interpolator mInterpolator;
    private static final String[] TRANSITION_PROPERTIES = {"android:music:scrollListView:scrollY"};
    private static final Property<View, Integer> SCROLL_Y_PROPERTY = new Property<View, Integer>(Integer.class, "scrollY") { // from class: com.google.android.music.ui.BaseTrackListScrollTransition.1
        @Override // android.util.Property
        public void set(View object, Integer value) {
            BaseTrackListView baseTrackListView = (BaseTrackListView) object;
            int intValue = value.intValue() - get(object).intValue();
            if (value.intValue() > -1 && baseTrackListView != null) {
                baseTrackListView.scrollListBy(intValue);
            }
        }

        @Override // android.util.Property
        public Integer get(View object) {
            return new Integer(BaseTrackListScrollTransition.getScrollY(object));
        }
    };

    public BaseTrackListScrollTransition(Context context) {
        this.mInterpolator = AnimationUtils.loadInterpolator(context, 17563661);
    }

    @Override // android.transition.Transition
    public String[] getTransitionProperties() {
        return TRANSITION_PROPERTIES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getScrollY(View view) {
        BaseTrackListView baseTrackListView = (BaseTrackListView) view;
        if (baseTrackListView == null) {
            return -1;
        }
        return baseTrackListView.getAbsoluteY();
    }

    private void captureValues(TransitionValues values) {
        int scrollY;
        if (values != null && values.values != null && (scrollY = getScrollY(values.view)) > -1) {
            values.values.put("android:music:scrollListView:scrollY", new Integer(scrollY));
        }
    }

    @Override // android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.transition.Transition
    public Animator createAnimator(final ViewGroup sceneRoot, TransitionValues startValues, TransitionValues endValues) {
        if (startValues == null || endValues == null || startValues.values == null || endValues.values == null || startValues.values.get("android:music:scrollListView:scrollY") == null || endValues.values.get("android:music:scrollListView:scrollY") == null) {
            return null;
        }
        return getScrollAnimator(sceneRoot, startValues, endValues);
    }

    private Animator getScrollAnimator(final ViewGroup sceneRoot, TransitionValues startValues, final TransitionValues endValues) {
        int intValue = ((Integer) startValues.values.get("android:music:scrollListView:scrollY")).intValue();
        int intValue2 = ((Integer) endValues.values.get("android:music:scrollListView:scrollY")).intValue();
        BaseTrackListView baseTrackListView = (BaseTrackListView) endValues.view;
        if (baseTrackListView == null) {
            return null;
        }
        baseTrackListView.setAbsoluteY(intValue);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(baseTrackListView, (Property<BaseTrackListView, V>) SCROLL_Y_PROPERTY, (TypeEvaluator) new IntEvaluator(), (Object[]) new Integer[]{Integer.valueOf(intValue), Integer.valueOf(intValue2)});
        ofObject.setInterpolator(this.mInterpolator);
        return ofObject;
    }
}
