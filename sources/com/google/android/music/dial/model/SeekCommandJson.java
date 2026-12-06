package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SeekCommandJson extends GenericDialCommand {
    @Key("body")
    public SeekCommandBody mBody;

    /* loaded from: classes.dex */
    public static class SeekCommandBody extends GenericJson {
        @Key("itemId")
        public String mItemId;
        @Key("positionMillis")
        public long mPositionMillis;
        @Key("sessionId")
        public String mSessionId;
    }

    public SeekCommandJson() {
        this.mHeader.mNamespace = "session:1";
        this.mHeader.mCommand = "seek";
        this.mBody = new SeekCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    public boolean overrideSessionId(String sessionId) {
        this.mBody.mSessionId = sessionId;
        return true;
    }
}
