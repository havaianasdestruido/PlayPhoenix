package com.google.android.music.download.artwork;

import android.text.TextUtils;
import com.google.android.music.download.BaseDownloadRequest;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.cache.FileLocation;
import com.google.android.music.preferences.MusicPreferences;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public class ArtDownloadRequest extends BaseDownloadRequest<ArtDownloadProgress, ArtOwner> {
    private final int mBucketedSize;
    private final String mRemoteUrl;

    public ArtDownloadRequest(ContentIdentifier id, int priority, ArtOwner owner, boolean retryAllowed, FileLocation fileLocation, boolean explicit, String remoteUrl, int requestedSize) {
        super(id, priority, owner, retryAllowed, fileLocation, explicit);
        Preconditions.checkArgument(!TextUtils.isEmpty(remoteUrl), "remoteUrl must be non-empty");
        this.mRemoteUrl = remoteUrl;
        this.mBucketedSize = MusicPreferences.getBucketedArtSize(requestedSize);
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    public String toString() {
        String str = this.mRemoteUrl;
        int i = this.mBucketedSize;
        String baseDownloadRequest = super.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61 + String.valueOf(baseDownloadRequest).length());
        sb.append("ArtDownloadRequest{mRemoteUrl='");
        sb.append(str);
        sb.append('\'');
        sb.append(", mBucketedSize=");
        sb.append(i);
        sb.append("} ");
        sb.append(baseDownloadRequest);
        return sb.toString();
    }

    @Override // com.google.android.music.download.BaseDownloadRequest, com.google.android.music.download.DownloadRequest
    public boolean isMyProgress(ArtDownloadProgress progress) {
        return super.isMyProgress((ArtDownloadRequest) progress) && this.mRemoteUrl.equals(progress.getRemoteUrl()) && this.mBucketedSize <= progress.getRequestSizeFulfilled();
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    public boolean canFulfillRequest(DownloadRequest downloadRequest) {
        if (this == downloadRequest) {
            return true;
        }
        if (downloadRequest instanceof ArtDownloadRequest) {
            ArtDownloadRequest artDownloadRequest = (ArtDownloadRequest) downloadRequest;
            return this.mRemoteUrl.equals(artDownloadRequest.mRemoteUrl) && this.mBucketedSize >= artDownloadRequest.mBucketedSize;
        }
        return false;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    protected int getMinPriority() {
        return 100;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    protected int getMaxPriority() {
        return 1;
    }

    public String getRemoteUrl() {
        return this.mRemoteUrl;
    }

    public int getBucketedSize() {
        return this.mBucketedSize;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass() || !super.equals(o)) {
            return false;
        }
        ArtDownloadRequest artDownloadRequest = (ArtDownloadRequest) o;
        if (this.mBucketedSize == artDownloadRequest.mBucketedSize && this.mRemoteUrl.equals(artDownloadRequest.mRemoteUrl)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    public int hashCode() {
        return (((super.hashCode() * 31) + this.mRemoteUrl.hashCode()) * 31) + this.mBucketedSize;
    }
}
