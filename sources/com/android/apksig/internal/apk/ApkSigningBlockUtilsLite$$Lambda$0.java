package com.android.apksig.internal.apk;

import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class ApkSigningBlockUtilsLite$$Lambda$0 implements Comparator {
    static final Comparator $instance = new ApkSigningBlockUtilsLite$$Lambda$0();

    private ApkSigningBlockUtilsLite$$Lambda$0() {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int compare;
        compare = Integer.compare(((ApkSupportedSignature) obj).algorithm.getId(), ((ApkSupportedSignature) obj2).algorithm.getId());
        return compare;
    }
}
