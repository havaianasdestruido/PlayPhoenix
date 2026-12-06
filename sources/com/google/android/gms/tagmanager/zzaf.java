package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzaf extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.EVENT.toString();
    private final zzcl zzctd;

    public zzaf(zzcl zzclVar) {
        super(ID, new String[0]);
        this.zzctd = zzclVar;
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        String zzYj = this.zzctd.zzYj();
        return zzYj == null ? zzcw.zzYM() : zzcw.zzab(zzYj);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return false;
    }
}
