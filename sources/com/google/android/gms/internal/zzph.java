package com.google.android.gms.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Future;

@zzlz
/* loaded from: classes.dex */
public final class zzph {

    /* loaded from: classes.dex */
    private static abstract class zza extends zzpe {
        private zza() {
        }

        @Override // com.google.android.gms.internal.zzpe
        public void onStop() {
        }
    }

    /* loaded from: classes.dex */
    public interface zzb {
        void zzi(Bundle bundle);
    }

    public static Future zza(final Context context, final int i) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putInt("request_in_session_count", i);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zza(final Context context, final long j) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putLong("app_last_background_time_ms", j);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zza(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putBoolean("use_https", zzn.getBoolean("use_https", true));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zza(final Context context, final String str, final long j) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putString("app_settings_json", str);
                edit.putLong("app_settings_last_update_ms", j);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zzb(final Context context, final long j) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putLong("first_ad_req_time_ms", j);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zzb(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putInt("webview_cache_version", zzn.getInt("webview_cache_version", 0));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zzc(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.16
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putBoolean("content_url_opted_out", zzn.getBoolean("content_url_opted_out", true));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zzc(final Context context, final boolean z) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putBoolean("use_https", z);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zzd(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.18
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putString("content_url_hashes", zzn.getString("content_url_hashes", ""));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zze(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putBoolean("auto_collect_location", zzn.getBoolean("auto_collect_location", false));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zze(final Context context, final boolean z) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.15
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putBoolean("content_url_opted_out", z);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zzf(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putString("app_settings_json", zzn.getString("app_settings_json", ""));
                bundle.putLong("app_settings_last_update_ms", zzn.getLong("app_settings_last_update_ms", 0L));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zzf(final Context context, final boolean z) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putBoolean("auto_collect_location", z);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zzg(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putLong("app_last_background_time_ms", zzn.getLong("app_last_background_time_ms", 0L));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zzh(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putInt("request_in_session_count", zzn.getInt("request_in_session_count", -1));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static Future zzi(final Context context, final zzb zzbVar) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.13
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences zzn = zzph.zzn(context);
                Bundle bundle = new Bundle();
                bundle.putLong("first_ad_req_time_ms", zzn.getLong("first_ad_req_time_ms", 0L));
                zzb zzbVar2 = zzbVar;
                if (zzbVar2 != null) {
                    zzbVar2.zzi(bundle);
                }
            }
        }.zziV();
    }

    public static SharedPreferences zzn(Context context) {
        return context.getSharedPreferences("admob", 0);
    }

    public static Future zzp(final Context context, final String str) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.17
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putString("content_url_hashes", str);
                edit.apply();
            }
        }.zziV();
    }

    public static Future zzq(final Context context, final String str) {
        return (Future) new zza() { // from class: com.google.android.gms.internal.zzph.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.android.gms.internal.zzpe
            public void zzcz() {
                SharedPreferences.Editor edit = zzph.zzn(context).edit();
                edit.putString("content_vertical_hashes", str);
                edit.apply();
            }
        }.zziV();
    }

    public static void zzr(Context context, String str) {
        SharedPreferences zzn = zzn(context);
        Set<String> stringSet = zzn.getStringSet("never_pool_slots", Collections.emptySet());
        if (stringSet.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(stringSet);
        hashSet.add(str);
        SharedPreferences.Editor edit = zzn.edit();
        edit.putStringSet("never_pool_slots", hashSet);
        edit.apply();
    }

    public static void zzs(Context context, String str) {
        SharedPreferences zzn = zzn(context);
        Set<String> stringSet = zzn.getStringSet("never_pool_slots", Collections.emptySet());
        if (stringSet.contains(str)) {
            HashSet hashSet = new HashSet(stringSet);
            hashSet.remove(str);
            SharedPreferences.Editor edit = zzn.edit();
            edit.putStringSet("never_pool_slots", hashSet);
            edit.apply();
        }
    }

    public static boolean zzt(Context context, String str) {
        return zzn(context).getStringSet("never_pool_slots", Collections.emptySet()).contains(str);
    }
}
