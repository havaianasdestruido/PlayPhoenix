package com.google.android.music.playback2.mediarouter;

import com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.playback2.mediarouter.$AutoValue_MediaRouterSynchronizerImpl_Payload  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_MediaRouterSynchronizerImpl_Payload extends MediaRouterSynchronizerImpl.Payload {
    private final MediaRouterSynchronizerImpl.IntentState intentState;
    private final String routeId;
    private final long startedAtMillis;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_MediaRouterSynchronizerImpl_Payload(long startedAtMillis, MediaRouterSynchronizerImpl.IntentState intentState, String routeId) {
        this.startedAtMillis = startedAtMillis;
        if (intentState == null) {
            throw new NullPointerException("Null intentState");
        }
        this.intentState = intentState;
        this.routeId = routeId;
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl.Payload
    public long getStartedAtMillis() {
        return this.startedAtMillis;
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl.Payload
    public MediaRouterSynchronizerImpl.IntentState getIntentState() {
        return this.intentState;
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl.Payload
    public String getRouteId() {
        return this.routeId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MediaRouterSynchronizerImpl.Payload) {
            MediaRouterSynchronizerImpl.Payload payload = (MediaRouterSynchronizerImpl.Payload) o;
            if (this.startedAtMillis == payload.getStartedAtMillis() && this.intentState.equals(payload.getIntentState())) {
                String str = this.routeId;
                if (str == null) {
                    if (payload.getRouteId() == null) {
                        return true;
                    }
                } else if (str.equals(payload.getRouteId())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.startedAtMillis;
        int hashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.intentState.hashCode()) * 1000003;
        String str = this.routeId;
        return (str == null ? 0 : str.hashCode()) ^ hashCode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.playback2.mediarouter.$AutoValue_MediaRouterSynchronizerImpl_Payload$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends MediaRouterSynchronizerImpl.Payload.Builder {
        private MediaRouterSynchronizerImpl.IntentState intentState;
        private String routeId;
        private Long startedAtMillis;

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl.Payload.Builder
        public MediaRouterSynchronizerImpl.Payload.Builder setStartedAtMillis(long startedAtMillis) {
            this.startedAtMillis = Long.valueOf(startedAtMillis);
            return this;
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl.Payload.Builder
        public MediaRouterSynchronizerImpl.Payload.Builder setIntentState(MediaRouterSynchronizerImpl.IntentState intentState) {
            if (intentState == null) {
                throw new NullPointerException("Null intentState");
            }
            this.intentState = intentState;
            return this;
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl.Payload.Builder
        public MediaRouterSynchronizerImpl.Payload.Builder setRouteId(String routeId) {
            this.routeId = routeId;
            return this;
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl.Payload.Builder
        public MediaRouterSynchronizerImpl.Payload build() {
            String concat = this.startedAtMillis == null ? String.valueOf("").concat(" startedAtMillis") : "";
            if (this.intentState == null) {
                concat = String.valueOf(concat).concat(" intentState");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_MediaRouterSynchronizerImpl_Payload(this.startedAtMillis.longValue(), this.intentState, this.routeId);
        }
    }
}
