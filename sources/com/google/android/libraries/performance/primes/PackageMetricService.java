package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.PackageStats;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.metriccapture.DirStatsCapture;
import com.google.android.libraries.performance.primes.metriccapture.PackageStatsCapture;
import com.google.android.libraries.performance.primes.sampling.SamplingUtil;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class PackageMetricService extends AbstractMetricService implements AppLifecycleListener.OnAppToBackground, PrimesStartupListener {
    private static final long CONSIDER_RECENT_DURATION_MS = TimeUnit.HOURS.toMillis(12);
    private final AppLifecycleMonitor appLifecycleMonitor;
    private final boolean captureDirStats;
    private final Pattern[] listFilesPatterns;
    private final int maxFolderDepth;
    private final SharedPreferences sharedPrefs;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PackageMetricService createService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, SharedPreferences sharedPrefs, Optional<PrimesDirStatsConfigurations> dirStatsConfigs) {
        if (dirStatsConfigs.isPresent()) {
            return new PackageMetricService(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, sharedPrefs, dirStatsConfigs.get().isEnabled(), dirStatsConfigs.get().getMaxFolderDepth(), dirStatsConfigs.get().getListFilesPatterns());
        }
        return new PackageMetricService(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, sharedPrefs);
    }

    static boolean skipPackageMetric(SharedPreferences sharedPrefs) {
        return SamplingUtil.hasRecentTimeStamp(sharedPrefs, "primes.packageMetric.lastSendTime", CONSIDER_RECENT_DURATION_MS);
    }

    private static boolean writeSendTime(SharedPreferences sharedPrefs) {
        return SamplingUtil.writeTimeStamp(sharedPrefs, "primes.packageMetric.lastSendTime");
    }

    static SystemHealthProto.PackageMetric statsToProto(PackageStats src) {
        Preconditions.checkNotNull(src);
        return SystemHealthProto.PackageMetric.newBuilder().setCacheSize(src.cacheSize).setCodeSize(src.codeSize).setDataSize(src.dataSize).setExternalCacheSize(src.externalCacheSize).setExternalCodeSize(src.externalCodeSize).setExternalDataSize(src.externalDataSize).setExternalMediaSize(src.externalMediaSize).setExternalObbSize(src.externalObbSize).build();
    }

    PackageMetricService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorSupplier, SharedPreferences sharedPrefs) {
        this(metricTransmitterProvider, application, metricStamperSupplier, executorSupplier, sharedPrefs, false, -1, new Pattern[0]);
    }

    PackageMetricService(Provider<MetricTransmitter> transmitter, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorSupplier, SharedPreferences sharedPrefs, boolean captureDirStats, int maxFolderDepth, Pattern... listFilesPatterns) {
        super(transmitter, application, metricStamperSupplier, executorSupplier, MetricRecorder.RunIn.SAME_THREAD);
        this.sharedPrefs = sharedPrefs;
        this.captureDirStats = captureDirStats;
        this.maxFolderDepth = maxFolderDepth;
        this.listFilesPatterns = listFilesPatterns;
        this.appLifecycleMonitor = AppLifecycleMonitor.getInstance(application);
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onPrimesInitialize() {
        this.appLifecycleMonitor.register(this);
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onFirstActivityCreated() {
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
    public void onAppToBackground(Activity activity) {
        this.appLifecycleMonitor.unregister(this);
        PrimesExecutors.handleFuture(sendInBackground());
    }

    Future<?> sendInBackground() {
        return getListeningScheduledExecutorService().submit(new Runnable() { // from class: com.google.android.libraries.performance.primes.PackageMetricService$$Lambda$0
            private final PackageMetricService arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = PackageMetricService.this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$sendInBackground$0$PackageMetricService();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$sendInBackground$0$PackageMetricService() {
        if (!skipPackageMetric(this.sharedPrefs)) {
            send();
        }
    }

    void send() {
        PackageStats packageStats = PackageStatsCapture.getPackageStats(getApplication());
        if (packageStats != null) {
            SystemHealthProto.SystemHealthMetric.Builder newBuilder = SystemHealthProto.SystemHealthMetric.newBuilder();
            SystemHealthProto.PackageMetric.Builder builder = statsToProto(packageStats).toBuilder();
            if (this.captureDirStats) {
                builder.clearDirStats().addAllDirStats(DirStatsCapture.getDirStats(getApplication(), this.maxFolderDepth, this.listFilesPatterns));
            }
            newBuilder.setPackageMetric(builder);
            recordSystemHealthMetric(newBuilder.build());
            if (!writeSendTime(this.sharedPrefs)) {
                PrimesLog.d("PackageMetricService", "Failure storing timestamp persistently", new Object[0]);
                return;
            }
            return;
        }
        PrimesLog.w("PackageMetricService", "PackageStats capture failed.", new Object[0]);
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        this.appLifecycleMonitor.unregister(this);
    }
}
