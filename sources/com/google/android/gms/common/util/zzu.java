package com.google.android.gms.common.util;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;

import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes.dex */
public class zzu {
    private static String zzaVb = null;
    private static final int zzaVc = Process.myPid();

    public static String zzBd() {
        if (zzaVb == null) {
            zzaVb = zzgx(zzaVc);
        }
        return zzaVb;
    }

    static String zzgx(int i) {
        BufferedReader bufferedReader = null;
        StrictMode.ThreadPolicy allowThreadDiskReads = null;
        BufferedReader bufferedReader2 = null;
        String str = null;
        if (i <= 0) {
            return null;
        }
        try {
            allowThreadDiskReads = StrictMode.allowThreadDiskReads();
            StringBuilder sb = new StringBuilder(25);
            sb.append("/proc/");
            sb.append(i);
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new FileReader(sb.toString()));
        } catch (IOException e) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            str = bufferedReader.readLine().trim();
        } catch (IOException e2) {
        } catch (Throwable th2) {
            bufferedReader2 = bufferedReader;
            IOUtils.closeQuietly(bufferedReader2);
            throw th2;
        }
        IOUtils.closeQuietly(bufferedReader);
        return str;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzb extends ExtendableMessageNano<zzb> {
        public zzb clear() {
            return this;
        }

        @Override
        public zzb mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
