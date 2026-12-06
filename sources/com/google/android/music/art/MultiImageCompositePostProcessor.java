package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class MultiImageCompositePostProcessor extends BaseArtPostProcessor {
    private static final Map<InstanceKey, MultiImageCompositePostProcessor> sInstanceMap = new HashMap();
    private final int mColumns;
    private final int mRows;

    private MultiImageCompositePostProcessor(int rows, int columns) {
        this.mRows = rows;
        this.mColumns = columns;
    }

    public static MultiImageCompositePostProcessor getInstance(int rows, int columns) {
        MultiImageCompositePostProcessor multiImageCompositePostProcessor;
        Preconditions.checkArgument(rows > 0, "Rows must be > 0");
        Preconditions.checkArgument(columns > 0, "Columns must be > 0");
        InstanceKey instanceKey = new InstanceKey(rows, columns);
        synchronized (sInstanceMap) {
            multiImageCompositePostProcessor = sInstanceMap.get(instanceKey);
            if (multiImageCompositePostProcessor == null) {
                multiImageCompositePostProcessor = new MultiImageCompositePostProcessor(rows, columns);
                sInstanceMap.put(instanceKey, multiImageCompositePostProcessor);
            }
        }
        return multiImageCompositePostProcessor;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public int getPostProcessingMode(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        return 1;
    }

    @Override // com.google.android.music.art.ArtPostProcessor
    public Pair<Bitmap, Palette> renderPostProcess(ArtRequest request, Bitmap[] images, InternalBitmapProvider provider, Bitmap result) {
        Preconditions.checkNotNull(images, "images must not be null");
        Preconditions.checkArgument(images.length > 0, "images must contain at least one image.");
        for (Bitmap bitmap : images) {
            Preconditions.checkNotNull(bitmap, "images array must not have null elements");
        }
        Preconditions.checkNotNull(result, "result must not be null");
        Preconditions.checkArgument(result.isMutable(), "result must be a mutable bitmap.");
        float width = result.getWidth() / this.mColumns;
        int i = this.mRows;
        float height = result.getHeight() / i;
        Bitmap[] bitmapArr = new Bitmap[i * this.mColumns];
        extendImagesIfNeeded(images, bitmapArr);
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Canvas canvas = new Canvas(result);
        canvas.drawColor(-16777216);
        for (int i2 = 0; i2 < this.mRows; i2++) {
            int i3 = 0;
            while (true) {
                int i4 = this.mColumns;
                if (i3 < i4) {
                    Bitmap bitmap2 = bitmapArr[(i4 * i2) + i3];
                    float f = i3 * width;
                    float f2 = i2 * height;
                    rect2.set(Math.round(f), Math.round(f2), Math.round(f + width), Math.round(f2 + height));
                    ArtRenderingUtils.calculateSourceSlice(rect, bitmap2.getWidth(), bitmap2.getHeight(), (int) width, (int) height, true);
                    canvas.drawBitmap(bitmap2, rect, rect2, DEFAULT_PAINT);
                    i3++;
                }
            }
        }
        return new Pair<>(result, null);
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public ManagedBitmapCache.ManagedBitmap aliasPostProcess(ArtRequest request, ManagedBitmapCache.ManagedBitmap[] images) {
        throw new UnsupportedOperationException("MultiImageCompositePostProcessor does not support alias mode");
    }

    private void extendImagesIfNeeded(Bitmap[] source, Bitmap[] destination) {
        if (source.length == 0) {
            return;
        }
        if (this.mColumns == 2 && this.mRows == 2) {
            extendImagesIfNeeded2x2(source, destination);
        } else {
            extendImagesRepeating(source, destination);
        }
    }

    private void extendImagesIfNeeded2x2(Bitmap[] source, Bitmap[] destination) {
        Preconditions.checkArgument(destination.length == 4);
        if (source.length == 1) {
            Bitmap bitmap = source[0];
            destination[3] = bitmap;
            destination[2] = bitmap;
            destination[1] = bitmap;
            destination[0] = bitmap;
        } else if (source.length == 2) {
            Bitmap bitmap2 = source[0];
            destination[3] = bitmap2;
            destination[0] = bitmap2;
            Bitmap bitmap3 = source[1];
            destination[2] = bitmap3;
            destination[1] = bitmap3;
        } else if (source.length == 3) {
            Bitmap bitmap4 = source[0];
            destination[3] = bitmap4;
            destination[0] = bitmap4;
            destination[1] = source[1];
            destination[2] = source[2];
        } else {
            for (int i = 0; i < destination.length; i++) {
                destination[i] = source[i];
            }
        }
    }

    private void extendImagesRepeating(Bitmap[] source, Bitmap[] destination) {
        for (int i = 0; i < destination.length; i++) {
            destination[i] = source[i % source.length];
        }
    }

    @Override // com.google.android.music.art.BaseArtPostProcessor, com.google.android.music.art.ArtPostProcessor
    public int getMaxNeededImageCount(ArtDescriptor descriptor) {
        return this.mRows * this.mColumns;
    }

    /* loaded from: classes.dex */
    private static final class InstanceKey {
        final int columns;
        final int rows;

        private InstanceKey(int columns, int rows) {
            this.columns = columns;
            this.rows = rows;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InstanceKey instanceKey = (InstanceKey) o;
            if (this.columns == instanceKey.columns && this.rows == instanceKey.rows) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.columns * 31) + this.rows;
        }
    }
}
