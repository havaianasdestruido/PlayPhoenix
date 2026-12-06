package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class FunctionCallImplementation {
    private final Set<String> zzcuu;
    private final String zzcuv;

    public FunctionCallImplementation(String str, String... strArr) {
        this.zzcuv = str;
        this.zzcuu = new HashSet(strArr.length);
        for (String str2 : strArr) {
            this.zzcuu.add(str2);
        }
    }

    public abstract zzak.zza evaluate(Map<String, zzak.zza> map);

    public String getInstanceFunctionId() {
        return this.zzcuv;
    }

    public Set<String> getRequiredKeys() {
        return this.zzcuu;
    }

    public abstract boolean isCacheable();

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzf(Set<String> set) {
        return set.containsAll(this.zzcuu);
    }
}
