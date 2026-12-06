package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.log.Log;
import com.google.common.base.Preconditions;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SingleImageCropPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static SingleImageCropPostProcessor sInstance;

    private SingleImageCropPostProcessor() {
    }

    public static SingleImageCropPostProcessor getInstance() {
        if (sInstance == null) {
            synchronized (sInitializationLock) {
                if (sInstance == null) {
                    sInstance = new SingleImageCropPostProcessor();
                }
            }
        }
        return sInstance;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getPostProcessingMode(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        int i;
        checkRequestAndImages(request, images);
        ArtDescriptor descriptor = request.getDescriptor();
        int i2 = descriptor.width;
        int i3 = descriptor.height;
        int width = images[0].getBitmap().getWidth();
        int height = images[0].getBitmap().getHeight();
        float f = height;
        float f2 = width;
        float abs = Math.abs(descriptor.aspectRatio - (f / f2));
        int i4 = 2;
        if (abs > 0.01f) {
            i4 = 1;
        } else {
            if (i2 > width && i3 > height) {
                i = 2;
            } else {
                i = 1;
            }
            if (!descriptor.sizeHandling.checkSizeAcceptable(i2, f2) || !descriptor.sizeHandling.checkSizeAcceptable(i3, f)) {
                i4 = i;
            }
        }
        if (LOGV) {
            String shortIdentifierString = request.getDescriptor().getShortIdentifierString();
            String str = i4 == 1 ? "render" : "alias";
            StringBuilder sb = new StringBuilder(String.valueOf(shortIdentifierString).length() + 155 + String.valueOf(str).length());
            sb.append("Single Image Processor: request title=");
            sb.append(shortIdentifierString);
            sb.append(" will use mode=");
            sb.append(str);
            sb.append(", dimensions requested=");
            sb.append(i2);
            sb.append("x");
            sb.append(i3);
            sb.append(", given=");
            sb.append(width);
            sb.append("x");
            sb.append(height);
            sb.append(", deltaAR=");
            sb.append(abs);
            Log.d("SingleImagePostProc", sb.toString());
        }
        return i4;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public Pair<Bitmap, Palette> renderPostProcess(ArtRequest request, Bitmap[] images, InternalBitmapProvider provider, Bitmap result) {
        checkRequestAndImages(request, images);
        Preconditions.checkNotNull(result, "result must not be null");
        Preconditions.checkArgument(result.isMutable(), "result must be a mutable bitmap.");
        if (LOGV) {
            String valueOf = String.valueOf(request.getDescriptor().getShortIdentifierString());
            Log.v("SingleImagePostProc", valueOf.length() != 0 ? "Single Image Processor: Using render mode for request ".concat(valueOf) : new String("Single Image Processor: Using render mode for request "));
        }
        Bitmap bitmap = images[0];
        int width = result.getWidth();
        int height = result.getHeight();
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Canvas canvas = new Canvas(result);
        ArtRenderingUtils.calculateSourceSlice(rect, width2, height2, width, height);
        rect2.set(0, 0, result.getWidth(), result.getHeight());
        canvas.drawBitmap(bitmap, rect, rect2, DEFAULT_PAINT);
        return new Pair<>(result, null);
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public ManagedBitmapCache.ManagedBitmap aliasPostProcess(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        if (LOGV) {
            String valueOf = String.valueOf(request.getDescriptor().getShortIdentifierString());
            Log.v("SingleImagePostProc", valueOf.length() != 0 ? "Single Image Processor: Using alias mode for request ".concat(valueOf) : new String("Single Image Processor: Using alias mode for request "));
        }
        checkRequestAndImages(request, images);
        return images[0];
    }
}
