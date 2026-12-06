package android.support.v4.media;

import android.media.AudioAttributes;
import android.support.v4.media.AudioAttributesImplApi21;

/* loaded from: classes.dex */
public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {
    AudioAttributesImplApi26() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi26(AudioAttributes audioAttributes) {
        super(audioAttributes, -1);
    }

    /* loaded from: classes.dex */
    static class Builder extends AudioAttributesImplApi21.Builder {
        @Override // android.support.v4.media.AudioAttributesImplApi21.Builder, android.support.v4.media.AudioAttributesImpl.Builder
        public AudioAttributesImpl build() {
            return new AudioAttributesImplApi26(this.mFwkBuilder.build());
        }
    }
}
