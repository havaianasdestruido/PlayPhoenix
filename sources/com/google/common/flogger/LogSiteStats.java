package com.google.common.flogger;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class LogSiteStats {
    private static final StatsMap map = new StatsMap();
    private final AtomicLong invocationCount = new AtomicLong();
    private final AtomicLong lastTimestampNanos = new AtomicLong();
    private final AtomicInteger skippedLogStatements = new AtomicInteger();

    LogSiteStats() {
    }

    /* loaded from: classes2.dex */
    static final class RateLimitPeriod {
        private final int n;
        private int skipCount;
        private final TimeUnit unit;

        /* JADX INFO: Access modifiers changed from: private */
        public long toNanos() {
            return this.unit.toNanos(this.n);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSkipCount(int skipCount) {
            this.skipCount = skipCount;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.n);
            sb.append(' ');
            sb.append(this.unit);
            if (this.skipCount > 0) {
                sb.append(" [skipped: ");
                sb.append(this.skipCount);
                sb.append(']');
            }
            return sb.toString();
        }

        public int hashCode() {
            return (this.n * 37) ^ this.unit.hashCode();
        }

        public boolean equals(Object obj) {
            if (obj instanceof RateLimitPeriod) {
                RateLimitPeriod rateLimitPeriod = (RateLimitPeriod) obj;
                return this.n == rateLimitPeriod.n && this.unit == rateLimitPeriod.unit;
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    static final class StatsMap {
        private final ConcurrentMap<Object, LogSiteStats> statsMap = new ConcurrentHashMap();

        StatsMap() {
        }

        LogSiteStats getStatsForKey(Object logSiteKey) {
            LogSiteStats logSiteStats = this.statsMap.get(logSiteKey);
            if (logSiteStats == null) {
                LogSiteStats logSiteStats2 = new LogSiteStats();
                LogSiteStats putIfAbsent = this.statsMap.putIfAbsent(logSiteKey, logSiteStats2);
                if (putIfAbsent != null) {
                    return putIfAbsent;
                }
                return logSiteStats2;
            }
            return logSiteStats;
        }
    }

    public static LogSiteStats getStatsForKey(Object logSiteKey) {
        return map.getStatsForKey(logSiteKey);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean incrementAndCheckInvocationCount(int rateLimitCount) {
        return this.invocationCount.getAndIncrement() % ((long) rateLimitCount) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean checkLastTimestamp(long timestampNanos, RateLimitPeriod period) {
        long j = this.lastTimestampNanos.get();
        long nanos = period.toNanos() + j;
        if (nanos >= 0 && ((timestampNanos >= nanos || j == 0) && this.lastTimestampNanos.compareAndSet(j, timestampNanos))) {
            period.setSkipCount(this.skippedLogStatements.getAndSet(0));
            return true;
        }
        this.skippedLogStatements.incrementAndGet();
        return false;
    }
}
