package com.google.apps.tiktok.tracing;

import com.google.apps.tiktok.tracing.ErrorTrace;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MissingTraceSpan extends ExtraTrackingTrace<Trace> implements ErrorTrace {
    private final Exception exception;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MissingTraceSpan(String str, ErrorTrace errorTrace, SpanExtras spanExtras) {
        super(str, errorTrace, spanExtras);
        this.exception = errorTrace.getException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MissingTraceSpan(String str, SpanExtras spanExtras) {
        super(str, InsecureUuidGenerator.getInstance().nextUuid(), spanExtras);
        this.exception = TraceCheckingFlag.isEnabled() ? new ErrorTrace.MissingTraceException() : MissingRootTrace.DISABLED_EXCEPTION;
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public void addCpuTimeMs(int i) {
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public Trace createChildTrace(String str, SpanExtras spanExtras) {
        return new MissingTraceSpan(str, this, spanExtras);
    }

    @Override // com.google.apps.tiktok.tracing.ErrorTrace
    public Exception getException() {
        return this.exception;
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public void setEndTime(boolean z) {
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public boolean supportsCpuTime() {
        return false;
    }
}
