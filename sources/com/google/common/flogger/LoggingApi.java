package com.google.common.flogger;

import com.google.common.flogger.LoggingApi;

/* loaded from: classes2.dex */
public interface LoggingApi<API extends LoggingApi<API>> {
    void log(String msg, Object p1, Object p2);

    API withInjectedLogSite(String internalClassName, String methodName, int encodedLineNumber, String sourceFileName);

    /* loaded from: classes2.dex */
    public static class NoOp<API extends LoggingApi<API>> implements LoggingApi<API> {
        protected final API noOp() {
            return (API) this;
        }

        @Override // com.google.common.flogger.LoggingApi
        public API withInjectedLogSite(String internalClassName, String methodName, int encodedLineNumber, String sourceFileName) {
            return noOp();
        }

        @Override // com.google.common.flogger.LoggingApi
        public final void log(String msg, Object p1, Object p2) {
        }
    }
}
