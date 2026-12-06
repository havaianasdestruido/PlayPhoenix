package com.google.android.gms.tagmanager;

/* loaded from: classes.dex */
interface zzbe<T> {

    /* loaded from: classes.dex */
    public enum zza {
        NOT_AVAILABLE,
        IO_ERROR,
        SERVER_ERROR,
        SERVER_UNAVAILABLE_ERROR
    }

    void onSuccess(T t);

    void zza(zza zzaVar);
}
