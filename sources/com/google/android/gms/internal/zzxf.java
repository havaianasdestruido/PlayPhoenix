package com.google.android.gms.internal;

import com.google.android.gms.common.api.Api;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;

/* loaded from: classes.dex */
public final class zzxf {
    public static final Api.zzf<zzwx> zzaHe = new Api.zzf<>();
    public static final Api.zzf<Api.zze> zzaHf = new Api.zzf<>();
    public static final Api.zzf<Api.zze> zzaHg = new Api.zzf<>();
    public static final Api.zzf<Api.zze> zzaHh = new Api.zzf<>();
    public static final Charset zzaHi;
    public static final String zzaHj;

    static {
        Charset charset;
        try {
            charset = Charset.forName("UTF-8");
        } catch (IllegalCharsetNameException | UnsupportedCharsetException e) {
            charset = null;
        }
        zzaHi = charset;
        zzaHj = zzwy.zzcw("com.google.cast.multizone");
    }
}
