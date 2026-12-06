package com.google.android.music.download;

import java.io.IOException;

/* loaded from: classes.dex */
public class UnsupportedAudioTypeException extends IOException {
    private final String mAudioType;

    public UnsupportedAudioTypeException(String audioType) {
        this.mAudioType = audioType;
    }

    public String getAudioType() {
        return this.mAudioType;
    }
}
