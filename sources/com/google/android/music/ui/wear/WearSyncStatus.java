package com.google.android.music.ui.wear;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public final class WearSyncStatus {
    public final ImmutableSet<Long> downloadedTrackIds;
    public final long otherBytes;
    public final boolean syncPausedLowPhoneBattery;
    public final boolean syncPausedLowWatchBattery;
    public final long totalBytes;

    private WearSyncStatus(Builder builder) {
        this.totalBytes = builder.mTotalBytes;
        this.otherBytes = builder.mOtherBytes;
        this.downloadedTrackIds = ImmutableSet.copyOf((Collection) builder.mDownloadedTrackIds);
        this.syncPausedLowWatchBattery = builder.mSyncPausedLowWatchBattery;
        this.syncPausedLowPhoneBattery = builder.mSyncPausedLowPhoneBattery;
    }

    /* loaded from: classes2.dex */
    public static final class Builder {
        private final List<Long> mDownloadedTrackIds = new ArrayList();
        private long mOtherBytes;
        private boolean mSyncPausedLowPhoneBattery;
        private boolean mSyncPausedLowWatchBattery;
        private long mTotalBytes;

        public Builder setTotalBytes(long totalBytes) {
            this.mTotalBytes = totalBytes;
            return this;
        }

        public Builder setOtherBytes(long otherBytes) {
            this.mOtherBytes = otherBytes;
            return this;
        }

        public Builder addDownloadedTrackId(long trackId) {
            this.mDownloadedTrackIds.add(Long.valueOf(trackId));
            return this;
        }

        public Builder setSyncPausedLowWatchBattery(boolean pausedLowWatchBattery) {
            this.mSyncPausedLowWatchBattery = pausedLowWatchBattery;
            return this;
        }

        public Builder setSyncPausedLowPhoneBattery(boolean pausedLowPhoneBattery) {
            this.mSyncPausedLowPhoneBattery = pausedLowPhoneBattery;
            return this;
        }

        public WearSyncStatus build() {
            return new WearSyncStatus(this);
        }
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("total", this.totalBytes).add("other", this.otherBytes).toString();
    }
}
