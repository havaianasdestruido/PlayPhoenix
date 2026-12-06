package com.google.android.music.download;

import com.google.android.music.download.DownloadProgress;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadRequest.Owner;
import com.google.android.music.download.cache.FileLocation;

/* loaded from: classes.dex */
public abstract class BaseDownloadRequest<ProgressType extends DownloadProgress, OwnerType extends DownloadRequest.Owner> implements DownloadRequest<ProgressType, OwnerType> {
    private volatile boolean mExplicit;
    private final FileLocation mFileLocation;
    private final ContentIdentifier mId;
    private final OwnerType mOwner;
    private volatile int mPriority;
    private final boolean mRetryAllowed;

    protected abstract int getMaxPriority();

    protected abstract int getMinPriority();

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseDownloadRequest(ContentIdentifier id, int priority, OwnerType owner, boolean retryAllowed, FileLocation fileLocation, boolean explicit) {
        if (priority > getMinPriority() || priority < getMaxPriority()) {
            StringBuilder sb = new StringBuilder(34);
            sb.append("Priority out of range: ");
            sb.append(priority);
            throw new IllegalArgumentException(sb.toString());
        } else if (fileLocation == null) {
            throw new IllegalArgumentException("Missing file location");
        } else {
            this.mId = id;
            this.mPriority = priority;
            this.mOwner = owner;
            this.mRetryAllowed = retryAllowed;
            this.mFileLocation = fileLocation;
            this.mExplicit = explicit;
        }
    }

    @Override // com.google.android.music.download.DownloadRequest
    public ContentIdentifier getId() {
        return this.mId;
    }

    @Override // com.google.android.music.download.DownloadRequest
    public int getPriority() {
        return this.mPriority;
    }

    @Override // com.google.android.music.download.DownloadRequest
    public boolean upgrade(DownloadRequest<ProgressType, OwnerType> newRequest) {
        if (!getClass().equals(newRequest.getClass())) {
            throw new IllegalArgumentException("Can only pass DownloadRequest of same class to upgrade()");
        }
        BaseDownloadRequest baseDownloadRequest = (BaseDownloadRequest) newRequest;
        if (shouldUpgrade(baseDownloadRequest)) {
            doUpgrade(baseDownloadRequest);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean shouldUpgrade(BaseDownloadRequest newRequest) {
        return this.mOwner.equals(newRequest.getOwner()) && this.mId.equals(newRequest.getId()) && this.mPriority >= newRequest.getPriority();
    }

    protected void doUpgrade(BaseDownloadRequest newRequest) {
        this.mPriority = newRequest.getPriority();
        this.mExplicit = newRequest.isExplicit();
    }

    @Override // com.google.android.music.download.DownloadRequest
    public OwnerType getOwner() {
        return this.mOwner;
    }

    @Override // com.google.android.music.download.DownloadRequest
    public boolean isRetryAllowed() {
        return this.mRetryAllowed;
    }

    @Override // com.google.android.music.download.DownloadRequest
    public FileLocation getFileLocation() {
        return this.mFileLocation;
    }

    public boolean isExplicit() {
        return this.mExplicit;
    }

    @Override // com.google.android.music.download.DownloadRequest
    public boolean isMyProgress(ProgressType progress) {
        return this.mOwner.equals(progress.getOwner()) && this.mId.equals(progress.getId());
    }

    public int hashCode() {
        int id = (int) (0 + 0 + this.mId.getId());
        return id + (id * 31) + this.mOwner.toInt();
    }

    public boolean equals(Object obj) {
        if (obj instanceof BaseDownloadRequest) {
            BaseDownloadRequest baseDownloadRequest = (BaseDownloadRequest) obj;
            return this.mOwner.equals(baseDownloadRequest.getOwner()) && this.mId.equals(baseDownloadRequest.getId());
        }
        return false;
    }

    public boolean canFulfillRequest(DownloadRequest downloadRequest) {
        return equals(downloadRequest);
    }

    public String toString() {
        return "[mId=" + this.mId + " mPriority=" + this.mPriority + " mOwner=" + this.mOwner + " mRetryAllowed=" + this.mRetryAllowed + " mFileLocation=" + this.mFileLocation + " mExplicit=" + this.mExplicit + "]";
    }

    @Override // com.google.android.music.download.DownloadRequest
    public final boolean isHighestPriority() {
        return getPriority() == getMaxPriority();
    }
}
