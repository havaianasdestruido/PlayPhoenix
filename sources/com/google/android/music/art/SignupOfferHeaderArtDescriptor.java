package com.google.android.music.art;

import android.graphics.Bitmap;
import com.google.android.music.art.ArtDescriptor;

/* loaded from: classes.dex */
public class SignupOfferHeaderArtDescriptor extends ArtDescriptor<String> {
    public SignupOfferHeaderArtDescriptor(ArtType artType, ArtDescriptor.SizeHandling sizeHandling, int width, float aspectRatio, String identifier) {
        super(artType, sizeHandling, width, aspectRatio, identifier, false, Bitmap.Config.ARGB_8888);
    }
}
