package com.google.common.flogger;

import com.google.common.flogger.GoogleLoggingApi;
import com.google.common.flogger.LoggingApi;

/* loaded from: classes2.dex */
public interface GoogleLoggingApi<API extends GoogleLoggingApi<API>> extends LoggingApi<API> {

    /* loaded from: classes2.dex */
    public static class NoOp<API extends GoogleLoggingApi<API>> extends LoggingApi.NoOp<API> implements GoogleLoggingApi<API> {
    }
}
