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
public class BatchMutatePodcastSeriesRequest extends GenericJson {
    @Key("mutations")
    public List<MutatePodcastSeriesRequest> mMutatePodcastSeriesRequests = new ArrayList();

    /* loaded from: classes.dex */
    public static class MutatePodcastSeriesRequest {
        @Key("update")
        public SyncablePodcastSeries mUpdatePodcastSeries;

        public MutatePodcastSeriesRequest(SyncablePodcastSeries series) {
            this.mUpdatePodcastSeries = series;
        }
    }

    public List<MutatePodcastSeriesRequest> getRequests() {
        return this.mMutatePodcastSeriesRequests;
    }

    public void addRequest(MutatePodcastSeriesRequest request) {
        this.mMutatePodcastSeriesRequests.add(request);
    }

    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String batchMutatePodcastSeriesRequest = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(batchMutatePodcastSeriesRequest).length() + 46);
            sb.append("Unable to serialize batched tracks as JSON: ");
            sb.append(batchMutatePodcastSeriesRequest);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize batched tracks for upstream sync.", e);
        }
    }
}
