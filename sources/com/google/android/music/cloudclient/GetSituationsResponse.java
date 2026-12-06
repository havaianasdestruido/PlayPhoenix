package com.google.android.music.cloudclient;

import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetSituationsResponse extends GenericJson {
    @Key("distilledContextWrapper")
    public DistilledContextWrapper mDistilledContextWrapper;
    @Key("primaryHeader")
    public String mPrimaryHeader;
    @Key("situations")
    public List<SituationJson> mSituations = new ArrayList();
    @Key("subHeader")
    public String mSubHeader;

    /* loaded from: classes.dex */
    public static class DistilledContextWrapper extends GenericJson {
        @Key("distilledContextToken")
        public String mDistilledContextToken;
    }
}
