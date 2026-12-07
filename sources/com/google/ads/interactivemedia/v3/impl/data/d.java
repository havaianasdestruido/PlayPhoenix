package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.impl.data.a;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
final class d extends com.google.ads.interactivemedia.v3.impl.data.a {
    private final String appState;
    private final String eventId;
    private final long nativeTime;
    private final com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a nativeViewBounds;
    private final boolean nativeViewHidden;
    private final com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a nativeViewVisibleBounds;
    private final double nativeVolume;
    private final String queryId;
    private final String vastEvent;

    private d(String str, String str2, String str3, String str4, long j, double d, boolean z, com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a abstractC0008a, com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a abstractC0008a2) {
        if (str == null) {
            throw new NullPointerException("Null queryId");
        }
        this.queryId = str;
        if (str2 == null) {
            throw new NullPointerException("Null eventId");
        }
        this.eventId = str2;
        if (str3 == null) {
            throw new NullPointerException("Null vastEvent");
        }
        this.vastEvent = str3;
        if (str4 == null) {
            throw new NullPointerException("Null appState");
        }
        this.appState = str4;
        this.nativeTime = j;
        this.nativeVolume = d;
        this.nativeViewHidden = z;
        if (abstractC0008a == null) {
            throw new NullPointerException("Null nativeViewBounds");
        }
        this.nativeViewBounds = abstractC0008a;
        if (abstractC0008a2 == null) {
            throw new NullPointerException("Null nativeViewVisibleBounds");
        }
        this.nativeViewVisibleBounds = abstractC0008a2;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public String queryId() {
        return this.queryId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public String eventId() {
        return this.eventId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public String vastEvent() {
        return this.vastEvent;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public String appState() {
        return this.appState;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public long nativeTime() {
        return this.nativeTime;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public double nativeVolume() {
        return this.nativeVolume;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public boolean nativeViewHidden() {
        return this.nativeViewHidden;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a nativeViewBounds() {
        return this.nativeViewBounds;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a
    public com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a nativeViewVisibleBounds() {
        return this.nativeViewVisibleBounds;
    }

    public String toString() {
        String valueOf = String.valueOf("ActivityMonitorData{queryId=");
        String str = this.queryId;
        String str2 = this.eventId;
        String str3 = this.vastEvent;
        String str4 = this.appState;
        long j = this.nativeTime;
        double d = this.nativeVolume;
        boolean z = this.nativeViewHidden;
        String valueOf2 = String.valueOf(this.nativeViewBounds);
        String valueOf3 = String.valueOf(this.nativeViewVisibleBounds);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 175 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append(valueOf);
        sb.append(str);
        sb.append(", ");
        sb.append("eventId=");
        sb.append(str2);
        sb.append(", ");
        sb.append("vastEvent=");
        sb.append(str3);
        sb.append(", ");
        sb.append("appState=");
        sb.append(str4);
        sb.append(", ");
        sb.append("nativeTime=");
        sb.append(j);
        sb.append(", ");
        sb.append("nativeVolume=");
        sb.append(d);
        sb.append(", ");
        sb.append("nativeViewHidden=");
        sb.append(z);
        sb.append(", ");
        sb.append("nativeViewBounds=");
        sb.append(valueOf2);
        sb.append(", ");
        sb.append("nativeViewVisibleBounds=");
        sb.append(valueOf3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.ads.interactivemedia.v3.impl.data.a) {
            com.google.ads.interactivemedia.v3.impl.data.a aVar = (com.google.ads.interactivemedia.v3.impl.data.a) obj;
            return this.queryId.equals(aVar.queryId()) && this.eventId.equals(aVar.eventId()) && this.vastEvent.equals(aVar.vastEvent()) && this.appState.equals(aVar.appState()) && this.nativeTime == aVar.nativeTime() && Double.doubleToLongBits(this.nativeVolume) == Double.doubleToLongBits(aVar.nativeVolume()) && this.nativeViewHidden == aVar.nativeViewHidden() && this.nativeViewBounds.equals(aVar.nativeViewBounds()) && this.nativeViewVisibleBounds.equals(aVar.nativeViewVisibleBounds());
        }
        return false;
    }

    public int hashCode() {
        long j = this.nativeTime;
        return (((((((int) ((((int) (((((((((this.queryId.hashCode() ^ 1000003) * 1000003) ^ this.eventId.hashCode()) * 1000003) ^ this.vastEvent.hashCode()) * 1000003) ^ this.appState.hashCode()) * 1000003) ^ (j ^ (j >>> 32)))) * 1000003) ^ ((Double.doubleToLongBits(this.nativeVolume) >>> 32) ^ Double.doubleToLongBits(this.nativeVolume)))) * 1000003) ^ (this.nativeViewHidden ? 1231 : 1237)) * 1000003) ^ this.nativeViewBounds.hashCode()) * 1000003) ^ this.nativeViewVisibleBounds.hashCode();
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    static final class a implements com.google.ads.interactivemedia.v3.impl.data.a.b {
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class b extends ExtendableMessageNano<b> {
        public java.lang.String adId;
        public com.google.ads.interactivemedia.v3.impl.data.c adPodInfo;
        public java.lang.String adSystem;
        public java.lang.String[] adWrapperIds;
        public java.lang.String[] adWrapperSystems;
        public java.lang.String clickThroughUrl;
        public java.lang.String contentType;
        public java.lang.String description;
        public double duration;
        public int height;
        public boolean linear;
        public boolean skippable;
        public java.lang.String title;
        public java.lang.String traffickingParameters;
        public java.util.Set uiElements;
        public int width;
            public b clear() {
                return this;
            }
        
            @Override
            public b mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class AbstractC0008a extends ExtendableMessageNano<AbstractC0008a> {
            public AbstractC0008a clear() {
                return this;
            }
        
            @Override
            public AbstractC0008a mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
        }
        private String appState;
        private String eventId;
        private Long nativeTime;
        private com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a nativeViewBounds;
        private Boolean nativeViewHidden;
        private com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a nativeViewVisibleBounds;
        private Double nativeVolume;
        private String queryId;
        private String vastEvent;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a() {
        }

        a(com.google.ads.interactivemedia.v3.impl.data.a aVar) {
            this.queryId = aVar.queryId();
            this.eventId = aVar.eventId();
            this.vastEvent = aVar.vastEvent();
            this.appState = aVar.appState();
            this.nativeTime = Long.valueOf(aVar.nativeTime());
            this.nativeVolume = Double.valueOf(aVar.nativeVolume());
            this.nativeViewHidden = Boolean.valueOf(aVar.nativeViewHidden());
            this.nativeViewBounds = aVar.nativeViewBounds();
            this.nativeViewVisibleBounds = aVar.nativeViewVisibleBounds();
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b queryId(String str) {
            this.queryId = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b eventId(String str) {
            this.eventId = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b vastEvent(String str) {
            this.vastEvent = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b appState(String str) {
            this.appState = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b nativeTime(long j) {
            this.nativeTime = Long.valueOf(j);
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b nativeVolume(double d) {
            this.nativeVolume = Double.valueOf(d);
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b nativeViewHidden(boolean z) {
            this.nativeViewHidden = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b nativeViewBounds(com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a abstractC0008a) {
            this.nativeViewBounds = abstractC0008a;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a.b nativeViewVisibleBounds(com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a abstractC0008a) {
            this.nativeViewVisibleBounds = abstractC0008a;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.a.b
        public com.google.ads.interactivemedia.v3.impl.data.a build() {
            String concat = this.queryId == null ? String.valueOf("").concat(" queryId") : "";
            if (this.eventId == null) {
                concat = String.valueOf(concat).concat(" eventId");
            }
            if (this.vastEvent == null) {
                concat = String.valueOf(concat).concat(" vastEvent");
            }
            if (this.appState == null) {
                concat = String.valueOf(concat).concat(" appState");
            }
            if (this.nativeTime == null) {
                concat = String.valueOf(concat).concat(" nativeTime");
            }
            if (this.nativeVolume == null) {
                concat = String.valueOf(concat).concat(" nativeVolume");
            }
            if (this.nativeViewHidden == null) {
                concat = String.valueOf(concat).concat(" nativeViewHidden");
            }
            if (this.nativeViewBounds == null) {
                concat = String.valueOf(concat).concat(" nativeViewBounds");
            }
            if (this.nativeViewVisibleBounds == null) {
                concat = String.valueOf(concat).concat(" nativeViewVisibleBounds");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new d(this.queryId, this.eventId, this.vastEvent, this.appState, this.nativeTime.longValue(), this.nativeVolume.doubleValue(), this.nativeViewHidden.booleanValue(), this.nativeViewBounds, this.nativeViewVisibleBounds);
        }
    }
}
