package com.google.android.music.dial;

import com.google.android.music.dial.model.CreateSessionCommandJson;
import com.google.android.music.dial.model.JoinOrCreateSessionCommandJson;
import com.google.android.music.dial.model.SubscribeCommandJson;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CommandFactory {
    private final String mAppContext;
    private final String mGroupId;

    public CommandFactory(String groupId, String appContext) {
        this.mGroupId = groupId;
        this.mAppContext = appContext;
    }

    public SubscribeCommandJson newSubscribeCommand() {
        SubscribeCommandJson subscribeCommandJson = new SubscribeCommandJson();
        subscribeCommandJson.mBody.mNamespaces = new ArrayList();
        subscribeCommandJson.mBody.mNamespaces.add(new SubscribeCommandJson.Namespace("session", 1, 1, this.mGroupId));
        subscribeCommandJson.mBody.mNamespaces.add(new SubscribeCommandJson.Namespace("playback", 1, 1, this.mGroupId));
        subscribeCommandJson.mBody.mNamespaces.add(new SubscribeCommandJson.Namespace("groupvolume", 1, 1, this.mGroupId));
        return subscribeCommandJson;
    }

    public JoinOrCreateSessionCommandJson newJoinOrCreateSessionCommand() {
        JoinOrCreateSessionCommandJson joinOrCreateSessionCommandJson = new JoinOrCreateSessionCommandJson();
        joinOrCreateSessionCommandJson.mBody.mGroupId = this.mGroupId;
        joinOrCreateSessionCommandJson.mBody.mAppId = "com.google.RemoteSonosReceiver";
        joinOrCreateSessionCommandJson.mBody.mAppContext = this.mAppContext;
        return joinOrCreateSessionCommandJson;
    }

    public CreateSessionCommandJson newCreateSessionCommand() {
        CreateSessionCommandJson createSessionCommandJson = new CreateSessionCommandJson();
        createSessionCommandJson.mBody.mGroupId = this.mGroupId;
        createSessionCommandJson.mBody.mAppId = "com.google.RemoteSonosReceiver";
        createSessionCommandJson.mBody.mAppContext = this.mAppContext;
        createSessionCommandJson.mBody.mCustomData = "";
        return createSessionCommandJson;
    }

    public String getAppContext() {
        return this.mAppContext;
    }
}
