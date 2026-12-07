package com.google.android.libraries.performance.primes;

import android.app.Application;
import android.os.StrictMode;
import android.os.strictmode.CustomViolation;
import android.os.strictmode.DiskReadViolation;
import android.os.strictmode.DiskWriteViolation;
import android.os.strictmode.Violation;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class StrictModeService extends AbstractMetricService implements PrimesStartupListener {
    private final StrictMode.OnThreadViolationListener onThreadViolation;
    private final StrictMode.OnVmViolationListener onVmViolation;

    /* JADX INFO: Access modifiers changed from: protected */
    public StrictModeService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
        super(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.BACKGROUND_THREAD);
        this.onThreadViolation = new StrictMode.OnThreadViolationListener() { // from class: com.google.android.libraries.performance.primes.StrictModeService.1
            @Override // android.os.StrictMode.OnThreadViolationListener
            public void onThreadViolation(Violation v) {
                if (!StrictModeService.this.shouldRecord()) {
                    return;
                }
                SystemHealthProto.StrictModeViolationMetric.Builder newBuilder = SystemHealthProto.StrictModeViolationMetric.newBuilder();
                if (v instanceof DiskReadViolation) {
                    newBuilder.setViolationType(SystemHealthProto.StrictModeViolationMetric.ViolationType.DISK_READ);
                } else if (v instanceof DiskWriteViolation) {
                    newBuilder.setViolationType(SystemHealthProto.StrictModeViolationMetric.ViolationType.DISK_WRITE);
                } else if (v instanceof CustomViolation) {
                    newBuilder.setViolationType(SystemHealthProto.StrictModeViolationMetric.ViolationType.SLOW);
                } else {
                    return;
                }
                StrictModeService.this.recordSystemHealthMetric(SystemHealthProto.SystemHealthMetric.newBuilder().setStrictModeViolation(newBuilder).build());
            }
        };
        this.onVmViolation = new StrictMode.OnVmViolationListener(this) { // from class: com.google.android.libraries.performance.primes.StrictModeService.2
            @Override // android.os.StrictMode.OnVmViolationListener
            public void onVmViolation(Violation violation) {
            }
        };
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onPrimesInitialize() {
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectAll().penaltyListener(getListeningScheduledExecutorService(), this.onVmViolation).build());
        ThreadUtil.postOnUiThread(new Runnable() { // from class: com.google.android.libraries.performance.primes.StrictModeService$$Lambda$0
            private final StrictModeService arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = StrictModeService.this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$onPrimesInitialize$0$StrictModeService();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onPrimesInitialize$0$StrictModeService() {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectAll().penaltyListener(getListeningScheduledExecutorService(), this.onThreadViolation).build());
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onFirstActivityCreated() {
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        ThreadUtil.postOnUiThread(StrictModeService$$Lambda$1.$instance);
    }
}
