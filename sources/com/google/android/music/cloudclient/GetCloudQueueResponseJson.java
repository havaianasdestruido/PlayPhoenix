package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetCloudQueueResponseJson extends GenericJson {
    @Key("queue")
    public CloudQueueFlatQueueJson mQueue;

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        String valueOf = String.valueOf(this.mQueue);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
        sb.append("queue: ");
        sb.append(valueOf);
        return sb.toString();
    }
}
