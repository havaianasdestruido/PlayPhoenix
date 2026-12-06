package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class JoinOrCreateSessionCommandJson extends GenericDialCommand {
    @Key("body")
    public JoinOrCreateSessionCommandBody mBody;

    /* loaded from: classes.dex */
    public static class JoinOrCreateSessionCommandBody extends GenericJson {
        @Key("appContext")
        public String mAppContext;
        @Key("appId")
        public String mAppId;
        @Key("customData")
        public String mCustomData;
        @Key("groupId")
        public String mGroupId;
    }

    public JoinOrCreateSessionCommandJson() {
        this.mHeader.mNamespace = "session:1";
        this.mHeader.mCommand = "joinOrCreateSession";
        this.mBody = new JoinOrCreateSessionCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }
}
