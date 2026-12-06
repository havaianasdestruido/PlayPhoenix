package com.google.android.gms.ads.internal.config;

import android.content.SharedPreferences;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public abstract class Flag<T> {
    private final int zzBo;
    private final String zzBp;
    private final T zzBq;

    private Flag(int i, String str, T t) {
        this.zzBo = i;
        this.zzBp = str;
        this.zzBq = t;
        zzw.zzdi().zza(this);
    }

    public static Flag<String> zza(int i, String str) {
        Flag<String> zza = zza(i, str, (String) null);
        zzw.zzdi().zzb(zza);
        return zza;
    }

    public static Flag<Float> zza(int i, String str, float f) {
        return new Flag<Float>(i, str, Float.valueOf(f)) { // from class: com.google.android.gms.ads.internal.config.Flag.4
            @Override // com.google.android.gms.ads.internal.config.Flag
            /* renamed from: zze */
            public Float zza(SharedPreferences sharedPreferences) {
                return Float.valueOf(sharedPreferences.getFloat(getKey(), getDefault().floatValue()));
            }
        };
    }

    public static Flag<Integer> zza(int i, String str, int i2) {
        return new Flag<Integer>(i, str, Integer.valueOf(i2)) { // from class: com.google.android.gms.ads.internal.config.Flag.2
            @Override // com.google.android.gms.ads.internal.config.Flag
            /* renamed from: zzc */
            public Integer zza(SharedPreferences sharedPreferences) {
                return Integer.valueOf(sharedPreferences.getInt(getKey(), getDefault().intValue()));
            }
        };
    }

    public static Flag<Long> zza(int i, String str, long j) {
        return new Flag<Long>(i, str, Long.valueOf(j)) { // from class: com.google.android.gms.ads.internal.config.Flag.3
            @Override // com.google.android.gms.ads.internal.config.Flag
            /* renamed from: zzd */
            public Long zza(SharedPreferences sharedPreferences) {
                return Long.valueOf(sharedPreferences.getLong(getKey(), getDefault().longValue()));
            }
        };
    }

    public static Flag<Boolean> zza(int i, String str, Boolean bool) {
        return new Flag<Boolean>(i, str, bool) { // from class: com.google.android.gms.ads.internal.config.Flag.1
            @Override // com.google.android.gms.ads.internal.config.Flag
            /* renamed from: zzb */
            public Boolean zza(SharedPreferences sharedPreferences) {
                return Boolean.valueOf(sharedPreferences.getBoolean(getKey(), getDefault().booleanValue()));
            }
        };
    }

    public static Flag<String> zza(int i, String str, String str2) {
        return new Flag<String>(i, str, str2) { // from class: com.google.android.gms.ads.internal.config.Flag.5
            @Override // com.google.android.gms.ads.internal.config.Flag
            /* renamed from: zzf */
            public String zza(SharedPreferences sharedPreferences) {
                return sharedPreferences.getString(getKey(), getDefault());
            }
        };
    }

    public static Flag<String> zzb(int i, String str) {
        Flag<String> zza = zza(i, str, (String) null);
        zzw.zzdi().zzc(zza);
        return zza;
    }

    public T get() {
        return (T) zzw.zzdj().zzd(this);
    }

    public T getDefault() {
        return this.zzBq;
    }

    public String getKey() {
        return this.zzBp;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract T zza(SharedPreferences sharedPreferences);
}
