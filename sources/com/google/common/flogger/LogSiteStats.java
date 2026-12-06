package com.google.common.flogger;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class LogSiteStats {
    private static final StatsMap map = new StatsMap();
    private final AtomicLong invocationCount = new AtomicLong();
    private final AtomicLong lastTimestampNanos = new AtomicLong();
    private final AtomicInteger skippedLogStatements = new AtomicInteger();

    /* loaded from: classes.dex */
    final class RateLimitPeriod {
        /* JADX INFO: Access modifiers changed from: private */
        public void setSkipCount(int i) {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long toNanos() {
            throw null;
        }

        public boolean equals(Object obj) {
            throw null;
        }

        public int hashCode() {
            throw null;
        }

        public String toString() {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    final class StatsMap {
        private final ConcurrentMap<Object, LogSiteStats> statsMap = new ConcurrentHashMap();

        StatsMap() {
        }

        LogSiteStats getStatsForKey(Object obj) {
            LogSiteStats putIfAbsent;
            LogSiteStats logSiteStats = this.statsMap.get(obj);
            return (logSiteStats != null || (putIfAbsent = this.statsMap.putIfAbsent(obj, (logSiteStats = new LogSiteStats()))) == null) ? logSiteStats : putIfAbsent;
        }
    }

    LogSiteStats() {
    }

    public static LogSiteStats getStatsForKey(Object obj) {
        return map.getStatsForKey(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean checkLastTimestamp(long j, RateLimitPeriod rateLimitPeriod) {
        long j2 = this.lastTimestampNanos.get();
        long nanos = rateLimitPeriod.toNanos() + j2;
        if (nanos < 0 || ((j < nanos && j2 != 0) || !this.lastTimestampNanos.compareAndSet(j2, j))) {
            this.skippedLogStatements.incrementAndGet();
            return false;
        }
        rateLimitPeriod.setSkipCount(this.skippedLogStatements.getAndSet(0));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean incrementAndCheckInvocationCount(int i) {
        return this.invocationCount.getAndIncrement() % ((long) i) == 0;
    }
}
