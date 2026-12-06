package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

@zzlz
/* loaded from: classes.dex */
public class zzpg extends Handler {
    public zzpg(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "AdMobHandler.handleMessage");
        }
    }
}
