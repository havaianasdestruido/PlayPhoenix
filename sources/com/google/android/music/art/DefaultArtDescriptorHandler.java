package com.google.android.music.art;

import android.content.Context;
import com.google.common.base.Preconditions;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class DefaultArtDescriptorHandler extends ArtDescriptorHandler {
    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultArtDescriptorHandler(Context context) {
        super(context);
    }

    @Override // com.google.android.music.art.ArtDescriptorHandler
    public void fillNeededItemsImpl(ArtRequest request) {
        Preconditions.checkNotNull(request, "request must not be null");
        String valueOf = String.valueOf(request.getDescriptor());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 68);
        sb.append("DefaultArtDescriptorHandler only handles DefaultArtDescriptors, got ");
        sb.append(valueOf);
        Preconditions.checkArgument(request.getDescriptor() instanceof DefaultArtDescriptor, sb.toString());
        DefaultArtDescriptor defaultArtDescriptor = (DefaultArtDescriptor) request.getDescriptor();
        boolean z = getDefaultArtId(defaultArtDescriptor) != -1;
        String valueOf2 = String.valueOf(defaultArtDescriptor.artType);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 35);
        sb2.append("No default art defined for artType=");
        sb2.append(valueOf2);
        Preconditions.checkArgument(z, sb2.toString());
    }
}
