package com.google.android.music.art;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.play.image.AvatarCropTransformation;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AvatarCropPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static WeakReference<AvatarCropPostProcessor> sInstance;
    private final AvatarCropTransformation mFifeTransform;

    public static AvatarCropPostProcessor getInstance(Resources res) {
        WeakReference<AvatarCropPostProcessor> weakReference = sInstance;
        if (weakReference == null || weakReference.get() == null) {
            synchronized (sInitializationLock) {
                sInstance = new WeakReference<>(new AvatarCropPostProcessor(res));
            }
        }
        return sInstance.get();
    }

    private AvatarCropPostProcessor(Resources res) {
        this.mFifeTransform = AvatarCropTransformation.getFullAvatarCrop(res);
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getPostProcessingMode(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        return 1;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public Pair<Bitmap, Palette> renderPostProcess(ArtRequest request, Bitmap[] images, InternalBitmapProvider provider, Bitmap result) {
        SingleImageCropPostProcessor.getInstance().renderPostProcess(request, images, provider, result);
        Bitmap transform = this.mFifeTransform.transform(result, result.getWidth(), result.getHeight());
        result.eraseColor(0);
        new Canvas(result).drawBitmap(transform, 0.0f, 0.0f, new Paint());
        return new Pair<>(result, PaletteUtil.generatePaletteFromBitmap(images[0]));
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public Bitmap.Config getConfig(ArtDescriptor descriptor) {
        return Bitmap.Config.ARGB_8888;
    }
}
