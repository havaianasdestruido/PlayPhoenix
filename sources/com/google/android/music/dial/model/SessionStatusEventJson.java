package com.google.android.music.dial.model;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SessionStatusEventJson extends GenericJson {
    @Key("customData")
    public String mCustomData;
    @Key("sessionCreated")
    public boolean mSessionCreated;
    @Key("sessionId")
    public String mSessionId;
    @Key("sessionState")
    public String mSessionState;
}
