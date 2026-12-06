package com.google.android.play.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* loaded from: classes.dex */
public interface BitmapTransformation {

    /* loaded from: classes.dex */
    public interface TransformationCallback {
        void onTransformationComplete(Bitmap bitmap);
    }

    void drawFocusedOverlay(Canvas canvas, int i, int i2);

    void drawPressedOverlay(Canvas canvas, int i, int i2);

    int getTransformationInset(int i, int i2);

    Bitmap transform(Bitmap bitmap, int i, int i2);
}
