package com.google.android.music.download;

import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.Store;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public class ArtContentIdentifier extends ContentIdentifier {
    private final int mBucketedSize;
    private final String mUrl;

    public ArtContentIdentifier(String url, int requestedSize, ContentIdentifier.Domain domain) {
        super(Store.generateId(url), domain);
        boolean z = requestedSize > 0;
        StringBuilder sb = new StringBuilder(43);
        sb.append("requested size must be > 0, got ");
        sb.append(requestedSize);
        Preconditions.checkArgument(z, sb.toString());
        this.mBucketedSize = MusicPreferences.getBucketedArtSize(requestedSize);
        this.mUrl = url;
    }

    public int getBucketedSize() {
        return this.mBucketedSize;
    }

    @Override // com.google.android.music.download.ContentIdentifier
    public String toFileSystemString() {
        long id = getId();
        int i = this.mBucketedSize;
        StringBuilder sb = new StringBuilder(32);
        sb.append(id);
        sb.append("_");
        sb.append(i);
        return sb.toString();
    }

    public String getRemoteUrl() {
        return this.mUrl;
    }
}
