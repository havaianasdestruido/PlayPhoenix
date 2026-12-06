package com.google.android.libraries.phenotype.client.api;

import com.google.android.gms.common.api.ApiException;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class ThinPhenotypeClient$$Lambda$8 implements AsyncFunction {
    static final AsyncFunction $instance = new ThinPhenotypeClient$$Lambda$8();

    private ThinPhenotypeClient$$Lambda$8() {
    }

    @Override // com.google.common.util.concurrent.AsyncFunction
    public ListenableFuture apply(Object obj) {
        return ThinPhenotypeClient.lambda$toListenableFuture$0$ThinPhenotypeClient((ApiException) obj);
    }
}
