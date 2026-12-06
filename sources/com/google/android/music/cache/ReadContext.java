package com.google.android.music.cache;

/* loaded from: classes.dex */
public abstract class ReadContext {
    public abstract int accountId();

    public abstract int buildVersion();

    public abstract long time();

    public static ReadContext create(int accountId, int buildVersion, long time) {
        return new AutoValue_ReadContext(accountId, buildVersion, time);
    }
}
