package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SetGroupRelativeVolumeCommandJson extends GenericDialCommand {
    @Key("body")
    public SetGroupRelativeVolumeCommandBody mBody;

    /* loaded from: classes.dex */
    public static class SetGroupRelativeVolumeCommandBody extends GenericJson {
        @Key("groupId")
        public String mGroupId;
        @Key("volumeDelta")
        public int mVolumeDelta;
    }

    public SetGroupRelativeVolumeCommandJson() {
        this.mHeader.mNamespace = "groupvolume:1";
        this.mHeader.mCommand = "setRelativeVolume";
        this.mBody = new SetGroupRelativeVolumeCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }
}
