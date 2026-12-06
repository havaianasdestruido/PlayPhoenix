package com.google.android.music.dial.model;

import java.util.Map;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class PlaybackErrorEventJson extends GenericJson {
    @Key("errorCode")
    public String mErrorCode;
    @Key("httpHeaders")
    public Map<String, String> mHttpHeaders;
    @Key("httpStatus")
    public int mHttpStatus;
    @Key("itemId")
    public String mItemId;
    @Key("reason")
    public String mReason;
}
