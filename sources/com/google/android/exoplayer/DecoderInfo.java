package com.google.android.exoplayer;

import android.media.MediaCodecInfo;
import com.google.android.exoplayer.util.Util;

/* loaded from: classes.dex */
public final class DecoderInfo {
    public final boolean adaptive;
    public final MediaCodecInfo.CodecCapabilities capabilities;
    public final String name;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecoderInfo(String name, MediaCodecInfo.CodecCapabilities capabilities) {
        this.name = name;
        this.capabilities = capabilities;
        this.adaptive = isAdaptive(capabilities);
    }

    private static boolean isAdaptive(MediaCodecInfo.CodecCapabilities capabilities) {
        return capabilities != null && Util.SDK_INT >= 19 && isAdaptiveV19(capabilities);
    }

    private static boolean isAdaptiveV19(MediaCodecInfo.CodecCapabilities capabilities) {
        return capabilities.isFeatureSupported("adaptive-playback");
    }
}
