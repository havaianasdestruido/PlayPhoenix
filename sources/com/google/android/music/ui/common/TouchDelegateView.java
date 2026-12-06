package com.google.android.music.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class TouchDelegateView extends View {
    private View mDelegateView;
    private final int mDelegateViewId;

    public TouchDelegateView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDelegateView = null;
        int resourceId = context.obtainStyledAttributes(attrs, R.styleable.TouchDelagate).getResourceId(R.styleable.TouchDelagate_delegate, -1);
        this.mDelegateViewId = resourceId;
        if (resourceId == -1) {
            throw new IllegalArgumentException("must provide a delegate");
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mDelegateView = findDelegate();
    }

    private View findDelegate() {
        ViewParent parent = getParent();
        while (parent != null && (parent instanceof View)) {
            View view = (View) parent;
            View findViewById = view.findViewById(this.mDelegateViewId);
            if (findViewById != null) {
                return findViewById;
            }
            parent = view.getParent();
        }
        int i = this.mDelegateViewId;
        StringBuilder sb = new StringBuilder(47);
        sb.append("Could not find the delegateView id: ");
        sb.append(i);
        Log.e("TouchDelegateView", sb.toString());
        return null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View view = this.mDelegateView;
        if (view == null) {
            Log.e("TouchDelegateView", "Delegate view was null.  Not passing event");
            return false;
        } else if (view.getVisibility() != 0) {
            return false;
        } else {
            return this.mDelegateView.dispatchTouchEvent(event);
        }
    }
}
