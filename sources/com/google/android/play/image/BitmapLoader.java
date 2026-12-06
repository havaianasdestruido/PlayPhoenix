package com.google.android.play.image;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public interface BitmapLoader {

    /* loaded from: classes.dex */
    public interface BitmapContainer {
        void cancelRequest();

        Bitmap getBitmap();

        int getRequestHeight();

        String getRequestUrl();

        int getRequestWidth();
    }

    /* loaded from: classes.dex */
    public interface BitmapLoadedHandler {
    }

    BitmapContainer get(String str, int i, int i2, boolean z, BitmapLoadedHandler bitmapLoadedHandler, boolean z2);
}
