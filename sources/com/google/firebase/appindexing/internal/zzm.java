package com.google.firebase.appindexing.internal;

import android.util.Log;

/* loaded from: classes2.dex */
public class zzm {
    public static boolean zzao(int i) {
        if (Log.isLoggable("FirebaseAppIndex", i)) {
            return true;
        }
        return Log.isLoggable("FirebaseAppIndex", i);
    }

    public static int zzlj(String str) {
        if (zzao(3)) {
            return Log.d("FirebaseAppIndex", str);
        }
        return 0;
    }
}
