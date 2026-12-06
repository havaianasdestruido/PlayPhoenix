package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.RadioSeed;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class ListenNowRadioStationJson extends GenericJson {
    @Key("description")
    public String mDescription;
    @Key("highlight_color")
    public String mHighlightColor;
    @Key("id")
    public RadioStationIdJson mId;
    @Key("title")
    public String mName;
    @Key("profile_image")
    public ImageRefJson mProfileImage;

    /* loaded from: classes.dex */
    public static class RadioStationIdJson extends GenericJson {
        @Key("id")
        public String mId;
        @Key("seeds")
        public List<RadioSeed> mSeeds = new ArrayList();
    }
}
