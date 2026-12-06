package com.google.android.music.download;

import android.os.Parcel;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadState;
import com.google.android.music.store.Schema;

/* loaded from: classes.dex */
public class TrackDownloadProgress extends BaseDownloadProgress<TrackDownloadRequest> {
    private final long mSeekMs;
    private final int mStreamFidelity;
    private final int mStreamQuality;
    private final String mTrackTitle;

    public TrackDownloadProgress(TrackDownloadRequest downloadRequest, DownloadState downloadState, long seekMs) {
        super(downloadRequest, downloadState);
        this.mSeekMs = seekMs;
        this.mTrackTitle = downloadRequest.getTrackTitle();
        this.mStreamFidelity = downloadState.getStreamFidelity();
        this.mStreamQuality = downloadState.getStreamQuality();
    }

    private TrackDownloadProgress(Parcel p) {
        super(p);
        this.mTrackTitle = p.readString();
        this.mSeekMs = p.readLong();
        this.mStreamFidelity = p.readInt();
        this.mStreamQuality = Schema.toLocalCopyQuality(p.readInt());
    }

    @Override // com.google.android.music.download.BaseDownloadProgress
    protected DownloadRequest.Owner getOwnerFromInt(int i) {
        return TrackOwner.values()[i];
    }

    public String getTrackTitle() {
        return this.mTrackTitle;
    }

    public int getStreamFidelity() {
        return this.mStreamFidelity;
    }

    public int getStreamQuality() {
        return this.mStreamQuality;
    }

    @Override // com.google.android.music.download.BaseDownloadProgress
    public String toString() {
        String str = this.mTrackTitle;
        long j = this.mSeekMs;
        int i = this.mStreamFidelity;
        String baseDownloadProgress = super.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 97 + String.valueOf(baseDownloadProgress).length());
        sb.append("TrackDownloadProgress{mTrackTitle='");
        sb.append(str);
        sb.append('\'');
        sb.append(", mSeekMs=");
        sb.append(j);
        sb.append(", mStreamFidelity=");
        sb.append(i);
        sb.append("} ");
        sb.append(baseDownloadProgress);
        return sb.toString();
    }

    public long getSeekMs() {
        return this.mSeekMs;
    }

    public double getDownloadedRatio() {
        if (getState() == DownloadState.State.COMPLETED) {
            return 1.0d;
        }
        if (getDownloadByteLength() == 0) {
            return 0.0d;
        }
        double completedBytes = getCompletedBytes();
        double downloadByteLength = getDownloadByteLength();
        Double.isNaN(completedBytes);
        Double.isNaN(downloadByteLength);
        return Math.max(Math.min(completedBytes / downloadByteLength, 1.0d), 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.BaseDownloadProgress
    public boolean checkFullyDownloaded(TrackDownloadRequest downloadRequest, DownloadState state) {
        return super.checkFullyDownloaded((TrackDownloadProgress) downloadRequest, state) && downloadRequest.getSeekMillis() == 0;
    }

    @Override // com.google.android.music.download.BaseDownloadProgress, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.mTrackTitle);
        dest.writeLong(this.mSeekMs);
        dest.writeInt(this.mStreamFidelity);
        dest.writeInt(this.mStreamQuality);
    }
}
