package com.google.android.gms.internal;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;

/* loaded from: classes.dex */
public class zzxg {
    private static boolean zzaHk = false;
    protected final String mTag;
    private final boolean zzaHl;
    private boolean zzaHm;
    private boolean zzaHn;
    private String zzaHo;

    public zzxg(String str) {
        this(str, false);
    }

    public zzxg(String str, boolean z) {
        com.google.android.gms.common.internal.zzac.zzi(str, "The log tag cannot be null or empty.");
        this.mTag = str;
        this.zzaHl = str.length() <= 23;
        this.zzaHm = z;
        this.zzaHn = false;
    }

    public void zza(String str, Object... objArr) {
    }

    public void zzb(String str, Object... objArr) {
        if (zzws()) {
            Log.d(this.mTag, zzg(str, objArr));
        }
    }

    public void zzb(Throwable th, String str, Object... objArr) {
        if (zzws()) {
            Log.d(this.mTag, zzg(str, objArr), th);
        }
    }

    public void zzcA(String str) {
        this.zzaHo = TextUtils.isEmpty(str) ? null : String.format("[%s] ", str);
    }

    public void zze(String str, Object... objArr) {
        Log.i(this.mTag, zzg(str, objArr));
    }

    public void zzf(String str, Object... objArr) {
        Log.w(this.mTag, zzg(str, objArr));
    }

    protected String zzg(String str, Object... objArr) {
        if (objArr.length != 0) {
            str = String.format(Locale.ROOT, str, objArr);
        }
        if (TextUtils.isEmpty(this.zzaHo)) {
            return str;
        }
        String valueOf = String.valueOf(this.zzaHo);
        String valueOf2 = String.valueOf(str);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public boolean zzws() {
        return this.zzaHm || (this.zzaHl && Log.isLoggable(this.mTag, 3));
    }
}
