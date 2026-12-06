package com.google.android.libraries.bind.logging;

import android.util.Log;

/* loaded from: classes.dex */
public class SystemLogHandler implements LogHandler {
    @Override // com.google.android.libraries.bind.logging.LogHandler
    public void log(int i, String str, String str2) {
        Log.println(i, str, str2);
    }
}
