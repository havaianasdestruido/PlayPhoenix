package com.google.android.music.download;

import com.google.android.music.download.cache.FileLocation;

/* loaded from: classes.dex */
public class TrackDownloadRequest extends BaseDownloadRequest<TrackDownloadProgress, TrackOwner> {
    private final String mDomainParam;
    private final int mExistingQuality;
    private final String mRemoteId;
    private final int mRequestedQuality;
    private final long mSeekMillis;
    private final int mSourceAccount;
    private final String mTrackTitle;
    public static int PRIORITY_STREAM = 0;
    public static int PRIORITY_PREFETCH1 = 1;
    public static int PRIORITY_PREFETCH2 = 2;
    public static int PRIORITY_PREFETCH3 = 3;
    public static int PRIORITY_PREFETCH4 = 4;
    public static int PRIORITY_KEEPON = 100;
    public static int PRIORITY_AUTOCACHE = 200;

    public TrackDownloadRequest(ContentIdentifier id, String trackTitle, String remoteId, int sourceAccount, int priority, TrackOwner owner, long seekMillis, boolean retryAllowed, FileLocation fileLocation, String domainParam, boolean explicit, int requestedQuality, int existingQuality, boolean isFakeDownload) {
        super(id, priority, owner, retryAllowed, fileLocation, explicit);
        if (remoteId == null) {
            throw new IllegalArgumentException("The remote id is required");
        }
        if (trackTitle == null) {
            throw new IllegalArgumentException("The track title is required");
        }
        if (seekMillis < 0) {
            StringBuilder sb = new StringBuilder(40);
            sb.append("Negative seek time: ");
            sb.append(seekMillis);
            throw new IllegalArgumentException(sb.toString());
        } else if (requestedQuality == 0) {
            throw new IllegalArgumentException("Requested quality cannot be unknown");
        } else {
            if (!isFakeDownload && existingQuality != 0 && requestedQuality <= existingQuality) {
                StringBuilder sb2 = new StringBuilder(106);
                sb2.append("If existing quality is known, requested quality must exceed it: existing=");
                sb2.append(existingQuality);
                sb2.append(" requested=");
                sb2.append(requestedQuality);
                throw new IllegalArgumentException(sb2.toString());
            }
            this.mRemoteId = remoteId;
            this.mSourceAccount = sourceAccount;
            this.mDomainParam = domainParam;
            this.mTrackTitle = trackTitle;
            this.mSeekMillis = seekMillis;
            this.mRequestedQuality = requestedQuality;
            this.mExistingQuality = existingQuality;
        }
    }

    public String getRemoteId() {
        return this.mRemoteId;
    }

    public int getSourceAccount() {
        return this.mSourceAccount;
    }

    public String getTrackTitle() {
        return this.mTrackTitle;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    protected boolean shouldUpgrade(BaseDownloadRequest newRequest) {
        return super.shouldUpgrade(newRequest) && this.mSeekMillis == ((TrackDownloadRequest) newRequest).getSeekMillis();
    }

    public String getDomainParam() {
        return this.mDomainParam;
    }

    public long getSeekMillis() {
        return this.mSeekMillis;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest, com.google.android.music.download.DownloadRequest
    public boolean isMyProgress(TrackDownloadProgress progress) {
        return super.isMyProgress((TrackDownloadRequest) progress) && this.mSeekMillis == progress.getSeekMs();
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    public int hashCode() {
        int hashCode = super.hashCode();
        return (int) (hashCode + (hashCode * 31) + this.mSeekMillis);
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    public boolean equals(Object obj) {
        if (obj instanceof TrackDownloadRequest) {
            TrackDownloadRequest trackDownloadRequest = (TrackDownloadRequest) obj;
            return super.equals(trackDownloadRequest) && this.mSeekMillis == trackDownloadRequest.getSeekMillis();
        }
        return false;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    public String toString() {
        String str = this.mRemoteId;
        int i = this.mSourceAccount;
        String str2 = this.mDomainParam;
        String str3 = this.mTrackTitle;
        long j = this.mSeekMillis;
        String baseDownloadRequest = super.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 130 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(baseDownloadRequest).length());
        sb.append("TrackDownloadRequest{mRemoteId='");
        sb.append(str);
        sb.append('\'');
        sb.append(", mSourceAccount=");
        sb.append(i);
        sb.append(", mDomainParam='");
        sb.append(str2);
        sb.append('\'');
        sb.append(", mTrackTitle='");
        sb.append(str3);
        sb.append('\'');
        sb.append(", mSeekMillis=");
        sb.append(j);
        sb.append("} ");
        sb.append(baseDownloadRequest);
        return sb.toString();
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    protected int getMinPriority() {
        return PRIORITY_AUTOCACHE;
    }

    @Override // com.google.android.music.download.BaseDownloadRequest
    protected int getMaxPriority() {
        return PRIORITY_STREAM;
    }

    public int getRequestedQuality() {
        return this.mRequestedQuality;
    }

    public int getExistingQuality() {
        return this.mExistingQuality;
    }
}
