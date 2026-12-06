package com.google.ads.interactivemedia.v3.impl;

import android.net.Uri;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    public static final a f162a = a.PROD;
    public static final Uri b = Uri.parse("http://imasdk.googleapis.com/native/sdkloader/native_sdk_v3.html");

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum a {
        VERBOSE,
        ABRIDGED,
        LIFECYCLE,
        PROD;

        public static boolean a(a aVar) {
            return aVar.ordinal() >= u.f162a.ordinal();
        }
    }
}
