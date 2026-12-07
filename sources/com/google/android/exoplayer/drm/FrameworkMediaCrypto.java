package com.google.android.exoplayer.drm;

import android.media.MediaCrypto;

/* loaded from: classes.dex */
public final class FrameworkMediaCrypto implements ExoMediaCrypto {
    private MediaCrypto mediaCrypto = null;

    public MediaCrypto getWrappedMediaCrypto() {
        return this.mediaCrypto;
    }
}
