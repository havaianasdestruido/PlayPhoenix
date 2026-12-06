package com.google.android.libraries.performance.primes.flags;

import android.content.Context;
import com.google.android.libraries.performance.primes.PrimesFlags;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.phenotype.client.PhenotypeFlag;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ServiceFlags {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class FlagWithDefault {
        private final boolean defaultValue;
        private final String flagName;

        FlagWithDefault(String flagName, boolean defaultValue) {
            this.flagName = flagName;
            this.defaultValue = defaultValue;
        }
    }

    private static Map<String, PhenotypeFlag<Boolean>> initFlags(Context context, PrimesFlags defaults) {
        PhenotypeFlag.Factory disableBypassPhenotypeForDebug = new PhenotypeFlag.Factory("primes-ph").withPhenotypePrefix("PrimesFlagsFeature__").withGservicePrefix(String.format("primes:%s:", context.getPackageName())).disableBypassPhenotypeForDebug();
        PhenotypeFlag.Factory disableBypassPhenotypeForDebug2 = new PhenotypeFlag.Factory("primes-ph").withPhenotypePrefix("PrimesFlagsFeature__").withGservicePrefix("primes:").disableBypassPhenotypeForDebug();
        FlagWithDefault[] flagWithDefaultArr = {new FlagWithDefault("enable_leak_detection", defaults.isLeakDetectionEnabled()), new FlagWithDefault("enable_leak_detection_v2", defaults.isLeakDetectionV2Enabled()), new FlagWithDefault("enable_magic_eye_log", defaults.isMagicEyeLogEnabled()), new FlagWithDefault("enable_startup_trace", defaults.isStartupTraceEnabled()), new FlagWithDefault("enable_url_auto_sanitization", defaults.isUrlAutoSanitizationEnabled()), new FlagWithDefault("enable_persist_crash_stats", defaults.isPersistCrashStatsEnabled())};
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 6; i++) {
            FlagWithDefault flagWithDefault = flagWithDefaultArr[i];
            hashMap.put(flagWithDefault.flagName, disableBypassPhenotypeForDebug.createFlag(flagWithDefault.flagName, flagWithDefault.defaultValue));
        }
        hashMap.put("disable_memory_summary_metrics", disableBypassPhenotypeForDebug2.createFlag("disable_memory_summary_metrics", false));
        PhenotypeFlag.maybeInit(context);
        return hashMap;
    }

    /* loaded from: classes.dex */
    public static final class GserviceFlagsSupplier implements Supplier<PrimesFlags> {
        private final Context context;

        public GserviceFlagsSupplier(Context context) {
            this.context = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Supplier
        public PrimesFlags get() {
            PrimesLog.i("PrimesTesting", "GserviceFlagsSupplier.get()", new Object[0]);
            return ServiceFlags.readPrimesFlags(this.context);
        }
    }

    /* loaded from: classes.dex */
    public static final class DefaultFlagsSupplier implements Supplier<PrimesFlags> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Supplier
        public PrimesFlags get() {
            PrimesLog.i("PrimesTesting", "DefaultFlagsSupplier.get()", new Object[0]);
            return PrimesFlags.newBuilder().build();
        }
    }

    public static PrimesFlags readPrimesFlags(Context context) {
        return readPrimesFlags(context, PrimesFlags.newBuilder().build());
    }

    static PrimesFlags readPrimesFlags(Context context, PrimesFlags defaults) {
        Map<String, PhenotypeFlag<Boolean>> initFlags = initFlags(context, defaults);
        return PrimesFlags.newBuilder().enableLeakDetection(initFlags.get("enable_leak_detection").get().booleanValue()).enableLeakDetectionV2(initFlags.get("enable_leak_detection_v2").get().booleanValue()).disableMemorySummary(initFlags.get("disable_memory_summary_metrics").get().booleanValue()).enableMagicEyeLog(initFlags.get("enable_magic_eye_log").get().booleanValue()).enablePersistCrashStats(initFlags.get("enable_persist_crash_stats").get().booleanValue()).enableStartupTrace(initFlags.get("enable_startup_trace").get().booleanValue()).enableUrlAutoSanitization(initFlags.get("enable_url_auto_sanitization").get().booleanValue()).build();
    }
}
