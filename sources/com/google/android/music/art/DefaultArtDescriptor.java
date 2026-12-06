package com.google.android.music.art;

import com.google.android.music.art.ArtDescriptor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class DefaultArtDescriptor extends ArtDescriptor<ArtType> {
    public DefaultArtDescriptor(ArtType artType, int width, float aspectRatio) {
        super(artType, ArtDescriptor.SizeHandling.EXACT, width, aspectRatio, artType, true);
    }
}
