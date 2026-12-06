package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetTopChartResponse extends GenericJson {
    @Key("chart")
    public TopChartJson mTopChart;
    @Key("header")
    public TopChartHeaderJson mTopChartHeader;
}
