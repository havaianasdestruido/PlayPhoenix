package com.google.android.libraries.phenotype.client.stable;

import com.google.common.base.Function;
import com.google.common.util.concurrent.Futures;
import java.util.List;

/* loaded from: classes.dex */
final /* synthetic */ class PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$1 implements Function {
    static final Function $instance = new PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$1();

    private PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$1() {
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        return Futures.whenAllComplete((List) obj);
    }
}
