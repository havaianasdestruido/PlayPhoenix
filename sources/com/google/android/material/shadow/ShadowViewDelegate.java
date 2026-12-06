package com.google.android.material.shadow;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public interface ShadowViewDelegate {
    boolean isCompatPaddingEnabled();

    void setBackgroundDrawable(Drawable background);

    void setShadowPadding(int left, int top, int right, int bottom);
}
