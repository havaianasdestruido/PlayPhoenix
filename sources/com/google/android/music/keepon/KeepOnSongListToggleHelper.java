package com.google.android.music.keepon;

import android.content.ContentValues;
import android.content.Context;
import com.google.android.music.R;
import com.google.android.music.keepon.AutoValue_KeepOnSongListToggleHelper_Result;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.NautilusRadioStationSongList;
import com.google.android.music.medialist.RadioStationSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SinglePodcastEpisodeList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.models.ValidationException;
import com.google.android.music.store.AddToLibraryHelper;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class KeepOnSongListToggleHelper {

    /* loaded from: classes2.dex */
    public static abstract class Result {
        public abstract String errorMessage();

        public abstract String informationalMessage();

        public abstract SongList replacementSongList();

        public abstract boolean shouldToggle();

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            abstract Result autoBuild();

            public abstract Builder setErrorMessage(String errorMessage);

            public abstract Builder setInformationalMessage(String informationalMessage);

            public abstract Builder setReplacementSongList(SongList replacementSongList);

            public abstract Builder setShouldToggle(boolean shouldToggle);

            public Result build() {
                Result autoBuild = autoBuild();
                autoBuild.validate();
                return autoBuild;
            }
        }

        public static Builder newBuilder() {
            return new AutoValue_KeepOnSongListToggleHelper_Result.Builder();
        }

        public static Result newShouldToggleResult() {
            return newBuilder().setShouldToggle(true).build();
        }

        void validate() {
            if (errorMessage() != null && shouldToggle()) {
                throw new ValidationException("errorMessage() should not be set if shouldToggle() is true");
            }
            if (informationalMessage() != null && !shouldToggle()) {
                throw new ValidationException("informationalMessage() should not be set if shouldToggle() is false");
            }
        }
    }

    public Result toggle(Context context, SongList songList) {
        if (songList instanceof NautilusAlbumSongList) {
            return handleNautilusAlbumSongList(context, (NautilusAlbumSongList) songList);
        }
        if (songList instanceof SharedWithMeSongList) {
            return handleSharedWithMeSongList(context, (SharedWithMeSongList) songList);
        }
        if (songList instanceof RadioStationSongList) {
            return handleRadioStationSongList(context, (RadioStationSongList) songList);
        }
        if (songList instanceof NautilusRadioStationSongList) {
            return handleNautilusRadioStationSongList(context, (NautilusRadioStationSongList) songList);
        }
        if (songList instanceof SinglePodcastEpisodeList) {
            return handleSinglePodcastEpisodeList(context, (SinglePodcastEpisodeList) songList);
        }
        return Result.newShouldToggleResult();
    }

    private static Result handleNautilusAlbumSongList(Context context, NautilusAlbumSongList songList) {
        if (!songList.isAllInLibrary(context)) {
            AddToLibraryHelper.Result addToLibrary = AddToLibraryHelper.addToLibrary(context, songList);
            if (!addToLibrary.getOperationWasSuccessful()) {
                return Result.newBuilder().setShouldToggle(false).setErrorMessage(addToLibrary.getErrorMessage()).build();
            }
        }
        return Result.newShouldToggleResult();
    }

    private static Result handleSharedWithMeSongList(Context context, SharedWithMeSongList songList) {
        if (songList.canFollow(context)) {
            songList.followPlaylist(context);
            return Result.newBuilder().setShouldToggle(true).setInformationalMessage(context.getString(R.string.followed_playlist)).build();
        }
        return Result.newShouldToggleResult();
    }

    private static Result handleRadioStationSongList(Context context, RadioStationSongList songList) {
        if (!songList.isInLibrary(context) && !MusicContent.RadioStations.addRadioToLibrary(context.getContentResolver(), songList.getId())) {
            return Result.newBuilder().setShouldToggle(false).setErrorMessage(context.getString(R.string.error_downloading_radio_station)).build();
        }
        return Result.newShouldToggleResult();
    }

    private static Result handleNautilusRadioStationSongList(Context context, NautilusRadioStationSongList songList) {
        String name = songList.getName(context);
        String nautilusId = songList.getNautilusId();
        int radioStationSeedType = songList.getRadioStationSeedType();
        String artUrl = songList.getArtUrl();
        String description = songList.getDescription();
        String radioBylineText = songList.getRadioBylineText();
        String orNull = songList.getRadioContentCategory().orNull();
        long createLocalRadioStation = MusicContent.RadioStations.createLocalRadioStation(context, name, nautilusId, radioStationSeedType, artUrl, radioBylineText, orNull);
        if (!MusicContent.RadioStations.addRadioToLibrary(context.getContentResolver(), createLocalRadioStation)) {
            return Result.newBuilder().setShouldToggle(false).setErrorMessage(context.getString(R.string.error_downloading_radio_station)).build();
        }
        return Result.newBuilder().setShouldToggle(true).setReplacementSongList(new RadioStationSongList(createLocalRadioStation, null, name, description, artUrl, radioBylineText, orNull)).build();
    }

    private static Result handleSinglePodcastEpisodeList(Context context, SinglePodcastEpisodeList songList) {
        if (!(context.getContentResolver().insert(songList.getContentUri(context), new ContentValues()) != null)) {
            return Result.newBuilder().setShouldToggle(false).setErrorMessage(context.getString(R.string.error_downloading_podcast)).build();
        }
        return Result.newShouldToggleResult();
    }
}
