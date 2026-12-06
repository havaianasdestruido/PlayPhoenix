package com.google.android.music.cast;

/* loaded from: classes.dex */
public class WplayResponse {
    private String mBandaidUrl;
    private String mRejectedReason;
    private int mResponseCode;
    private String mSessionToken;
    private String mStreamAuthId;

    public WplayResponse(Builder builder) {
        this.mResponseCode = builder.mResponseCode;
        this.mRejectedReason = builder.mRejectedReason;
        this.mBandaidUrl = builder.mBandaidUrl;
        this.mSessionToken = builder.mSessionToken;
        this.mStreamAuthId = builder.mStreamAuthId;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public String getRejectedReason() {
        return this.mRejectedReason;
    }

    public String getBandaidUrl() {
        return this.mBandaidUrl;
    }

    public String getSessionToken() {
        return this.mSessionToken;
    }

    public String getStreamAuthId() {
        return this.mStreamAuthId;
    }

    /* loaded from: classes.dex */
    static class Builder {
        private String mBandaidUrl;
        private String mRejectedReason;
        private int mResponseCode;
        private String mSessionToken;
        private String mStreamAuthId;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setResponseCode(int responseCode) {
            this.mResponseCode = responseCode;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setRejectedReason(String rejectedReason) {
            this.mRejectedReason = rejectedReason;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setBandaidUrl(String bandaidUrl) {
            this.mBandaidUrl = bandaidUrl;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setSessionToken(String sessionToken) {
            this.mSessionToken = sessionToken;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setStreamAuthId(String streamAuthId) {
            this.mStreamAuthId = streamAuthId;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public WplayResponse build() {
            return new WplayResponse(this);
        }
    }
}
