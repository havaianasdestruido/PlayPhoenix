package com.google.android.gms.internal;

@zzlz
/* loaded from: classes.dex */
public class zzeo {
    private static zzeo zzAm;
    private static final Object zzuq = new Object();
    private final zzpz zzAn = new zzpz();
    private final zzen zzAo = new zzen(new zzee(), new zzed(), new zzfm(), new zzho(), new zznt(), new zzlf(), new zzkt());

    static {
        zza(new zzeo());
    }

    protected zzeo() {
    }

    protected static void zza(zzeo zzeoVar) {
        synchronized (zzuq) {
            zzAm = zzeoVar;
        }
    }

    private static zzeo zzfc() {
        zzeo zzeoVar;
        synchronized (zzuq) {
            zzeoVar = zzAm;
        }
        return zzeoVar;
    }

    public static zzpz zzfd() {
        return zzfc().zzAn;
    }

    public static zzen zzfe() {
        return zzfc().zzAo;
    }
}
