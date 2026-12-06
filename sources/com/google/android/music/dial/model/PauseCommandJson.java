package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class PauseCommandJson extends GenericDialCommand {
    @Key("body")
    public PauseCommandBody mBody;

    /* loaded from: classes.dex */
    public static class PauseCommandBody extends GenericJson {
        @Key("groupId")
        public String mGroupId;
    }

    public PauseCommandJson() {
        this.mHeader.mNamespace = "playback:1";
        this.mHeader.mCommand = "pause";
        this.mBody = new PauseCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }
}
