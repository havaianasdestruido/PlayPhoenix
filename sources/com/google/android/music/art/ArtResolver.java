package com.google.android.music.art;

/* loaded from: classes.dex */
public interface ArtResolver {

    /* loaded from: classes.dex */
    public interface RequestListener {
        void onArtRequestComplete(ArtRequest request);
    }

    void clearFileDescriptorCache();

    ArtRequest getAndRetainArtIfAvailable(ArtDescriptor descriptor);

    ArtRequest getAndRetainArtSync(ArtDescriptor descriptor);

    ArtRequest getArt(ArtDescriptor descriptor, RequestListener listener);

    void setCachingEnabled(boolean enabled);
}
