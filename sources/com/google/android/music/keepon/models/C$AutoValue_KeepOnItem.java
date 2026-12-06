package com.google.android.music.keepon.models;

import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.keepon.models.KeepOnItem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.keepon.models.$AutoValue_KeepOnItem  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_KeepOnItem extends KeepOnItem {
    private final long containerSizeInBytes;
    private final long dateAdded;
    private final long downloadedSongCount;
    private final long id;
    private final KeepOnManager.Item item;
    private final long songCount;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_KeepOnItem(long id, KeepOnManager.Item item, long songCount, long downloadedSongCount, long containerSizeInBytes, long dateAdded) {
        this.id = id;
        if (item == null) {
            throw new NullPointerException("Null item");
        }
        this.item = item;
        this.songCount = songCount;
        this.downloadedSongCount = downloadedSongCount;
        this.containerSizeInBytes = containerSizeInBytes;
        this.dateAdded = dateAdded;
    }

    @Override // com.google.android.music.keepon.models.KeepOnItem
    public long getId() {
        return this.id;
    }

    @Override // com.google.android.music.keepon.models.KeepOnItem
    public KeepOnManager.Item getItem() {
        return this.item;
    }

    @Override // com.google.android.music.keepon.models.KeepOnItem
    public long getSongCount() {
        return this.songCount;
    }

    @Override // com.google.android.music.keepon.models.KeepOnItem
    public long getDownloadedSongCount() {
        return this.downloadedSongCount;
    }

    @Override // com.google.android.music.keepon.models.KeepOnItem
    public long getContainerSizeInBytes() {
        return this.containerSizeInBytes;
    }

    @Override // com.google.android.music.keepon.models.KeepOnItem
    @Deprecated
    public long getDateAdded() {
        return this.dateAdded;
    }

    public String toString() {
        long j = this.id;
        String valueOf = String.valueOf(this.item);
        long j2 = this.songCount;
        long j3 = this.downloadedSongCount;
        long j4 = this.containerSizeInBytes;
        long j5 = this.dateAdded;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 191);
        sb.append("KeepOnItem{id=");
        sb.append(j);
        sb.append(", item=");
        sb.append(valueOf);
        sb.append(", songCount=");
        sb.append(j2);
        sb.append(", downloadedSongCount=");
        sb.append(j3);
        sb.append(", containerSizeInBytes=");
        sb.append(j4);
        sb.append(", dateAdded=");
        sb.append(j5);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof KeepOnItem) {
            KeepOnItem keepOnItem = (KeepOnItem) o;
            return this.id == keepOnItem.getId() && this.item.equals(keepOnItem.getItem()) && this.songCount == keepOnItem.getSongCount() && this.downloadedSongCount == keepOnItem.getDownloadedSongCount() && this.containerSizeInBytes == keepOnItem.getContainerSizeInBytes() && this.dateAdded == keepOnItem.getDateAdded();
        }
        return false;
    }

    public int hashCode() {
        long j = this.id;
        long j2 = this.songCount;
        long j3 = this.downloadedSongCount;
        long j4 = this.containerSizeInBytes;
        long j5 = this.dateAdded;
        return ((int) (j5 ^ (j5 >>> 32))) ^ ((((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.item.hashCode()) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003);
    }

    @Override // com.google.android.music.keepon.models.KeepOnItem
    public KeepOnItem.Builder toBuilder() {
        return new Builder(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.keepon.models.$AutoValue_KeepOnItem$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends KeepOnItem.Builder {
        private Long containerSizeInBytes;
        private Long dateAdded;
        private Long downloadedSongCount;
        private Long id;
        private KeepOnManager.Item item;
        private Long songCount;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder() {
        }

        private Builder(KeepOnItem source) {
            this.id = Long.valueOf(source.getId());
            this.item = source.getItem();
            this.songCount = Long.valueOf(source.getSongCount());
            this.downloadedSongCount = Long.valueOf(source.getDownloadedSongCount());
            this.containerSizeInBytes = Long.valueOf(source.getContainerSizeInBytes());
            this.dateAdded = Long.valueOf(source.getDateAdded());
        }

        @Override // com.google.android.music.keepon.models.KeepOnItem.Builder
        public KeepOnItem.Builder setId(long id) {
            this.id = Long.valueOf(id);
            return this;
        }

        @Override // com.google.android.music.keepon.models.KeepOnItem.Builder
        public KeepOnItem.Builder setItem(KeepOnManager.Item item) {
            if (item == null) {
                throw new NullPointerException("Null item");
            }
            this.item = item;
            return this;
        }

        @Override // com.google.android.music.keepon.models.KeepOnItem.Builder
        public KeepOnItem.Builder setSongCount(long songCount) {
            this.songCount = Long.valueOf(songCount);
            return this;
        }

        @Override // com.google.android.music.keepon.models.KeepOnItem.Builder
        public KeepOnItem.Builder setDownloadedSongCount(long downloadedSongCount) {
            this.downloadedSongCount = Long.valueOf(downloadedSongCount);
            return this;
        }

        @Override // com.google.android.music.keepon.models.KeepOnItem.Builder
        public KeepOnItem.Builder setContainerSizeInBytes(long containerSizeInBytes) {
            this.containerSizeInBytes = Long.valueOf(containerSizeInBytes);
            return this;
        }

        @Override // com.google.android.music.keepon.models.KeepOnItem.Builder
        public KeepOnItem.Builder setDateAdded(long dateAdded) {
            this.dateAdded = Long.valueOf(dateAdded);
            return this;
        }

        @Override // com.google.android.music.keepon.models.KeepOnItem.Builder
        public KeepOnItem build() {
            String concat = this.id == null ? String.valueOf("").concat(" id") : "";
            if (this.item == null) {
                concat = String.valueOf(concat).concat(" item");
            }
            if (this.songCount == null) {
                concat = String.valueOf(concat).concat(" songCount");
            }
            if (this.downloadedSongCount == null) {
                concat = String.valueOf(concat).concat(" downloadedSongCount");
            }
            if (this.containerSizeInBytes == null) {
                concat = String.valueOf(concat).concat(" containerSizeInBytes");
            }
            if (this.dateAdded == null) {
                concat = String.valueOf(concat).concat(" dateAdded");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_KeepOnItem(this.id.longValue(), this.item, this.songCount.longValue(), this.downloadedSongCount.longValue(), this.containerSizeInBytes.longValue(), this.dateAdded.longValue());
        }
    }
}
