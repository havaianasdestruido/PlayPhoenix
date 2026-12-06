package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
class zzcs implements zzz {
    private final Context mContext;
    private final String zzIp;
    private final zzb zzcwB;
    private final zza zzcwC;

    /* loaded from: classes.dex */
    public interface zza {
        void zza(zzam zzamVar);

        void zzb(zzam zzamVar);

        void zzc(zzam zzamVar);
    }

    /* loaded from: classes.dex */
    interface zzb {
        HttpURLConnection zzd(URL url) throws IOException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcs(Context context, zza zzaVar) {
        this(new zzb() { // from class: com.google.android.gms.tagmanager.zzcs.1
            @Override // com.google.android.gms.tagmanager.zzcs.zzb
            public HttpURLConnection zzd(URL url) throws IOException {
                return (HttpURLConnection) url.openConnection();
            }
        }, context, zzaVar);
    }

    zzcs(zzb zzbVar, Context context, zza zzaVar) {
        this.zzcwB = zzbVar;
        this.mContext = context.getApplicationContext();
        this.zzcwC = zzaVar;
        this.zzIp = zza("GoogleTagManager", "4.00", Build.VERSION.RELEASE, zzc(Locale.getDefault()), Build.MODEL, Build.ID);
    }

    static String zzc(Locale locale) {
        if (locale == null || locale.getLanguage() == null || locale.getLanguage().length() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(locale.getLanguage().toLowerCase());
        if (locale.getCountry() != null && locale.getCountry().length() != 0) {
            sb.append("-");
            sb.append(locale.getCountry().toLowerCase());
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.tagmanager.zzz
    public boolean zzXB() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            Log.v("...no network connectivity");
            return false;
        }
        return true;
    }

    String zza(String str, String str2, String str3, String str4, String str5, String str6) {
        return String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", str, str2, str3, str4, str5, str6);
    }

    @Override // com.google.android.gms.tagmanager.zzz
    public void zzah(List<zzam> list) {
        int min = Math.min(list.size(), 40);
        boolean z = true;
        for (int i = 0; i < min; i++) {
            zzam zzamVar = list.get(i);
            URL zzd = zzd(zzamVar);
            if (zzd == null) {
                Log.w("No destination: discarding hit.");
                this.zzcwC.zzb(zzamVar);
            } else {
                try {
                    HttpURLConnection zzd2 = this.zzcwB.zzd(zzd);
                    if (z) {
                        zzbi.zzcl(this.mContext);
                        z = false;
                    }
                    zzd2.setRequestProperty("User-Agent", this.zzIp);
                    int responseCode = zzd2.getResponseCode();
                    InputStream inputStream = zzd2.getInputStream();
                    if (responseCode != 200) {
                        StringBuilder sb = new StringBuilder(25);
                        sb.append("Bad response: ");
                        sb.append(responseCode);
                        Log.w(sb.toString());
                        this.zzcwC.zzc(zzamVar);
                    } else {
                        this.zzcwC.zza(zzamVar);
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    zzd2.disconnect();
                } catch (IOException e) {
                    String valueOf = String.valueOf(e.getClass().getSimpleName());
                    Log.w(valueOf.length() != 0 ? "Exception sending hit: ".concat(valueOf) : new String("Exception sending hit: "));
                    Log.w(e.getMessage());
                    this.zzcwC.zzc(zzamVar);
                }
            }
        }
    }

    URL zzd(zzam zzamVar) {
        try {
            return new URL(zzamVar.zzXK());
        } catch (MalformedURLException e) {
            Log.e("Error trying to parse the GTM url.");
            return null;
        }
    }
}
