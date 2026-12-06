package com.google.common.flogger;

import com.google.common.flogger.LoggingApi;

/* loaded from: classes.dex */
public interface LoggingApi<API extends LoggingApi<API>> {

    /* loaded from: classes.dex */
    public class NoOp<API extends LoggingApi<API>> implements LoggingApi<API> {
        @Override // com.google.common.flogger.LoggingApi
        public final void log(String str) {
        }

        @Override // com.google.common.flogger.LoggingApi
        public final void log(String str, Object obj) {
        }

        protected final API noOp() {
            return this;
        }

        @Override // com.google.common.flogger.LoggingApi
        public API withInjectedLogSite(String str, String str2, int i, String str3) {
            return noOp();
        }
    }

    void log(String str);

    void log(String str, Object obj);

    API withInjectedLogSite(String str, String str2, int i, String str3);
}
