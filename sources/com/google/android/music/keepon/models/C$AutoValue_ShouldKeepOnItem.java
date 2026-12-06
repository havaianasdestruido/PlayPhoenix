package com.google.android.music.keepon.models;

import com.google.android.music.keepon.models.ShouldKeepOnItem;

/* renamed from: com.google.android.music.keepon.models.$AutoValue_ShouldKeepOnItem  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_ShouldKeepOnItem extends ShouldKeepOnItem {
    private final Long id;
    private final long keepOnId;
    private final long musicId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_ShouldKeepOnItem(Long id, long keepOnId, long musicId) {
        this.id = id;
        this.keepOnId = keepOnId;
        this.musicId = musicId;
    }

    @Override // com.google.android.music.keepon.models.ShouldKeepOnItem
    public Long getId() {
        return this.id;
    }

    @Override // com.google.android.music.keepon.models.ShouldKeepOnItem
    public long getKeepOnId() {
        return this.keepOnId;
    }

    @Override // com.google.android.music.keepon.models.ShouldKeepOnItem
    public long getMusicId() {
        return this.musicId;
    }

    public String toString() {
        String valueOf = String.valueOf(this.id);
        long j = this.keepOnId;
        long j2 = this.musicId;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 82);
        sb.append("ShouldKeepOnItem{id=");
        sb.append(valueOf);
        sb.append(", keepOnId=");
        sb.append(j);
        sb.append(", musicId=");
        sb.append(j2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ShouldKeepOnItem) {
            ShouldKeepOnItem shouldKeepOnItem = (ShouldKeepOnItem) o;
            Long l = this.id;
            if (l != null ? l.equals(shouldKeepOnItem.getId()) : shouldKeepOnItem.getId() == null) {
                if (this.keepOnId == shouldKeepOnItem.getKeepOnId() && this.musicId == shouldKeepOnItem.getMusicId()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        Long l = this.id;
        int hashCode = l == null ? 0 : l.hashCode();
        long j = this.keepOnId;
        long j2 = this.musicId;
        return ((((hashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.keepon.models.$AutoValue_ShouldKeepOnItem$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends ShouldKeepOnItem.Builder {
        private Long id;
        private Long keepOnId;
        private Long musicId;

        @Override // com.google.android.music.keepon.models.ShouldKeepOnItem.Builder
        public ShouldKeepOnItem.Builder setId(Long id) {
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.keepon.models.ShouldKeepOnItem.Builder
        public ShouldKeepOnItem.Builder setKeepOnId(long keepOnId) {
            this.keepOnId = Long.valueOf(keepOnId);
            return this;
        }

        @Override // com.google.android.music.keepon.models.ShouldKeepOnItem.Builder
        public ShouldKeepOnItem.Builder setMusicId(long musicId) {
            this.musicId = Long.valueOf(musicId);
            return this;
        }

        @Override // com.google.android.music.keepon.models.ShouldKeepOnItem.Builder
        public ShouldKeepOnItem build() {
            String concat = this.keepOnId == null ? String.valueOf("").concat(" keepOnId") : "";
            if (this.musicId == null) {
                concat = String.valueOf(concat).concat(" musicId");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ShouldKeepOnItem(this.id, this.keepOnId.longValue(), this.musicId.longValue());
        }
    }
}
