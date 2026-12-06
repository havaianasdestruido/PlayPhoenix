package com.google.android.libraries.performance.primes;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.libraries.flashmanagement.storagestats.DataPartitionSize;
import com.google.android.libraries.performance.primes.metriccapture.ProcessStats;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
public final class MetricStamper {
    private final String applicationPackage;
    private final Supplier<NoPiiString> componentNameSupplier;
    private final DataPartitionSize dataPartitionSize;
    private final SystemHealthProto.ApplicationInfo.HardwareVariant hardwareVariant;
    private final Long primesVersion;
    private final String shortProcessName;
    private final long totalDiskSizeKb;
    private final String versionName;

    MetricStamper(String appPackage, String shortProcessName, String versionName, SystemHealthProto.ApplicationInfo.HardwareVariant hardwareVariant, Long primesVersion, DataPartitionSize dataPartitionSize, Supplier<NoPiiString> componentNameSupplier) {
        this.applicationPackage = appPackage;
        this.shortProcessName = shortProcessName;
        this.versionName = versionName;
        this.hardwareVariant = hardwareVariant;
        this.primesVersion = primesVersion;
        this.dataPartitionSize = dataPartitionSize;
        this.totalDiskSizeKb = dataPartitionSize.getSizeInBytes() / 1024;
        this.componentNameSupplier = componentNameSupplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MetricStamper createMetricStamper(Context applicationContext, Supplier<NoPiiString> componentNameSupplier) {
        String str;
        SystemHealthProto.ApplicationInfo.HardwareVariant hardwareVariant;
        String packageName = ((Context) Preconditions.checkNotNull(applicationContext)).getPackageName();
        String shortProcessName = ProcessStats.getShortProcessName(applicationContext);
        SystemHealthProto.ApplicationInfo.HardwareVariant hardwareVariant2 = SystemHealthProto.ApplicationInfo.HardwareVariant.PHONE_OR_TABLET;
        PackageManager packageManager = applicationContext.getPackageManager();
        try {
            str = packageManager.getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            PrimesLog.w("MetricStamper", "Failed to get PackageInfo for: %s", packageName);
            str = null;
        }
        if (Build.VERSION.SDK_INT < 20) {
            hardwareVariant = hardwareVariant2;
        } else {
            if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                hardwareVariant2 = SystemHealthProto.ApplicationInfo.HardwareVariant.WATCH;
            } else if (Build.VERSION.SDK_INT >= 21 && packageManager.hasSystemFeature("android.software.leanback")) {
                hardwareVariant2 = SystemHealthProto.ApplicationInfo.HardwareVariant.LEANBACK;
            }
            if (Build.VERSION.SDK_INT >= 23 && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                hardwareVariant = SystemHealthProto.ApplicationInfo.HardwareVariant.AUTOMOTIVE;
            } else {
                hardwareVariant = hardwareVariant2;
            }
        }
        return new MetricStamper(packageName, shortProcessName, str, hardwareVariant, 272304552L, new DataPartitionSize(applicationContext), componentNameSupplier);
    }

    public SystemHealthProto.SystemHealthMetric stamp(SystemHealthProto.SystemHealthMetric metric) {
        if (metric == null) {
            PrimesLog.w("MetricStamper", "Unexpected null metric to stamp, Stamping has been skipped.", new Object[0]);
            return null;
        }
        SystemHealthProto.SystemHealthMetric.Builder builder = metric.toBuilder();
        SystemHealthProto.ApplicationInfo.Builder hardwareVariant = SystemHealthProto.ApplicationInfo.newBuilder().setHardwareVariant(this.hardwareVariant);
        String str = this.applicationPackage;
        if (str != null) {
            hardwareVariant.setApplicationPackage(str);
        }
        Long l = this.primesVersion;
        if (l != null) {
            hardwareVariant.setPrimesVersion(l.longValue());
        }
        String str2 = this.versionName;
        if (str2 != null) {
            hardwareVariant.setApplicationVersionName(str2);
        }
        String str3 = this.shortProcessName;
        if (str3 != null) {
            hardwareVariant.setShortProcessName(str3);
        }
        builder.setApplicationInfo(hardwareVariant).setDeviceInfo(SystemHealthProto.DeviceInfo.newBuilder().setAvailableDiskSizeKb(this.dataPartitionSize.getFreeSpaceSizeInBytes() / 1024).setTotalDiskSizeKb(this.totalDiskSizeKb));
        String componentName = getComponentName();
        if (!TextUtils.isEmpty(componentName)) {
            SystemHealthProto.AccountableComponent.Builder builder2 = metric.getAccountableComponent().toBuilder();
            if (builder2.getCustomName().isEmpty()) {
                builder2.setCustomName(componentName);
            } else {
                builder2.setCustomName(componentName + "::" + builder2.getCustomName());
            }
            builder.setAccountableComponent(builder2);
        }
        return builder.build();
    }

    private String getComponentName() {
        Supplier<NoPiiString> supplier = this.componentNameSupplier;
        if (supplier == null) {
            return null;
        }
        return supplier.get().toString();
    }

    public String getVersionName() {
        return this.versionName;
    }

    public Long getPrimesVersion() {
        return this.primesVersion;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private volatile Context applicationContext;
        private volatile Supplier<NoPiiString> componentNameSupplier;

        private Builder() {
        }

        public Builder setApplication(Context applicationContext) {
            this.applicationContext = applicationContext;
            return this;
        }

        public Builder setComponentNameSupplier(Supplier<NoPiiString> componentNameSupplier) {
            this.componentNameSupplier = componentNameSupplier;
            return this;
        }

        public MetricStamper build() {
            return MetricStamper.createMetricStamper(this.applicationContext, this.componentNameSupplier);
        }
    }
}
