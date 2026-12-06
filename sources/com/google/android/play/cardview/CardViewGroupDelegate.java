package com.google.android.play.cardview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public interface CardViewGroupDelegate {
    void initialize(View cardView, Context context, AttributeSet attrs, int defStyle);

    void setBackgroundColor(View cardView, int color);

    void setBackgroundResource(View cardView, int resourceId);
}
