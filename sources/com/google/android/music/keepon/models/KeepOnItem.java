package com.google.android.music.keepon.models;

import android.os.Parcelable;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.keepon.models.C$AutoValue_KeepOnItem;

/* loaded from: classes2.dex */
public abstract class KeepOnItem implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract KeepOnItem build();

        public abstract Builder setContainerSizeInBytes(long containerSizeInBytes);

        @Deprecated
        public abstract Builder setDateAdded(long dateAdded);

        public abstract Builder setDownloadedSongCount(long downloadedSongCount);

        public abstract Builder setId(long id);

        public abstract Builder setItem(KeepOnManager.Item item);

        public abstract Builder setSongCount(long songCount);
    }

    public abstract long getContainerSizeInBytes();

    @Deprecated
    public abstract long getDateAdded();

    public abstract long getDownloadedSongCount();

    public abstract long getId();

    public abstract KeepOnManager.Item getItem();

    public abstract long getSongCount();

    public abstract Builder toBuilder();

    public static Builder newBuilder() {
        return new C$AutoValue_KeepOnItem.Builder();
    }
}
