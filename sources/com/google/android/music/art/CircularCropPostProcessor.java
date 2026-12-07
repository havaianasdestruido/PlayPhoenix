package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.log.Log;
import com.google.common.base.Preconditions;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CircularCropPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static CircularCropPostProcessor sInstance;

    private CircularCropPostProcessor() {
    }

    public static CircularCropPostProcessor getInstance() {
        if (sInstance == null) {
            synchronized (sInitializationLock) {
                if (sInstance == null) {
                    sInstance = new CircularCropPostProcessor();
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
        Bitmap bitmap;
        checkRequestAndImages(request, images);
        Preconditions.checkNotNull(result, "result must not be null");
        Preconditions.checkArgument(result.isMutable(), "result must be a mutable bitmap.");
        if (LOGV) {
            Log.v("CircularCropPostProc", "Single Image Processor: Using render mode");
        }
        Bitmap bitmap2 = images[0];
        Bitmap bitmap3 = null;
        try {
            if (result.getConfig() != Bitmap.Config.ARGB_8888) {
                bitmap = provider.obtainBitmap(result.getWidth(), result.getHeight(), Bitmap.Config.ARGB_8888);
                if (bitmap == null) {
                    if (bitmap != null) {
                        provider.returnBitmap(bitmap);
                    }
                    return null;
                }
                try {
                    ArtRenderingUtils.cropToCircle(bitmap2, bitmap, 0);
                    new Canvas(result).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                } catch (Throwable th) {
                    th = th;
                    bitmap3 = bitmap;
                    if (bitmap3 != null) {
                        provider.returnBitmap(bitmap3);
                    }
                    throw th;
                }
            } else {
                ArtRenderingUtils.cropToCircle(bitmap2, result, 0);
                bitmap = null;
            }
            if (bitmap != null) {
                provider.returnBitmap(bitmap);
            }
            return new Pair<>(result, null);
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }
}
