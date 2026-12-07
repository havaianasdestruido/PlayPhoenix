package com.google.android.music.art;

import com.google.android.music.cloudclient.OffersResponseJson;

/* loaded from: classes.dex */
public class GiftJsonArtDescriptor extends ArtDescriptor<OffersResponseJson.GiftOfferDetail> {
        public GiftJsonArtDescriptor(ArtType artType, SizeHandling sizeHandling, int width, float aspectRatio, OffersResponseJson.GiftOfferDetail identifier, boolean useDefaultIfMissing) {
            super(artType, sizeHandling, width, aspectRatio, identifier, useDefaultIfMissing);
        }
}
