package com.google.android.music.ui.notifications;

import com.google.android.music.ui.notifications.PodcastNotificationManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.ui.notifications.$AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds extends PodcastNotificationManager.PodcastSeriesAndEpisodeIds {
    private final String podcastEpisodeId;
    private final String podcastSeriesId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds(String podcastSeriesId, String podcastEpisodeId) {
        if (podcastSeriesId == null) {
            throw new NullPointerException("Null podcastSeriesId");
        }
        this.podcastSeriesId = podcastSeriesId;
        if (podcastEpisodeId == null) {
            throw new NullPointerException("Null podcastEpisodeId");
        }
        this.podcastEpisodeId = podcastEpisodeId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.music.ui.notifications.PodcastNotificationManager.PodcastSeriesAndEpisodeIds
    public String getPodcastSeriesId() {
        return this.podcastSeriesId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.music.ui.notifications.PodcastNotificationManager.PodcastSeriesAndEpisodeIds
    public String getPodcastEpisodeId() {
        return this.podcastEpisodeId;
    }

    public String toString() {
        String str = this.podcastSeriesId;
        String str2 = this.podcastEpisodeId;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length());
        sb.append("PodcastSeriesAndEpisodeIds{podcastSeriesId=");
        sb.append(str);
        sb.append(", podcastEpisodeId=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PodcastNotificationManager.PodcastSeriesAndEpisodeIds) {
            PodcastNotificationManager.PodcastSeriesAndEpisodeIds podcastSeriesAndEpisodeIds = (PodcastNotificationManager.PodcastSeriesAndEpisodeIds) o;
            return this.podcastSeriesId.equals(podcastSeriesAndEpisodeIds.getPodcastSeriesId()) && this.podcastEpisodeId.equals(podcastSeriesAndEpisodeIds.getPodcastEpisodeId());
        }
        return false;
    }

    public int hashCode() {
        return ((this.podcastSeriesId.hashCode() ^ 1000003) * 1000003) ^ this.podcastEpisodeId.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.notifications.$AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends PodcastNotificationManager.PodcastSeriesAndEpisodeIds.Builder {
        private String podcastEpisodeId;
        private String podcastSeriesId;

        @Override // com.google.android.music.ui.notifications.PodcastNotificationManager.PodcastSeriesAndEpisodeIds.Builder
        public PodcastNotificationManager.PodcastSeriesAndEpisodeIds.Builder setPodcastSeriesId(String podcastSeriesId) {
            if (podcastSeriesId == null) {
                throw new NullPointerException("Null podcastSeriesId");
            }
            this.podcastSeriesId = podcastSeriesId;
            return this;
        }

        @Override // com.google.android.music.ui.notifications.PodcastNotificationManager.PodcastSeriesAndEpisodeIds.Builder
        public PodcastNotificationManager.PodcastSeriesAndEpisodeIds.Builder setPodcastEpisodeId(String podcastEpisodeId) {
            if (podcastEpisodeId == null) {
                throw new NullPointerException("Null podcastEpisodeId");
            }
            this.podcastEpisodeId = podcastEpisodeId;
            return this;
        }

        @Override // com.google.android.music.ui.notifications.PodcastNotificationManager.PodcastSeriesAndEpisodeIds.Builder
        PodcastNotificationManager.PodcastSeriesAndEpisodeIds autoBuild() {
            String concat = this.podcastSeriesId == null ? String.valueOf("").concat(" podcastSeriesId") : "";
            if (this.podcastEpisodeId == null) {
                concat = String.valueOf(concat).concat(" podcastEpisodeId");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_PodcastNotificationManager_PodcastSeriesAndEpisodeIds(this.podcastSeriesId, this.podcastEpisodeId);
        }
    }
}
