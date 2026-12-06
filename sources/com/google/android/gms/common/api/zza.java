package com.google.android.gms.common.api;

/* loaded from: classes.dex */
public class zza extends Exception {
    protected final Status zzaiT;

    public zza(Status status) {
        super(status.getStatusMessage());
        this.zzaiT = status;
    }
}
