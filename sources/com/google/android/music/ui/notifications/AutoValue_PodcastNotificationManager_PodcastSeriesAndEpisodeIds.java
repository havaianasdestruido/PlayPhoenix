package com.google.android.music.ui.notifications;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds extends C$AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds {
    public static final Parcelable.Creator<AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds> CREATOR = new Parcelable.Creator<AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds>() { // from class: com.google.android.music.ui.notifications.AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds createFromParcel(Parcel in) {
            return new AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds(in.readString(), in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds[] newArray(int size) {
            return new AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds(String podcastSeriesId, String podcastEpisodeId) {
        super(podcastSeriesId, podcastEpisodeId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getPodcastSeriesId());
        dest.writeString(getPodcastEpisodeId());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
