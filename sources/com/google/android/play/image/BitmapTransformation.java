package com.google.android.play.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* loaded from: classes2.dex */
public interface BitmapTransformation {

    /* loaded from: classes2.dex */
    public interface TransformationCallback {
        void onTransformationComplete(Bitmap transformedBitmap);
    }

    void drawFocusedOverlay(Canvas canvas, int width, int height);

    void drawPressedOverlay(Canvas canvas, int width, int height);

    int getTransformationInset(int viewWidth, int viewHeight);

    Bitmap transform(Bitmap source, int viewWidth, int viewHeight);
}
