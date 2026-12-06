package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class CloudQueuePlaySettingsJson extends GenericJson {
    @Key("contentFilter")
    public int mContentFilter;
    @Key("mode")
    public int mMode;
    @Key("radioContainerKey")
    public String mRadioContainerKey;
    @Key("shuffled")
    public boolean mShuffled;
    @Key("version")
    public Long mVersion;
}
