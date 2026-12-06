package com.google.android.music.search;

import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.search.AutoValue_CursorSearchResult;

/* loaded from: classes2.dex */
public abstract class CursorSearchResult {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract Builder albumId(Long albumId);

        public abstract Builder albumMetajamId(String albumMetajamId);

        public abstract Builder artUrl(String artUrl);

        public abstract Builder artistId(Long artistId);

        public abstract Builder artistMetajamId(String artistMetajamId);

        public abstract CursorSearchResult build();

        public abstract Builder canonicalId(String canonicalId);

        public abstract Builder genreArtUrl(String genreArtUrl);

        public abstract Builder genreId(String genreId);

        public abstract Builder genreName(String genreName);

        public abstract Builder handlingActivityClosing(Boolean handlingActivityClosing);

        public abstract Builder mixDescriptor(MixDescriptor mixDescriptor);

        public abstract Builder normalizedRadioName(String radioName);

        public abstract Builder normalizedTitle(String title);

        public abstract Builder podcastSeriesId(String podcastSeriesId);

        public abstract Builder radioContentCategory(String radioContentCategory);

        public abstract Builder radioSeedId(String radioSeedId);

        public abstract Builder radioSeedType(Integer radioSeedType);

        public abstract Builder resultType(Integer resultType);

        public abstract Builder searchName(String searchName);

        public abstract Builder songList(SongList songList);

        public abstract Builder trackMetajamId(String trackMetajamId);

        public abstract Builder trackSongId(Long trackSongId);
    }

    public abstract Long albumId();

    public abstract String albumMetajamId();

    public abstract String artUrl();

    public abstract Long artistId();

    public abstract String artistMetajamId();

    public abstract String canonicalId();

    public abstract String genreArtUrl();

    public abstract String genreId();

    public abstract String genreName();

    public abstract Boolean handlingActivityClosing();

    public abstract MixDescriptor mixDescriptor();

    public abstract String normalizedRadioName();

    public abstract String normalizedTitle();

    public abstract String podcastSeriesId();

    public abstract String radioContentCategory();

    public abstract String radioSeedId();

    public abstract Integer radioSeedType();

    public abstract Integer resultType();

    public abstract String searchName();

    public abstract SongList songList();

    public abstract String trackMetajamId();

    public abstract Long trackSongId();

    public static Builder newBuilder() {
        return new AutoValue_CursorSearchResult.Builder();
    }
}
