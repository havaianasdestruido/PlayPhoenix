package com.google.android.music.cloudclient;

import com.google.android.music.sync.google.model.SyncablePlaylist;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class PlaylistWithShareStateJson extends SyncablePlaylist {
    @Key("shareState")
    public String mShareState = "PRIVATE";

    public static String localShareStateToRemote(int localState) {
        if (localState == 2) {
            return "PUBLIC";
        }
        if (localState == 3) {
            return "PRIVATE";
        }
        StringBuilder sb = new StringBuilder(26);
        sb.append("Invalid state: ");
        sb.append(localState);
        throw new IllegalArgumentException(sb.toString());
    }
}
