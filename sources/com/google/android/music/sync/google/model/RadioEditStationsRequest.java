package com.google.android.music.sync.google.model;

import android.content.Context;
import com.google.android.gsf.Gservices;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RadioEditStationsRequest extends GenericJson {
    @Key("mutations")
    public List<MutateRadioStationRequest> mMutableRadioStationRequests = new ArrayList();

    /* loaded from: classes.dex */
    public static class MutateRadioStationRequest extends GenericJson {
        @Key("createOrGet")
        public SyncableRadioStation mCreateOrGetRadioStation;
        @Key("create")
        public SyncableRadioStation mCreateRadioStation;
        @Key("delete")
        public String mDeleteId;
        @Key("includeFeed")
        public boolean mIncludeFeed;
        @Key("numEntries")
        public int mNumEntries;
        @Key("searchEntryContext")
        public String mSearchEntryContext;
        @Key("update")
        public SyncableRadioStation mUpdateRadioStation;
        @Key("params")
        public UserFeedParams mUserFeedParams;
    }

    /* loaded from: classes.dex */
    public static class UserFeedParams extends GenericJson {
        @Key("contentFilter")
        public int mContentFilter;
        @Key("languageCode")
        public String mLanguageCode;
    }

    public void addRequest(MutateRadioStationRequest request) {
        this.mMutableRadioStationRequests.add(request);
    }

    public static byte[] serialize(Context context, SyncableRadioStation syncableRadioStation, boolean includeFeed, int maxEntries, int contentFilter, String searchEntryContext) throws IOException {
        RadioEditStationsRequest radioEditStationsRequest = new RadioEditStationsRequest();
        MutateRadioStationRequest mutateRadioStationRequest = new MutateRadioStationRequest();
        if (Gservices.getBoolean(context.getContentResolver(), "music_enable_radio_create_or_get", true)) {
            mutateRadioStationRequest.mCreateOrGetRadioStation = syncableRadioStation;
        } else {
            mutateRadioStationRequest.mCreateRadioStation = syncableRadioStation;
        }
        mutateRadioStationRequest.mIncludeFeed = includeFeed;
        mutateRadioStationRequest.mNumEntries = maxEntries;
        mutateRadioStationRequest.mUserFeedParams = new UserFeedParams();
        mutateRadioStationRequest.mUserFeedParams.mContentFilter = contentFilter;
        mutateRadioStationRequest.mSearchEntryContext = searchEntryContext;
        radioEditStationsRequest.mMutableRadioStationRequests.add(mutateRadioStationRequest);
        return LegacyJsonUtils.toJsonByteArray(radioEditStationsRequest);
    }

    public static byte[] serializeForUpdate(Context context, SyncableRadioStation syncableRadioStation) throws IOException {
        RadioEditStationsRequest radioEditStationsRequest = new RadioEditStationsRequest();
        MutateRadioStationRequest mutateRadioStationRequest = new MutateRadioStationRequest();
        mutateRadioStationRequest.mUpdateRadioStation = syncableRadioStation;
        radioEditStationsRequest.mMutableRadioStationRequests.add(mutateRadioStationRequest);
        return LegacyJsonUtils.toJsonByteArray(radioEditStationsRequest);
    }
}
