package com.google.android.music.art;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.R;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.log.Log;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
class StackedLandscapeArtPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static StackedLandscapeArtPostProcessor sInstance;
    private final Context mContext;

    private StackedLandscapeArtPostProcessor(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static StackedLandscapeArtPostProcessor getInstance(Context context) {
        if (sInstance == null) {
            synchronized (sInitializationLock) {
                if (sInstance == null) {
                    sInstance = new StackedLandscapeArtPostProcessor(context);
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
        Object obj;
        int i;
        checkRequestAndImages(request, images);
        Preconditions.checkNotNull(result, "result must not be null");
        Preconditions.checkArgument(result.isMutable(), "result must be a mutable bitmap.");
        if (LOGV) {
            Log.v("StackedLandscapeArtPP", "Single Image Processor: Using render mode");
        }
        int width = result.getWidth();
        int height = result.getHeight();
        Canvas canvas = new Canvas(result);
        Rect rect = new Rect();
        RectF rectF = new RectF();
        float f = 0.0f;
        int i2 = 0;
        if (images.length == 1) {
            Bitmap bitmap = images[0];
            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight() / 2);
            rectF.set(0.0f, 0.0f, width, height);
            canvas.drawBitmap(bitmap, rect, rectF, DEFAULT_PAINT);
            obj = null;
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = getConfig(request.getDescriptor());
            Bitmap decodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.faux_stacked_shadow, options);
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.stacked_faux_art_shadow_width);
            int length = (width - height) / (images.length - 1);
            int i3 = 0;
            while (i3 < images.length) {
                Bitmap bitmap2 = images[i3];
                int width2 = bitmap2.getWidth();
                int height2 = bitmap2.getHeight();
                if (i3 == 0) {
                    rect.set(i2, i2, width2, height2);
                    float f2 = height;
                    rectF.set(f, f, f2, f2);
                    canvas.drawBitmap(bitmap2, rect, rectF, DEFAULT_PAINT);
                } else {
                    rect.set(width2 - (width2 / (images.length - 1)), i2, width2, height2);
                    int i4 = (length * i3) + height;
                    float f3 = i4 - length;
                    float f4 = height;
                    rectF.set(f3, 0.0f, i4, f4);
                    canvas.drawBitmap(bitmap2, rect, rectF, DEFAULT_PAINT);
                    rectF.set(f3, 0.0f, i + dimensionPixelSize, f4);
                    canvas.drawBitmap(decodeResource, (Rect) null, rectF, DEFAULT_PAINT);
                }
                i3++;
                f = 0.0f;
                i2 = 0;
            }
            obj = null;
        }
        return new Pair<Bitmap, android.support.v7.graphics.Palette>(result, (android.support.v7.graphics.Palette) obj);
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMaxNeededImageCount(ArtDescriptor descriptor) {
        return 5;
    }
}
