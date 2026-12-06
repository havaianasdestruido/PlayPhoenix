package com.google.android.music.art;

import android.graphics.Bitmap;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.document.Document;
import com.google.common.base.Preconditions;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class RadioCardPostProcessor extends BaseArtPostProcessor {
    private static final Object sInitializationLock = new Object();
    private static RadioCardPostProcessor sInstance;
    private final SingleImageCropPostProcessor mSingleImageCropProcessor = SingleImageCropPostProcessor.getInstance();
    private final MultiImageCompositePostProcessor mTwoByTwoCompositor = MultiImageCompositePostProcessor.getInstance(2, 2);
    private final MultiImageCompositePostProcessor mTwoByFourCompositor = MultiImageCompositePostProcessor.getInstance(2, 4);
    private final CircularOverlayPostProcessor mCircularOverlayPostProcessor = CircularOverlayPostProcessor.getInstance(0.75f);
    private final PlaylistRadioPostProcessor mPlaylistRadioPostProcessor = PlaylistRadioPostProcessor.getInstance();

    private RadioCardPostProcessor() {
    }

    public static RadioCardPostProcessor getInstance() {
        if (sInstance == null) {
            synchronized (sInitializationLock) {
                if (sInstance == null) {
                    sInstance = new RadioCardPostProcessor();
                }
            }
        }
        return sInstance;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getPostProcessingMode(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        Preconditions.checkNotNull(images);
        return getInternalArtPostProcessor(request.getDescriptor()).getPostProcessingMode(request, images);
    }

    private ArtPostProcessor getInternalArtPostProcessor(ArtDescriptor descriptor) {
        if (!(descriptor instanceof DocumentArtDescriptor)) {
            return this.mSingleImageCropProcessor;
        }
        Document document = (Document) ((DocumentArtDescriptor) descriptor).identifier;
        if (Math.abs(descriptor.aspectRatio - 1.0f) < 0.01f) {
            if (!TextUtils.isEmpty(document.getCompositeSquareArtUrl())) {
                return this.mSingleImageCropProcessor;
            }
        } else if (!TextUtils.isEmpty(document.getCompositeWideArtUrl())) {
            return this.mSingleImageCropProcessor;
        }
        if (document.getRadioSeedType() == 9) {
            if (Math.abs(descriptor.aspectRatio - 1.0f) < 0.01f) {
                return this.mTwoByTwoCompositor;
            }
            return this.mTwoByFourCompositor;
        } else if (document.getRadioSeedType() == 8 || document.getRadioSeedType() == 5) {
            return this.mPlaylistRadioPostProcessor;
        } else {
            return this.mCircularOverlayPostProcessor;
        }
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public Pair<Bitmap, Palette> renderPostProcess(ArtRequest request, Bitmap[] images, InternalBitmapProvider provider, Bitmap result) {
        Preconditions.checkNotNull(images, "images must not be null");
        Preconditions.checkNotNull(result, "result must not be null");
        Preconditions.checkNotNull(images[0], "images must contain at least one image");
        return getInternalArtPostProcessor(request.getDescriptor()).renderPostProcess(request, images, provider, result);
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public ManagedBitmapCache.ManagedBitmap aliasPostProcess(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        Preconditions.checkNotNull(images, "images must not be null");
        Preconditions.checkNotNull(images[0], "images must contain at least one image");
        return getInternalArtPostProcessor(request.getDescriptor()).aliasPostProcess(request, images);
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMaxNeededImageCount(ArtDescriptor descriptor) {
        return getInternalArtPostProcessor(descriptor).getMaxNeededImageCount(descriptor);
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMinNeededImageCount(ArtDescriptor descriptor) {
        return getInternalArtPostProcessor(descriptor).getMinNeededImageCount(descriptor);
    }
}
