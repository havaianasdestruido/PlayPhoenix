package com.google.android.gms.internal;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class zzbpj {
    public static final Integer zzcBL = 0;
    public static final Integer zzcBM = 1;
    private final Context mContext;
    private final ExecutorService zzbOA;

    public zzbpj(Context context) {
        this(context, Executors.newSingleThreadExecutor());
    }

    zzbpj(Context context, ExecutorService executorService) {
        this.mContext = context;
        this.zzbOA = executorService;
    }
}
