package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RadioConstraints extends GenericJson {
    @Key("prefetchLeadTimeMillis")
    public long mPrefetchLeadTimeMillis;
    @Key("prefetchesAllowed")
    public int mPrefetchesAllowed;
    @Key("skipEnforcementPeriodMillis")
    public long mSkipEnforcementPeriodMillis;
    @Key("skipsAllowed")
    public int mSkipsAllowed;
}
