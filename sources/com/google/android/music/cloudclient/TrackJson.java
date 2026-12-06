package com.google.android.music.cloudclient;

import com.google.android.music.cloudclient.ActivityEventJson;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class TrackJson extends GenericJson {
    public static final String MEDIA_TYPE_PODCAST_EPISODE = "2";
    public static final String MEDIA_TYPE_TRACK = "1";
    private static final Map<String, Integer> RATINGS_MAP;
    public static final int TRACK_ORIGIN_NOT_USER_SELECTED = 4;
    public static final int TRACK_TYPE_NAUTILUS_EPHEMERAL = 7;
    public static final int TRACK_TYPE_NAUTILUS_PERSISTENT = 8;
    public static final int TRACK_TYPE_PROMO = 6;
    public static final int TRACK_TYPE_PURCHASED = 4;
    @Key("album")
    public String mAlbum;
    @Key("albumArtRef")
    public List<ImageRefJson> mAlbumArtRef;
    @Key("albumArtist")
    public String mAlbumArtist;
    @Key("albumId")
    public String mAlbumId;
    @Key("artist")
    public String mArtist;
    @Key("artistArtRef")
    public List<ImageRefJson> mArtistArtRef;
    @Key("artistId")
    public List<String> mArtistId;
    @Key("audioAd")
    public boolean mAudioAd;
    @Key("clientId")
    public String mClientId;
    @Key("comment")
    public String mComment;
    @Key("composer")
    public String mComposer;
    @Key("genre")
    public String mGenre;
    @Key("deleted")
    public boolean mIsDeleted;
    @Key("lastRatingChangeTimestamp")
    public long mLastRatingChangeTimestamp;
    @Key("mediaType")
    public String mMediaType;
    @Deprecated
    @Key("nid")
    public String mNautilusId;
    @Key("playCount")
    public int mPlayCount;
    @Key("pid")
    public String mPodcastEpisodeId;
    @Key("primaryVideo")
    public YoutubeVideoJson mPrimaryVideo;
    @Key("rating")
    public String mRating;
    @Key("id")
    public String mRemoteId;
    @Key("storeId")
    public String mStoreId;
    @Key("title")
    public String mTitle;
    @Key("trackAvailableForPurchase")
    public boolean mTrackAvailableForPurchase;
    @Key("trackAvailableForSubscription")
    public boolean mTrackAvailableForSubscription;
    @Key("explicitType")
    public int mTrackExplicitType;
    @Key("trackOrigin")
    public List<TrackOrigin> mTrackOrigin;
    @Key("wentryid")
    public String mWentryId;
    @Key("creationTimestamp")
    public long mCreationTimestamp = -1;
    @Key("lastModifiedTimestamp")
    public long mLastModifiedTimestamp = -1;
    @Key("year")
    public int mYear = -1;
    @Key("trackNumber")
    public int mTrackNumber = -1;
    @Key("durationMillis")
    public long mDurationMillis = -1;
    @Key("beatsPerMinute")
    public int mBeatsPerMinute = -1;
    @Key("estimatedSize")
    public long mEstimatedSize = -1;
    @Key("totalDiscCount")
    public int mTotalDiscCount = -1;
    @Key("discNumber")
    public int mDiscNumber = -1;
    @Key("trackType")
    public int mTrackType = -1;

    /* loaded from: classes.dex */
    public static class TrackOrigin extends GenericJson {
        @Key("origin")
        public int mValue;
    }

    static {
        HashMap newHashMapWithExpectedSize = Maps.newHashMapWithExpectedSize(12);
        RATINGS_MAP = newHashMapWithExpectedSize;
        newHashMapWithExpectedSize.put(ActivityEventJson.RatingJson.NOT_RATED, 0);
        RATINGS_MAP.put("0", 0);
        RATINGS_MAP.put(ActivityEventJson.RatingJson.ONE_STAR, 1);
        RATINGS_MAP.put(MEDIA_TYPE_TRACK, 1);
        RATINGS_MAP.put(ActivityEventJson.RatingJson.TWO_STARS, 2);
        RATINGS_MAP.put(MEDIA_TYPE_PODCAST_EPISODE, 2);
        RATINGS_MAP.put(ActivityEventJson.RatingJson.THREE_STARS, 3);
        RATINGS_MAP.put("3", 3);
        RATINGS_MAP.put(ActivityEventJson.RatingJson.FOUR_STARS, 4);
        RATINGS_MAP.put("4", 4);
        RATINGS_MAP.put(ActivityEventJson.RatingJson.FIVE_STARS, 5);
        RATINGS_MAP.put("5", 5);
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("; remoteid:");
        sb.append(this.mRemoteId);
        sb.append("; nautilusId:");
        sb.append(this.mNautilusId);
        sb.append("; podcastId:");
        sb.append(this.mPodcastEpisodeId);
        sb.append("; wEntryId:");
        sb.append(this.mWentryId);
        sb.append("; ctime:");
        sb.append(this.mCreationTimestamp);
        sb.append("; mtime:");
        sb.append(this.mLastModifiedTimestamp);
        sb.append("; isDeleted: ");
        sb.append(this.mIsDeleted);
        sb.append("; title: ");
        sb.append(this.mTitle);
        sb.append("; artist: ");
        sb.append(this.mArtist);
        sb.append("; composer: ");
        sb.append(this.mComposer);
        sb.append("; album: ");
        sb.append(this.mAlbum);
        sb.append("; albumartist: ");
        sb.append(this.mAlbumArtist);
        sb.append("; year: ");
        sb.append(this.mYear);
        sb.append("; comment: ");
        sb.append(this.mComment);
        sb.append("; track num: ");
        sb.append(this.mTrackNumber);
        sb.append("; genre: ");
        sb.append(this.mGenre);
        sb.append("; duration: ");
        sb.append(this.mDurationMillis);
        sb.append("; albumartref: ");
        List<ImageRefJson> list = this.mAlbumArtRef;
        String str = null;
        sb.append(list == null ? null : list.toString());
        sb.append("; artistartref: ");
        List<ImageRefJson> list2 = this.mArtistArtRef;
        sb.append(list2 == null ? null : list2.toString());
        sb.append("; bpm: ");
        sb.append(this.mBeatsPerMinute);
        sb.append("; playCount: ");
        sb.append(this.mPlayCount);
        sb.append("; estimatedSize: ");
        sb.append(this.mEstimatedSize);
        sb.append("; discNumber:");
        sb.append(this.mDiscNumber);
        sb.append("; totalDiscCount:");
        sb.append(this.mTotalDiscCount);
        sb.append("; trackType:");
        sb.append(this.mTrackType);
        sb.append("; rating:");
        sb.append(this.mRating);
        sb.append("; storeId:");
        sb.append(this.mStoreId);
        sb.append("; albumId:");
        sb.append(this.mAlbumId);
        sb.append("; trackOrigin:");
        List<TrackOrigin> list3 = this.mTrackOrigin;
        sb.append(list3 == null ? null : list3.toString());
        sb.append("; clientId:");
        sb.append(this.mClientId);
        sb.append("; artistId: ");
        List<String> list4 = this.mArtistId;
        sb.append(list4 == null ? null : list4.toString());
        sb.append("; trackAvailableForPurchase: ");
        sb.append(this.mTrackAvailableForPurchase);
        sb.append("; trackAvailableForSubscription: ");
        sb.append(this.mTrackAvailableForSubscription);
        sb.append("; ratingsTimestamp: ");
        sb.append(this.mLastRatingChangeTimestamp);
        sb.append("; videoId: ");
        YoutubeVideoJson youtubeVideoJson = this.mPrimaryVideo;
        sb.append(youtubeVideoJson == null ? null : youtubeVideoJson.mId);
        sb.append("; videoThumbnailUrl: ");
        YoutubeVideoJson youtubeVideoJson2 = this.mPrimaryVideo;
        if (youtubeVideoJson2 != null && youtubeVideoJson2.mThumbnails != null && !this.mPrimaryVideo.mThumbnails.isEmpty()) {
            str = this.mPrimaryVideo.mThumbnails.get(0).mUrl;
        }
        sb.append(str);
        sb.append("; trackExplicitType: ");
        sb.append(this.mTrackExplicitType);
        sb.append("; audioAd: ");
        sb.append(this.mAudioAd);
        sb.append("; mediaType: ");
        sb.append(this.mMediaType);
        return sb.toString();
    }

    public int getRatingAsInt() {
        if (RATINGS_MAP.containsKey(this.mRating)) {
            return RATINGS_MAP.get(this.mRating).intValue();
        }
        return -1;
    }

    public void setRating(int rating) {
        this.mRating = Integer.toString(rating);
    }

    public boolean hasLockerId() {
        String str = this.mRemoteId;
        return str != null && str.length() > 0;
    }

    public boolean hasNautilusId() {
        String str = this.mNautilusId;
        return str != null && str.length() > 0;
    }

    public boolean hasPodcastEpisodeId() {
        String str = this.mPodcastEpisodeId;
        return str != null && str.length() > 0;
    }

    public String getPodcastEpisodeId() {
        return this.mPodcastEpisodeId;
    }

    public String getEffectiveRemoteId() {
        if (hasLockerId()) {
            return this.mRemoteId;
        }
        if (hasNautilusId()) {
            return getNormalizedNautilusId();
        }
        if (hasPodcastEpisodeId()) {
            return this.mPodcastEpisodeId;
        }
        return null;
    }

    public ContentIdentifier.Domain getDomain() {
        if (hasLockerId()) {
            return ContentIdentifier.Domain.DEFAULT;
        }
        if (hasNautilusId()) {
            if (ConfigUtils.isWoodstockUser()) {
                return ContentIdentifier.Domain.WOODSTOCK;
            }
            return ContentIdentifier.Domain.NAUTILUS;
        } else if (hasPodcastEpisodeId()) {
            return ContentIdentifier.Domain.PODCASTS;
        } else {
            return ContentIdentifier.Domain.DEFAULT;
        }
    }

    public int getTrackType() {
        return this.mTrackType;
    }

    public String getNormalizedNautilusId() {
        return MetajamIdUtils.IdType.TRACK.prependIdPrefixIfAbsent(this.mNautilusId);
    }
}
