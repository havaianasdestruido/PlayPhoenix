package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;

/* loaded from: classes.dex */
class ColorOverlayPostProcessor extends BaseArtPostProcessor {
    private final int mOverlayColor;

    private ColorOverlayPostProcessor(int color) {
        this.mOverlayColor = color;
    }

    public static ColorOverlayPostProcessor getInstance(int color) {
        return new ColorOverlayPostProcessor(color);
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getPostProcessingMode(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        return 1;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public Pair<Bitmap, Palette> renderPostProcess(ArtRequest request, Bitmap[] images, InternalBitmapProvider provider, Bitmap result) {
        checkRequestAndImages(request, images);
        Canvas canvas = new Canvas(result);
        canvas.drawBitmap(images[0], 0.0f, 0.0f, (Paint) null);
        canvas.drawColor(this.mOverlayColor);
        return new Pair<>(result, null);
    }
}
