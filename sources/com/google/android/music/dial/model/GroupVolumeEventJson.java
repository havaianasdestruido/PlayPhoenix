package com.google.android.music.dial.model;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GroupVolumeEventJson extends GenericJson {
    @Key("muted")
    public boolean mMuted;
    @Key("volume")
    public int mVolume;
}
