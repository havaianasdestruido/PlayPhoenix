package com.google.android.music.ui.notifications;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.music.Factory;
import com.google.android.music.models.ValidationException;
import com.google.android.music.notifications.NotificationArtworkProvider;
import com.google.android.music.notifications.NotificationBuilder;
import com.google.android.music.store.Store;
import com.google.android.music.ui.mylibrary.PodcastEpisodeContainerActivity;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.notifications.C$AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.PodcastUtils;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;

/* loaded from: classes2.dex */
public class PodcastNotificationManager {
    private Clock mClock;
    private Context mContext;
    private NotificationArtworkProvider mNotificationArtworkProvider;
    private NotificationManager mNotificationManager;
    private Store mStore;

    /* loaded from: classes2.dex */
    public static abstract class PodcastSeriesAndEpisodeIds implements Parcelable {
        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String getPodcastEpisodeId();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String getPodcastSeriesId();

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            abstract PodcastSeriesAndEpisodeIds autoBuild();

            public abstract Builder setPodcastEpisodeId(String podcastEpisodeId);

            public abstract Builder setPodcastSeriesId(String podcastSeriesId);

            public PodcastSeriesAndEpisodeIds build() throws ValidationException {
                PodcastSeriesAndEpisodeIds autoBuild = autoBuild();
                autoBuild.validate();
                return autoBuild;
            }
        }

        void validate() throws ValidationException {
            ValidationException.throwIfEmpty("podcastSeriesId", getPodcastSeriesId());
            ValidationException.throwIfEmpty("podcastEpisodeId", getPodcastEpisodeId());
        }

        public static Builder newBuilder() {
            return new C$AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds.Builder();
        }
    }

    public PodcastNotificationManager(Clock clock, Context context, NotificationArtworkProvider notificationArtworkProvider, NotificationManager notificationManager, Store store) {
        this.mClock = clock;
        this.mContext = context;
        this.mNotificationArtworkProvider = notificationArtworkProvider;
        this.mNotificationManager = notificationManager;
        this.mStore = store;
    }

    public PodcastNotificationManager(Context context) {
        this(Factory.getClock(), context, new NotificationArtworkProvider(Factory.getArtResolver(context), context), (NotificationManager) context.getSystemService("notification"), Store.getInstance(context));
    }

    public void update() {
        for (NotificationBuilder notificationBuilder : ImmutableList.of((SinglePodcastSeriesWithNewEpisodesNotificationBuilder) new MultiplePodcastSeriesWithNewEpisodesNotificationBuilder(this.mClock, this.mContext, this.mNotificationArtworkProvider, this.mStore), new SinglePodcastSeriesWithNewEpisodesNotificationBuilder(this.mClock, this.mContext, this.mNotificationArtworkProvider, this.mStore))) {
            Optional<Notification> build = notificationBuilder.build();
            if (build.isPresent()) {
                this.mNotificationManager.notify(26, build.get());
                return;
            }
        }
        this.mNotificationManager.cancel(26);
    }

    public void handleClick(PodcastSeriesAndEpisodeIds podcastSeriesAndEpisodeIds) {
        Intent showEpisodeIntent;
        PodcastUtils.updateAllSeriesNewness(this.mContext);
        if (podcastSeriesAndEpisodeIds == null) {
            showEpisodeIntent = AppNavigation.getShowMyPodcastsScreenIntent(this.mContext);
        } else {
            showEpisodeIntent = PodcastEpisodeContainerActivity.getShowEpisodeIntent(this.mContext, podcastSeriesAndEpisodeIds.getPodcastSeriesId(), podcastSeriesAndEpisodeIds.getPodcastEpisodeId(), false);
        }
        showEpisodeIntent.setFlags(268435456);
        this.mContext.startActivity(showEpisodeIntent);
        this.mNotificationManager.cancel(26);
    }

    public void handleDismissal() {
        PodcastUtils.updateAllSeriesNewness(this.mContext);
    }
}
