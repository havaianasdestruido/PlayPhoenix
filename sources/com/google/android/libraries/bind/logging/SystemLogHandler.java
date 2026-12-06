package com.google.android.libraries.bind.logging;

import android.util.Log;

/* loaded from: classes.dex */
public class SystemLogHandler implements LogHandler {
    @Override // com.google.android.libraries.bind.logging.LogHandler
    public void log(int logLevel, String tag, String message) {
        Log.println(logLevel, tag, message);
    }
}
