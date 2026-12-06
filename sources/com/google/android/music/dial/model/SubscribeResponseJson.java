package com.google.android.music.dial.model;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SubscribeResponseJson extends GenericJson {
    @Key("subscribedNamespaces")
    public List<String> mSubscribedNamespaces;
}
