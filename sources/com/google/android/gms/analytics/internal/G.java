package com.google.android.gms.analytics.internal;

import android.support.v4.app.FragmentTransaction;
import com.google.android.gms.internal.zzaav;

/* loaded from: classes.dex */
public final class G {
    public static Value<Boolean> serviceEnabled = Value.zzf("analytics.service_enabled", false);
    public static Value<Boolean> serviceClientEnabled = Value.zzf("analytics.service_client_enabled", true);
    public static Value<String> loggingTag = Value.zzd("analytics.log_tag", "GAv4", "GAv4-SVC");
    public static Value<Long> maxTokens = Value.zzb("analytics.max_tokens", 60);
    public static Value<Float> tokensPerSec = Value.zza("analytics.tokens_per_sec", 0.5f);
    public static Value<Integer> maxStoredHits = Value.zza("analytics.max_stored_hits", 2000, 20000);
    public static Value<Integer> maxStoredHitsPerApp = Value.zze("analytics.max_stored_hits_per_app", 2000);
    public static Value<Integer> maxStoredPropertiesPerApp = Value.zze("analytics.max_stored_properties_per_app", 100);
    public static Value<Long> localDispatchIntervalMillis = Value.zza("analytics.local_dispatch_millis", 1800000L, 120000L);
    public static Value<Long> initialLocalDispatchMillis = Value.zza("analytics.initial_local_dispatch_millis", 5000L, 5000L);
    public static Value<Long> minLocalDispatchMillis = Value.zzb("analytics.min_local_dispatch_millis", 120000);
    public static Value<Long> maxLocalDispatchMillis = Value.zzb("analytics.max_local_dispatch_millis", 7200000);
    public static Value<Long> dispatchAlarmMillis = Value.zzb("analytics.dispatch_alarm_millis", 7200000);
    public static Value<Long> maxDispatchAlarmMillis = Value.zzb("analytics.max_dispatch_alarm_millis", 32400000);
    public static Value<Integer> maxHitsPerDispatch = Value.zze("analytics.max_hits_per_dispatch", 20);
    public static Value<Integer> maxHitsPerBatch = Value.zze("analytics.max_hits_per_batch", 20);
    public static Value<String> insecureHost = Value.zzr("analytics.insecure_host", "http://www.google-analytics.com");
    public static Value<String> secureHost = Value.zzr("analytics.secure_host", "https://ssl.google-analytics.com");
    public static Value<String> simplePath = Value.zzr("analytics.simple_endpoint", "/collect");
    public static Value<String> batchingPath = Value.zzr("analytics.batching_endpoint", "/batch");
    public static Value<Integer> maxGetLength = Value.zze("analytics.max_get_length", 2036);
    public static Value<String> batchingStrategyK = Value.zzd("analytics.batching_strategy.k", zzm.BATCH_BY_COUNT.name(), zzm.BATCH_BY_COUNT.name());
    public static Value<String> compressionStrategyK = Value.zzr("analytics.compression_strategy.k", zzp.GZIP.name());
    public static Value<Integer> maxHitsPerRequestK = Value.zze("analytics.max_hits_per_request.k", 20);
    public static Value<Integer> maxHitLengthK = Value.zze("analytics.max_hit_length.k", FragmentTransaction.TRANSIT_EXIT_MASK);
    public static Value<Integer> maxPostLengthK = Value.zze("analytics.max_post_length.k", FragmentTransaction.TRANSIT_EXIT_MASK);
    public static Value<Integer> maxBatchPostLength = Value.zze("analytics.max_batch_post_length", FragmentTransaction.TRANSIT_EXIT_MASK);
    public static Value<String> fallbackResponsesK = Value.zzr("analytics.fallback_responses.k", "404,502");
    public static Value<Integer> batchRetryIntervalK = Value.zze("analytics.batch_retry_interval.seconds.k", 3600);
    public static Value<Long> serviceMonitorInterval = Value.zzb("analytics.service_monitor_interval", 86400000);
    public static Value<Integer> httpConnectionConnectTimeoutMillis = Value.zze("analytics.http_connection.connect_timeout_millis", 60000);
    public static Value<Integer> httpConnectionReadTimeoutMillis = Value.zze("analytics.http_connection.read_timeout_millis", 61000);
    public static Value<Long> campaignsTimeLimitMillis = Value.zzb("analytics.campaigns.time_limit", 86400000);
    public static Value<String> firstPartyExperimentId = Value.zzr("analytics.first_party_experiment_id", "");
    public static Value<Integer> firstPartyExperimentVariant = Value.zze("analytics.first_party_experiment_variant", 0);
    public static Value<Boolean> disableBroadcastReceiver = Value.zzf("analytics.test.disable_receiver", false);
    public static Value<Long> serviceIdleDisconnectMillis = Value.zza("analytics.service_client.idle_disconnect_millis", 10000L, 10000L);
    public static Value<Long> serviceConnectTimeoutMillis = Value.zzb("analytics.service_client.connect_timeout_millis", 5000);
    public static Value<Long> serviceSecondConnectDelayMillis = Value.zzb("analytics.service_client.second_connect_delay_millis", 5000);
    public static Value<Long> serviceUnexpectedReconnectMillis = Value.zzb("analytics.service_client.unexpected_reconnect_millis", 60000);
    public static Value<Long> serviceReconnectThrottleMillis = Value.zzb("analytics.service_client.reconnect_throttle_millis", 1800000);
    public static Value<Long> monitoringSamplePeriodMillis = Value.zzb("analytics.monitoring.sample_period_millis", 86400000);
    public static Value<Long> initializationWarningThreshold = Value.zzb("analytics.initialization_warning_threshold", 5000);

    /* loaded from: classes.dex */
    public static final class Value<V> {
        private final V zzaeS;
        private final zzaav<V> zzaeT;
        private V zzaeU;

        private Value(zzaav<V> zzaavVar, V v) {
            com.google.android.gms.common.internal.zzac.zzC(zzaavVar);
            this.zzaeT = zzaavVar;
            this.zzaeS = v;
        }

        static Value<Float> zza(String str, float f) {
            return zza(str, f, f);
        }

        static Value<Float> zza(String str, float f, float f2) {
            return new Value<>(zzaav.zza(str, Float.valueOf(f2)), Float.valueOf(f));
        }

        static Value<Integer> zza(String str, int i, int i2) {
            return new Value<>(zzaav.zza(str, Integer.valueOf(i2)), Integer.valueOf(i));
        }

        static Value<Long> zza(String str, long j, long j2) {
            return new Value<>(zzaav.zza(str, Long.valueOf(j2)), Long.valueOf(j));
        }

        static Value<Boolean> zza(String str, boolean z, boolean z2) {
            return new Value<>(zzaav.zzk(str, z2), Boolean.valueOf(z));
        }

        static Value<Long> zzb(String str, long j) {
            return zza(str, j, j);
        }

        static Value<String> zzd(String str, String str2, String str3) {
            return new Value<>(zzaav.zzI(str, str3), str2);
        }

        static Value<Integer> zze(String str, int i) {
            return zza(str, i, i);
        }

        static Value<Boolean> zzf(String str, boolean z) {
            return zza(str, z, z);
        }

        static Value<String> zzr(String str, String str2) {
            return zzd(str, str2, str2);
        }

        public V get() {
            V v = this.zzaeU;
            return v != null ? v : this.zzaeS;
        }
    }
}
