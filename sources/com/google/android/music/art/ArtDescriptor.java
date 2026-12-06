package com.google.android.music.art;

import android.graphics.Bitmap;
import com.google.android.music.preferences.MusicPreferences;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public abstract class ArtDescriptor<T> {
    final ArtType artType;
    final float aspectRatio;
    final Bitmap.Config config;
    final int height;
    public final T identifier;
    final SizeHandling sizeHandling;
    final boolean useDefaultIfMissing;
    final int width;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtDescriptor(ArtType artType, SizeHandling sizeHandling, int width, float aspectRatio, T identifier, boolean useDefaultIfMissing) {
        this(artType, sizeHandling, width, aspectRatio, identifier, useDefaultIfMissing, ArtResolverImpl.DEFAULT_CONFIG);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtDescriptor(ArtType artType, SizeHandling sizeHandling, int width, float aspectRatio, T identifier, boolean useDefaultIfMissing, Bitmap.Config config) {
        Preconditions.checkNotNull(artType);
        Preconditions.checkArgument(useDefaultIfMissing || identifier != null);
        Preconditions.checkNotNull(config);
        if (aspectRatio < 0.05f || aspectRatio > 4.0f) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("aspect ratio not within supported range, got ");
            sb.append(aspectRatio);
            throw new IllegalArgumentException(sb.toString());
        }
        this.artType = artType;
        this.sizeHandling = sizeHandling;
        this.aspectRatio = aspectRatio;
        this.identifier = identifier;
        this.useDefaultIfMissing = useDefaultIfMissing;
        int maxArtSize = MusicPreferences.getMaxArtSize();
        int min = Math.min(width, maxArtSize);
        int round = Math.round(aspectRatio * min);
        if (round <= maxArtSize) {
            maxArtSize = round;
        } else {
            min = (min * maxArtSize) / round;
        }
        this.width = min;
        this.height = maxArtSize;
        this.config = config;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getRequestedSize() {
        return Math.max(this.width, this.height);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ArtDescriptor artDescriptor = (ArtDescriptor) o;
        if (Float.compare(artDescriptor.aspectRatio, this.aspectRatio) == 0 && this.width == artDescriptor.width && this.height == artDescriptor.height && this.artType == artDescriptor.artType && this.identifier.equals(artDescriptor.identifier) && this.config.equals(artDescriptor.config)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.artType.hashCode() * 31) + this.width) * 31) + this.height) * 31;
        float f = this.aspectRatio;
        return ((((hashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.identifier.hashCode()) * 31) + this.config.hashCode();
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        String valueOf = String.valueOf(this.artType);
        String shortIdentifierString = getShortIdentifierString();
        String valueOf2 = String.valueOf(this.sizeHandling);
        int i = this.width;
        int i2 = this.height;
        boolean z = this.useDefaultIfMissing;
        float f = this.aspectRatio;
        String valueOf3 = String.valueOf(this.config);
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 142 + String.valueOf(valueOf).length() + String.valueOf(shortIdentifierString).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append(simpleName);
        sb.append("{artType=");
        sb.append(valueOf);
        sb.append(", identifier=");
        sb.append(shortIdentifierString);
        sb.append(", sizeHandling=");
        sb.append(valueOf2);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", useDefaultIfMissing=");
        sb.append(z);
        sb.append(", aspectRatio=");
        sb.append(f);
        sb.append(", config=");
        sb.append(valueOf3);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getShortIdentifierString() {
        return this.identifier.toString();
    }

    /* loaded from: classes.dex */
    public static class SizeHandling {
        final float mMaxPercent;
        final float mMinPercent;
        public static final SizeHandling SLOPPY = new SizeHandling(0.7f, 2.0f);
        public static final SizeHandling EXACT = new SizeHandling(1.0f, 1.0f);

        public SizeHandling(float minPercent, float maxPercent) {
            Preconditions.checkArgument(minPercent > 0.0f);
            Preconditions.checkArgument(maxPercent > 0.0f);
            Preconditions.checkArgument(maxPercent >= minPercent);
            this.mMinPercent = minPercent;
            this.mMaxPercent = maxPercent;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean checkSizeAcceptable(float requested, float given) {
            float f = given / requested;
            return f >= this.mMinPercent && f <= this.mMaxPercent;
        }
    }
}
