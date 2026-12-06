package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Paint;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
abstract class BaseArtPostProcessor implements ArtPostProcessor {
    protected static final Paint DEFAULT_PAINT = new Paint(3);
    protected static final boolean LOGV = ArtResolverFactory.LOGV;

    @Override // com.google.android.music.art.ArtPostProcessor
    public ManagedBitmapCache.ManagedBitmap aliasPostProcess(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void checkRequestAndImages(ArtRequest request, Object[] images) {
        Preconditions.checkNotNull(request, "request must not be null");
        Preconditions.checkNotNull(images, "images must not be null");
        Preconditions.checkArgument(images.length > 0, "images cannot be an empty array.");
        for (Object obj : images) {
            Preconditions.checkNotNull(obj, "images array cannot contain null elements");
        }
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getMaxNeededImageCount(ArtDescriptor descriptor) {
        return 1;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getMinNeededImageCount(ArtDescriptor descriptor) {
        return 1;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public Bitmap.Config getConfig(ArtDescriptor descriptor) {
        return descriptor.config;
    }
}
