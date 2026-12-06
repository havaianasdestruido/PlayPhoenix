package com.google.android.music.cloudclient;

import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class UserDevicesListResponseJson extends GenericJson {
    @Key("data")
    public UserDevicesListJson mUserDevicesData;

    /* loaded from: classes.dex */
    public static class UserDevicesListJson extends GenericJson {
        @Key("items")
        public List<UserDeviceInfoJson> mDevicesList = new ArrayList();
    }
}
