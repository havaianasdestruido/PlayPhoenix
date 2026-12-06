package com.google.android.music.sync.google.model;

import android.content.Context;
import android.util.Log;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.PodcastSeries;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.sync.api.MusicUrl;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SyncablePodcastSeries extends GenericJson implements MusicQueueableSyncEntity {
    @Key("art")
    public List<ImageRefJson> mArt;
    @Key("author")
    public String mAuthor;
    @Key("copyright")
    public String mCopyright;
    @Key("deleted")
    public Boolean mDeleted;
    @Key("description")
    public String mDescription;
    @Key("explicitType")
    public Integer mExplicitType;
    public long mId = 0;
    @Key("link")
    public String mLink;
    private PodcastSeries mPodcastSeries;
    @Key("seriesId")
    public String mSeriesId;
    @Key("subscribed")
    public Boolean mSubscribed;
    @Key("title")
    public String mTitle;
    @Key("totalNumEpisodes")
    public Integer mTotalNumEpisodes;
    @Key("userPreferences")
    public UserPreferences mUserPreferences;

    /* loaded from: classes.dex */
    public static class UserPreferences extends GenericJson {
        @Key("autoDownload")
        public Boolean mAutoDownload;
        @Key("notifyOnNewEpisode")
        public Boolean mNotify;
        @Key("subscribed")
        public Boolean mSubscribed;
    }

    public PodcastSeries getEncapsulatedPodcastSeries() {
        return this.mPodcastSeries;
    }

    public boolean isSubscribed() {
        Boolean bool = this.mSubscribed;
        boolean booleanValue = bool == null ? false : bool.booleanValue();
        if (!hasUserPreferences() || this.mUserPreferences.mSubscribed == null) {
            return booleanValue;
        }
        return this.mUserPreferences.mSubscribed.booleanValue();
    }

    public boolean shouldNotify() {
        return hasNotify() && this.mUserPreferences.mNotify.booleanValue();
    }

    public boolean hasUserPreferences() {
        return this.mUserPreferences != null;
    }

    public boolean hasNotify() {
        return hasUserPreferences() && this.mUserPreferences.mNotify != null;
    }

    public boolean hasSubscribed() {
        if (this.mSubscribed != null) {
            return true;
        }
        return hasUserPreferences() && this.mUserPreferences.mSubscribed != null;
    }

    public PodcastSeries formatAsPodcastSeriesForUpdate(PodcastSeries series) {
        if (series == null) {
            series = new PodcastSeries();
        }
        String str = this.mSeriesId;
        if (str != null) {
            series.setSourceId(str);
        }
        String str2 = this.mTitle;
        if (str2 != null) {
            series.setTitle(str2);
        }
        String str3 = this.mAuthor;
        if (str3 != null) {
            series.setAuthor(str3);
        }
        String str4 = this.mDescription;
        if (str4 != null) {
            series.setDescription(str4);
        }
        Integer num = this.mExplicitType;
        if (num != null) {
            series.setExplicitType(num.intValue());
        }
        List<ImageRefJson> list = this.mArt;
        if (list != null) {
            series.setArt(ProjectionUtils.encodeArtUrls(list));
        }
        String str5 = this.mCopyright;
        if (str5 != null) {
            series.setCopyright(str5);
        }
        String str6 = this.mLink;
        if (str6 != null) {
            series.setLink(str6);
        }
        Integer num2 = this.mTotalNumEpisodes;
        if (num2 != null) {
            series.setTotalNumEpisodes(num2.intValue());
        }
        if (hasSubscribed()) {
            series.setSubscribed(isSubscribed());
        }
        if (hasNotify()) {
            boolean z = shouldNotify() && !series.getNotify();
            series.setNotify(shouldNotify());
            if (z) {
                series.setNewnessTimestampMillis(new Date().getTime());
            }
        }
        series.setContinuationToken("");
        return series;
    }

    public PodcastSeries formatAsPodcastSeriesForInsert(PodcastSeries series) {
        if (series == null) {
            series = new PodcastSeries();
        }
        series.setSourceId(this.mSeriesId);
        series.setTitle(this.mTitle);
        series.setAuthor(this.mAuthor);
        series.setDescription(this.mDescription);
        Integer num = this.mExplicitType;
        series.setExplicitType(num == null ? 0 : num.intValue());
        series.setArt(ProjectionUtils.encodeArtUrls(this.mArt));
        series.setCopyright(this.mCopyright);
        series.setLink(this.mLink);
        series.setTotalNumEpisodes(this.mTotalNumEpisodes.intValue());
        series.setSubscribed(isSubscribed());
        series.setNotify(shouldNotify());
        series.setNewnessTimestampMillis(new Date().getTime());
        series.setContinuationToken("");
        return series;
    }

    public static SyncablePodcastSeries parseFromJsonInputStream(InputStream in) throws IOException {
        return (SyncablePodcastSeries) LegacyJsonUtils.parseFromJsonInputStream(SyncablePodcastSeries.class, in);
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        return "; id:" + this.mId + "; seriesId:" + this.mSeriesId + "; title:" + this.mTitle + "; author:" + this.mAuthor + "; description:" + this.mDescription + "; explicitType:" + this.mExplicitType + "; art:" + this.mArt + "; copyright:" + this.mCopyright + "; link:" + this.mLink + "; totalNumEpisodes:" + this.mTotalNumEpisodes + "; subscribed:" + isSubscribed() + "; notify:" + shouldNotify() + "; deleted:" + this.mDeleted;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public long getLocalId() {
        return this.mId;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public String getRemoteId() {
        return this.mSeriesId;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setRemoteId(String remoteId) {
        this.mSeriesId = remoteId;
    }

    public long getLastModifiedTimestamp() {
        throw new UnsupportedOperationException();
    }

    public void setLastModifiedTimestamp(long time) {
        throw new UnsupportedOperationException();
    }

    public long getCreationTimestamp() {
        throw new UnsupportedOperationException("Creation timestamp not supported");
    }

    public void setCreationTimestamp(long time) {
        throw new UnsupportedOperationException("Creation timestamp not supported");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isDeleted() {
        Boolean bool = this.mDeleted;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setIsDeleted(boolean isDeleted) {
        this.mDeleted = Boolean.valueOf(isDeleted);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String syncablePodcastSeries = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(syncablePodcastSeries).length() + 53);
            sb.append("Unable to serialize a radio station entry as JSON: ");
            sb.append(syncablePodcastSeries);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize radio station for upstream sync.", e);
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getUrl(Context context, String id) {
        return MusicUrl.forPodcastSeries(context, id);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrl(Context context) {
        return MusicUrl.forPodcastSeriesFeed(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrlAsPost(Context context) {
        return MusicUrl.forPodcastSeriesFeedAsPost(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getBatchMutationUrl(Context context) {
        return MusicUrl.forPodcastSeriesBatchMutation(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamInsert() throws InvalidDataException {
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamUpdate() throws InvalidDataException {
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamDelete() throws InvalidDataException {
    }

    public static SyncablePodcastSeries parse(PodcastSeries series) {
        SyncablePodcastSeries syncablePodcastSeries = new SyncablePodcastSeries();
        syncablePodcastSeries.mPodcastSeries = series;
        syncablePodcastSeries.mId = series.getId();
        syncablePodcastSeries.mSeriesId = series.getSourceId();
        UserPreferences userPreferences = new UserPreferences();
        userPreferences.mSubscribed = Boolean.valueOf(series.getSubscribed());
        userPreferences.mNotify = Boolean.valueOf(series.getNotify());
        syncablePodcastSeries.mUserPreferences = userPreferences;
        syncablePodcastSeries.mSubscribed = Boolean.valueOf(series.getSubscribed());
        return syncablePodcastSeries;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isInsert() {
        return !isDeleted() && this.mSeriesId == null;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isUpdate() {
        return (isDeleted() || this.mSeriesId == null) ? false : true;
    }
}
