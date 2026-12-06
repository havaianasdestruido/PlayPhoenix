package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SubscribeCommandJson extends GenericDialCommand {
    @Key("body")
    public SubscribeCommandBody mBody;

    /* loaded from: classes.dex */
    public static class SubscribeCommandBody extends GenericJson {
        @Key("namespaces")
        public List<Namespace> mNamespaces;
    }

    /* loaded from: classes.dex */
    public static class Namespace extends GenericJson {
        @Key("groupId")
        public String mGroupId;
        @Key("maxVersion")
        public int mMaxVersion;
        @Key("minVersion")
        public int mMinVersion;
        @Key("name")
        public String mName;

        public Namespace(String name, int minVersion, int maxVersion, String groupId) {
            this.mName = name;
            this.mMinVersion = minVersion;
            this.mMaxVersion = maxVersion;
            this.mGroupId = groupId;
        }

        public Namespace() {
        }
    }

    public SubscribeCommandJson() {
        this.mHeader = new CommandHeaderJson();
        this.mHeader.mNamespace = "";
        this.mHeader.mCommand = "subscribe";
        this.mBody = new SubscribeCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }
}
