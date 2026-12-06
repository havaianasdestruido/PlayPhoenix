package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzc extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.ADVERTISING_TRACKING_ENABLED.toString();
    private final zza zzcsT;

    public zzc(Context context) {
        this(zza.zzcb(context));
    }

    zzc(zza zzaVar) {
        super(ID, new String[0]);
        this.zzcsT = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        return zzcw.zzab(Boolean.valueOf(!this.zzcsT.isLimitAdTrackingEnabled()));
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return false;
    }
}
