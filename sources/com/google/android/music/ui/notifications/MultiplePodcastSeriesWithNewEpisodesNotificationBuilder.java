package com.google.android.music.ui.notifications;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.v4.app.NotificationCompat;
import com.google.android.music.R;
import com.google.android.music.notifications.NotificationArtworkProvider;
import com.google.android.music.notifications.NotificationBuilder;
import com.google.android.music.notifications.NotificationUtils;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.PodcastEpisode;
import com.google.android.music.store.PodcastSeries;
import com.google.android.music.store.Store;
import com.google.android.music.utils.Clock;
import com.google.common.base.Optional;
import java.util.List;

/* loaded from: classes2.dex */
public class MultiplePodcastSeriesWithNewEpisodesNotificationBuilder implements NotificationBuilder {
    private Clock mClock;
    private Context mContext;
    private NotificationArtworkProvider mNotificationArtworkProvider;
    private Store mStore;

    public MultiplePodcastSeriesWithNewEpisodesNotificationBuilder(Clock clock, Context context, NotificationArtworkProvider notificationArtworkProvider, Store store) {
        this.mClock = clock;
        this.mContext = context;
        this.mNotificationArtworkProvider = notificationArtworkProvider;
        this.mStore = store;
    }

    @Override // com.google.android.music.notifications.NotificationBuilder
    public Optional<Notification> build() {
        int numberOfNewPodcastEpisodes = getNumberOfNewPodcastEpisodes();
        List<PodcastSeries> upToThreePodcastSeriesWithNewEpisodes = getUpToThreePodcastSeriesWithNewEpisodes();
        if (upToThreePodcastSeriesWithNewEpisodes.size() < 2) {
            return Optional.absent();
        }
        PodcastSeries podcastSeries = upToThreePodcastSeriesWithNewEpisodes.get(0);
        PodcastSeries podcastSeries2 = upToThreePodcastSeriesWithNewEpisodes.get(1);
        int i = R.string.notification_series_from_2;
        if (upToThreePodcastSeriesWithNewEpisodes.size() > 2) {
            i = R.string.notification_series_from_2plus;
        }
        String string = this.mContext.getString(i, podcastSeries.getTitle(), podcastSeries2.getTitle());
        String quantityString = this.mContext.getResources().getQuantityString(R.plurals.Nnewpodcastepisodes, numberOfNewPodcastEpisodes, Integer.valueOf(numberOfNewPodcastEpisodes));
        Context context = this.mContext;
        PendingIntent newBroadcastPendingIntent = NotificationUtils.newBroadcastPendingIntent(context, PodcastNotificationBroadcastReceiver.newNotificationClickedIntent(context));
        Context context2 = this.mContext;
        NotificationCompat.Builder deleteIntent = NotificationUtils.makeBasePodcastNotificationBuilder(this.mContext, this.mClock).setContentTitle(quantityString).setContentText(string).setContentIntent(newBroadcastPendingIntent).setDeleteIntent(NotificationUtils.newBroadcastPendingIntent(context2, PodcastNotificationBroadcastReceiver.newNotificationDismissedIntent(context2)));
        Optional<Bitmap> podcastSeriesArtwork = this.mNotificationArtworkProvider.getPodcastSeriesArtwork(podcastSeries);
        if (podcastSeriesArtwork.isPresent()) {
            deleteIntent.setLargeIcon(podcastSeriesArtwork.get());
        }
        return Optional.of(deleteIntent.build());
    }

    private int getNumberOfNewPodcastEpisodes() {
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            return PodcastEpisode.getNumberOfNewEpisodes(beginRead);
        } finally {
            this.mStore.endRead(beginRead);
        }
    }

    private List<PodcastSeries> getUpToThreePodcastSeriesWithNewEpisodes() {
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            return PodcastSeries.getTopNewSeries(beginRead, 3);
        } finally {
            this.mStore.endRead(beginRead);
        }
    }
}
