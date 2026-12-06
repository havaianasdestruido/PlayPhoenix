package com.google.android.music.dial.model;

import com.google.android.music.cloudclient.LegacyJsonUtils;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SetGroupVolumeCommandJson extends GenericDialCommand {
    @Key("body")
    public SetGroupVolumeCommandBody mBody;

    /* loaded from: classes.dex */
    public static class SetGroupVolumeCommandBody extends GenericJson {
        @Key("groupId")
        public String mGroupId;
        @Key("volume")
        public int mVolume;
    }

    public SetGroupVolumeCommandJson() {
        this.mHeader.mNamespace = "groupvolume:1";
        this.mHeader.mCommand = "setVolume";
        this.mBody = new SetGroupVolumeCommandBody();
    }

    @Override // com.google.android.music.dial.model.GenericDialCommand
    protected String getBodyAsJsonString() {
        return LegacyJsonUtils.toJsonString(this.mBody);
    }
}
