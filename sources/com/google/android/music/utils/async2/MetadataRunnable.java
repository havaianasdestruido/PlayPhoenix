package com.google.android.music.utils.async2;

/* loaded from: classes2.dex */
public class MetadataRunnable implements Metadata, Runnable {
    private Runnable mContainedRunnable;
    String mMessage;

    @Override // com.google.android.music.utils.async2.Metadata
    public String getMessage() {
        return this.mMessage;
    }

    public Runnable getContainedRunnable() {
        return this.mContainedRunnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mContainedRunnable.run();
    }
}
