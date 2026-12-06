package com.google.android.music.download;

import android.os.SystemClock;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FailedDownloadBlacklister {
    private static final TimeSource DEFAULT_TIME_SOURCE = new TimeSource() { // from class: com.google.android.music.download.FailedDownloadBlacklister.1
        @Override // com.google.android.music.download.FailedDownloadBlacklister.TimeSource
        public long getCurrentTime() {
            return SystemClock.elapsedRealtime();
        }
    };
    private final long mBlacklistPeriodMillis;
    private final Map<ContentIdentifier, CountAndLastTime> mFailedRequests;
    private final int mMaxAllowedFailures;
    private final TimeSource mTimeSource;

    /* loaded from: classes.dex */
    interface TimeSource {
        long getCurrentTime();
    }

    public FailedDownloadBlacklister(int maxAllowedFailures, long blacklistPeriodMillis) {
        this(maxAllowedFailures, blacklistPeriodMillis, DEFAULT_TIME_SOURCE);
    }

    FailedDownloadBlacklister(int maxAllowedFailures, long blacklistPeriodMillis, TimeSource timeSource) {
        this.mFailedRequests = new HashMap();
        Preconditions.checkArgument(maxAllowedFailures >= 0);
        Preconditions.checkArgument(blacklistPeriodMillis >= 0);
        this.mMaxAllowedFailures = maxAllowedFailures;
        this.mBlacklistPeriodMillis = blacklistPeriodMillis;
        this.mTimeSource = timeSource;
    }

    public void markAsFailed(ContentIdentifier downloadId) {
        CountAndLastTime countAndLastTime = this.mFailedRequests.get(downloadId);
        long currentTime = this.mTimeSource.getCurrentTime();
        if (countAndLastTime == null) {
            countAndLastTime = new CountAndLastTime();
            this.mFailedRequests.put(downloadId, countAndLastTime);
        } else if (currentTime - countAndLastTime.lastTime > this.mBlacklistPeriodMillis) {
            countAndLastTime.count = 0L;
        }
        countAndLastTime.count++;
        countAndLastTime.lastTime = currentTime;
    }

    public boolean isDownloadAllowed(ContentIdentifier downloadId) {
        CountAndLastTime countAndLastTime = this.mFailedRequests.get(downloadId);
        if (countAndLastTime == null) {
            return true;
        }
        if (this.mTimeSource.getCurrentTime() - countAndLastTime.lastTime > this.mBlacklistPeriodMillis) {
            this.mFailedRequests.remove(downloadId);
            return true;
        } else if (countAndLastTime.count < this.mMaxAllowedFailures) {
            return true;
        } else {
            return false;
        }
    }

    /* loaded from: classes.dex */
    private static class CountAndLastTime {
        public long count;
        public long lastTime;

        private CountAndLastTime() {
        }
    }
}
