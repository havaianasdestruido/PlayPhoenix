package com.google.apps.tiktok.tracing;

import com.google.apps.tiktok.tracing.Trace;
import com.google.common.base.Preconditions;
import java.util.UUID;

/* loaded from: classes.dex */
abstract class ExtraTrackingTrace<T extends Trace> extends AbstractTrace<T> {
    private final SpanExtras extras;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExtraTrackingTrace(String str, T t, SpanExtras spanExtras) {
        super(str, t);
        Preconditions.checkArgument(spanExtras.isFrozen());
        this.extras = spanExtras;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExtraTrackingTrace(String str, UUID uuid, SpanExtras spanExtras) {
        super(str, uuid);
        Preconditions.checkArgument(spanExtras.isFrozen());
        this.extras = spanExtras;
    }
}
