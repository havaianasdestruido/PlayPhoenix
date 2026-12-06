package com.google.android.exoplayer.drm;

import com.google.android.exoplayer.drm.ExoMediaCrypto;

/* loaded from: classes.dex */
public interface DrmSessionManager<T extends ExoMediaCrypto> {
    void close();

    Exception getError();

    T getMediaCrypto();

    int getState();

    void open(DrmInitData drmInitData);

    boolean requiresSecureDecoderComponent(String mimeType);
}
