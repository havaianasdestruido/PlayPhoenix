package com.google.android.gms.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import java.util.concurrent.Callable;

@zzlz
/* loaded from: classes.dex */
public class zzpx {
    private static zzpx zzYp = null;
    String zzIp;

    private zzpx() {
    }

    public static zzpx zzli() {
        if (zzYp == null) {
            zzYp = new zzpx();
        }
        return zzYp;
    }

    public void zzaa(final Context context) {
        if (TextUtils.isEmpty(this.zzIp)) {
            final Context remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
            this.zzIp = (String) zzpw.zzb(new Callable<String>(this) { // from class: com.google.android.gms.internal.zzpx.1
                @Override // java.util.concurrent.Callable
                /* renamed from: zzcj */
                public String call() {
                    SharedPreferences sharedPreferences;
                    boolean z = true;
                    if (remoteContext != null) {
                        zzpf.v("Attempting to read user agent from Google Play Services.");
                        sharedPreferences = remoteContext.getSharedPreferences("admob_user_agent", 1);
                        z = false;
                    } else {
                        zzpf.v("Attempting to read user agent from local cache.");
                        sharedPreferences = context.getSharedPreferences("admob_user_agent", 0);
                    }
                    String string = sharedPreferences.getString("user_agent", "");
                    if (TextUtils.isEmpty(string)) {
                        zzpf.v("Reading user agent from WebSettings");
                        string = WebSettings.getDefaultUserAgent(context);
                        if (z) {
                            context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", string).apply();
                            zzpf.v("Persisting user agent.");
                        }
                    }
                    return string;
                }
            });
        }
    }

    public void zzab(Context context) {
        zzpf.v("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        if (!defaultUserAgent.equals(this.zzIp)) {
            if (GooglePlayServicesUtilLight.getRemoteContext(context) == null) {
                context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context)).apply();
            }
            this.zzIp = defaultUserAgent;
        }
        zzpf.v("User agent is updated.");
    }

    public String zzac(Context context) {
        zzaa(context);
        return this.zzIp;
    }
}
