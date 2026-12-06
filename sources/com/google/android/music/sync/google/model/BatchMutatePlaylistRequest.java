package com.google.android.music.sync.google.model;

import android.util.Log;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.store.InvalidDataException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class BatchMutatePlaylistRequest extends GenericJson {
    @Key("mutations")
    public List<MutatePlaylistRequest> mMutatePlaylistRequests = new ArrayList();

    /* loaded from: classes.dex */
    public static class MutatePlaylistRequest {
        @Key("create")
        public SyncablePlaylist mCreatePlaylist;
        @Key("delete")
        public String mDeletePlaylistRemoteId;
        @Key("update")
        public SyncablePlaylist mUpdatePlaylist;
    }

    public List<MutatePlaylistRequest> getRequests() {
        return this.mMutatePlaylistRequests;
    }

    public void addRequest(MutatePlaylistRequest request) {
        this.mMutatePlaylistRequests.add(request);
    }

    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String batchMutatePlaylistRequest = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(batchMutatePlaylistRequest).length() + 49);
            sb.append("Unable to serialize batched playlists as JSON: ");
            sb.append(batchMutatePlaylistRequest);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize batched playlists for upstream sync.", e);
        }
    }
}
