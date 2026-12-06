package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.log.Log;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class CircularOverlayPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static final Map<Float, CircularOverlayPostProcessor> sInstanceMap = new HashMap();
    private static final Paint sPaint;
    private final float mHeightPercentageOfCircleCrop;

    static {
        Paint paint = new Paint(3);
        sPaint = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
    }

    private CircularOverlayPostProcessor(float heightPercentageOfCircleCrop) {
        this.mHeightPercentageOfCircleCrop = heightPercentageOfCircleCrop;
    }

    public static CircularOverlayPostProcessor getInstance(float heightPercentageOfCircleCrop) {
        CircularOverlayPostProcessor circularOverlayPostProcessor = sInstanceMap.get(Float.valueOf(heightPercentageOfCircleCrop));
        if (circularOverlayPostProcessor == null) {
            synchronized (sInitializationLock) {
                circularOverlayPostProcessor = sInstanceMap.get(Float.valueOf(heightPercentageOfCircleCrop));
                if (circularOverlayPostProcessor == null) {
                    circularOverlayPostProcessor = new CircularOverlayPostProcessor(heightPercentageOfCircleCrop);
                    sInstanceMap.put(Float.valueOf(heightPercentageOfCircleCrop), circularOverlayPostProcessor);
                }
            }
        }
        return circularOverlayPostProcessor;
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
        if (LOGV) {
            Log.v("CircularOverlayPostProc", "Single Image Processor: Using render mode");
        }
        Bitmap bitmap = images[0];
        Bitmap bitmap2 = images[1];
        SingleImageCropPostProcessor.getInstance().renderPostProcess(request, new Bitmap[]{bitmap}, provider, result);
        Palette generatePaletteFromBitmap = PaletteUtil.generatePaletteFromBitmap(bitmap2);
        if (request.getAvailableItems().size() >= getMinNeededImageCount(request.getDescriptor())) {
            int darkVibrantColor = generatePaletteFromBitmap != null ? generatePaletteFromBitmap.getDarkVibrantColor(-16777216) : -16777216;
            ColorOverlayPostProcessor.getInstance(Color.argb(153, Color.red(darkVibrantColor), Color.green(darkVibrantColor), Color.blue(darkVibrantColor))).renderPostProcess(request, new Bitmap[]{result}, provider, result);
        }
        int min = (int) (Math.min(result.getWidth(), result.getHeight()) * this.mHeightPercentageOfCircleCrop);
        Bitmap obtainBitmap = provider.obtainBitmap(min, min, Bitmap.Config.ARGB_8888);
        if (obtainBitmap == null) {
            return null;
        }
        try {
            ArtRenderingUtils.cropToCircle(bitmap2, obtainBitmap, 0);
            CenteredOverlayPostProcessor.getInstance().renderPostProcess(request, new Bitmap[]{result, obtainBitmap}, provider, result);
            return new Pair<>(result, generatePaletteFromBitmap);
        } finally {
            provider.returnBitmap(obtainBitmap);
        }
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
