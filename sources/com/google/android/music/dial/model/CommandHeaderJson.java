package com.google.android.music.dial.model;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class CommandHeaderJson extends GenericJson {
    @Key("cmdId")
    public String mCmdId;
    @Key("command")
    public String mCommand;
    @Key("namespace")
    public String mNamespace;
}
