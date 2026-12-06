package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.RequestCapability;
import com.google.android.music.models.innerjam.identifiers.CapabilityId;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_RequestCapability  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_RequestCapability extends RequestCapability {
    private final CapabilityId capabilityId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_RequestCapability(CapabilityId capabilityId) {
        if (capabilityId == null) {
            throw new NullPointerException("Null capabilityId");
        }
        this.capabilityId = capabilityId;
    }

    @Override // com.google.android.music.models.innerjam.elements.RequestCapability
    public CapabilityId getCapabilityId() {
        return this.capabilityId;
    }

    public String toString() {
        String valueOf = String.valueOf(this.capabilityId);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
        sb.append("RequestCapability{capabilityId=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof RequestCapability) {
            return this.capabilityId.equals(((RequestCapability) o).getCapabilityId());
        }
        return false;
    }

    public int hashCode() {
        return this.capabilityId.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_RequestCapability$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends RequestCapability.Builder {
        private CapabilityId capabilityId;

        @Override // com.google.android.music.models.innerjam.elements.RequestCapability.Builder
        public RequestCapability.Builder setCapabilityId(CapabilityId capabilityId) {
            if (capabilityId == null) {
                throw new NullPointerException("Null capabilityId");
            }
            this.capabilityId = capabilityId;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.RequestCapability.Builder
        public RequestCapability build() {
            String concat = this.capabilityId == null ? String.valueOf("").concat(" capabilityId") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_RequestCapability(this.capabilityId);
        }
    }
}
