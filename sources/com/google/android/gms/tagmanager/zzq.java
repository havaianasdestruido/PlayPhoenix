package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzq extends StringPredicate {
    private static final String ID = com.google.android.gms.internal.zzah.CONTAINS.toString();

    public zzq() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.StringPredicate
    protected boolean evaluateString(String str, String str2, Map<String, zzak.zza> map) {
        return str.contains(str2);
    }
}
