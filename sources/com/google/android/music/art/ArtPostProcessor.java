package com.google.android.music.art;

import android.graphics.Bitmap;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public interface ArtPostProcessor {
    ManagedBitmapCache.ManagedBitmap aliasPostProcess(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images);

    Bitmap.Config getConfig(ArtDescriptor descriptor);

    int getMaxNeededImageCount(ArtDescriptor descriptor);

    int getMinNeededImageCount(ArtDescriptor descriptor);

    int getPostProcessingMode(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images);

    Pair<Bitmap, Palette> renderPostProcess(ArtRequest request, Bitmap[] images, InternalBitmapProvider provider, Bitmap result);
}
