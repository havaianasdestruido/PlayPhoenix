package com.google.android.music.art;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.android.music.art.ArtDescriptor;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
class SingleUrlArtDescriptor extends ArtDescriptor<String> {
    public SingleUrlArtDescriptor(ArtDescriptor.SizeHandling sizeHandling, int width, float aspectRatio, String artUrl, Bitmap.Config config) {
        super(ArtType.RAW_URL, sizeHandling, width, aspectRatio, artUrl, false, config);
        Preconditions.checkArgument(!TextUtils.isEmpty(artUrl), "Art url must be non-empty");
    }
}
