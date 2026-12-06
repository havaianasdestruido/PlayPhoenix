package com.google.android.music.icing;

import com.google.android.music.icing.AutoValue_IcingAlbum;

/* loaded from: classes2.dex */
public abstract class IcingAlbum {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract IcingAlbum build();

        public abstract Builder setArtistName(String artistName);

        public abstract Builder setId(String id);

        public abstract Builder setName(String name);

        public abstract Builder setUrl(String url);

        public abstract Builder setVersion(int version);
    }

    public abstract String getArtistName();

    public abstract String getId();

    public abstract String getName();

    public abstract String getUrl();

    public abstract int getVersion();

    public static Builder newBuilder() {
        return new AutoValue_IcingAlbum.Builder();
    }
}
