package com.google.android.gms.ads.identifier;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;

import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public class zza {
    public void zzt(String str) {
        RuntimeException e = null;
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
        } catch (IOException e_caught) {
            e_caught = e_caught;
            valueOf = String.valueOf(e_caught.getMessage());
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(valueOf).length());
            str2 = "Error while pinging URL: ";
            exc = e_caught;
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
            valueOf = String.valueOf(e3.getMessage());
            sb = new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(valueOf).length());
            str2 = "Error while pinging URL: ";
            exc = e3;
            sb.append(str2);
            sb.append(str);
            sb.append(". ");
            sb.append(valueOf);
            Log.w("HttpUrlPinger", sb.toString(), exc);
        }
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzc extends ExtendableMessageNano<zzc> {
        public zzc clear() {
            return this;
        }

        @Override
        public zzc mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
