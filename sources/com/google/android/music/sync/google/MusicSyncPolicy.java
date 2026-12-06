package com.google.android.music.sync.google;

import android.content.Context;
import com.google.android.music.Feature;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.google.AutoValue_MusicSyncPolicy_MusicSyncPolicyContext;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class MusicSyncPolicy {
    private final MusicSyncPolicyContext mMSPContext;

    /* loaded from: classes2.dex */
    public static abstract class MusicSyncPolicyContext {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract MusicSyncPolicyContext build();

            public abstract Builder setAcceptedUser(boolean isAcceptedUser);

            public abstract Builder setAdaptiveHomeEnabled(boolean isAdaptiveHomeEnabled);

            public abstract Builder setNautilus(boolean isNautilus);

            public abstract Builder setPodcastSyncEnabled(boolean isPodcastSyncEnabled);

            public abstract Builder setPodcastsEnabled(boolean isPodcastsEnabled);

            public abstract Builder setUserActive(boolean isUserActive);

            public abstract Builder setWoodstockUser(boolean isWoodstockUser);
        }

        public abstract boolean isAcceptedUser();

        public abstract boolean isAdaptiveHomeEnabled();

        public abstract boolean isNautilus();

        public abstract boolean isPodcastSyncEnabled();

        public abstract boolean isPodcastsEnabled();

        public abstract boolean isUserActive();

        public abstract boolean isWoodstockUser();

        public static Builder newBuilder() {
            return new AutoValue_MusicSyncPolicy_MusicSyncPolicyContext.Builder();
        }
    }

    public static MusicSyncPolicyContext createMusicSyncPolicyContext(Context context, MusicPreferences prefs) {
        return createMusicSyncPolicyContext(context, prefs, false);
    }

    public static MusicSyncPolicyContext createMusicSyncPolicyContext(Context context, MusicPreferences prefs, boolean ignoreIsUserActive) {
        return MusicSyncPolicyContext.newBuilder().setNautilus(prefs.isNautilusEnabled()).setAcceptedUser(ConfigUtils.isAcceptedUser()).setWoodstockUser(prefs.isWoodstockEnabled()).setUserActive(ignoreIsUserActive || prefs.isUserActiveForSync()).setPodcastsEnabled(Feature.get().isPodcastsEnabled()).setPodcastSyncEnabled(Feature.get().isPodcastSyncEnabled()).setAdaptiveHomeEnabled(Feature.get().isAdaptiveHomeEnabled()).build();
    }

    public MusicSyncPolicy(MusicSyncPolicyContext musicSyncPolicyContext) {
        Preconditions.checkNotNull(musicSyncPolicyContext);
        this.mMSPContext = musicSyncPolicyContext;
    }

    public boolean canSyncTracks() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && this.mMSPContext.isAcceptedUser());
    }

    public boolean canSyncPlaylists() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && this.mMSPContext.isAcceptedUser());
    }

    public boolean canSyncPlaylistEntries() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && this.mMSPContext.isAcceptedUser());
    }

    public boolean canSyncRadioStations() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && (this.mMSPContext.isAcceptedUser() || this.mMSPContext.isWoodstockUser()));
    }

    public boolean canSyncEphemeralTop() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && this.mMSPContext.isWoodstockUser());
    }

    public boolean canSyncDismissedItems() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && (this.mMSPContext.isAcceptedUser() || this.mMSPContext.isWoodstockUser()));
    }

    public boolean canSyncCloudQueue() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && this.mMSPContext.isAcceptedUser());
    }

    public boolean canSyncListenNowRecommendations() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && this.mMSPContext.isWoodstockUser());
    }

    public boolean canSyncSuggestedMixes() {
        return this.mMSPContext.isNautilus() || (this.mMSPContext.isUserActive() && this.mMSPContext.isAcceptedUser() && !this.mMSPContext.isWoodstockUser());
    }

    public boolean canSyncPodcastEpisodes() {
        return this.mMSPContext.isPodcastsEnabled() && this.mMSPContext.isPodcastSyncEnabled() && (this.mMSPContext.isNautilus() || this.mMSPContext.isUserActive());
    }

    public boolean canSyncPodcastSeries() {
        return this.mMSPContext.isPodcastsEnabled() && this.mMSPContext.isPodcastSyncEnabled() && (this.mMSPContext.isNautilus() || this.mMSPContext.isUserActive());
    }

    public boolean canSyncInnerjamDismissals() {
        return this.mMSPContext.isAdaptiveHomeEnabled() && (this.mMSPContext.isNautilus() || this.mMSPContext.isUserActive());
    }
}
