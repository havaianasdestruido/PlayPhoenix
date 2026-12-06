package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class PlayCommandJson extends GenericDialCommand {
    @Key("body")
    public PlayCommandBody mBody;

    /* loaded from: classes.dex */
    public static class PlayCommandBody extends GenericJson {
        @Key("groupId")
        public String mGroupId;
    }

    public PlayCommandJson() {
        this.mHeader.mNamespace = "playback:1";
        this.mHeader.mCommand = "play";
        this.mBody = new PlayCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }
}
