package com.google.android.wearable.datatransfer.internal;

import android.util.Log;

/* loaded from: classes2.dex */
public final class DebugLog {
    public static boolean isLoggable(String tag) {
        if (!Log.isLoggable("WearableDataTransfer", 3)) {
            if (tag.length() > 23) {
                tag = tag.substring(0, 23);
            }
            if (!Log.isLoggable(tag, 3)) {
                return false;
            }
        }
        return true;
    }
}
