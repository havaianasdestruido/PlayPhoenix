package com.google.android.play.utils;

import android.graphics.Rect;
import android.support.v4.view.accessibility.AccessibilityManagerCompat;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
public class PlayTouchDelegate extends TouchDelegate {
    private final AccessibilityManager mAccessibilityManager;
    private final Rect mPlayBounds;
    private boolean mPlayDelegateTargeted;
    private final View mPlayDelegateView;
    private final int mPlaySlop;
    private final Rect mPlaySlopBounds;

    public PlayTouchDelegate(Rect rect, View view) {
        super(rect, view);
        this.mPlayBounds = rect;
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.mPlaySlop = scaledTouchSlop;
        Rect rect2 = new Rect(rect);
        this.mPlaySlopBounds = rect2;
        rect2.inset(-scaledTouchSlop, -scaledTouchSlop);
        this.mPlayDelegateView = view;
        this.mAccessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        if (accessibilityManager == null || !AccessibilityManagerCompat.isTouchExplorationEnabled(accessibilityManager)) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            boolean z2 = true;
            switch (motionEvent.getAction()) {
                case 0:
                    if (this.mPlayBounds.contains(x, y)) {
                        this.mPlayDelegateTargeted = true;
                        z = true;
                        break;
                    }
                    z = true;
                    z2 = false;
                    break;
                case 1:
                case 2:
                    boolean z3 = this.mPlayDelegateTargeted;
                    z = !z3 || this.mPlaySlopBounds.contains(x, y);
                    if (motionEvent.getAction() == 1) {
                        this.mPlayDelegateTargeted = false;
                    }
                    z2 = z3;
                    break;
                case 3:
                    boolean z4 = this.mPlayDelegateTargeted;
                    this.mPlayDelegateTargeted = false;
                    z2 = z4;
                    z = true;
                    break;
                default:
                    z = true;
                    z2 = false;
                    break;
            }
            if (z2) {
                View view = this.mPlayDelegateView;
                if (z) {
                    motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
                } else {
                    int i = this.mPlaySlop;
                    float f = -(i + i);
                    motionEvent.setLocation(f, f);
                }
                return view.dispatchTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }
}
