package com.google.android.music.dial.model;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GroupCoordinatorChangedEventJson extends GenericJson {
    @Key("groupId")
    public String mGroupId;
    @Key("groupName")
    public String mGroupName;
    @Key("groupStatus")
    public String mGroupStatus;
    @Key("websocketUrl")
    public String mWebsocketUrl;
}
