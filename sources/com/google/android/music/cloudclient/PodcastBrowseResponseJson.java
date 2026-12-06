package com.google.android.music.cloudclient;

import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class PodcastBrowseResponseJson extends GenericJson {
    @Key("series")
    public List<PodcastSeries> series = new ArrayList();

    public boolean isValid() {
        List<PodcastSeries> list = this.series;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
