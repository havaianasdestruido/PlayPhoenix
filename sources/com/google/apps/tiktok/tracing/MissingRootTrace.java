package com.google.apps.tiktok.tracing;

import com.google.apps.tiktok.tracing.ErrorTrace;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class MissingRootTrace extends AbstractTrace<MissingRootTrace> implements ErrorTrace {
    static final ErrorTrace.MissingTraceException DISABLED_EXCEPTION = new ErrorTrace.MissingTraceException();
    private final ErrorTrace.MissingTraceException exception;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MissingRootTrace() {
        super("", UUID.randomUUID());
        if (TraceCheckingFlag.isEnabled()) {
            this.exception = new ErrorTrace.MissingTraceException();
        } else {
            this.exception = DISABLED_EXCEPTION;
        }
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public void addCpuTimeMs(int cpuTimeMs) {
    }

    @Override // com.google.apps.tiktok.tracing.Trace
    public boolean supportsCpuTime() {
        return false;
    }

    @Override // com.google.apps.tiktok.tracing.ErrorTrace
    public ErrorTrace.MissingTraceException getException() {
        return this.exception;
    }
}
