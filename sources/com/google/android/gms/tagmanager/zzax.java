package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzax extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.INSTALL_REFERRER.toString();
    private static final String zzcsU = com.google.android.gms.internal.zzai.COMPONENT.toString();
    private final Context zzqm;

    public zzax(Context context) {
        super(ID, new String[0]);
        this.zzqm = context;
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        String installReferrer = InstallReferrerUtil.getInstallReferrer(this.zzqm, map.get(zzcsU) != null ? zzcw.zze(map.get(zzcsU)) : null);
        return installReferrer != null ? zzcw.zzab(installReferrer) : zzcw.zzYM();
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
