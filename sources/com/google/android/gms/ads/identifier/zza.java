package com.google.android.gms.ads.identifier;

import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public class zza {
    public void zzt(String str) {
        String valueOf;
        StringBuilder sb;
        String str2;
        Exception exc;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 65);
                    sb2.append("Received non-success response code ");
                    sb2.append(responseCode);
                    sb2.append(" from pinging URL: ");
                    sb2.append(str);
                    Log.w("HttpUrlPinger", sb2.toString());
                }
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (IOException e) {
            e = e;
            valueOf = String.valueOf(e.getMessage());
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(valueOf).length());
            str2 = "Error while pinging URL: ";
            exc = e;
            sb.append(str2);
            sb.append(str);
            sb.append(". ");
            sb.append(valueOf);
            Log.w("HttpUrlPinger", sb.toString(), exc);
        } catch (IndexOutOfBoundsException e2) {
            valueOf = String.valueOf(e2.getMessage());
            sb = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(valueOf).length());
            str2 = "Error while parsing ping URL: ";
            exc = e2;
            sb.append(str2);
            sb.append(str);
            sb.append(". ");
            sb.append(valueOf);
            Log.w("HttpUrlPinger", sb.toString(), exc);
        } catch (RuntimeException e3) {
            e = e3;
            valueOf = String.valueOf(e.getMessage());
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(valueOf).length());
            str2 = "Error while pinging URL: ";
            exc = e;
            sb.append(str2);
            sb.append(str);
            sb.append(". ");
            sb.append(valueOf);
            Log.w("HttpUrlPinger", sb.toString(), exc);
        }
    }
}
