package com.google.android.music.art;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
interface InternalBitmapProvider {
    Bitmap obtainBitmap(int width, int height, Bitmap.Config config);

    void returnBitmap(Bitmap bitmap);
}
