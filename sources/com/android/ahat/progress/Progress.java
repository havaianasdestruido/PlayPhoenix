package com.android.ahat.progress;

/* loaded from: classes.dex */
public interface Progress {
    void advance();

    void advance(long n);

    void done();

    void start(String description, long duration);
}
