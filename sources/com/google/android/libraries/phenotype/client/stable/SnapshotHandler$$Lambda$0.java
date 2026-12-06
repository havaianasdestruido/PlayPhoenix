package com.google.android.libraries.phenotype.client.stable;

import com.google.android.libraries.phenotype.client.api.Configurations;
import com.google.common.base.Function;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class SnapshotHandler$$Lambda$0 implements Function {
    static final Function $instance = new SnapshotHandler$$Lambda$0();

    private SnapshotHandler$$Lambda$0() {
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        return SnapshotHandler.configurationToSnapshot((Configurations) obj);
    }
}
