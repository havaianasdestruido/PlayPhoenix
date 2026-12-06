package com.google.android.gms.tagmanager;

/* loaded from: classes.dex */
interface Logger {
    void d(String str);

    void e(String str);

    void e(String str, Throwable th);

    void i(String str);

    void setLogLevel(int i);

    void v(String str);

    void w(String str);

    void w(String str, Throwable th);
}
