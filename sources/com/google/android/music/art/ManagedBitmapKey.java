package com.google.android.music.art;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ManagedBitmapKey {
    public final ArtType artType;
    public final float aspectRatio;
    public final Object identifier;

    public ManagedBitmapKey(ArtDescriptor descriptor) {
        this(descriptor.artType, descriptor.aspectRatio, descriptor.identifier);
    }

    public ManagedBitmapKey(ArtType artType, float aspectRatio, Object identifier) {
        this.artType = artType;
        this.aspectRatio = aspectRatio;
        this.identifier = identifier;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ManagedBitmapKey managedBitmapKey = (ManagedBitmapKey) o;
        if (this.artType == managedBitmapKey.artType && Float.compare(managedBitmapKey.aspectRatio, this.aspectRatio) == 0 && this.identifier.equals(managedBitmapKey.identifier)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.artType.hashCode() * 31;
        float f = this.aspectRatio;
        return ((hashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.identifier.hashCode();
    }
}
