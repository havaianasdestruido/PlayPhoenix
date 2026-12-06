package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.SyncableRadioStation;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SituationJson extends GenericJson {
    @Key("description")
    public String mDescription;
    @Key("id")
    public String mId;
    @Key("imageUrl")
    public String mImageUrl;
    @Key("podcastOnly")
    public boolean mPodcastOnly;
    @Key("situations")
    public List<SituationJson> mSituations = new ArrayList();
    @Key("stations")
    public List<SyncableRadioStation> mStations = new ArrayList();
    @Key("title")
    public String mTitle;
    @Key("wideImageUrl")
    public String mWideImageUrl;
}
