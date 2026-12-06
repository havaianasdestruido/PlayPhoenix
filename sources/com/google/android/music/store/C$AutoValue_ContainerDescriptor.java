package com.google.android.music.store;

import com.google.android.music.store.ContainerDescriptor;

/* renamed from: com.google.android.music.store.$AutoValue_ContainerDescriptor  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_ContainerDescriptor extends ContainerDescriptor {
    private final String externalData;
    private final String externalId;
    private final long localId;
    private final String name;
    private final ContainerDescriptor.Type type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_ContainerDescriptor(ContainerDescriptor.Type type, long localId, String name, String externalId, String externalData) {
        if (type == null) {
            throw new NullPointerException("Null type");
        }
        this.type = type;
        this.localId = localId;
        this.name = name;
        this.externalId = externalId;
        this.externalData = externalData;
    }

    @Override // com.google.android.music.store.ContainerDescriptor
    public ContainerDescriptor.Type getType() {
        return this.type;
    }

    @Override // com.google.android.music.store.ContainerDescriptor
    public long getLocalId() {
        return this.localId;
    }

    @Override // com.google.android.music.store.ContainerDescriptor
    public String getName() {
        return this.name;
    }

    @Override // com.google.android.music.store.ContainerDescriptor
    public String getExternalId() {
        return this.externalId;
    }

    @Override // com.google.android.music.store.ContainerDescriptor
    public String getExternalData() {
        return this.externalData;
    }

    public boolean equals(Object o) {
        String str;
        String str2;
        if (o == this) {
            return true;
        }
        if (o instanceof ContainerDescriptor) {
            ContainerDescriptor containerDescriptor = (ContainerDescriptor) o;
            if (this.type.equals(containerDescriptor.getType()) && this.localId == containerDescriptor.getLocalId() && ((str = this.name) != null ? str.equals(containerDescriptor.getName()) : containerDescriptor.getName() == null) && ((str2 = this.externalId) != null ? str2.equals(containerDescriptor.getExternalId()) : containerDescriptor.getExternalId() == null)) {
                String str3 = this.externalData;
                if (str3 == null) {
                    if (containerDescriptor.getExternalData() == null) {
                        return true;
                    }
                } else if (str3.equals(containerDescriptor.getExternalData())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.localId;
        int hashCode = (((this.type.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        String str = this.name;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.externalId;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.externalData;
        return hashCode3 ^ (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.store.$AutoValue_ContainerDescriptor$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends ContainerDescriptor.Builder {
        private String externalData;
        private String externalId;
        private Long localId;
        private String name;
        private ContainerDescriptor.Type type;

        @Override // com.google.android.music.store.ContainerDescriptor.Builder
        public ContainerDescriptor.Builder setType(ContainerDescriptor.Type type) {
            if (type == null) {
                throw new NullPointerException("Null type");
            }
            this.type = type;
            return this;
        }

        @Override // com.google.android.music.store.ContainerDescriptor.Builder
        public ContainerDescriptor.Builder setLocalId(long localId) {
            this.localId = Long.valueOf(localId);
            return this;
        }

        @Override // com.google.android.music.store.ContainerDescriptor.Builder
        public ContainerDescriptor.Builder setName(String name) {
            this.name = name;
            return this;
        }

        @Override // com.google.android.music.store.ContainerDescriptor.Builder
        public ContainerDescriptor.Builder setExternalId(String externalId) {
            this.externalId = externalId;
            return this;
        }

        @Override // com.google.android.music.store.ContainerDescriptor.Builder
        public ContainerDescriptor.Builder setExternalData(String externalData) {
            this.externalData = externalData;
            return this;
        }

        @Override // com.google.android.music.store.ContainerDescriptor.Builder
        public ContainerDescriptor build() {
            String concat = this.type == null ? String.valueOf("").concat(" type") : "";
            if (this.localId == null) {
                concat = String.valueOf(concat).concat(" localId");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ContainerDescriptor(this.type, this.localId.longValue(), this.name, this.externalId, this.externalData);
        }
    }
}
