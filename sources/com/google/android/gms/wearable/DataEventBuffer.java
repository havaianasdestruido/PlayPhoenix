package com.google.android.gms.wearable;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.zzf;
import com.google.android.gms.wearable.internal.zzaj;

/* loaded from: classes.dex */
public class DataEventBuffer extends zzf<DataEvent> implements Result {
    private final Status zzaiT;

    public DataEventBuffer(DataHolder dataHolder) {
        super(dataHolder);
        this.zzaiT = new Status(dataHolder.getStatusCode());
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.zzaiT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.data.zzf
    /* renamed from: zzT */
    public DataEvent zzz(int i, int i2) {
        return new zzaj(this.zzaML, i, i2);
    }

    @Override // com.google.android.gms.common.data.zzf
    protected String zzzg() {
        return "path";
    }
}
