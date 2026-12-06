package com.google.android.music.browse;

import android.support.v4.media.MediaBrowserCompat;
import com.google.android.music.art.ArtRequest;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BrowserContent {
    private final List<ArtRequest> mArtRequests;
    private final List<MediaBrowserCompat.MediaItem> mMediaItems;

    public BrowserContent(List<MediaBrowserCompat.MediaItem> mediaItems, List<ArtRequest> artRequests) {
        Preconditions.checkNotNull(mediaItems);
        Preconditions.checkNotNull(artRequests);
        this.mMediaItems = mediaItems;
        this.mArtRequests = artRequests;
    }

    public BrowserContent(List<MediaBrowserCompat.MediaItem> mediaItems) {
        this(mediaItems, new ArrayList());
    }

    public List<MediaBrowserCompat.MediaItem> getMediaItems() {
        return this.mMediaItems;
    }

    public void releaseArtRequests() {
        for (ArtRequest artRequest : this.mArtRequests) {
            artRequest.release();
        }
    }
}
