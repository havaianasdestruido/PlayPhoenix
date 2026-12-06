package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RadioFeedResponse extends GenericJson {
    @Key("data")
    public RadioData mRadioData;

    /* loaded from: classes.dex */
    public static class RadioData extends GenericJson {
        @Key("currentTimestampMillis")
        public long mCurrentTimestampMillis;
        @Key("endOfFeed")
        public boolean mEndOfFeed;
        @Key("radioConstraints")
        public RadioConstraints mRadioConstraints;
        @Key("stations")
        public List<SyncableRadioStation> mRadioStations = new ArrayList();
    }

    public List<Track> getFirstStationTracks() {
        RadioData radioData = this.mRadioData;
        if (radioData != null && radioData.mRadioStations != null && !this.mRadioData.mRadioStations.isEmpty() && this.mRadioData.mRadioStations.get(0) != null) {
            return this.mRadioData.mRadioStations.get(0).mTracks;
        }
        return null;
    }
}
