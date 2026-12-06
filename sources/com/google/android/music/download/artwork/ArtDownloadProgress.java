package com.google.android.music.download.artwork;

import android.os.Parcel;
import com.google.android.music.download.BaseDownloadProgress;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadState;

/* loaded from: classes.dex */
public class ArtDownloadProgress extends BaseDownloadProgress<ArtDownloadRequest> {
    private final String mRemoteUrl;
    private final int mRequestSizeFulfilled;
    private final int mSizeToStore;

    public ArtDownloadProgress(Parcel p) {
        super(p);
        this.mRemoteUrl = p.readString();
        this.mRequestSizeFulfilled = p.readInt();
        this.mSizeToStore = p.readInt();
    }

    public ArtDownloadProgress(ArtDownloadRequest request, DownloadState state, int requestSizeFulfilled, int sizeToStore) {
        super(request, state);
        this.mRemoteUrl = request.getRemoteUrl();
        this.mRequestSizeFulfilled = requestSizeFulfilled;
        this.mSizeToStore = sizeToStore;
    }

    @Override // com.google.android.music.download.BaseDownloadProgress, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.mRemoteUrl);
        dest.writeInt(this.mRequestSizeFulfilled);
        dest.writeInt(this.mSizeToStore);
    }

    @Override // com.google.android.music.download.BaseDownloadProgress
    public String toString() {
        String str = this.mRemoteUrl;
        int i = this.mRequestSizeFulfilled;
        int i2 = this.mSizeToStore;
        String baseDownloadProgress = super.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 96 + String.valueOf(baseDownloadProgress).length());
        sb.append("ArtDownloadProgress{mRemoteUrl='");
        sb.append(str);
        sb.append('\'');
        sb.append(", mRequestSizeFulfilled=");
        sb.append(i);
        sb.append(", mSizeToStore=");
        sb.append(i2);
        sb.append("} ");
        sb.append(baseDownloadProgress);
        return sb.toString();
    }

    public String getRemoteUrl() {
        return this.mRemoteUrl;
    }

    public int getRequestSizeFulfilled() {
        return this.mRequestSizeFulfilled;
    }

    public int getSizeToStore() {
        return this.mSizeToStore;
    }

    @Override // com.google.android.music.download.BaseDownloadProgress
    protected DownloadRequest.Owner getOwnerFromInt(int i) {
        return ArtOwner.values()[i];
    }
}
