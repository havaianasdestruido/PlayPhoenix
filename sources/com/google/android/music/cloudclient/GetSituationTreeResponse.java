package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetSituationTreeResponse extends GenericJson {
    @Key("situation")
    public SituationJson mSituation;
}
