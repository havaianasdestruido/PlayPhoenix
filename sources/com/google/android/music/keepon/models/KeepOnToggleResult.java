package com.google.android.music.keepon.models;

import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.medialist.SongList;

/* loaded from: classes2.dex */
public abstract class KeepOnToggleResult {

    /* loaded from: classes2.dex */
    public static abstract class Error {
        public abstract int errorCode();

        public abstract String errorMessage();
    }

    /* loaded from: classes2.dex */
    public static abstract class Success {
        public abstract String informationalMessage();

        public abstract KeepOnManager.Item item();

        public abstract KeepOnManager.ItemState itemState();

        public abstract SongList replacementSongList();

        public abstract SongList songList();
    }

    public abstract Error error();

    public abstract Success success();

    public static KeepOnToggleResult newSuccess(SongList songList, KeepOnManager.Item item, KeepOnManager.ItemState itemState, String informationalMessage, SongList replacementSongList) {
        return new AutoValue_KeepOnToggleResult(new AutoValue_KeepOnToggleResult_Success(songList, item, itemState, replacementSongList, informationalMessage), null);
    }

    public static KeepOnToggleResult newError(int errorCode, String errorMessage) {
        return new AutoValue_KeepOnToggleResult(null, new AutoValue_KeepOnToggleResult_Error(errorCode, errorMessage));
    }

    public static KeepOnToggleResult newError(int errorCode) {
        return newError(errorCode, null);
    }

    public static KeepOnToggleResult newNotSupportedForSongListError() {
        return newError(1);
    }

    public static KeepOnToggleResult newSubscriptionRequiredError(String errorMessage) {
        return newError(2, errorMessage);
    }

    public static KeepOnToggleResult newSelectedStorageVolumeNotFoundError() {
        return newError(3);
    }

    public static KeepOnToggleResult newSongListPreflightTaskFailedError(String userMessage) {
        return newError(4, userMessage);
    }

    public static KeepOnToggleResult newDownloadNotSupportedError(String errorMessage) {
        return newError(5, errorMessage);
    }
}
