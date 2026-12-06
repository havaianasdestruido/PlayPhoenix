package com.google.android.music.download;

import android.os.Parcel;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadState;
import com.google.android.music.utils.ParcelUtils;

/* loaded from: classes.dex */
public abstract class BaseDownloadProgress<RequestType extends DownloadRequest> implements DownloadProgress {
    private final long mCompletedBytes;
    private final long mDownloadByteLength;
    private final int mError;
    private final String mHttpContentType;
    private final ContentIdentifier mId;
    private boolean mIsDownloadByteLengthEstimated;
    private final boolean mIsFullyDownloaded;
    private final boolean mIsSavable;
    private final DownloadRequest.Owner mOwner;
    private final int mPriority;
    private final DownloadState.State mState;

    protected abstract DownloadRequest.Owner getOwnerFromInt(int i);

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseDownloadProgress(RequestType downloadRequest, DownloadState downloadState) {
        this.mId = downloadRequest.getId();
        this.mPriority = downloadRequest.getPriority();
        this.mOwner = downloadRequest.getOwner();
        this.mState = downloadState.getState();
        this.mCompletedBytes = downloadState.getCompletedBytes();
        this.mDownloadByteLength = downloadState.getDownloadByteLength();
        this.mError = downloadState.getError();
        this.mHttpContentType = downloadState.getHttpContentType();
        this.mIsSavable = checkSavable(downloadRequest, downloadState);
        this.mIsFullyDownloaded = checkFullyDownloaded(downloadRequest, downloadState);
        this.mIsDownloadByteLengthEstimated = downloadState.isDownloadByteLengthEstimated();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseDownloadProgress(Parcel p) {
        this.mId = (ContentIdentifier) p.readParcelable(ContentIdentifier.class.getClassLoader());
        this.mPriority = p.readInt();
        this.mOwner = getOwnerFromInt(p.readInt());
        this.mState = DownloadState.State.values()[p.readInt()];
        this.mCompletedBytes = p.readLong();
        this.mDownloadByteLength = p.readLong();
        this.mError = p.readInt();
        this.mHttpContentType = p.readString();
        this.mIsSavable = p.readInt() == 1;
        this.mIsFullyDownloaded = p.readInt() == 1;
        this.mIsDownloadByteLengthEstimated = p.readInt() == 1;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public ContentIdentifier getId() {
        return this.mId;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public DownloadRequest.Owner getOwner() {
        return this.mOwner;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public DownloadState.State getState() {
        return this.mState;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public long getCompletedBytes() {
        return this.mCompletedBytes;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public long getDownloadByteLength() {
        return this.mDownloadByteLength;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public boolean isDownloadByteLengthEstimated() {
        return this.mIsDownloadByteLengthEstimated;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public int getError() {
        return this.mError;
    }

    @Override // com.google.android.music.download.DownloadProgress
    public String getHttpContentType() {
        return this.mHttpContentType;
    }

    public boolean isSavable() {
        return this.mIsSavable;
    }

    private boolean checkSavable(RequestType downloadRequest, DownloadState downloadState) {
        if (downloadRequest.getFileLocation().getCacheType() == 1) {
            return false;
        }
        return checkFullyDownloaded(downloadRequest, downloadState);
    }

    public boolean isFullyDownloaded() {
        return this.mIsFullyDownloaded;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean checkFullyDownloaded(RequestType downloadRequest, DownloadState downloadState) {
        return downloadState.getState() == DownloadState.State.COMPLETED && downloadState.getCompletedBytes() != 0 && downloadRequest.getFileLocation().getFullPath().length() == downloadState.getCompletedFileSize() && (downloadState.isDownloadByteLengthEstimated() || downloadState.getDownloadByteLength() == downloadState.getCompletedBytes());
    }

    public String toString() {
        return "[mId=" + this.mId + " mPriority=" + this.mPriority + " mOwner=" + this.mOwner + " mState=" + this.mState + " mCompletedBytes=" + this.mCompletedBytes + " mDownloadByteLength=" + this.mDownloadByteLength + " mError=" + this.mError + " mHttpContentType=" + this.mHttpContentType + " mIsSavable=" + this.mIsSavable + " mIsFullyDownloaded=" + this.mIsFullyDownloaded + " mIsDownloadByteLengthEstimated=" + this.mIsDownloadByteLengthEstimated + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.prepareParcel(dest, getClass());
        dest.writeParcelable(this.mId, flags);
        dest.writeInt(this.mPriority);
        dest.writeInt(this.mOwner.toInt());
        dest.writeInt(this.mState.ordinal());
        dest.writeLong(this.mCompletedBytes);
        dest.writeLong(this.mDownloadByteLength);
        dest.writeInt(this.mError);
        dest.writeString(this.mHttpContentType);
        dest.writeInt(this.mIsSavable ? 1 : 0);
        dest.writeInt(this.mIsFullyDownloaded ? 1 : 0);
        dest.writeInt(this.mIsDownloadByteLengthEstimated ? 1 : 0);
    }
}
