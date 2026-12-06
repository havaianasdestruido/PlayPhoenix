package com.google.android.music.keepon.models;

import android.os.Parcelable;
import com.google.android.music.keepon.models.C$AutoValue_ShouldKeepOnItem;

/* loaded from: classes2.dex */
public abstract class ShouldKeepOnItem implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract ShouldKeepOnItem build();

        public abstract Builder setId(Long id);

        public abstract Builder setKeepOnId(long id);

        public abstract Builder setMusicId(long musicId);
    }

    public abstract Long getId();

    public abstract long getKeepOnId();

    public abstract long getMusicId();

    public static Builder newBuilder() {
        return new C$AutoValue_ShouldKeepOnItem.Builder();
    }
}
