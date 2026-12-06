package com.google.android.libraries.phenotype.client;

/* loaded from: classes.dex */
interface FlagLoader {

    /* loaded from: classes.dex */
    public interface BinderAwareFunction<V> {
        V execute();
    }

    Object getFlag(String flagName);
}
