package com.google.android.libraries.performance.primes;

import android.app.Activity;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.tracing.SpanEvent;
import com.google.android.libraries.performance.primes.tracing.TraceData;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import java.util.Arrays;
import java.util.UUID;
import logs.proto.wireless.performance.mobile.PrimesTraceOuterClass;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class PrimesStartupMetricHandler implements AppLifecycleListener.OnAppToBackground, ShutdownListener {
    private final AppLifecycleMonitor appLifecycleMonitor;
    final PrimesStartupTracer startupTracer;
    private final Supplier<TimerMetricService> timerServiceSupplier;
    private final Supplier<Optional<TraceMetricRecordingService>> traceServiceSupplier;

    private static PrimesTraceOuterClass.PrimesTrace createTraceMetric(PrimesTraceOuterClass.Span[] spans) {
        return PrimesTraceOuterClass.PrimesTrace.newBuilder().setTraceId(UUID.randomUUID().getLeastSignificantBits()).addAllSpans(Arrays.asList(spans)).setTraceType(PrimesTraceOuterClass.PrimesTrace.TraceType.MINI_TRACE).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PrimesStartupMetricHandler(AppLifecycleMonitor appLifecycleMonitor, Supplier<TimerMetricService> timerServiceSupplier, Supplier<Optional<TraceMetricRecordingService>> traceServiceSupplier, Optional<PrimesTraceConfigurations> traceConfigs) {
        this.appLifecycleMonitor = appLifecycleMonitor;
        appLifecycleMonitor.register(this);
        this.timerServiceSupplier = timerServiceSupplier;
        this.traceServiceSupplier = traceServiceSupplier;
        if (traceConfigs.isPresent() && traceConfigs.get().isEnabled()) {
            this.startupTracer = new PrimesStartupTracer(traceConfigs.get().getMinSpanDurationMs());
            PrimesStartupMeasure.get().registerOrRunOnActivityInitListener(this.startupTracer);
            PrimesStartupMeasure.get().registerOrRunOnDrawListener(this.startupTracer);
            return;
        }
        this.startupTracer = null;
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
    public void onAppToBackground(Activity activity) {
        this.appLifecycleMonitor.unregister(this);
        PrimesStartupMeasure primesStartupMeasure = PrimesStartupMeasure.get();
        if (primesStartupMeasure.getFirstDrawnAt() > 0) {
            recordStartupTimer(primesStartupMeasure);
            recordStartupTrace(primesStartupMeasure);
            return;
        }
        PrimesLog.i("PrimesStartupHandler", "missing firstDraw timestamp", new Object[0]);
    }

    private static long getStartTimeMs(PrimesStartupMeasure startupMeasure) {
        if (startupMeasure.isColdStartup()) {
            return startupMeasure.getAppClassLoadedAt();
        }
        return startupMeasure.getFirstOnActivityInitAt();
    }

    private void recordTimer(PrimesStartupMeasure startupMeasure, long startTimeMs, long endTimeMs, String eventName) {
        if (endTimeMs >= startTimeMs) {
            this.timerServiceSupplier.get().recordStartupTimer(new TimerEvent(startTimeMs, endTimeMs), eventName, true, NoPiiString.safeToString(startupMeasure.getStartupType()));
        } else {
            PrimesLog.i("PrimesStartupHandler", "non-positive duration for startup timer %s", eventName);
        }
    }

    private void recordStartupTimer(PrimesStartupMeasure startupMeasure) {
        String str;
        String str2;
        String str3;
        String str4;
        long startTimeMs = getStartTimeMs(startupMeasure);
        if (this.timerServiceSupplier.get() == null || startTimeMs <= 0) {
            PrimesLog.i("PrimesStartupHandler", "not recording startup timer (start time: %d)", Long.valueOf(startTimeMs));
            return;
        }
        long firstDrawnAt = startupMeasure.getFirstDrawnAt();
        boolean isColdStartup = startupMeasure.isColdStartup();
        if (isColdStartup) {
            str = "Cold startup";
        } else {
            str = "Warm startup";
        }
        recordTimer(startupMeasure, startTimeMs, firstDrawnAt, str);
        long firstAppInteractiveAt = startupMeasure.getFirstAppInteractiveAt();
        if (startupMeasure.getFirstAppInteractiveAt() < startupMeasure.getFirstDrawnAt()) {
            if (isColdStartup) {
                str4 = "Cold startup interactive before onDraw";
            } else {
                str4 = "Warm startup interactive before onDraw";
            }
            str3 = str4;
        } else {
            if (isColdStartup) {
                str2 = "Cold startup interactive";
            } else {
                str2 = "Warm startup interactive";
            }
            str3 = str2;
        }
        recordTimer(startupMeasure, startTimeMs, firstAppInteractiveAt, str3);
        long firstOnActivityStartedAt = startupMeasure.getFirstOnActivityStartedAt();
        long firstDrawnAt2 = startupMeasure.getFirstDrawnAt();
        if (!isColdStartup && firstOnActivityStartedAt != 0) {
            recordTimer(startupMeasure, firstOnActivityStartedAt, firstDrawnAt2, "Warm startup activity onStart");
        }
    }

    private void recordStartupTrace(PrimesStartupMeasure startupMeasure) {
        TraceData traceData;
        if (!this.traceServiceSupplier.get().isPresent() || getStartTimeMs(startupMeasure) <= 0) {
            return;
        }
        if (startupMeasure.getFirstDrawnAt() < getStartTimeMs(startupMeasure)) {
            return;
        }
        SpanEvent prepareMiniTrace = PrimesStartupTraceGenerator.prepareMiniTrace(startupMeasure);
        PrimesStartupTracer primesStartupTracer = this.startupTracer;
        if (primesStartupTracer == null) {
            traceData = null;
        } else {
            traceData = primesStartupTracer.getStartupTraceData();
        }
        this.traceServiceSupplier.get().get().record(createTraceMetric(PrimesStartupTraceGenerator.createStartupTraceProto(prepareMiniTrace, traceData)), null, NoPiiString.safeToString(startupMeasure.getStartupType()));
    }

    @Override // com.google.android.libraries.performance.primes.ShutdownListener
    public void onShutdown() {
        this.appLifecycleMonitor.unregister(this);
        PrimesStartupTracer primesStartupTracer = this.startupTracer;
        if (primesStartupTracer != null) {
            primesStartupTracer.shutdown();
        }
    }
}
