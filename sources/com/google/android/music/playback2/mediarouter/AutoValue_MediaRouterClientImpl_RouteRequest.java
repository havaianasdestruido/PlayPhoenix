package com.google.android.music.playback2.mediarouter;

import com.google.android.music.playback2.mediarouter.MediaRouterClientImpl;

/* loaded from: classes2.dex */
final class AutoValue_MediaRouterClientImpl_RouteRequest extends MediaRouterClientImpl.RouteRequest {
    private final long requestTimeoutMillis;
    private final String routeId;
    private final String routeName;
    private final boolean shouldUpdate;

    private AutoValue_MediaRouterClientImpl_RouteRequest(String routeId, String routeName, long requestTimeoutMillis, boolean shouldUpdate) {
        this.routeId = routeId;
        this.routeName = routeName;
        this.requestTimeoutMillis = requestTimeoutMillis;
        this.shouldUpdate = shouldUpdate;
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest
    public String getRouteId() {
        return this.routeId;
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest
    public String getRouteName() {
        return this.routeName;
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest
    public long getRequestTimeoutMillis() {
        return this.requestTimeoutMillis;
    }

    @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest
    public boolean getShouldUpdate() {
        return this.shouldUpdate;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MediaRouterClientImpl.RouteRequest) {
            MediaRouterClientImpl.RouteRequest routeRequest = (MediaRouterClientImpl.RouteRequest) o;
            return this.routeId.equals(routeRequest.getRouteId()) && this.routeName.equals(routeRequest.getRouteName()) && this.requestTimeoutMillis == routeRequest.getRequestTimeoutMillis() && this.shouldUpdate == routeRequest.getShouldUpdate();
        }
        return false;
    }

    public int hashCode() {
        long j = this.requestTimeoutMillis;
        return ((((((this.routeId.hashCode() ^ 1000003) * 1000003) ^ this.routeName.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ (this.shouldUpdate ? 1231 : 1237);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends MediaRouterClientImpl.RouteRequest.Builder {
        private Long requestTimeoutMillis;
        private String routeId;
        private String routeName;
        private Boolean shouldUpdate;

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest.Builder
        MediaRouterClientImpl.RouteRequest.Builder setRouteId(String routeId) {
            if (routeId == null) {
                throw new NullPointerException("Null routeId");
            }
            this.routeId = routeId;
            return this;
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest.Builder
        MediaRouterClientImpl.RouteRequest.Builder setRouteName(String routeName) {
            if (routeName == null) {
                throw new NullPointerException("Null routeName");
            }
            this.routeName = routeName;
            return this;
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest.Builder
        MediaRouterClientImpl.RouteRequest.Builder setRequestTimeoutMillis(long requestTimeoutMillis) {
            this.requestTimeoutMillis = Long.valueOf(requestTimeoutMillis);
            return this;
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest.Builder
        MediaRouterClientImpl.RouteRequest.Builder setShouldUpdate(boolean shouldUpdate) {
            this.shouldUpdate = Boolean.valueOf(shouldUpdate);
            return this;
        }

        @Override // com.google.android.music.playback2.mediarouter.MediaRouterClientImpl.RouteRequest.Builder
        MediaRouterClientImpl.RouteRequest build() {
            String concat = this.routeId == null ? String.valueOf("").concat(" routeId") : "";
            if (this.routeName == null) {
                concat = String.valueOf(concat).concat(" routeName");
            }
            if (this.requestTimeoutMillis == null) {
                concat = String.valueOf(concat).concat(" requestTimeoutMillis");
            }
            if (this.shouldUpdate == null) {
                concat = String.valueOf(concat).concat(" shouldUpdate");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_MediaRouterClientImpl_RouteRequest(this.routeId, this.routeName, this.requestTimeoutMillis.longValue(), this.shouldUpdate.booleanValue());
        }
    }
}
