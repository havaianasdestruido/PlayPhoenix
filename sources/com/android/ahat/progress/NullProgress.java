package com.android.ahat.progress;

/* loaded from: classes.dex */
public class NullProgress implements Progress {
    @Override // com.android.ahat.progress.Progress
    public void start(String description, long duration) {
    }

    @Override // com.android.ahat.progress.Progress
    public void advance() {
    }

    @Override // com.android.ahat.progress.Progress
    public void advance(long n) {
    }

    @Override // com.android.ahat.progress.Progress
    public void done() {
    }
}
