package com.google.android.music.art;

import android.graphics.Bitmap;
import com.google.android.music.art.ArtDescriptor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class StaticArtDescriptor extends ArtDescriptor<Integer> {
    public StaticArtDescriptor(int staticArtId, ArtDescriptor.SizeHandling sizeHandling, int sizeBucket, float aspectRatio, Bitmap.Config config) {
        super(ArtType.STATIC_ART, sizeHandling, sizeBucket, aspectRatio, Integer.valueOf(staticArtId), true, config);
    }

    @Override // com.google.android.music.art.ArtDescriptor
    public String toString() {
        String valueOf = String.valueOf(super.toString());
        return valueOf.length() != 0 ? "StaticArtDescriptor{} ".concat(valueOf) : new String("StaticArtDescriptor{} ");
    }
}
