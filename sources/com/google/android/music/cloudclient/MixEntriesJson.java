package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.Track;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class MixEntriesJson extends GenericJson {
    @Key("entries")
    public List<Track> mEntries;
}
