package com.google.android.gms.ads.doubleclick;

import com.google.android.gms.internal.zzfh;

/* loaded from: classes.dex */
public final class PublisherAdRequest {
    private final zzfh zzrK;

    /* loaded from: classes.dex */
    public static final class Builder {
        private final zzfh.zza zzrL = new zzfh.zza();

        public Builder addCustomTargeting(String str, String str2) {
            this.zzrL.zzf(str, str2);
            return this;
        }

        public PublisherAdRequest build() {
            return new PublisherAdRequest(this);
        }
    }

    private PublisherAdRequest(Builder builder) {
        this.zzrK = new zzfh(builder.zzrL);
    }

    public zzfh zzbA() {
        return this.zzrK;
    }
}
