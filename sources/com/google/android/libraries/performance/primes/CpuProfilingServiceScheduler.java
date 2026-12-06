package com.google.android.libraries.performance.primes;

import android.content.Context;
import com.google.android.libraries.clock.Clock;
import com.google.android.libraries.performance.primes.sampling.SamplingUtils;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes.dex */
final class CpuProfilingServiceScheduler {
    private final String androidId;
    private final Clock clock;
    private final String processName;
    private final int sampleDurationMs;
    private final double samplesPerEpoch;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CpuProfilingServiceScheduler(Clock clock, double samplesPerEpoch, int sampleDurationMs, String processName, Context context) {
        this.clock = clock;
        this.samplesPerEpoch = samplesPerEpoch;
        this.sampleDurationMs = sampleDurationMs;
        this.processName = processName;
        this.androidId = SamplingUtils.getAndroidId(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Long getNextWindow() {
        return getNextWindow(getFirstDayOfYear());
    }

    Long getNextWindow(long epochStartMs) {
        Random randomGenerator = getRandomGenerator(epochStartMs);
        int numSamples = getNumSamples(randomGenerator);
        long j = 31557600000L + epochStartMs;
        long j2 = (j - epochStartMs) - (this.sampleDurationMs * 2);
        TreeSet treeSet = new TreeSet();
        while (treeSet.size() < numSamples) {
            long abs = (Math.abs(Math.max(randomGenerator.nextLong(), -9223372036854775807L)) % j2) + epochStartMs;
            long j3 = this.sampleDurationMs * 2;
            if (treeSet.subSet(Long.valueOf(abs - j3), Long.valueOf(j3 + abs)).isEmpty()) {
                treeSet.add(Long.valueOf(abs));
            }
        }
        Long l = (Long) treeSet.ceiling(Long.valueOf(this.clock.currentTimeMillis() + 100));
        if (l != null) {
            return l;
        }
        if (epochStartMs < this.clock.currentTimeMillis()) {
            return getNextWindow(j);
        }
        return l;
    }

    int getNumSamples(Random generator) {
        double nextDouble = generator.nextDouble();
        double d = this.samplesPerEpoch;
        if (d >= 1.0d) {
            return (int) Math.min(Math.round(d * 2.0d * nextDouble), 2147483646L);
        }
        if (nextDouble < d) {
            return 1;
        }
        return 0;
    }

    private Random getRandomGenerator(long epochStartDateMs) {
        return new Random(Objects.hash(Long.valueOf(epochStartDateMs), this.androidId, this.processName));
    }

    private long getFirstDayOfYear() {
        return getFirstDayOfYear(this.clock.currentTimeMillis());
    }

    private static long getFirstDayOfYear(long millis) {
        return millis - (millis % 31557600000L);
    }
}
