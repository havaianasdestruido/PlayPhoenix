package com.google.android.music.cloudclient;

import com.google.android.music.cloudclient.ActivityEventContextJson;
import com.google.android.music.cloudclient.ActivityEventJson;
import com.google.android.music.cloudclient.RemoteTrackId;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.Store;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RecordRealTimeUserActivityRequestJson extends GenericJson {
    @Key("events")
    public List<ActivityEventJson> mActivityEvents = new ArrayList();
    @Key("clientTimeMillis")
    public long mClientTimeMillis;
    @Key("sessionToken")
    public String mSessionToken;

    public static byte[] serializePlayPositionEvent(RemoteTrackId trackId, long playTimeMillis, ContainerDescriptor descriptor) throws IOException {
        ActivityEventJson.PlayPositionJson playPositionJson = new ActivityEventJson.PlayPositionJson();
        playPositionJson.mPlayTimeMillis = playTimeMillis;
        playPositionJson.mActivityEventContext = new ActivityEventContextJson();
        if (descriptor.getType() == ContainerDescriptor.Type.PODCAST_SERIES) {
            playPositionJson.mActivityEventContext.mSeriesId = new ActivityEventContextJson.SeriesIdJson();
            playPositionJson.mActivityEventContext.mSeriesId.mMetajamCompactKey = descriptor.getExternalId();
        } else if (descriptor.getType() == ContainerDescriptor.Type.PODCAST_PODLIST) {
            playPositionJson.mActivityEventContext.mPodlistId = new ActivityEventContextJson.PodlistIdJson();
            playPositionJson.mActivityEventContext.mPodlistId.mMetajamCompactKey = descriptor.getExternalId();
        } else {
            throw new IllegalStateException("only podlists and series support position updates.");
        }
        ActivityEventJson initializeActivityEventJson = initializeActivityEventJson(trackId);
        initializeActivityEventJson.mDetails.mPlayPosition = playPositionJson;
        RecordRealTimeUserActivityRequestJson recordRealTimeUserActivityRequestJson = new RecordRealTimeUserActivityRequestJson();
        recordRealTimeUserActivityRequestJson.mActivityEvents.add(initializeActivityEventJson);
        recordRealTimeUserActivityRequestJson.mClientTimeMillis = System.currentTimeMillis();
        return LegacyJsonUtils.toJsonByteArray(recordRealTimeUserActivityRequestJson);
    }

    private static ActivityEventJson initializeActivityEventJson(RemoteTrackId trackId) {
        ActivityEventJson activityEventJson = new ActivityEventJson();
        activityEventJson.mCreatedTimestampMillis = System.currentTimeMillis();
        activityEventJson.mEventId = Store.generateClientId();
        activityEventJson.mDetails = new ActivityEventJson.DetailsJson();
        activityEventJson.mTrackId = new ActivityEventJson.TrackIdJson();
        if (trackId.getType() == RemoteTrackId.Type.LOCKER) {
            activityEventJson.mTrackId.mLockerId = trackId.getRemoteId();
        } else {
            activityEventJson.mTrackId.mMetajamCompactKey = trackId.getRemoteId();
        }
        return activityEventJson;
    }

    public static byte[] serializeSkipEvent(RemoteTrackId trackId, String stationId, boolean isIFL, String sessionToken, String wentryId) throws IOException {
        ActivityEventJson.SkipJson skipJson = new ActivityEventJson.SkipJson();
        skipJson.mWentryId = wentryId;
        skipJson.mActivityEventContext = new ActivityEventContextJson();
        skipJson.mActivityEventContext.mRadioIdJson = new ActivityEventContextJson.RadioIdJson();
        if (isIFL) {
            skipJson.mActivityEventContext.mRadioIdJson.mFeelingLucky = ActivityEventContextJson.RadioIdJson.LUCKY_VALUE;
        } else {
            skipJson.mActivityEventContext.mRadioIdJson.mRadioId = stationId;
        }
        ActivityEventJson initializeActivityEventJson = initializeActivityEventJson(trackId);
        initializeActivityEventJson.mDetails.mSkip = skipJson;
        RecordRealTimeUserActivityRequestJson recordRealTimeUserActivityRequestJson = new RecordRealTimeUserActivityRequestJson();
        recordRealTimeUserActivityRequestJson.mActivityEvents.add(initializeActivityEventJson);
        recordRealTimeUserActivityRequestJson.mSessionToken = sessionToken;
        recordRealTimeUserActivityRequestJson.mClientTimeMillis = System.currentTimeMillis();
        return LegacyJsonUtils.toJsonByteArray(recordRealTimeUserActivityRequestJson);
    }

    public static byte[] serializeEvents(List<ActivityEventJson> activityEvents, String sessionToken) throws IOException {
        RecordRealTimeUserActivityRequestJson recordRealTimeUserActivityRequestJson = new RecordRealTimeUserActivityRequestJson();
        recordRealTimeUserActivityRequestJson.mActivityEvents = activityEvents;
        recordRealTimeUserActivityRequestJson.mSessionToken = sessionToken;
        recordRealTimeUserActivityRequestJson.mClientTimeMillis = System.currentTimeMillis();
        return LegacyJsonUtils.toJsonByteArray(recordRealTimeUserActivityRequestJson);
    }

    public static byte[] serializeRatingEvent(RemoteTrackId trackId, int rating, ActivityEventContextJson activityEventContextJson) throws IOException {
        ActivityEventJson.RatingJson ratingJson = new ActivityEventJson.RatingJson();
        ratingJson.mRating = ActivityEventJson.RatingJson.schemaToCloudValue(rating);
        ratingJson.mActivityEventContext = activityEventContextJson;
        ActivityEventJson initializeActivityEventJson = initializeActivityEventJson(trackId);
        initializeActivityEventJson.mDetails.mRating = ratingJson;
        RecordRealTimeUserActivityRequestJson recordRealTimeUserActivityRequestJson = new RecordRealTimeUserActivityRequestJson();
        recordRealTimeUserActivityRequestJson.mActivityEvents.add(initializeActivityEventJson);
        recordRealTimeUserActivityRequestJson.mClientTimeMillis = System.currentTimeMillis();
        return LegacyJsonUtils.toJsonByteArray(recordRealTimeUserActivityRequestJson);
    }
}
