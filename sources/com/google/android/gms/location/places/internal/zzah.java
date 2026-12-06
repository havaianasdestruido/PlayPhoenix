package com.google.android.gms.location.places.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzc;

/* loaded from: classes.dex */
public abstract class zzah extends zzc {
    public zzah(DataHolder dataHolder, int i) {
        super(dataHolder, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String zzW(String str, String str2) {
        return (!hasColumn(str) || zzcR(str)) ? str2 : getString(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int zzz(String str, int i) {
        return (!hasColumn(str) || zzcR(str)) ? i : getInteger(str);
    }
}
