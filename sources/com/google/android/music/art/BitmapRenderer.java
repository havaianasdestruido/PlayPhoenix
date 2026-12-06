package com.google.android.music.art;

import android.graphics.Bitmap;
import android.support.v4.util.Pair;
import android.util.Log;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class BitmapRenderer {
    private final ManagedBitmapCache mBitmapCache;
    private static final boolean LOGV = ArtResolverImpl.LOGV;
    private static final Bitmap.Config DEFAULT_CONFIG = ArtResolverImpl.DEFAULT_CONFIG;

    public BitmapRenderer(ManagedBitmapCache bitmapCache) {
        this.mBitmapCache = bitmapCache;
    }

    public void renderRequest(ArtRequest request, List<ManagedBitmapCache.ManagedBitmap> bitmaps) {
        try {
            if (request.isInFinalState()) {
                return;
            }
            if (bitmaps.size() < request.getMinimumNeededItemCount()) {
                request.externalChangeState(41);
                for (ManagedBitmapCache.ManagedBitmap managedBitmap : bitmaps) {
                    managedBitmap.release();
                }
                return;
            }
            ManagedBitmapCache.ManagedBitmap[] managedBitmapArr = new ManagedBitmapCache.ManagedBitmap[bitmaps.size()];
            bitmaps.toArray(managedBitmapArr);
            int postProcessingMode = request.getPostProcessor().getPostProcessingMode(request, managedBitmapArr);
            if (postProcessingMode == 1) {
                performRendering(request, managedBitmapArr);
            } else if (postProcessingMode != 2) {
                throw new UnsupportedOperationException("Unknown mode requested");
            } else {
                performAliasing(request, managedBitmapArr);
            }
            for (ManagedBitmapCache.ManagedBitmap managedBitmap2 : bitmaps) {
                managedBitmap2.release();
            }
        } finally {
            for (ManagedBitmapCache.ManagedBitmap next : bitmaps) {
                next.release();
            }
        }
    }

    private void performRendering(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] sourceBitmaps) {
        if (!request.externalChangeState(22)) {
            if (LOGV) {
                Log.w("BitmapRenderer", "Failed to change state to STATE_RENDERING_RENDER_START.  Aborting");
                return;
            }
            return;
        }
        ArtDescriptor descriptor = request.getDescriptor();
        ArtPostProcessor postProcessor = request.getPostProcessor();
        Bitmap obtainBitmap = this.mBitmapCache.obtainBitmap(descriptor, descriptor.config);
        ManagedBitmapCache.ManagedBitmap managedBitmap = null;
        if (obtainBitmap == null) {
            Log.wtf("BitmapRenderer", "Got null bitmap from obtainBitmap");
            request.setResultBitmap(null);
            return;
        }
        int length = sourceBitmaps.length;
        Bitmap[] bitmapArr = new Bitmap[length];
        for (int i = 0; i < length; i++) {
            bitmapArr[i] = sourceBitmaps[i].getBitmap();
        }
        Pair<Bitmap, Palette> renderPostProcess = postProcessor.renderPostProcess(request, bitmapArr, this.mBitmapCache, obtainBitmap);
        if (renderPostProcess != null) {
            Palette palette = renderPostProcess.second;
            if (palette == null) {
                palette = PaletteUtil.generatePaletteFromBitmap(obtainBitmap);
            }
            managedBitmap = this.mBitmapCache.cacheAndRetainBitmap(descriptor, obtainBitmap, palette);
        } else {
            this.mBitmapCache.returnBitmap(obtainBitmap);
        }
        request.setResultBitmap(managedBitmap);
    }

    private void performAliasing(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] sourceBitmapArray) {
        ManagedBitmapCache.ManagedBitmap aliasPostProcess = request.getPostProcessor().aliasPostProcess(request, sourceBitmapArray);
        if (aliasPostProcess != null) {
            this.mBitmapCache.aliasArtDescriptor(aliasPostProcess.getDescriptor(), request.getDescriptor());
            aliasPostProcess.retain();
        }
        request.setResultBitmap(aliasPostProcess);
    }
}
