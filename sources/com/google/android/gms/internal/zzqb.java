package com.google.android.gms.internal;

import com.google.android.gms.internal.zzpz;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

@zzlz
/* loaded from: classes.dex */
public class zzqb implements zzpz.zza {
    private final String zzIp;

    public zzqb() {
        this(null);
    }

    public zzqb(String str) {
        this.zzIp = str;
    }

    @Override // com.google.android.gms.internal.zzpz.zza
    public void zzt(String str) {
        String valueOf;
        StringBuilder sb;
        String sb2;
        try {
            String valueOf2 = String.valueOf(str);
            zzqa.d(valueOf2.length() != 0 ? "Pinging URL: ".concat(valueOf2) : new String("Pinging URL: "));
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                zzeo.zzfd().zza(true, httpURLConnection, this.zzIp);
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 65);
                    sb3.append("Received non-success response code ");
                    sb3.append(responseCode);
                    sb3.append(" from pinging URL: ");
                    sb3.append(str);
                    zzqa.w(sb3.toString());
                }
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (IOException e) {
            valueOf = String.valueOf(e.getMessage());
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(valueOf).length());
            sb.append("Error while pinging URL: ");
            sb.append(str);
            sb.append(". ");
            sb.append(valueOf);
            sb2 = sb.toString();
            zzqa.w(sb2);
        } catch (IndexOutOfBoundsException e2) {
            String valueOf3 = String.valueOf(e2.getMessage());
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(valueOf3).length());
            sb4.append("Error while parsing ping URL: ");
            sb4.append(str);
            sb4.append(". ");
            sb4.append(valueOf3);
            sb2 = sb4.toString();
            zzqa.w(sb2);
        } catch (RuntimeException e3) {
            valueOf = String.valueOf(e3.getMessage());
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(valueOf).length());
            sb.append("Error while pinging URL: ");
            sb.append(str);
            sb.append(". ");
            sb.append(valueOf);
            sb2 = sb.toString();
            zzqa.w(sb2);
        }
    }
}
