package com.google.android.libraries.phenotype.client.stable;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.phenotype.client.SafeHashMap;
import com.google.common.base.Pair;

/* loaded from: classes.dex */
public final class PhenotypeUpdateBroadcastReceiver extends BroadcastReceiver {
    private static final Object LOCK = new Object();
    static final SafeHashMap<Pair<String, String>, Object> packageAndAccountCallbacks = SafeHashMap.newSafeHashMap();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        throw null;
    }
}
