package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class UpdateCloudQueueResponseJson extends GenericJson {
    @Key("version")
    public Long mVersion;

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        String valueOf = String.valueOf(this.mVersion);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 9);
        sb.append("version: ");
        sb.append(valueOf);
        return sb.toString();
    }
}
