package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.SyncableRadioStation;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetStationsResponse extends GenericJson {
    @Key("stations")
    public List<SyncableRadioStation> mStations = new ArrayList();
}
