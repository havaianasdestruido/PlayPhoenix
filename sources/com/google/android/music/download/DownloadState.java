package com.google.android.music.download;

import com.google.android.music.download.cp.CpUtils;

/* loaded from: classes.dex */
public class DownloadState {
    private String mHttpContentType;
    private int mStreamQuality;
    private State mState = State.NOT_STARTED;
    private long mStartTimeMillisUTC = 0;
    private long mCompletedBytes = 0;
    private long mDownloadByteLength = 0;
    private long mEstimatedDownloadByteLength = 0;
    private int mError = 1;
    private boolean mExperiencedGlitch = false;
    private int mRecommendedBitrate = 0;
    private boolean mIsCpOn = false;
    private int mStreamFidelity = 0;

    /* loaded from: classes.dex */
    public enum State {
        NOT_STARTED,
        DOWNLOADING,
        COMPLETED,
        FAILED,
        CANCELED;

        public boolean isFinished() {
            return this == COMPLETED || this == FAILED || this == CANCELED;
        }
    }

    public State getState() {
        return this.mState;
    }

    public void setFailedState(int error) {
        this.mState = State.FAILED;
        this.mError = error;
    }

    public void setDownloadingState() {
        this.mState = State.DOWNLOADING;
        this.mStartTimeMillisUTC = System.currentTimeMillis();
    }

    public void setCompletedState() {
        this.mState = State.COMPLETED;
    }

    public void setCanceledState() {
        this.mState = State.CANCELED;
    }

    public long getCompletedBytes() {
        return this.mCompletedBytes;
    }

    public long getCompletedFileSize() {
        return this.mIsCpOn ? CpUtils.getEncryptedSize(this.mCompletedBytes) : this.mCompletedBytes;
    }

    public long incrementCompletedBytes(long value) {
        if (value < 0) {
            StringBuilder sb = new StringBuilder(35);
            sb.append("Negative value:");
            sb.append(value);
            throw new IllegalArgumentException(sb.toString());
        }
        long j = this.mCompletedBytes + value;
        this.mCompletedBytes = j;
        return j;
    }

    public void resetCompletedBytes() {
        this.mCompletedBytes = 0L;
    }

    public long getDownloadByteLength() {
        long j = this.mDownloadByteLength;
        if (j != 0) {
            return j;
        }
        return this.mEstimatedDownloadByteLength;
    }

    public void adjustDownloadLengthUsingHttpContentLength(long contentLength) {
        if (contentLength < 0) {
            StringBuilder sb = new StringBuilder(43);
            sb.append("Negative contentLength:");
            sb.append(contentLength);
            throw new IllegalArgumentException(sb.toString());
        }
        this.mDownloadByteLength = this.mCompletedBytes + contentLength;
    }

    public void setEstimatedDownloadByteLength(long length) {
        this.mEstimatedDownloadByteLength = length;
    }

    public boolean isDownloadByteLengthEstimated() {
        return this.mDownloadByteLength == 0 && this.mEstimatedDownloadByteLength != 0;
    }

    public String getHttpContentType() {
        return this.mHttpContentType;
    }

    public void setHttpContentType(String httpContentType) {
        this.mHttpContentType = httpContentType;
    }

    public int getError() {
        return this.mError;
    }

    public void setExperiencedGlitch() {
        this.mExperiencedGlitch = true;
    }

    public void setRecommendedBitrate(int kbps) {
        this.mRecommendedBitrate = kbps;
    }

    public int getRecommendedBitrate() {
        return this.mRecommendedBitrate;
    }

    public boolean isCpOn() {
        return this.mIsCpOn;
    }

    public void setCp() {
        this.mIsCpOn = true;
    }

    public long calculateLatencyMillis() {
        return System.currentTimeMillis() - this.mStartTimeMillisUTC;
    }

    public void setStreamFidelity(final int fidelity) {
        this.mStreamFidelity = fidelity;
    }

    public int getStreamFidelity() {
        return this.mStreamFidelity;
    }

    public void setStreamQuality(int quality) {
        this.mStreamQuality = quality;
    }

    public int getStreamQuality() {
        return this.mStreamQuality;
    }

    public String toString() {
        return "mState=" + this.mState + " mStartTimeMillisUTC=" + this.mStartTimeMillisUTC + " mCompletedBytes=" + this.mCompletedBytes + " mDownloadByteLength=" + this.mDownloadByteLength + " mEstimatedDownloadByteLength=" + this.mEstimatedDownloadByteLength + " mError=" + this.mError + " mExperiencedGlitch=" + this.mExperiencedGlitch + " mRecommendedBitrate=" + this.mRecommendedBitrate + " mHttpContentType=" + this.mHttpContentType + " mIsCpOn=" + this.mIsCpOn + " mStreamFidelity=" + this.mStreamFidelity + " mStreamQuality=" + this.mStreamQuality;
    }
}
