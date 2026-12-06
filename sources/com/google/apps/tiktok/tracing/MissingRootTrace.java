package com.google.apps.tiktok.tracing;

import com.google.apps.tiktok.tracing.ErrorTrace;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MissingRootTrace extends AbstractTrace<MissingRootTrace> implements ErrorTrace {
    static final ErrorTrace.MissingTraceException DISABLED_EXCEPTION = new ErrorTrace.MissingTraceException();
    private final ErrorTrace.MissingTraceException exception;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MissingRootTrace() {
        super("", InsecureUuidGenerator.getInstance().nextUuid());
        this.exception = TraceCheckingFlag.isEnabled() ? new ErrorTrace.MissingTraceException() : DISABLED_EXCEPTION;
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public void addCpuTimeMs(int i) {
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public Trace createChildTrace(String str, SpanExtras spanExtras) {
        Tracer.checkTrace(true);
        return new MissingTraceSpan(str, this, spanExtras);
    }

    @Override // com.google.apps.tiktok.tracing.ErrorTrace
    public ErrorTrace.MissingTraceException getException() {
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
