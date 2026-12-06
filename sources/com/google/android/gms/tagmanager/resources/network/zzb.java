package com.google.android.gms.tagmanager.resources.network;

import com.google.android.gms.tagmanager.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
class zzb implements zzc {
    private InputStream zzcAA = null;
    private HttpURLConnection zzcAz;

    private InputStream zze(HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode == 200) {
            return httpURLConnection.getInputStream();
        }
        StringBuilder sb = new StringBuilder(25);
        sb.append("Bad response: ");
        sb.append(responseCode);
        String sb2 = sb.toString();
        if (responseCode != 404) {
            if (responseCode == 503) {
                throw new ServerUnavailableException(sb2);
            }
            throw new IOException(sb2);
        }
        throw new FileNotFoundException(sb2);
    }

    private void zzf(HttpURLConnection httpURLConnection) {
        try {
            if (this.zzcAA != null) {
                this.zzcAA.close();
            }
        } catch (IOException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.e(valueOf.length() != 0 ? "HttpUrlConnectionNetworkClient: Error when closing http input stream: ".concat(valueOf) : new String("HttpUrlConnectionNetworkClient: Error when closing http input stream: "), e);
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.google.android.gms.tagmanager.resources.network.zzc
    public void close() {
        zzf(this.zzcAz);
    }

    @Override // com.google.android.gms.tagmanager.resources.network.zzc
    public InputStream zzkB(String str) throws IOException {
        HttpURLConnection zzkC = zzkC(str);
        this.zzcAz = zzkC;
        InputStream zze = zze(zzkC);
        this.zzcAA = zze;
        return zze;
    }

    HttpURLConnection zzkC(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setConnectTimeout(20000);
        return httpURLConnection;
    }
}
