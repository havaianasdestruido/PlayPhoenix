package com.google.ads.interactivemedia.v3.api;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class AdError extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final AdErrorCode f111a;
    private final AdErrorType b;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum AdErrorType {
        LOAD,
        PLAY
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum AdErrorCode {
        INTERNAL_ERROR(-1),
        VAST_MALFORMED_RESPONSE(100),
        UNKNOWN_AD_RESPONSE(1010),
        VAST_LOAD_TIMEOUT(301),
        VAST_TOO_MANY_REDIRECTS(302),
        VIDEO_PLAY_ERROR(400),
        VAST_MEDIA_LOAD_TIMEOUT(402),
        VAST_LINEAR_ASSET_MISMATCH(403),
        OVERLAY_AD_PLAYING_FAILED(500),
        OVERLAY_AD_LOADING_FAILED(502),
        VAST_NONLINEAR_ASSET_MISMATCH(503),
        COMPANION_AD_LOADING_FAILED(603),
        UNKNOWN_ERROR(900),
        VAST_EMPTY_RESPONSE(1009),
        FAILED_TO_REQUEST_ADS(1005),
        VAST_ASSET_NOT_FOUND(1007),
        ADS_REQUEST_NETWORK_ERROR(1012),
        INVALID_ARGUMENTS(1101),
        PLAYLIST_NO_CONTENT_TRACKING(1205);
        

        /* renamed from: a  reason: collision with root package name */
        private final int f112a;

        AdErrorCode(int i) {
            this.f112a = i;
        }

        public int getErrorNumber() {
            return this.f112a;
        }

        static AdErrorCode a(int i) {
            AdErrorCode[] values;
            for (AdErrorCode adErrorCode : values()) {
                if (adErrorCode.getErrorNumber() == i) {
                    return adErrorCode;
                }
            }
            if (1204 == i) {
                return INTERNAL_ERROR;
            }
            return UNKNOWN_ERROR;
        }

        public boolean equals(int i) {
            return this.f112a == i;
        }

        @Override // java.lang.Enum
        public String toString() {
            String valueOf = String.valueOf(name());
            int i = this.f112a;
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 41);
            sb.append("AdErrorCode [name: ");
            sb.append(valueOf);
            sb.append(", number: ");
            sb.append(i);
            sb.append("]");
            return sb.toString();
        }
    }

    public AdError(AdErrorType adErrorType, int i, String str) {
        this(adErrorType, AdErrorCode.a(i), str);
    }

    public AdError(AdErrorType adErrorType, AdErrorCode adErrorCode, String str) {
        super(str);
        this.b = adErrorType;
        this.f111a = adErrorCode;
    }

    public AdErrorType getErrorType() {
        return this.b;
    }

    public AdErrorCode getErrorCode() {
        return this.f111a;
    }

    public int getErrorCodeNumber() {
        return this.f111a.getErrorNumber();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    @Override // java.lang.Throwable
    public String toString() {
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(this.f111a);
        String valueOf3 = String.valueOf(getMessage());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 45 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("AdError [errorType: ");
        sb.append(valueOf);
        sb.append(", errorCode: ");
        sb.append(valueOf2);
        sb.append(", message: ");
        sb.append(valueOf3);
        sb.append("]");
        return sb.toString();
    }
}
