package com.google.android.gms.ads;

import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public final class VideoOptions {
    private final boolean zzrX;

    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean zzrX = false;

        public VideoOptions build() {
            return new VideoOptions(this);
        }

        public Builder setStartMuted(boolean z) {
            this.zzrX = z;
            return this;
        }
    }

    private VideoOptions(Builder builder) {
        this.zzrX = builder.zzrX;
    }

    public boolean getStartMuted() {
        return this.zzrX;
    }
}
