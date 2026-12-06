package com.google.android.music.wear;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class WearMediaList {
    public final String artistName;
    public final boolean complete;
    public final long id;
    public final String title;
    public final MediaListType type;

    /* loaded from: classes2.dex */
    public enum MediaListType {
        PLAYLIST,
        ALBUM,
        AUTO_PLAYLIST,
        RADIO,
        SIDELOADED_ALBUM,
        SIDELOADED_PLAYLIST
    }

    public WearMediaList(long id, String title, MediaListType type, String artistName, boolean complete) {
        this.id = id;
        this.title = (String) Preconditions.checkNotNull(title, "title cannot be null");
        this.type = (MediaListType) Preconditions.checkNotNull(type, "type cannot be null");
        Preconditions.checkArgument((type == MediaListType.ALBUM && artistName == null) ? false : true, "artistName must be set for an album");
        this.artistName = artistName;
        this.complete = complete;
    }

    public boolean isSideloaded() {
        return this.type == MediaListType.SIDELOADED_ALBUM || this.type == MediaListType.SIDELOADED_PLAYLIST;
    }

    public String getCollectionIdUsedOnWatch() {
        String mediaListType = this.type.toString();
        long j = this.id;
        StringBuilder sb = new StringBuilder(String.valueOf(mediaListType).length() + 20);
        sb.append(mediaListType);
        sb.append(j);
        return sb.toString();
    }

    public String toString() {
        return MoreObjects.toStringHelper(getClass()).add("id", this.id).add("type", this.type).add("title", this.title).add("artistName", this.artistName).add("complete", this.complete).toString();
    }

    public boolean equals(Object o) {
        if (o instanceof WearMediaList) {
            if (o == this) {
                return true;
            }
            WearMediaList wearMediaList = (WearMediaList) o;
            return this.id == wearMediaList.id && Objects.equal(this.type, wearMediaList.type) && Objects.equal(this.title, wearMediaList.title) && Objects.equal(this.artistName, wearMediaList.artistName) && this.complete == wearMediaList.complete;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(Long.valueOf(this.id), this.type, this.title);
    }
}
