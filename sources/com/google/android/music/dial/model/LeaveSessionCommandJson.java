package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class LeaveSessionCommandJson extends GenericDialCommand {
    @Key("body")
    public LeaveSessionCommandBody mBody;

    /* loaded from: classes.dex */
    public static class LeaveSessionCommandBody extends GenericJson {
        @Key("sessionId")
        public String mSessionId;
    }

    public LeaveSessionCommandJson() {
        this.mHeader.mNamespace = "session:1";
        this.mHeader.mCommand = "leaveSession";
        this.mBody = new LeaveSessionCommandBody();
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
