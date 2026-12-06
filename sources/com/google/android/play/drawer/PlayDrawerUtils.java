package com.google.android.play.drawer;

import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewCompat;
import android.widget.TextView;

/* loaded from: classes2.dex */
class PlayDrawerUtils {
    public static void setDrawableStartAndEnd(TextView textView, Drawable drawableStart, Drawable drawableEnd, boolean useLtr) {
        if (useLtr) {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawableStart, (Drawable) null, drawableEnd, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(drawableEnd, (Drawable) null, drawableStart, (Drawable) null);
        }
    }

    public static void setTextAlignmentStart(TextView textView) {
        textView.setGravity(8388627);
    }

    public static void setPaddingStart(TextView view, int startPadding) {
        ViewCompat.setPaddingRelative(view, startPadding, view.getPaddingTop(), ViewCompat.getPaddingEnd(view), view.getPaddingBottom());
    }
}
