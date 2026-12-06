package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
class CenteredOverlayPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static CenteredOverlayPostProcessor sInstance;
    private static final Paint sPaint;

    static {
        Paint paint = new Paint(3);
        sPaint = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
    }

    private CenteredOverlayPostProcessor() {
    }

    public static CenteredOverlayPostProcessor getInstance() {
        if (sInstance == null) {
            synchronized (sInitializationLock) {
                if (sInstance == null) {
                    sInstance = new CenteredOverlayPostProcessor();
                }
            }
        }
        return sInstance;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getPostProcessingMode(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        return 1;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public Pair<Bitmap, Palette> renderPostProcess(ArtRequest request, Bitmap[] images, InternalBitmapProvider provider, Bitmap result) {
        checkRequestAndImages(request, images);
        Preconditions.checkArgument(images.length == 2);
        Preconditions.checkNotNull(result, "result must not be null");
        Preconditions.checkArgument(result.isMutable(), "result must be a mutable bitmap.");
        Bitmap bitmap = images[0];
        Bitmap bitmap2 = images[1];
        SingleImageCropPostProcessor.getInstance().renderPostProcess(request, new Bitmap[]{bitmap}, provider, result);
        int width = result.getWidth() / 2;
        int height = result.getHeight() / 2;
        new Canvas(result).drawBitmap(bitmap2, (Rect) null, new RectF(width - (bitmap2.getHeight() / 2), height - (bitmap2.getHeight() / 2), width + (bitmap2.getHeight() / 2), height + (bitmap2.getHeight() / 2)), sPaint);
        return new Pair<>(result, null);
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMaxNeededImageCount(ArtDescriptor descriptor) {
        return 2;
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMinNeededImageCount(ArtDescriptor descriptor) {
        return 2;
    }
}
