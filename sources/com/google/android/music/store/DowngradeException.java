package com.google.android.music.store;

/* loaded from: classes2.dex */
class DowngradeException extends RuntimeException {
    private final String mFilepath;

    public DowngradeException(String filepath) {
        this.mFilepath = filepath;
    }

    public String getFilepath() {
        return this.mFilepath;
    }
}
