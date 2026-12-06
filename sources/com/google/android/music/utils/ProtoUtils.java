package com.google.android.music.utils;

import com.google.android.music.utils.DebugUtils;
import com.google.protobuf.MessageLite;

/* loaded from: classes2.dex */
public class ProtoUtils {
    public static void log(DebugUtils.MusicTag tag, MessageLite proto) {
        if (DebugUtils.isLoggable(tag)) {
            log(tag.toString(), proto);
        }
    }

    public static void log(String tag, MessageLite proto) {
    }
}
