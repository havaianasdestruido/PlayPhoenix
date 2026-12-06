package com.google.android.libraries.phenotype.client;

import com.google.common.base.Optional;
import com.google.common.base.Supplier;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class PhenotypeFlag$$Lambda$0 implements Supplier {
    static final Supplier $instance = new PhenotypeFlag$$Lambda$0();

    private PhenotypeFlag$$Lambda$0() {
    }

    @Override // com.google.common.base.Supplier
    public Object get() {
        Optional readFromFileIfEligible;
        readFromFileIfEligible = new HermeticFileOverridesReader().readFromFileIfEligible(PhenotypeFlag.context);
        return readFromFileIfEligible;
    }
}
