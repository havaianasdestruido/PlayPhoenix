package com.google.android.gms.common.util;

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
        BufferedReader bufferedReader;
        StrictMode.ThreadPolicy allowThreadDiskReads;
        BufferedReader bufferedReader2 = null;
        r0 = null;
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
            th = th2;
            bufferedReader2 = bufferedReader;
            IOUtils.closeQuietly(bufferedReader2);
            throw th;
        }
        IOUtils.closeQuietly(bufferedReader);
        return str;
    }
}
