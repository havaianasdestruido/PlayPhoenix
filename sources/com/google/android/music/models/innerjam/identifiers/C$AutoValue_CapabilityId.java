package com.google.android.music.models.innerjam.identifiers;

import com.google.android.music.models.innerjam.identifiers.CapabilityId;
import com.google.internal.play.music.identifiers.v1.CapabilityIdV1Proto;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.identifiers.$AutoValue_CapabilityId  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_CapabilityId extends CapabilityId {
    private final CapabilityIdV1Proto.CapabilityType type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_CapabilityId(CapabilityIdV1Proto.CapabilityType type) {
        if (type == null) {
            throw new NullPointerException("Null type");
        }
        this.type = type;
    }

    @Override // com.google.android.music.models.innerjam.identifiers.CapabilityId
    public CapabilityIdV1Proto.CapabilityType getType() {
        return this.type;
    }

    public String toString() {
        String valueOf = String.valueOf(this.type);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
        sb.append("CapabilityId{type=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CapabilityId) {
            return this.type.equals(((CapabilityId) o).getType());
        }
        return false;
    }

    public int hashCode() {
        return this.type.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.identifiers.$AutoValue_CapabilityId$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends CapabilityId.Builder {
        private CapabilityIdV1Proto.CapabilityType type;

        @Override // com.google.android.music.models.innerjam.identifiers.CapabilityId.Builder
        public CapabilityId.Builder setType(CapabilityIdV1Proto.CapabilityType type) {
            if (type == null) {
                throw new NullPointerException("Null type");
            }
            this.type = type;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.identifiers.CapabilityId.Builder
        public CapabilityId build() {
            String concat = this.type == null ? String.valueOf("").concat(" type") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_CapabilityId(this.type);
        }
    }
}
