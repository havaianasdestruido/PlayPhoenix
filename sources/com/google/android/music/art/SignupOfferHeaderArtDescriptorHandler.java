package com.google.android.music.art;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public class SignupOfferHeaderArtDescriptorHandler extends ArtDescriptorHandler {
    @Override // com.google.android.music.art.ArtDescriptorHandler
    public /* bridge */ /* synthetic */ boolean fillNeededItems(ArtRequest request) {
        return super.fillNeededItems(request);
    }

    @Override // com.google.android.music.art.ArtDescriptorHandler
    public /* bridge */ /* synthetic */ ArtPostProcessor getPostProcessor(ArtDescriptor descriptor) {
        return super.getPostProcessor(descriptor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SignupOfferHeaderArtDescriptorHandler(Context context) {
        super(context);
    }

    @Override // com.google.android.music.art.ArtDescriptorHandler
    protected void fillNeededItemsImpl(ArtRequest request) {
        Preconditions.checkNotNull(request, "request must not be null");
        String valueOf = String.valueOf(request);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 105);
        sb.append("SignupOfferHeaderArtDescriptorHandler can only handle SignupOfferHeaderArtDescriptor. Argument given was ");
        sb.append(valueOf);
        Preconditions.checkArgument(request.getDescriptor() instanceof SignupOfferHeaderArtDescriptor, sb.toString());
        SignupOfferHeaderArtDescriptor signupOfferHeaderArtDescriptor = (SignupOfferHeaderArtDescriptor) request.getDescriptor();
        Preconditions.checkArgument(!TextUtils.isEmpty((CharSequence) signupOfferHeaderArtDescriptor.identifier), "image must not be empty, as default is not defined for SignupOfferHeaderArtDescriptor");
        addRequiredUrlDescriptor(request, (String) signupOfferHeaderArtDescriptor.identifier);
    }
}
