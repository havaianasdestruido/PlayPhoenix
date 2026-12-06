package com.google.android.libraries.phenotype.client;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes.dex */
public final class HermeticFileOverrides {
    private final Map<String, Map<String, String>> map;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HermeticFileOverrides(Map<String, Map<String, String>> map) {
        this.map = map;
    }

    public String get(Uri providerUri, String sharedPrefsName, String phenotypePrefix, String flagName) {
        if (providerUri != null) {
            sharedPrefsName = providerUri.toString();
        } else if (sharedPrefsName == null) {
            return null;
        }
        Map<String, String> map = this.map.get(sharedPrefsName);
        if (map == null) {
            return null;
        }
        if (phenotypePrefix != null) {
            String valueOf = String.valueOf(phenotypePrefix);
            String valueOf2 = String.valueOf(flagName);
            flagName = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        return map.get(flagName);
    }
}
