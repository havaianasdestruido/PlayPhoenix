package com.google.android.music.art;

import android.graphics.Bitmap;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import java.util.Arrays;

/* loaded from: classes.dex */
class PlaylistRadioPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static PlaylistRadioPostProcessor sInstance;
    private final MultiImageCompositePostProcessor mTwoByTwoCompositor = MultiImageCompositePostProcessor.getInstance(2, 2);
    private final CircularOverlayPostProcessor mCircularOverlayPostProcessor = CircularOverlayPostProcessor.getInstance(0.75f);

    private PlaylistRadioPostProcessor() {
    }

    public static PlaylistRadioPostProcessor getInstance() {
        if (sInstance == null) {
            synchronized (sInitializationLock) {
                if (sInstance == null) {
                    sInstance = new PlaylistRadioPostProcessor();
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
        Bitmap obtainBitmap = provider.obtainBitmap((int) (result.getWidth() * 0.75f), (int) (result.getHeight() * 0.75f), result.getConfig());
        if (obtainBitmap == null) {
            return null;
        }
        try {
            if (this.mTwoByTwoCompositor.renderPostProcess(request, (Bitmap[]) Arrays.copyOfRange(images, 1, images.length), provider, obtainBitmap) == null) {
                return null;
            }
            return this.mCircularOverlayPostProcessor.renderPostProcess(request, new Bitmap[]{images[0], obtainBitmap}, provider, result);
        } finally {
            provider.returnBitmap(obtainBitmap);
        }
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMaxNeededImageCount(ArtDescriptor descriptor) {
        return 5;
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMinNeededImageCount(ArtDescriptor descriptor) {
        return 2;
    }
}
