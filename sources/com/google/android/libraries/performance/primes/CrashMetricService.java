package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.CrashMetricService;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.metriccapture.ProcessStatsCapture;
import com.google.android.libraries.performance.primes.sampling.ProbabilitySampler;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.performance.primes.transmitter.StackTraceTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import com.google.protobuf.ExtensionRegistryLite;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.ProcessProto;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class CrashMetricService extends AbstractMetricService implements PrimesStartupListener {
    volatile NoPiiString activeComponentName;
    volatile ActivityTracker activityNameTracker;
    private final AppLifecycleMonitor appLifecycleMonitor;
    private final AtomicBoolean deferPrimesStats;
    private volatile SystemHealthProto.CrashMetric deferredPrevCrash;
    private final int estimatedCount;
    private final AtomicBoolean isPrimesExceptionHandlerDefaultHandler;
    private final CrashMetricExtensionProvider metricExtensionProvider;
    private final boolean persistCrashStatsEnabled;
    private final boolean sendStackTraces;
    private final boolean shouldSendStartupMetric;
    private final StackTraceTransmitter stackTraceTransmitter;

    /* loaded from: classes.dex */
    interface ActivityTracker extends AppLifecycleListener.OnActivityStarted, AppLifecycleListener.OnAppToBackground {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CrashMetricService createService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, PrimesCrashConfigurations crashConfigs, boolean deferPrimesStats, boolean persistentCrashStatsEnabled) {
        return new CrashMetricService(metricTransmitterProvider, crashConfigs.getMetricExtensionProvider(), crashConfigs.getStackTraceTransmitter(), crashConfigs.isSendStackTraces(), metricStamperSupplier, executorServiceSupplier, application, crashConfigs.getStartupSamplePercentage(), deferPrimesStats, persistentCrashStatsEnabled);
    }

    CrashMetricService(Provider<MetricTransmitter> metricTransmitterProvider, CrashMetricExtensionProvider metricExtensionProvider, StackTraceTransmitter stackTraceTransmitter, boolean sendStackTraces, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, Application application, float startupSampling, boolean deferPrimesStats, boolean persistCrashStatsEnabled) {
        super(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.SAME_THREAD);
        this.isPrimesExceptionHandlerDefaultHandler = new AtomicBoolean();
        Preconditions.checkNotNull(stackTraceTransmitter);
        Preconditions.checkArgument(startupSampling > 0.0f && startupSampling <= 100.0f, "StartupSamplePercentage should be a floating number > 0 and <= 100.");
        this.appLifecycleMonitor = AppLifecycleMonitor.getInstance(application);
        this.shouldSendStartupMetric = ProbabilitySampler.getDefaultInstance(startupSampling / 100.0f).isSampleAllowed();
        this.estimatedCount = (int) (100.0f / startupSampling);
        this.metricExtensionProvider = metricExtensionProvider;
        this.stackTraceTransmitter = stackTraceTransmitter;
        this.sendStackTraces = sendStackTraces;
        this.deferPrimesStats = new AtomicBoolean(deferPrimesStats);
        this.persistCrashStatsEnabled = persistCrashStatsEnabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Thread.UncaughtExceptionHandler wrapUncaughtExceptionHandlerWithPrimesHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        return new PrimesUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class PrimesUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
        private final Thread.UncaughtExceptionHandler handlerToWrap;

        PrimesUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handlerToWrap) {
            this.handlerToWrap = handlerToWrap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:70:0x010e  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r4v17 */
        /* JADX WARN: Type inference failed for: r4v18 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
        /* JADX WARN: Type inference failed for: r4v9, types: [android.os.StrictMode$ThreadPolicy] */
        @Override // java.lang.Thread.UncaughtExceptionHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void uncaughtException(java.lang.Thread r10, java.lang.Throwable r11) {
            /*
                Method dump skipped, instructions count: 281
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.performance.primes.CrashMetricService.PrimesUncaughtExceptionHandler.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeSendDeferredPrimesStats() {
        if (this.deferPrimesStats.getAndSet(false)) {
            recordStartupEvent(SystemHealthProto.PrimesStats.PrimesEvent.PRIMES_CRASH_MONITORING_INITIALIZED, this.deferredPrevCrash);
            recordStartupEvent(SystemHealthProto.PrimesStats.PrimesEvent.PRIMES_FIRST_ACTIVITY_LAUNCHED, null);
        }
    }

    static SystemHealthProto.CrashMetric.CrashType crashType(Class<? extends Throwable> crashType) {
        if (crashType == OutOfMemoryError.class) {
            return SystemHealthProto.CrashMetric.CrashType.OUT_OF_MEMORY_ERROR;
        }
        if (NullPointerException.class.isAssignableFrom(crashType)) {
            return SystemHealthProto.CrashMetric.CrashType.NULL_POINTER_EXCEPTION;
        }
        if (RuntimeException.class.isAssignableFrom(crashType)) {
            return SystemHealthProto.CrashMetric.CrashType.OTHER_RUNTIME_EXCEPTION;
        }
        if (Error.class.isAssignableFrom(crashType)) {
            return SystemHealthProto.CrashMetric.CrashType.OTHER_ERROR;
        }
        return SystemHealthProto.CrashMetric.CrashType.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SystemHealthProto.CrashMetric createCrashMetric(String threadName, Throwable throwable) {
        SystemHealthProto.CrashMetric.Builder newBuilder = SystemHealthProto.CrashMetric.newBuilder();
        String safeToString = NoPiiString.safeToString(this.activeComponentName);
        if (safeToString != null) {
            newBuilder.setActiveComponentName(safeToString);
        }
        newBuilder.setHasCrashed(true).setThreadName(threadName).setCrashType(crashType(throwable.getClass())).setCrashClassName(throwable.getClass().getName());
        try {
            Long hash = Hashing.hash(StackTraceSanitizer.getSanitizedStackTrace(throwable));
            if (hash != null) {
                newBuilder.setHashedStackTrace(hash.longValue());
            }
        } catch (Exception e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Failed to generate hashed stack trace.");
            sb.append(valueOf);
            PrimesLog.w("CrashMetricService", sb.toString(), new Object[0]);
        }
        try {
            newBuilder.setProcessStats(ProcessProto.ProcessStats.newBuilder().setAndroidProcessStats(ProcessStatsCapture.getAndroidProcessStats(getApplication())));
        } catch (Exception e2) {
            PrimesLog.w("CrashMetricService", "Failed to get process stats.", e2, new Object[0]);
        }
        return newBuilder.build();
    }

    private SystemHealthProto.CrashMetric readAndClearStoredCrash() {
        ThreadUtil.ensureBackgroundThread();
        File file = new File(getApplication().getFilesDir(), "primes_crash");
        try {
            if (file.exists()) {
                PrimesLog.d("CrashMetricService", "found persisted crash", new Object[0]);
                SystemHealthProto.CrashMetric.Builder newBuilder = SystemHealthProto.CrashMetric.newBuilder();
                if (!readAndDeleteStoredCrash(file, newBuilder)) {
                    PrimesLog.w("CrashMetricService", "could not delete crash file", new Object[0]);
                    return null;
                }
                return newBuilder.build();
            }
            return null;
        } catch (IOException e) {
            PrimesLog.d("CrashMetricService", "IO failure", e, new Object[0]);
            return null;
        } catch (SecurityException e2) {
            PrimesLog.d("CrashMetricService", "Unexpected SecurityException", e2, new Object[0]);
            return null;
        }
    }

    private static boolean readAndDeleteStoredCrash(File crashFile, SystemHealthProto.CrashMetric.Builder dst) throws IOException {
        FileInputStream fileInputStream = null;
        try {
            long length = crashFile.length();
            if (length > 0 && length < 2147483647L) {
                int i = (int) length;
                byte[] bArr = new byte[i];
                FileInputStream fileInputStream2 = new FileInputStream(crashFile);
                for (int i2 = 0; i2 < i; i2 += fileInputStream2.read(bArr, i2, i - i2)) {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                }
                dst.mergeFrom(bArr, com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader.getGeneratedRegistry());
                fileInputStream = fileInputStream2;
            } else {
                dst.setHasCrashed(true);
            }
            boolean delete = crashFile.delete();
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return delete;
        } catch (Throwable th) {
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPrimesInitialize() {
        /*
            r5 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "CrashMetricService"
            java.lang.String r3 = "onPrimesInitialize"
            com.google.android.libraries.performance.primes.PrimesLog.d(r2, r3, r1)
            boolean r1 = r5.persistCrashStatsEnabled
            if (r1 == 0) goto L23
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r3 = "persistent crash enabled."
            com.google.android.libraries.performance.primes.PrimesLog.d(r2, r3, r1)
            logs.proto.wireless.performance.mobile.SystemHealthProto$CrashMetric r1 = r5.readAndClearStoredCrash()     // Catch: java.lang.RuntimeException -> L1b
            goto L24
        L1b:
            r1 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r4 = "Unexpected failure: "
            com.google.android.libraries.performance.primes.PrimesLog.w(r2, r4, r1, r3)
        L23:
            r1 = 0
        L24:
            java.util.concurrent.atomic.AtomicBoolean r3 = r5.deferPrimesStats
            boolean r3 = r3.get()
            if (r3 != 0) goto L46
            boolean r3 = r5.shouldRecord()
            if (r3 == 0) goto L3e
            if (r1 != 0) goto L38
            boolean r3 = r5.shouldSendStartupMetric
            if (r3 == 0) goto L3e
        L38:
            logs.proto.wireless.performance.mobile.SystemHealthProto$PrimesStats$PrimesEvent r0 = logs.proto.wireless.performance.mobile.SystemHealthProto.PrimesStats.PrimesEvent.PRIMES_CRASH_MONITORING_INITIALIZED
            r5.recordStartupEvent(r0, r1)
            goto L48
        L3e:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "Startup metric for 'PRIMES_CRASH_MONITORING_INITIALIZED' dropped."
            com.google.android.libraries.performance.primes.PrimesLog.i(r2, r1, r0)
            goto L48
        L46:
            r5.deferredPrevCrash = r1
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.performance.primes.CrashMetricService.onPrimesInitialize():void");
    }

    void setActiveComponentName(NoPiiString activeComponentName) {
        String valueOf = String.valueOf(NoPiiString.safeToString(activeComponentName));
        PrimesLog.d("CrashMetricService", valueOf.length() != 0 ? "activeComponentName: ".concat(valueOf) : new String("activeComponentName: "), new Object[0]);
        this.activeComponentName = activeComponentName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.libraries.performance.primes.CrashMetricService$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements ActivityTracker {
        AnonymousClass1() {
        }

        @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnActivityStarted
        public void onActivityStarted(Activity activity) {
            CrashMetricService.this.setActiveComponentName(NoPiiString.fromClass(activity.getClass()));
        }

        @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
        public void onAppToBackground(Activity activity) {
            CrashMetricService.this.setActiveComponentName(null);
            if (CrashMetricService.this.deferPrimesStats.get()) {
                PrimesExecutors.handleFuture(CrashMetricService.this.getListeningScheduledExecutorService().submit(new Runnable() { // from class: com.google.android.libraries.performance.primes.CrashMetricService$1$$Lambda$0
                    private final CrashMetricService.AnonymousClass1 arg$1;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.arg$1 = CrashMetricService.AnonymousClass1.this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.arg$1.lambda$onAppToBackground$0$CrashMetricService$1();
                    }
                }));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$onAppToBackground$0$CrashMetricService$1() {
            CrashMetricService.this.maybeSendDeferredPrimesStats();
        }
    }

    private ActivityTracker initActivityNameTracker() {
        return new AnonymousClass1();
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onFirstActivityCreated() {
        PrimesLog.d("CrashMetricService", "onFirstActivityCreated", new Object[0]);
        if (!this.deferPrimesStats.get()) {
            sendActivityCreatedEvent();
        }
        this.activityNameTracker = initActivityNameTracker();
        this.appLifecycleMonitor.register(this.activityNameTracker);
    }

    private void sendActivityCreatedEvent() {
        sendStartupCountEvent(SystemHealthProto.PrimesStats.PrimesEvent.PRIMES_FIRST_ACTIVITY_LAUNCHED);
    }

    private void sendStartupCountEvent(final SystemHealthProto.PrimesStats.PrimesEvent countEvent) {
        if (shouldRecord() && this.shouldSendStartupMetric) {
            if (ThreadUtil.isMainThread()) {
                PrimesExecutors.handleFuture(getListeningScheduledExecutorService().submit(new Runnable() { // from class: com.google.android.libraries.performance.primes.CrashMetricService$$Lambda$0
                    private final CrashMetricService arg$1;
                    private final SystemHealthProto.PrimesStats.PrimesEvent arg$2;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.arg$1 = CrashMetricService.this;
                        this.arg$2 = countEvent;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.arg$1.lambda$sendStartupCountEvent$0$CrashMetricService(this.arg$2);
                    }
                }));
                return;
            } else {
                recordStartupEvent(countEvent, null);
                return;
            }
        }
        PrimesLog.i("CrashMetricService", "Startup metric for '%s' dropped.", countEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$sendStartupCountEvent$0$CrashMetricService(SystemHealthProto.PrimesStats.PrimesEvent primesEvent) {
        recordStartupEvent(primesEvent, null);
    }

    void recordStartupEvent(SystemHealthProto.PrimesStats.PrimesEvent event, SystemHealthProto.CrashMetric previousCrash) {
        SystemHealthProto.SystemHealthMetric.Builder newBuilder = SystemHealthProto.SystemHealthMetric.newBuilder();
        SystemHealthProto.PrimesStats.Builder primesEvent = SystemHealthProto.PrimesStats.newBuilder().setEstimatedCount(this.estimatedCount).setPrimesEvent(event);
        if (previousCrash != null) {
            primesEvent.setPrimesDebugMessage(SystemHealthProto.PrimesStats.PrimesDebugMessage.newBuilder().setPreviousCrash(previousCrash).build());
        }
        newBuilder.setPrimesStats(primesEvent);
        recordSystemHealthMetric(newBuilder.build());
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        if (this.activityNameTracker != null) {
            this.appLifecycleMonitor.unregister(this.activityNameTracker);
            this.activityNameTracker = null;
        }
        if (this.isPrimesExceptionHandlerDefaultHandler.get() && (Thread.getDefaultUncaughtExceptionHandler() instanceof PrimesUncaughtExceptionHandler)) {
            Thread.setDefaultUncaughtExceptionHandler(((PrimesUncaughtExceptionHandler) Thread.getDefaultUncaughtExceptionHandler()).handlerToWrap);
        }
    }
}
