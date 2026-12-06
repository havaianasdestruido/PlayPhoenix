package com.google.android.play.utils;

import android.graphics.Rect;
import android.support.v4.view.accessibility.AccessibilityManagerCompat;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes2.dex */
public class PlayTouchDelegate extends TouchDelegate {
    private final AccessibilityManager mAccessibilityManager;
    private final Rect mPlayBounds;
    private boolean mPlayDelegateTargeted;
    private final View mPlayDelegateView;
    private final int mPlaySlop;
    private final Rect mPlaySlopBounds;

    public PlayTouchDelegate(Rect bounds, View delegateView) {
        super(bounds, delegateView);
        this.mPlayBounds = bounds;
        this.mPlaySlop = ViewConfiguration.get(delegateView.getContext()).getScaledTouchSlop();
        Rect rect = new Rect(bounds);
        this.mPlaySlopBounds = rect;
        int i = this.mPlaySlop;
        rect.inset(-i, -i);
        this.mPlayDelegateView = delegateView;
        this.mAccessibilityManager = (AccessibilityManager) delegateView.getContext().getSystemService("accessibility");
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent event) {
        boolean z;
        boolean z2;
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        if (accessibilityManager == null || !AccessibilityManagerCompat.isTouchExplorationEnabled(accessibilityManager)) {
            int x = (int) event.getX();
            int y = (int) event.getY();
            int action = event.getAction();
            boolean z3 = true;
            if (action == 0) {
                if (this.mPlayBounds.contains(x, y)) {
                    this.mPlayDelegateTargeted = true;
                    z = true;
                }
                z = false;
            } else if (action == 1 || action == 2) {
                boolean z4 = this.mPlayDelegateTargeted;
                if (z4 && !this.mPlaySlopBounds.contains(x, y)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (event.getAction() == 1) {
                    this.mPlayDelegateTargeted = false;
                }
                z3 = z2;
                z = z4;
            } else {
                if (action == 3) {
                    z = this.mPlayDelegateTargeted;
                    this.mPlayDelegateTargeted = false;
                }
                z = false;
            }
            if (z) {
                View view = this.mPlayDelegateView;
                if (z3) {
                    event.setLocation(view.getWidth() / 2, view.getHeight() / 2);
                } else {
                    float f = -(this.mPlaySlop * 2);
                    event.setLocation(f, f);
                }
                return view.dispatchTouchEvent(event);
            }
            return false;
        }
        return false;
    }
}
