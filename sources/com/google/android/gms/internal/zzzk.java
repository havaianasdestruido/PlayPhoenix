package com.google.android.gms.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class zzzk {
    private static final ExecutorService zzaNP = Executors.newFixedThreadPool(2, new zzabw("GAC_Executor"));

    public static ExecutorService zzyh() {
        return zzaNP;
    }
}
