package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetPlaybackStatusCommandJson extends GenericDialCommand {
    @Key("body")
    public GetPlaybackStatusCommandBody mBody;

    /* loaded from: classes.dex */
    public static class GetPlaybackStatusCommandBody extends GenericJson {
        @Key("groupId")
        public String mGroupId;
    }

    public GetPlaybackStatusCommandJson() {
        this.mHeader.mNamespace = "playback:1";
        this.mHeader.mCommand = "getPlaybackStatus";
        this.mBody = new GetPlaybackStatusCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }
}
