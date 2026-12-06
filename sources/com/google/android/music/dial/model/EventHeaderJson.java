package com.google.android.music.dial.model;

import android.support.v4.app.NotificationCompat;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class EventHeaderJson extends GenericJson {
    @Key("cmdId")
    public String mCmdId;
    @Key(NotificationCompat.CATEGORY_EVENT)
    public String mEvent;
    @Key("namespace")
    public String mNamespace;
    @Key("response")
    public String mResponse;
}
