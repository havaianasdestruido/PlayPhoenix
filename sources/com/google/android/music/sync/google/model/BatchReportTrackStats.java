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
public class BatchReportTrackStats extends GenericJson {
    @Key("track_stats")
    public List<TrackStat> mTrackStats = new ArrayList();

    public List<TrackStat> getTrackStats() {
        return this.mTrackStats;
    }

    public void addTrackStat(TrackStat trackStat) {
        this.mTrackStats.add(trackStat);
    }

    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String batchReportTrackStats = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(batchReportTrackStats).length() + 51);
            sb.append("Unable to serialize batched track stats as JSON: ");
            sb.append(batchReportTrackStats);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize batched track stats for upstream sync.", e);
        }
    }
}
