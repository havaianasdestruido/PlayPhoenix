package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.music.cloudclient.TrackJson;
import java.util.concurrent.atomic.AtomicBoolean;

@zzlz
/* loaded from: classes.dex */
public class zzor {
    private final Object zzVE = new Object();
    private String zzVF = null;
    final AtomicBoolean zzVG = new AtomicBoolean(false);

    private Object zza(Class cls, Context context) {
        try {
            return cls.getDeclaredMethod("getInstance", Context.class).invoke(null, context);
        } catch (Exception e) {
            zza(e, "getInstance");
            return null;
        }
    }

    private Object zza(String str, Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
            return loadClass.getDeclaredMethod(str, new Class[0]).invoke(zza(loadClass, context), new Object[0]);
        } catch (Exception e) {
            zza(e, str);
            return null;
        }
    }

    private void zza(Context context, String str, Bundle bundle) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
            loadClass.getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class).invoke(zza(loadClass, context), "am", str, bundle);
        } catch (Exception e) {
            zza(e, "logEventInternal");
        }
    }

    private void zza(Exception exc, String str) {
        if (this.zzVG.get()) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 190);
        sb.append("Invoke Scion method ");
        sb.append(str);
        sb.append(" error, the Google Mobile Ads SDK will not integrate with Scion. Admob/Scion integration requires the latest Scion SDK jar, but Scion SDK is either missing or out of date");
        zzpf.e(sb.toString(), exc);
        com.google.android.gms.ads.internal.zzw.zzdb().zza(exc, "ScionApiAdapter.logInvokeScionApiError");
        this.zzVG.set(true);
    }

    private void zzb(Context context, String str, String str2) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
            loadClass.getDeclaredMethod(str2, String.class).invoke(zza(loadClass, context), str);
        } catch (Exception e) {
            zza(e, str2);
        }
    }

    private Bundle zzj(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("_aeid", str);
        return bundle;
    }

    public String zzC(Context context) {
        if (zzjW()) {
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement");
                return (String) loadClass.getDeclaredMethod("getCurrentScreenName", new Class[0]).invoke(zza(loadClass, context), new Object[0]);
            } catch (Exception e) {
                zza(e, "getCurrentScreenName");
                return null;
            }
        }
        return null;
    }

    public String zzD(Context context) {
        if (zzjW()) {
            synchronized (this.zzVE) {
                if (this.zzVF != null) {
                    return this.zzVF;
                }
                String str = (String) zza("getGmpAppId", context);
                this.zzVF = str;
                return str;
            }
        }
        return null;
    }

    public String zzE(Context context) {
        if (zzjW()) {
            return (String) zza("getAppInstanceId", context);
        }
        return null;
    }

    public String zzF(Context context) {
        Object zza;
        if (zzjW() && (zza = zza("generateEventId", context)) != null) {
            return zza.toString();
        }
        return null;
    }

    public void zza(Context context, String str, String str2) {
        if (zzjW() && (context instanceof Activity)) {
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
                sb.append(str);
                sb.append("_");
                sb.append(str2);
                str = sb.toString();
            }
            try {
                Class<?> loadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                loadClass.getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class).invoke(loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, context), (Activity) context, str, context.getPackageName());
            } catch (Exception e) {
                zza(e, "setCurrentScreen");
            }
        }
    }

    public void zzd(Context context, String str) {
        if (zzjW()) {
            zzb(context, str, "beginAdUnitExposure");
        }
    }

    public void zze(Context context, String str) {
        if (zzjW()) {
            zzb(context, str, "endAdUnitExposure");
        }
    }

    public void zzf(Context context, String str) {
        if (zzjW()) {
            Bundle zzj = zzj(context, str);
            zzj.putString("_r", TrackJson.MEDIA_TYPE_TRACK);
            zza(context, "_ac", zzj);
        }
    }

    public void zzg(Context context, String str) {
        if (zzjW()) {
            zza(context, "_ai", zzj(context, str));
        }
    }

    public void zzh(Context context, String str) {
        if (zzjW()) {
            zza(context, "_aq", zzj(context, str));
        }
    }

    public void zzi(Context context, String str) {
        if (zzjW()) {
            zza(context, "_aa", zzj(context, str));
        }
    }

    public boolean zzjW() {
        return Flags.zzCQ.get().booleanValue() && !this.zzVG.get();
    }

    public boolean zzjX() {
        return Flags.zzCR.get().booleanValue() && zzjW();
    }

    public boolean zzjY() {
        return Flags.zzCS.get().booleanValue() && zzjW();
    }

    public boolean zzjZ() {
        return Flags.zzCT.get().booleanValue() && zzjW();
    }

    public boolean zzka() {
        return Flags.zzCW.get().booleanValue() && zzjW();
    }
}
