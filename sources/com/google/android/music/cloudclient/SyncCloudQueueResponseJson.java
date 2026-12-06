package com.google.android.music.cloudclient;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SyncCloudQueueResponseJson extends GenericJson {
    @Key("containers")
    public List<CloudQueueContainerJson> mContainers;
    @Key("incremental")
    public boolean mIncremental;
    @Key("itemIdsToDelete")
    public List<String> mItemIdsToDelete;
    @Key("items")
    public List<CloudQueueItemJson> mItems;
    @Key("settings")
    public CloudQueuePlaySettingsJson mSettings;
    @Key("shuffledItemOrderings")
    public List<CloudQueueItemOrderingJson> mShuffledItemOrderings;
    @Key("tracks")
    public List<TrackJson> mTracks;
    @Key("unshuffledItemOrderings")
    public List<CloudQueueItemOrderingJson> mUnshuffledItemOrderings;
    @Key("version")
    public Long mVersion;

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("version: ");
        sb.append(this.mVersion);
        List<CloudQueueItemJson> list = this.mItems;
        if (list == null || list.isEmpty()) {
            sb.append("; no items");
        } else {
            for (CloudQueueItemJson cloudQueueItemJson : this.mItems) {
                sb.append("; item: ");
                sb.append(cloudQueueItemJson);
            }
        }
        List<String> list2 = this.mItemIdsToDelete;
        if (list2 == null || list2.isEmpty()) {
            sb.append("; no item ids to delete");
        } else {
            for (String str : this.mItemIdsToDelete) {
                sb.append("; itemIdToDelete: ");
                sb.append(str);
            }
        }
        List<TrackJson> list3 = this.mTracks;
        if (list3 == null || list3.isEmpty()) {
            sb.append("; no tracks");
        } else {
            for (TrackJson trackJson : this.mTracks) {
                sb.append("; track: ");
                sb.append(trackJson);
            }
        }
        List<CloudQueueContainerJson> list4 = this.mContainers;
        if (list4 == null || list4.isEmpty()) {
            sb.append("; no containers");
        } else {
            for (CloudQueueContainerJson cloudQueueContainerJson : this.mContainers) {
                sb.append("; container: ");
                sb.append(cloudQueueContainerJson);
            }
        }
        sb.append("; settings: ");
        sb.append(this.mSettings);
        sb.append("; incremental: ");
        sb.append(this.mIncremental);
        return sb.toString();
    }
}
