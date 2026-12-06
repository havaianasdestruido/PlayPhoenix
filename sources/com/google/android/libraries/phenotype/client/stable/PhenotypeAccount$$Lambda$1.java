package com.google.android.libraries.phenotype.client.stable;

import com.google.common.base.Function;

/* loaded from: classes.dex */
final /* synthetic */ class PhenotypeAccount$$Lambda$1 implements Function {
    static final Function $instance = new PhenotypeAccount$$Lambda$1();

    private PhenotypeAccount$$Lambda$1() {
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        return ((Accounts) obj).getAccountsList();
    }
}
