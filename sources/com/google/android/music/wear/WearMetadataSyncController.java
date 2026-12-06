package com.google.android.music.wear;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.PutDataMapRequest;
import com.google.android.music.wear.WearMediaList;
import com.google.android.music.wear.util.DataApiWrapper;
import com.google.android.music.wear.util.GmsApiException;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class WearMetadataSyncController {
    private static final Set<String> DATA_ITEM_PATHS = ImmutableSet.of("sync_enabled", "collections", "tracks");
    private final DataApiWrapper mDataApiWrapper;
    private final WearMusicDataProvider mMusicDataProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WearMetadataSyncController(WearMusicDataProvider musicDataProvider, DataApiWrapper dataApiWrapper) {
        this.mMusicDataProvider = (WearMusicDataProvider) Preconditions.checkNotNull(musicDataProvider);
        this.mDataApiWrapper = (DataApiWrapper) Preconditions.checkNotNull(dataApiWrapper);
    }

    public void updateDataItems() throws IOException {
        HashSet hashSet = new HashSet();
        if (this.mMusicDataProvider.isWearSyncEnabled()) {
            List<PutDataMapRequest> createPutRequests = createPutRequests(this.mMusicDataProvider);
            ArrayList newArrayList = Lists.newArrayList();
            for (PutDataMapRequest putDataMapRequest : createPutRequests) {
                hashSet.add(putDataMapRequest.getUri().getPath());
                String valueOf = String.valueOf(putDataMapRequest.getUri());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 4);
                sb.append("Put ");
                sb.append(valueOf);
                debug(sb.toString());
                newArrayList.add(putDataMapRequest.asPutDataRequest());
            }
            this.mDataApiWrapper.putDataItems(newArrayList);
        } else {
            debug("Wear sync disabled");
        }
        removeOtherDataItems(hashSet);
    }

    public void updateDataItemForTrack(long musicId) throws IOException {
        if (this.mMusicDataProvider.isWearSyncEnabled() && this.mMusicDataProvider.isTrackEligibleForSync(musicId)) {
            PutDataMapRequest createPutRequest = createPutRequest(this.mMusicDataProvider, musicId);
            if (createPutRequest == null) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("Unable to create put request for track with ID ");
                sb.append(musicId);
                Log.w("MetadataSyncController", sb.toString());
                return;
            }
            String valueOf = String.valueOf(createPutRequest.getUri());
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 23);
            sb2.append("Put ");
            sb2.append(valueOf);
            sb2.append(" (for single track)");
            debug(sb2.toString());
            this.mDataApiWrapper.putDataItems(ImmutableList.of(createPutRequest.asPutDataRequest()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getCollectionId(WearMediaList list) {
        String mediaListType = list.type.toString();
        long j = list.id;
        StringBuilder sb = new StringBuilder(String.valueOf(mediaListType).length() + 20);
        sb.append(mediaListType);
        sb.append(j);
        return sb.toString();
    }

    private static List<PutDataMapRequest> createPutRequests(WearMusicDataProvider musicDataProvider) {
        Set<String> emptySet;
        Set<String> optOutNodesForMediaList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        debug("Starting wear sync");
        arrayList.add(getSyncEnabledPutRequest());
        List<WearMediaList> eligibleMediaLists = musicDataProvider.getEligibleMediaLists();
        int size = eligibleMediaLists.size() - 1;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (size < 0) {
                break;
            }
            WearMediaList wearMediaList = eligibleMediaLists.get(size);
            if (wearMediaList.isSideloaded()) {
                emptySet = musicDataProvider.getOptInNodesForSideloadedMediaList(wearMediaList);
                optOutNodesForMediaList = Collections.emptySet();
            } else {
                emptySet = Collections.emptySet();
                optOutNodesForMediaList = musicDataProvider.getOptOutNodesForMediaList(wearMediaList);
            }
            debug("Syncing list: ", wearMediaList);
            List<WearTrack> tracks = musicDataProvider.getTracks(wearMediaList);
            arrayList.add(getCollectionPutRequest(wearMediaList, getTrackIds(tracks), optOutNodesForMediaList, emptySet, i));
            i++;
            Iterator<WearTrack> it = tracks.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WearTrack next = it.next();
                debug("Found track: ", next);
                if (hashSet.add(Long.valueOf(next.id))) {
                    debug("Adding data item for track: ", next);
                    arrayList.add(getTrackPutRequest(next));
                    i2++;
                    if (i2 >= 1000) {
                        debug("Hit MAX_TRACKS_TO_SYNC tracks, stopping iterating through tracks");
                        break;
                    }
                }
            }
            debug("Ended syncing list: ", wearMediaList);
            if (i2 >= 1000) {
                debug("Hit MAX_TRACKS_TO_SYNC tracks, stopping iterating through lists");
                break;
            }
            size--;
        }
        debug("Wear sync finished");
        return arrayList;
    }

    private static PutDataMapRequest createPutRequest(WearMusicDataProvider musicDataProvider, long musicId) {
        WearTrack trackById = musicDataProvider.getTrackById(musicId);
        if (trackById == null) {
            return null;
        }
        return getTrackPutRequest(trackById);
    }

    private static PutDataMapRequest getSyncEnabledPutRequest() {
        return PutDataMapRequest.create("/sync_enabled").setUrgent();
    }

    private static PutDataMapRequest getTrackPutRequest(WearTrack track) {
        long j = track.id;
        StringBuilder sb = new StringBuilder(28);
        sb.append("/tracks/");
        sb.append(j);
        PutDataMapRequest urgent = PutDataMapRequest.create(sb.toString()).setUrgent();
        DataMap dataMap = urgent.getDataMap();
        dataMap.putString("trackName", track.title);
        dataMap.putString("artist", track.artistName);
        dataMap.putString("album_name", track.albumName);
        dataMap.putString("album_artist", track.albumArtistName);
        if (track.artworkId != -1) {
            dataMap.putLong("artworkId", track.artworkId);
        }
        dataMap.putLong("duration_ms", track.durationMs);
        dataMap.putInt("rating", track.rating);
        dataMap.putLong("rating_timestamp_us", track.ratingTimestampUs);
        dataMap.putLong("sizeBytes", track.sizeBytes);
        dataMap.putInt("file_type", track.fileType);
        return urgent;
    }

    private static PutDataMapRequest getCollectionPutRequest(WearMediaList list, long[] trackIds, Set<String> optOutNodes, Set<String> optInNodes, int priority) {
        Preconditions.checkArgument(optOutNodes.isEmpty() || optInNodes.isEmpty(), "optOutNodes and optInNodes are mutually exclusive");
        String valueOf = String.valueOf("/collections/");
        String valueOf2 = String.valueOf(getCollectionId(list));
        PutDataMapRequest urgent = PutDataMapRequest.create(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)).setUrgent();
        DataMap dataMap = urgent.getDataMap();
        dataMap.putString("name", list.title);
        dataMap.putInt("priority", priority);
        dataMap.putLongArray("trackIds", trackIds);
        dataMap.putInt("type", getTypeInt(list.type));
        dataMap.putBoolean("downloadComplete", list.complete);
        if (!optOutNodes.isEmpty()) {
            dataMap.putStringArray("optOutNodes", (String[]) optOutNodes.toArray(new String[optOutNodes.size()]));
        }
        if (!optInNodes.isEmpty()) {
            dataMap.putStringArray("optInNodes", (String[]) optInNodes.toArray(new String[optInNodes.size()]));
        }
        return urgent;
    }

    private void removeOtherDataItems(Set<String> pathsWanted) throws IOException {
        try {
            Map<Uri, DataMap> allDataItems = this.mDataApiWrapper.getAllDataItems(1L, TimeUnit.SECONDS);
            ArrayList newArrayList = Lists.newArrayList();
            for (Uri uri : allDataItems.keySet()) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() >= 1 && DATA_ITEM_PATHS.contains(pathSegments.get(0)) && !pathsWanted.contains(uri.getPath())) {
                    newArrayList.add(uri);
                    debug("Deleting ", uri);
                }
            }
            this.mDataApiWrapper.deleteDataItems(newArrayList);
        } catch (GmsApiException e) {
            Log.e("MetadataSyncController", "Exception while getting all data items", e);
        } catch (InterruptedException e2) {
            Log.e("MetadataSyncController", "Interrupted while getting all data items", e2);
            Thread.currentThread().interrupt();
        } catch (TimeoutException e3) {
            Log.e("MetadataSyncController", "Timeout while getting all data items", e3);
        }
    }

    private static void debug(Object... parts) {
        if (!Log.isLoggable("MetadataSyncController", 3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : parts) {
            sb.append(obj);
        }
        Log.d("MetadataSyncController", sb.toString());
    }

    private static long[] getTrackIds(List<WearTrack> tracks) {
        long[] jArr = new long[tracks.size()];
        for (int i = 0; i < tracks.size(); i++) {
            jArr[i] = tracks.get(i).id;
        }
        return jArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.wear.WearMetadataSyncController$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType;

        static {
            int[] iArr = new int[WearMediaList.MediaListType.values().length];
            $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType = iArr;
            try {
                iArr[WearMediaList.MediaListType.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.RADIO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.AUTO_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.SIDELOADED_ALBUM.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.SIDELOADED_PLAYLIST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private static int getTypeInt(WearMediaList.MediaListType type) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[type.ordinal()]) {
            case 1:
                return 1;
            case 2:
                return 0;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                String valueOf = String.valueOf(type);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
                sb.append("Unsupported list type: ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
        }
    }
}
