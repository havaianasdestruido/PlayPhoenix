package com.google.android.gms.awareness.fence;

import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.internal.zzada;

/* loaded from: classes.dex */
public abstract class AwarenessFence extends zza {
    public static AwarenessFence inflate(byte[] bArr) {
        return new zzada(bArr);
    }
}
