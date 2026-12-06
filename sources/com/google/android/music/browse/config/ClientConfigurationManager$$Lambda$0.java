package com.google.android.music.browse.config;

import com.google.common.base.Predicate;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class ClientConfigurationManager$$Lambda$0 implements Predicate {
    static final Predicate $instance = new ClientConfigurationManager$$Lambda$0();

    private ClientConfigurationManager$$Lambda$0() {
    }

    @Override // com.google.common.base.Predicate
    public boolean apply(Object obj) {
        boolean endsWith;
        endsWith = ((String) obj).endsWith("*");
        return endsWith;
    }
}
