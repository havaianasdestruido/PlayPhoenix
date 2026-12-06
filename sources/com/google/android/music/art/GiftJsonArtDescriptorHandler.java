package com.google.android.music.art;

import android.content.Context;
import android.util.Log;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public class GiftJsonArtDescriptorHandler extends ArtDescriptorHandler {
    @Override // com.google.android.music.art.ArtDescriptorHandler
    public /* bridge */ /* synthetic */ boolean fillNeededItems(ArtRequest request) {
        return super.fillNeededItems(request);
    }

    @Override // com.google.android.music.art.ArtDescriptorHandler
    public /* bridge */ /* synthetic */ ArtPostProcessor getPostProcessor(ArtDescriptor descriptor) {
        return super.getPostProcessor(descriptor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GiftJsonArtDescriptorHandler(Context context) {
        super(context);
    }

    @Override // com.google.android.music.art.ArtDescriptorHandler
    protected void fillNeededItemsImpl(ArtRequest request) {
        Preconditions.checkNotNull(request, "request must not be null");
        String valueOf = String.valueOf(request);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 88);
        sb.append("GiftJsonArtDescriptorHandler can only handle GiftJsonArtDescriptors. Argument given was ");
        sb.append(valueOf);
        Preconditions.checkArgument(request.getDescriptor() instanceof GiftJsonArtDescriptor, sb.toString());
        GiftJsonArtDescriptor giftJsonArtDescriptor = (GiftJsonArtDescriptor) request.getDescriptor();
        Preconditions.checkArgument(!((OffersResponseJson.GiftOfferDetail) giftJsonArtDescriptor.identifier).images.isEmpty(), "images must not be empty, as default is not defined for gift descriptors");
        for (ImageRefJson imageRefJson : ((OffersResponseJson.GiftOfferDetail) giftJsonArtDescriptor.identifier).images) {
            String str = imageRefJson.mUrl;
            if (!str.endsWith(".svg")) {
                addRequiredUrlDescriptor(request, str);
                return;
            }
        }
        String valueOf2 = String.valueOf(giftJsonArtDescriptor);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 71);
        sb2.append("Unable to find image for Gift JSON art that isn't an SVG. Descriptor='");
        sb2.append(valueOf2);
        sb2.append("'");
        Log.e("GiftJsonArtDescHandler", sb2.toString());
    }
}
