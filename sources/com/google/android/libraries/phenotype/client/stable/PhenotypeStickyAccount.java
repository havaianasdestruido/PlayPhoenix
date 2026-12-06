package com.google.android.libraries.phenotype.client.stable;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.libraries.phenotype.client.SafeHashMap;

/* loaded from: classes.dex */
public final class PhenotypeStickyAccount {
    private static final SafeHashMap<String, Object> listenersByPackage = SafeHashMap.newSafeHashMap();

    public static String getAccount(Context context, String str) {
        return getPreferences(context).getString(str, "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SharedPreferences getPreferences(Context context) {
        return context.getSharedPreferences("PhenotypeStickyAccount", 0);
    }
}
