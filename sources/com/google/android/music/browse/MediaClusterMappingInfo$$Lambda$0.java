package com.google.android.music.browse;

import com.google.common.base.Function;

/* loaded from: classes.dex */
final /* synthetic */ class MediaClusterMappingInfo$$Lambda$0 implements Function {
    static final Function $instance = new MediaClusterMappingInfo$$Lambda$0();

    private MediaClusterMappingInfo$$Lambda$0() {
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        return ((MediaClusterMappingInfo) obj).toBundle();
    }
}
