package com.google.android.music.deeplink;

import android.content.Context;
import com.google.android.music.deeplink.AutoValue_UrlPlayAction_Input;
import com.google.android.music.deeplink.AutoValue_UrlPlayAction_Result;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.preferences.MusicPreferences;

/* loaded from: classes.dex */
public abstract class UrlPlayAction implements UrlAction<UrlPlayAction.Input, UrlPlayAction.Result> {

    /* loaded from: classes.dex */
    public static abstract class Result {

        /* loaded from: classes.dex */
        public static abstract class Builder {
            public abstract Result build();

            public abstract Builder setMixDescriptor(MixDescriptor mixDescriptor);

            public abstract Builder setPlayWhenReady(boolean playWhenReady);

            public abstract Builder setSongList(SongList songList);
        }

        public abstract MixDescriptor getMixDescriptor();

        public abstract boolean getPlayWhenReady();

        public abstract SongList getSongList();

        public static Builder newBuilder() {
            return new AutoValue_UrlPlayAction_Result.Builder();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Input {

        /* loaded from: classes.dex */
        public static abstract class Builder {
            public abstract Input build();

            public abstract Builder setContext(final Context context);

            public abstract Builder setMusicPreferences(MusicPreferences preferences);

            public abstract Builder setOpenMetajamItemCallback(OpenMetajamItemCallback callback);

            public abstract Builder setPlayWhenReady(boolean playWhenReady);
        }

        public abstract Context getContext();

        public abstract MusicPreferences getMusicPreferences();

        public abstract OpenMetajamItemCallback getOpenMetajamItemCallback();

        public abstract boolean getPlayWhenReady();

        public static Builder newBuilder() {
            return new AutoValue_UrlPlayAction_Input.Builder();
        }
    }
}
