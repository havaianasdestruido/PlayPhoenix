package com.google.android.gms.awareness.fence;

import android.content.Intent;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.internal.zzade;

/* loaded from: classes.dex */
public abstract class FenceState extends zza {
    public static FenceState extract(Intent intent) {
        return zzade.extract(intent);
    }

    public static int zzW(boolean z) {
        return z ? 2 : 1;
    }

    public abstract int getCurrentState();

    public abstract String getFenceKey();
}
