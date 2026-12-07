package com.google.android.libraries.performance.primes;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Debug;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.ContextCompat;
import com.google.android.libraries.clock.Clock;
import com.google.android.libraries.clock.impl.SystemClockImpl;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.metriccapture.ProcessStats;
import com.google.android.libraries.performance.primes.sampling.SamplingUtils;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import com.google.protobuf.ByteString;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.CpuProfiling;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class CpuProfilingService extends AbstractMetricService implements PrimesStartupListener {
    private final IntentFilter batteryIntentFilter;
    private final Clock clock;
    private final int frequencyMicro;
    private final int maxBufferSizeBytes;
    private final int sampleDurationMs;
    private final int sampleDurationSkewMs;
    private final double samplesPerEpoch;
    private final AtomicBoolean scheduled;
    private ScheduledFuture<?> scheduledFutureCollectCpuUsage;
    private final CpuProfilingServiceScheduler scheduler;
    private WifiManager wifi;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CpuProfilingService createService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, PrimesProfilingConfigurations config) {
        return new CpuProfilingService(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, config.getMaxBufferSizeBytes(), config.getSampleFrequencyMicro(), config.getSampleDurationMs(), config.getSampleDurationSkewMs(), config.getSamplesPerEpoch(), new SystemClockImpl());
    }

    CpuProfilingService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, int maxBufferSizeBytes, int frequencyMicro, int sampleDurationMs, int sampleDurationSkewMs, double samplesPerEpoch, Clock clock) {
        super(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.BACKGROUND_THREAD);
        this.scheduled = new AtomicBoolean(false);
        this.batteryIntentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        this.maxBufferSizeBytes = maxBufferSizeBytes;
        this.frequencyMicro = frequencyMicro;
        this.sampleDurationMs = sampleDurationMs;
        this.sampleDurationSkewMs = sampleDurationSkewMs;
        this.samplesPerEpoch = samplesPerEpoch;
        this.clock = clock;
        this.scheduler = new CpuProfilingServiceScheduler(clock, samplesPerEpoch, sampleDurationMs, ProcessStats.getCurrentProcessName(), getApplication());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
        r0 = r1.longValue() + r7.sampleDurationMs;
        r7.scheduled.set(true);
        r7.scheduledFutureCollectCpuUsage = getListeningScheduledExecutorService().schedule((java.lang.Runnable) new com.google.android.libraries.performance.primes.CpuProfilingService.CpuCollectionStartTask(r7, r0), r2, java.util.concurrent.TimeUnit.MILLISECONDS);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    synchronized void scheduleNextMonitoringWindow() {
        /*
            r7 = this;
            monitor-enter(r7)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.scheduled     // Catch: java.lang.Throwable -> L50
            boolean r0 = r0.get()     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto Lb
            monitor-exit(r7)
            return
        Lb:
            r0 = 0
        Lc:
            r1 = 5
            if (r0 >= r1) goto L4e
            com.google.android.libraries.performance.primes.CpuProfilingServiceScheduler r1 = r7.scheduler     // Catch: java.lang.Throwable -> L50
            java.lang.Long r1 = r1.getNextWindow()     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L19
            monitor-exit(r7)
            return
        L19:
            long r2 = r1.longValue()     // Catch: java.lang.Throwable -> L50
            com.google.android.libraries.clock.Clock r4 = r7.clock     // Catch: java.lang.Throwable -> L50
            long r4 = r4.currentTimeMillis()     // Catch: java.lang.Throwable -> L50
            long r2 = r2 - r4
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L2e
        L2b:
            int r0 = r0 + 1
            goto Lc
        L2e:
            long r0 = r1.longValue()     // Catch: java.lang.Throwable -> L50
            int r4 = r7.sampleDurationMs     // Catch: java.lang.Throwable -> L50
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L50
            long r0 = r0 + r4
            java.util.concurrent.atomic.AtomicBoolean r4 = r7.scheduled     // Catch: java.lang.Throwable -> L50
            r5 = 1
            r4.set(r5)     // Catch: java.lang.Throwable -> L50
            com.google.common.util.concurrent.ListeningScheduledExecutorService r4 = r7.getListeningScheduledExecutorService()     // Catch: java.lang.Throwable -> L50
            com.google.android.libraries.performance.primes.CpuProfilingService$CpuCollectionStartTask r5 = new com.google.android.libraries.performance.primes.CpuProfilingService$CpuCollectionStartTask     // Catch: java.lang.Throwable -> L50
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L50
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L50
            com.google.common.util.concurrent.ListenableScheduledFuture r0 = r4.schedule(r5, r2, r0)     // Catch: java.lang.Throwable -> L50
            r7.scheduledFutureCollectCpuUsage = r0     // Catch: java.lang.Throwable -> L50
        L4e:
            monitor-exit(r7)
            return
        L50:
            r0 = move-exception
            monitor-exit(r7)
            goto L54
        L53:
            throw r0
        L54:
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.performance.primes.CpuProfilingService.scheduleNextMonitoringWindow():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class CpuCollectionStartTask implements Runnable {
        private final long stopTimeMs;

        CpuCollectionStartTask(long stopTimeMs) {
            this.stopTimeMs = stopTimeMs;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = CpuProfilingService.this.clock.currentTimeMillis();
            if (this.stopTimeMs > currentTimeMillis) {
                Intent registerReceiver = CpuProfilingService.this.getApplication().registerReceiver(null, CpuProfilingService.this.batteryIntentFilter);
                CpuProfiling.DeviceMetadata createAndInitDeviceMetadata = CpuProfilingService.this.createAndInitDeviceMetadata(registerReceiver);
                File traceFile = CpuProfilingService.this.getTraceFile();
                if (traceFile != null) {
                    CpuProfilingService.this.clearTraceFile();
                    Debug.startMethodTracingSampling(traceFile.getAbsolutePath(), CpuProfilingService.this.maxBufferSizeBytes, CpuProfilingService.this.frequencyMicro);
                    CpuProfilingService cpuProfilingService = CpuProfilingService.this;
                    ListeningScheduledExecutorService listeningScheduledExecutorService = cpuProfilingService.getListeningScheduledExecutorService();
                    CpuProfilingService cpuProfilingService2 = CpuProfilingService.this;
                    cpuProfilingService.scheduledFutureCollectCpuUsage = listeningScheduledExecutorService.schedule((Runnable) new CpuCollectionEndTask(traceFile, createAndInitDeviceMetadata, Float.valueOf(cpuProfilingService2.getBatteryPercent(registerReceiver)), Long.valueOf(this.stopTimeMs), Long.valueOf(currentTimeMillis)), this.stopTimeMs - currentTimeMillis, TimeUnit.MILLISECONDS);
                    return;
                }
                PrimesLog.w("CpuProfilingService", "Can't create file, aborting method sampling", new Object[0]);
                return;
            }
            CpuProfilingService.this.scheduleNextMonitoringWindow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CpuProfiling.DeviceMetadata createAndInitDeviceMetadata(Intent batteryStatus) {
        return CpuProfiling.DeviceMetadata.newBuilder().setBeforeState(getDeviceState(batteryStatus)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CpuProfiling.DeviceState getDeviceState(Intent batteryStatus) {
        CpuProfiling.DeviceState.Builder wifiOn = CpuProfiling.DeviceState.newBuilder().setWifiOn(getWifiManager().isWifiEnabled());
        if (ContextCompat.checkSelfPermission(getApplication(), "android.permission.BLUETOOTH") == 0) {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            wifiOn.setBluetoothOn(defaultAdapter != null && defaultAdapter.isEnabled());
        }
        return wifiOn.setScreenOn(ProcessStats.isScreenOn(getApplication())).setCharging(isCharging(batteryStatus)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBatteryPercent(Intent batteryStatus) {
        return batteryStatus.getIntExtra("level", -1) / batteryStatus.getIntExtra("scale", -1);
    }

    private boolean isCharging(Intent batteryStatus) {
        int intExtra = batteryStatus.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* loaded from: classes.dex */
    private final class CpuCollectionEndTask implements Runnable {
        private final Long actualStartTiemMs;
        private final Float batteryPercent;
        private final CpuProfiling.DeviceMetadata deviceMetadata;
        private final Long stopTimeMs;
        private final File traceFile;

        CpuCollectionEndTask(File traceFile, CpuProfiling.DeviceMetadata deviceMetadata, Float batteryPercent, Long stopTimeMs, Long actualStartTimeMs) {
            this.traceFile = traceFile;
            this.deviceMetadata = deviceMetadata;
            this.batteryPercent = batteryPercent;
            this.stopTimeMs = stopTimeMs;
            this.actualStartTiemMs = actualStartTimeMs;
        }

        @Override // java.lang.Runnable
        public void run() {
            CpuProfilingService.this.scheduled.set(false);
            Debug.stopMethodTracing();
            Long valueOf = Long.valueOf(CpuProfilingService.this.clock.currentTimeMillis());
            if (valueOf.longValue() < this.stopTimeMs.longValue() + CpuProfilingService.this.sampleDurationSkewMs) {
                Intent registerReceiver = CpuProfilingService.this.getApplication().registerReceiver(null, CpuProfilingService.this.batteryIntentFilter);
                CpuProfiling.CpuProfilingMetric.Builder deviceMetadata = CpuProfiling.CpuProfilingMetric.newBuilder().setDeviceMetadata(this.deviceMetadata.toBuilder().setAfterState(CpuProfilingService.this.getDeviceState(registerReceiver)).setBatteryDropPercent(this.batteryPercent.floatValue() - CpuProfilingService.this.getBatteryPercent(registerReceiver)).build());
                File file = this.traceFile;
                if (file != null && file.exists()) {
                    try {
                        deviceMetadata.setTraceBlob(ByteString.copyFrom(SamplingUtils.compressBytes(CpuProfilingService.readFile(this.traceFile, CpuProfilingService.this.maxBufferSizeBytes))));
                        CpuProfilingService.this.clearTraceFile();
                    } catch (IOException e) {
                        String valueOf2 = String.valueOf(this.traceFile);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 20);
                        sb.append("Unable to read file ");
                        sb.append(valueOf2);
                        PrimesLog.e("CpuProfilingService", sb.toString(), e, new Object[0]);
                    }
                } else {
                    PrimesLog.e("CpuProfilingService", "Missing trace file", new Object[0]);
                }
                deviceMetadata.setSamplesPerEpoch(CpuProfilingService.this.samplesPerEpoch).setSampleFrequency(CpuProfilingService.this.frequencyMicro);
                if (valueOf.longValue() - this.actualStartTiemMs.longValue() < 2147483647L) {
                    deviceMetadata.setSampleDurationActual((int) (valueOf.longValue() - this.actualStartTiemMs.longValue()));
                } else {
                    deviceMetadata.setSampleDurationActual(-1);
                }
                deviceMetadata.setSampleDurationScheduled(CpuProfilingService.this.sampleDurationMs).setSampleBufferSize(CpuProfilingService.this.maxBufferSizeBytes);
                if (deviceMetadata.getTraceBlob().size() > 0) {
                    CpuProfilingService.this.recordSystemHealthMetric(SystemHealthProto.SystemHealthMetric.newBuilder().setCpuProfilingMetric(deviceMetadata).build());
                }
                CpuProfilingService.this.scheduleNextMonitoringWindow();
                return;
            }
            CpuProfilingService.this.scheduleNextMonitoringWindow();
            PrimesLog.w("CpuProfilingService", "Missed sample window by %d ms", Long.valueOf(valueOf.longValue() - this.stopTimeMs.longValue()));
        }
    }

    private synchronized void shutdownService(boolean mayInterruptIfRunning) {
        if (this.scheduledFutureCollectCpuUsage != null) {
            this.scheduledFutureCollectCpuUsage.cancel(mayInterruptIfRunning);
            this.scheduledFutureCollectCpuUsage = null;
        }
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    synchronized void shutdownService() {
        shutdownService(true);
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onPrimesInitialize() {
        clearTraceFile();
        scheduleNextMonitoringWindow();
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onFirstActivityCreated() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized File getTraceFile() {
        String currentProcessName = ProcessStats.getCurrentProcessName();
        String concat = String.valueOf(currentProcessName).concat(".trace");
        File filesDir = getApplication().getFilesDir();
        String valueOf = String.valueOf("primes_profiling_");
        String valueOf2 = String.valueOf(currentProcessName);
        File file = new File(filesDir, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        if (!file.exists() && !file.mkdir()) {
            return null;
        }
        return new File(file, concat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTraceFile() {
        File traceFile = getTraceFile();
        if (traceFile == null) {
            return;
        }
        try {
            if (!traceFile.exists()) {
                return;
            }
            traceFile.delete();
        } catch (Exception e) {
        }
    }

    private WifiManager getWifiManager() {
        if (this.wifi == null) {
            this.wifi = (WifiManager) getApplication().getSystemService("wifi");
        }
        return this.wifi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] readFile(File file, int maxSize) throws IOException {
        FileInputStream fileInputStream = null;
        try {
            long length = file.length();
            if (length > 0 && length <= maxSize) {
                int i = (int) length;
                byte[] bArr = new byte[i];
                FileInputStream fileInputStream2 = new FileInputStream(file);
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
                fileInputStream2.close();
                fileInputStream2.close();
                return bArr;
            }
            return new byte[0];
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }
}
