package com.google.android.music.wear;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.download.cp.CpDecryptingInputStream;
import com.google.android.music.download.cp.UnrecognizedDataCpException;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.io.ChunkedInputStreamAdapter;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumArtContract;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtContractBase;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.provider.contracts.KeepOnContract;
import com.google.android.music.provider.contracts.KeepOnWearOptOutContract;
import com.google.android.music.store.ActivityEventsUtils;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.Store;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DistilledContextTokenProvider;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.wear.WearMediaList;
import com.google.android.music.wear.WearTrack;
import com.google.android.music.wear.WearUiDataProvider;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class DefaultWearMusicDataProvider implements WearMusicDataProvider {
    private final Context mContext;
    private static final boolean LOGV = Log.isLoggable("MusicWearProvider", 2);
    private static final String[] KEEP_ON_PROJECTION = {"AlbumId", "ListId", "AutoListId", "RadioStationId", "downloadedSongCount", "songCount"};
    private static final String[] SIDELOADED_ALBUMS_PROJECTION = {"album_id", "KeepOnId"};
    private static final String[] SIDELOADED_PLAYLISTS_PROJECTION = {"playlist_id", "KeepOnId"};
    private static final String[] PLAYLIST_PROJECTION = {"playlist_name"};
    private static final String[] ALBUM_PROJECTION = {"album_name", "album_artist"};
    private static final String[] RADIO_STATION_PROJECTION = {"radio_name"};
    private static final String[] MUSIC_SUMMARY_PROJECTION = {"audio_id", "title", "album_id", "artist", "LocalCopySize", "FileType", "album", "AlbumArtist", "Rating", "RatingTimestampMicrosec", "duration", "Size", "track", "DiscNumber", "CanonicalName", "CanonicalName", "FileDate"};
    private static final String[] MUSIC_SUPPORTED_COUNT_PROJECTION = {"FileType"};
    private static final Set<Long> SUPPORTED_AUTO_PLAYLIST_IDS = ImmutableSet.of(-4L, -1L);

    public DefaultWearMusicDataProvider(Context context) {
        this.mContext = (Context) Preconditions.checkNotNull(context, "context cannot be null");
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public List<WearMediaList> getEligibleMediaLists() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getKeptOnMediaLists());
        arrayList.addAll(getSideloadedMediaLists());
        return arrayList;
    }

    private List<WearMediaList> getSideloadedMediaLists() {
        if (!isSideloadedSupportEnabled()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getSideloadedAlbums());
        arrayList.addAll(getSideloadedPlaylists());
        return arrayList;
    }

    private List<WearMediaList> getSideloadedAlbums() {
        WearMediaList wearMediaListForAlbum;
        ArrayList arrayList = new ArrayList();
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, AlbumContract.getAllAlbumsUri().buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL).build(), SIDELOADED_ALBUMS_PROJECTION, null, null, null);
        if (query == null) {
            Log.e("MusicWearProvider", "Sideloaded media list query returned null cursor.");
            return arrayList;
        }
        while (query.moveToNext()) {
            try {
                if (query.isNull(1) && (wearMediaListForAlbum = getWearMediaListForAlbum(query.getLong(0), true, true)) != null) {
                    arrayList.add(wearMediaListForAlbum);
                }
            } finally {
                query.close();
            }
        }
        return arrayList;
    }

    private List<WearMediaList> getSideloadedPlaylists() {
        WearMediaList wearMediaListForPlaylist;
        ArrayList arrayList = new ArrayList();
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, MusicContent.Playlists.CONTENT_URI.buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL).build(), SIDELOADED_PLAYLISTS_PROJECTION, null, null, null);
        if (query == null) {
            Log.e("MusicWearProvider", "Sideloaded media list query returned null cursor.");
            return arrayList;
        }
        while (query.moveToNext()) {
            try {
                if (query.isNull(1) && (wearMediaListForPlaylist = getWearMediaListForPlaylist(query.getLong(0), true, true)) != null) {
                    arrayList.add(wearMediaListForPlaylist);
                }
            } finally {
                query.close();
            }
        }
        return arrayList;
    }

    private List<WearMediaList> getKeptOnMediaLists() {
        WearMediaList wearMediaListForRadioStation;
        if (isNautilusStatusStale()) {
            Log.e("MusicWearProvider", "Subscription status stale - offering no media lists");
            return ImmutableList.of();
        }
        boolean z = Gservices.getBoolean(this.mContext.getContentResolver(), "music_sync_auto_playlists_to_wear", true);
        boolean z2 = Gservices.getBoolean(this.mContext.getContentResolver(), "music_sync_radio_stations_to_wear", true);
        ArrayList arrayList = new ArrayList();
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, KeepOnContract.CONTENT_URI, KEEP_ON_PROJECTION, null, null, null);
        if (query == null) {
            Log.e("MusicWearProvider", "Kept on media list query returned null cursor.");
            return Collections.emptyList();
        }
        while (query.moveToNext()) {
            try {
                boolean z3 = !query.isNull(1);
                boolean z4 = !query.isNull(0);
                boolean z5 = !query.isNull(2);
                boolean z6 = !query.isNull(3);
                boolean z7 = query.getInt(4) >= query.getInt(5);
                if (z3) {
                    WearMediaList wearMediaListForPlaylist = getWearMediaListForPlaylist(query.getLong(1), z7, false);
                    if (wearMediaListForPlaylist != null) {
                        arrayList.add(wearMediaListForPlaylist);
                    }
                } else if (z4) {
                    long j = query.getLong(0);
                    if (j >= 0) {
                        WearMediaList wearMediaListForAlbum = getWearMediaListForAlbum(j, z7, false);
                        if (wearMediaListForAlbum != null) {
                            arrayList.add(wearMediaListForAlbum);
                        }
                    } else {
                        Log.w("MusicWearProvider", "Associated album ID was negative, skipping.");
                    }
                } else if (z5 && z) {
                    long j2 = query.getLong(2);
                    if (SUPPORTED_AUTO_PLAYLIST_IDS.contains(Long.valueOf(j2))) {
                        arrayList.add(getWearMediaListForAutoPlaylist(j2, z7));
                    }
                } else if (z6 && z2 && (wearMediaListForRadioStation = getWearMediaListForRadioStation(query.getLong(3), z7)) != null) {
                    arrayList.add(wearMediaListForRadioStation);
                }
            } finally {
                query.close();
            }
        }
        return arrayList;
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public List<WearTrack> getTracks(WearMediaList mediaList) {
        if (isNautilusStatusStale() && !mediaList.isSideloaded()) {
            Log.e("MusicWearProvider", "Subscription status stale - offering no tracks");
            return ImmutableList.of();
        }
        try {
            switch (AnonymousClass1.$SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[mediaList.type.ordinal()]) {
                case 1:
                    return getKeptOnTracksForKeepOnId(getKeepOnIdFromAlbumId(mediaList.id), "DiscNumber, track, CanonicalName");
                case 2:
                    return getSideloadedTracksForAlbumId(mediaList.id);
                case 3:
                    return getKeptOnTracksForPlaylistId(mediaList.id);
                case 4:
                    return getSideloadedTracksForPlaylistId(mediaList.id);
                case 5:
                    return getKeptOnTracksForAutoPlaylistId(mediaList.id);
                case 6:
                    return getKeptOnTracksForRadioStationId(mediaList.id);
                default:
                    String valueOf = String.valueOf(mediaList.type);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
                    sb.append("Unexpected media list type: ");
                    sb.append(valueOf);
                    throw new IllegalArgumentException(sb.toString());
            }
        } catch (KeepOnIdNotFoundException e) {
            String valueOf2 = String.valueOf(mediaList.type);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 39);
            sb2.append("Couldn't get keep on id for ");
            sb2.append(valueOf2);
            sb2.append(" media list");
            Log.e("MusicWearProvider", sb2.toString());
            return ImmutableList.of();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.wear.DefaultWearMusicDataProvider$1  reason: invalid class name */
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
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.SIDELOADED_ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.SIDELOADED_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.AUTO_PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.RADIO.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private long getKeepOnIdForMediaList(WearMediaList mediaList) throws KeepOnIdNotFoundException {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[mediaList.type.ordinal()];
        if (i != 1) {
            if (i != 3) {
                if (i != 5) {
                    if (i == 6) {
                        return getKeepOnIdFromRadioStationId(mediaList.id);
                    }
                    String valueOf = String.valueOf(mediaList.type);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
                    sb.append("Unknown type: ");
                    sb.append(valueOf);
                    throw new KeepOnIdNotFoundException(sb.toString());
                }
                return getKeepOnIdFromAutoPlaylistId(mediaList.id);
            }
            return getKeepOnIdFromPlaylistId(mediaList.id);
        }
        return getKeepOnIdFromAlbumId(mediaList.id);
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public int getSupportedTrackCount(WearMediaList mediaList, Set<Integer> supportedFileTypes) {
        if (isNautilusStatusStale() && !mediaList.isSideloaded()) {
            Log.e("MusicWearProvider", "Subscription status stale - offering no tracks");
            return 0;
        }
        try {
            switch (AnonymousClass1.$SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[mediaList.type.ordinal()]) {
                case 1:
                    return getSupportedTrackCountForKeepOnId(getKeepOnIdFromAlbumId(mediaList.id), supportedFileTypes);
                case 2:
                    return getSupportedTrackCountForSideloadedAlbum(mediaList.id, supportedFileTypes);
                case 3:
                    return getSupportedTrackCountForKeepOnId(getKeepOnIdFromPlaylistId(mediaList.id), supportedFileTypes);
                case 4:
                    return getSupportedTrackCountForSideloadedPlaylist(mediaList.id, supportedFileTypes);
                case 5:
                    return getSupportedTrackCountForKeepOnId(getKeepOnIdFromAutoPlaylistId(mediaList.id), supportedFileTypes);
                case 6:
                    return getSupportedTrackCountForKeepOnId(getKeepOnIdFromRadioStationId(mediaList.id), supportedFileTypes);
                default:
                    String valueOf = String.valueOf(mediaList.type);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
                    sb.append("Unexpected media list type: ");
                    sb.append(valueOf);
                    throw new IllegalArgumentException(sb.toString());
            }
        } catch (KeepOnIdNotFoundException e) {
            String valueOf2 = String.valueOf(mediaList.type);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 39);
            sb2.append("Couldn't get keep on id for ");
            sb2.append(valueOf2);
            sb2.append(" media list");
            Log.e("MusicWearProvider", sb2.toString());
            return 0;
        }
    }

    @Override // com.google.android.music.wear.WearMusicDataProvider
    public InputStream getDecryptedInputStream(long trackId) {
        Store store = Store.getInstance(this.mContext);
        try {
            MusicFile summaryMusicFile = MusicFile.getSummaryMusicFile(store, trackId);
            int localCopyType = summaryMusicFile.getLocalCopyType();
            boolean z = localCopyType == 200;
            boolean z2 = localCopyType == 300;
            if (z && isNautilusStatusStale()) {
                Log.e("MusicWearProvider", "Subscription status stale - not providing track");
                return null;
            }
            if (z) {
                File resolveMusicPath = CacheUtils.resolveMusicPath(this.mContext, summaryMusicFile);
                if (resolveMusicPath != null && resolveMusicPath.exists()) {
                    try {
                        byte[] cpData = store.getMusicFileDatabaseRepository().getCpData(summaryMusicFile.getLocalId(), false);
                        if (cpData != null) {
                            try {
                                return new ChunkedInputStreamAdapter(new CpDecryptingInputStream(new FileInputStream(resolveMusicPath), cpData));
                            } catch (UnrecognizedDataCpException e) {
                                Log.e("MusicWearProvider", "Invalid CP data", e);
                                StringBuilder sb = new StringBuilder(59);
                                sb.append("Couldn't open the requested stream for ");
                                sb.append(trackId);
                                Log.w("MusicWearProvider", sb.toString());
                                return null;
                            } catch (IOException e2) {
                                Log.e("MusicWearProvider", "IO exception while creating CpInputStream", e2);
                                StringBuilder sb2 = new StringBuilder(59);
                                sb2.append("Couldn't open the requested stream for ");
                                sb2.append(trackId);
                                Log.w("MusicWearProvider", sb2.toString());
                                return null;
                            } catch (GeneralSecurityException e3) {
                                Log.e("MusicWearProvider", "GeneralSecurityException while creating CpInputStream", e3);
                                StringBuilder sb22 = new StringBuilder(59);
                                sb22.append("Couldn't open the requested stream for ");
                                sb22.append(trackId);
                                Log.w("MusicWearProvider", sb22.toString());
                                return null;
                            }
                        }
                        return new FileInputStream(resolveMusicPath);
                    } catch (FileNotFoundException e4) {
                        Log.e("MusicWearProvider", "Media file not found", e4);
                    }
                }
            } else if (z2 && isSideloadedSupportEnabled()) {
                try {
                    String sourceId = summaryMusicFile.getSourceId();
                    if (sourceId != null) {
                        return this.mContext.getContentResolver().openInputStream(Uri.withAppendedPath(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, sourceId));
                    }
                    StringBuilder sb3 = new StringBuilder(60);
                    sb3.append("Source ID was null for sideloaded track ");
                    sb3.append(trackId);
                    Log.e("MusicWearProvider", sb3.toString());
                } catch (FileNotFoundException e5) {
                    Log.e("MusicWearProvider", "Local media file not found", e5);
                }
            }
            StringBuilder sb222 = new StringBuilder(59);
            sb222.append("Couldn't open the requested stream for ");
            sb222.append(trackId);
            Log.w("MusicWearProvider", sb222.toString());
            return null;
        } catch (DataNotFoundException e6) {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Data not found for ");
            sb4.append(trackId);
            Log.e("MusicWearProvider", sb4.toString(), e6);
            return null;
        }
    }

    private boolean isSideloadedSupportEnabled() {
        return Gservices.getBoolean(this.mContext.getContentResolver(), "music_sync_sideloaded_content_to_wear", true);
    }

    @Override // com.google.android.music.wear.WearSyncAvailability
    public void setWearCompanionAppInstalled() {
        Object obj = new Object();
        try {
            MusicPreferences.getMusicPreferences(this.mContext, obj).setWearSyncAvailable(true);
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    @Override // com.google.android.music.wear.WearSyncAvailability
    public boolean hasWearCompanionAppInstalled() {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(this.mContext, obj).isWearSyncAvailable();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public boolean isWearSyncEnabled() {
        boolean z;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(this.mContext, obj);
        try {
            if (musicPreferences.isWearSyncAvailable()) {
                if (musicPreferences.isWearSyncEnabled()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    @Override // com.google.android.music.wear.WearMusicDataProvider
    public void markSongPlayed(long trackId, WearUiDataProvider.PlaybackMode playbackMode, WearMediaList mediaList, long eventTimeMs, long playbackDurationMs, long trackDurationMs) {
        ActivityEventsUtils.markSongPlayed(this.mContext, new ContentIdentifier(trackId, ContentIdentifier.Domain.DEFAULT), trackDurationMs, playbackDurationMs, false, getContainerDescriptor(playbackMode, mediaList), new DistilledContextTokenProvider(this.mContext).getDistilledContext(), false, 0);
    }

    @Override // com.google.android.music.wear.WearMusicDataProvider
    public boolean isTrackEligibleForSync(long trackId) {
        return Store.getInstance(this.mContext).shouldKeepOn(trackId);
    }

    @Override // com.google.android.music.wear.WearMusicDataProvider
    public void logPlayEvent(long trackId, WearUiDataProvider.PlaybackMode playbackMode, WearMediaList mediaList, boolean isExplicit, long eventTimeMs) {
        PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage;
        try {
            MusicFile summaryMusicFile = MusicFile.getSummaryMusicFile(Store.getInstance(this.mContext), trackId);
            MusicEventLogger musicEventLogger = Factory.getMusicEventLogger(this.mContext);
            PlayMusicLogClient.PlaylogMusicClientExtension.Storage storage2 = PlayMusicLogClient.PlaylogMusicClientExtension.Storage.UNKNOWN_STORAGE;
            if (mediaList == null) {
                storage = storage2;
            } else if (mediaList.isSideloaded()) {
                storage = PlayMusicLogClient.PlaylogMusicClientExtension.Storage.SIDE_LOADED;
            } else {
                storage = PlayMusicLogClient.PlaylogMusicClientExtension.Storage.PINNED;
            }
            musicEventLogger.logWearPlayEvent(getContainerDescriptor(playbackMode, mediaList), summaryMusicFile, isExplicit, storage, eventTimeMs);
        } catch (DataNotFoundException e) {
            Log.w("MusicWearProvider", "Couldn't load MusicFile for provided track");
        }
    }

    private static ContainerDescriptor getContainerDescriptor(WearUiDataProvider.PlaybackMode playbackMode, WearMediaList mediaList) {
        if (mediaList != null) {
            return containerDescriptorForMediaList(mediaList);
        }
        if (playbackMode == WearUiDataProvider.PlaybackMode.PLAY_ALL) {
            return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY, null);
        }
        Log.w("MusicWearProvider", "Media list not provided - couldn't map to container descriptor");
        return null;
    }

    @Override // com.google.android.music.wear.WearMusicDataProvider
    public ParcelFileDescriptor getArtworkFile(long albumId) {
        try {
            return AlbumArtContract.openFileDescriptor(this.mContext, albumId, ArtContractBase.DownloadMode.NO_DOWNLOAD, 320, 320);
        } catch (FileNotFoundException e) {
            StringBuilder sb = new StringBuilder(57);
            sb.append("Unable to retrieve artwork for album ");
            sb.append(albumId);
            Log.w("MusicWearProvider", sb.toString(), e);
            return null;
        }
    }

    @Override // com.google.android.music.wear.WearMusicDataProvider
    public void updateTrackRating(long trackId, int rating, long ratingTimestampUs) {
        Store.getInstance(this.mContext).getMusicFileDatabaseRepository().updateRating(trackId, rating, ratingTimestampUs);
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public WearTrack getTrackById(long musicId) {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, AudioContract.getAudioUri(musicId), MUSIC_SUMMARY_PROJECTION, null, null, null);
        if (query == null) {
            StringBuilder sb = new StringBuilder(69);
            sb.append("Null cursor returned while querying tracks by id ");
            sb.append(musicId);
            Log.e("MusicWearProvider", sb.toString());
            return null;
        }
        List<WearTrack> tracksFromMusicSummaryCursorAndClose = getTracksFromMusicSummaryCursorAndClose(query);
        if (tracksFromMusicSummaryCursorAndClose.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(68);
            sb2.append("Empty list returned while querying tracks by id ");
            sb2.append(musicId);
            Log.e("MusicWearProvider", sb2.toString());
            return null;
        }
        return tracksFromMusicSummaryCursorAndClose.get(0);
    }

    private List<WearTrack> getKeptOnTracksForKeepOnId(long keepOnId, String sortOrder) {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, KeepOnContract.Members.getKeepOnMembersLongTermCacheUri(keepOnId), MUSIC_SUMMARY_PROJECTION, null, null, sortOrder);
        if (query == null) {
            StringBuilder sb = new StringBuilder(78);
            sb.append("Null cursor returned while querying tracks for keep on id ");
            sb.append(keepOnId);
            Log.e("MusicWearProvider", sb.toString());
            return Collections.emptyList();
        }
        return getTracksFromMusicSummaryCursorAndClose(query);
    }

    private int getSupportedTrackCountForKeepOnId(long keepOnId, Set<Integer> supportedFileTypes) {
        return getSupportedTrackCount(KeepOnContract.Members.getKeepOnMembersLongTermCacheUri(keepOnId), supportedFileTypes);
    }

    private int getSupportedTrackCount(Uri uri, Set<Integer> supportedFileTypes) {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, uri, MUSIC_SUPPORTED_COUNT_PROJECTION, null, null, null);
        if (query == null) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 63);
            sb.append("Null cursor returned while querying supported track count from ");
            sb.append(valueOf);
            Log.e("MusicWearProvider", sb.toString());
            return 0;
        }
        int i = 0;
        while (query.moveToNext()) {
            try {
                if (supportedFileTypes.contains(Integer.valueOf(query.getInt(0)))) {
                    i++;
                }
            } finally {
                query.close();
            }
        }
        return i;
    }

    private WearMediaList getWearMediaListForPlaylist(long playlistId, boolean containerCompleted, boolean sideloaded) {
        String str;
        WearMediaList.MediaListType mediaListType;
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, MusicContent.Playlists.getPlaylistUri(playlistId), PLAYLIST_PROJECTION, null, null, null);
        if (query == null) {
            Log.e("MusicWearProvider", "Playlist query returned null cursor.");
            return null;
        }
        try {
            if (query.moveToNext()) {
                if (query.isNull(0)) {
                    str = "";
                } else {
                    str = query.getString(0);
                }
                if (sideloaded) {
                    mediaListType = WearMediaList.MediaListType.SIDELOADED_PLAYLIST;
                } else {
                    mediaListType = WearMediaList.MediaListType.PLAYLIST;
                }
                WearMediaList wearMediaList = new WearMediaList(playlistId, str, mediaListType, null, containerCompleted);
                if (LOGV) {
                    String valueOf = String.valueOf(wearMediaList);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 16);
                    sb.append("Added playlist: ");
                    sb.append(valueOf);
                    Log.d("MusicWearProvider", sb.toString());
                }
                return wearMediaList;
            }
            StringBuilder sb2 = new StringBuilder(52);
            sb2.append("Failed to read playlist with ID ");
            sb2.append(playlistId);
            Log.w("MusicWearProvider", sb2.toString());
            return null;
        } finally {
            query.close();
        }
    }

    private WearMediaList getWearMediaListForAlbum(long albumId, boolean containerCompleted, boolean sideloaded) {
        WearMediaList.MediaListType mediaListType;
        Preconditions.checkArgument(albumId >= 0, "albumId must be non-negative");
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, AlbumContract.getAlbumsUri(albumId), ALBUM_PROJECTION, null, null, null);
        if (query == null) {
            Log.e("MusicWearProvider", "Album query returned null cursor.");
            return null;
        }
        try {
            if (query.moveToNext()) {
                String string = query.getString(0);
                if (sideloaded) {
                    mediaListType = WearMediaList.MediaListType.SIDELOADED_ALBUM;
                } else {
                    mediaListType = WearMediaList.MediaListType.ALBUM;
                }
                WearMediaList wearMediaList = new WearMediaList(albumId, string, mediaListType, query.getString(1), containerCompleted);
                if (LOGV) {
                    String valueOf = String.valueOf(wearMediaList);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
                    sb.append("Added album: ");
                    sb.append(valueOf);
                    Log.d("MusicWearProvider", sb.toString());
                }
                return wearMediaList;
            }
            StringBuilder sb2 = new StringBuilder(46);
            sb2.append("Unable to load album with ");
            sb2.append(albumId);
            Log.e("MusicWearProvider", sb2.toString());
            return null;
        } finally {
            query.close();
        }
    }

    private List<WearTrack> getSideloadedTracksForAlbumId(long albumId) {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, AlbumContract.getAudioInAlbumUri(albumId).buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL).build(), MUSIC_SUMMARY_PROJECTION, null, null, null);
        if (query == null) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("Null cursor returned while querying tracks for ");
            sb.append(albumId);
            Log.e("MusicWearProvider", sb.toString());
            return Collections.emptyList();
        }
        return getTracksFromMusicSummaryCursorAndClose(query);
    }

    private int getSupportedTrackCountForSideloadedAlbum(long albumId, Set<Integer> supportedFileTypes) {
        return getSupportedTrackCount(AlbumContract.getAudioInAlbumUri(albumId).buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL).build(), supportedFileTypes);
    }

    private List<WearTrack> getKeptOnTracksForPlaylistId(long playlistId) {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, MusicContent.Playlists.Members.getPlaylistItemsLongTermCacheUri(playlistId), MUSIC_SUMMARY_PROJECTION, null, null, null);
        if (query == null) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("Null cursor returned while querying tracks for ");
            sb.append(playlistId);
            Log.e("MusicWearProvider", sb.toString());
            return Collections.emptyList();
        }
        return getTracksFromMusicSummaryCursorAndClose(query);
    }

    private List<WearTrack> getSideloadedTracksForPlaylistId(long playlistId) {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, MusicContent.Playlists.Members.getPlaylistItemsUri(playlistId).buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL).build(), MUSIC_SUMMARY_PROJECTION, null, null, null);
        if (query == null) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("Null cursor returned while querying tracks for ");
            sb.append(playlistId);
            Log.e("MusicWearProvider", sb.toString());
            return Collections.emptyList();
        }
        return getTracksFromMusicSummaryCursorAndClose(query);
    }

    private int getSupportedTrackCountForSideloadedPlaylist(long playlistId, Set<Integer> supportedFileTypes) {
        return getSupportedTrackCount(MusicContent.Playlists.Members.getPlaylistItemsUri(playlistId).buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL).build(), supportedFileTypes);
    }

    private List<WearTrack> getKeptOnTracksForAutoPlaylistId(long autoPlaylistId) throws KeepOnIdNotFoundException {
        return getKeptOnTracksForKeepOnId(getKeepOnIdFromAutoPlaylistId(autoPlaylistId), getAutoPlaylistSortOrder(autoPlaylistId));
    }

    private List<WearTrack> getKeptOnTracksForRadioStationId(long radioStationId) throws KeepOnIdNotFoundException {
        return getKeptOnTracksForKeepOnId(getKeepOnIdFromRadioStationId(radioStationId), null);
    }

    private List<WearTrack> getTracksFromMusicSummaryCursorAndClose(Cursor cursor) {
        try {
            ArrayList arrayList = new ArrayList();
            WearTrack.Builder builder = WearTrack.builder();
            while (cursor.moveToNext()) {
                long j = cursor.getLong(4);
                if (j == 0) {
                    j = cursor.getLong(11);
                }
                WearTrack build = builder.setId(cursor.getLong(0)).setTitle(cursor.getString(1)).setArtistName(cursorStringNullToEmpty(cursor, 3)).setAlbumName(cursorStringNullToEmpty(cursor, 6)).setAlbumArtistName(cursorStringNullToEmpty(cursor, 7)).setSizeBytes(j).setFileType(cursor.getInt(5)).setArtworkId(cursorLongNullToValue(cursor, 2, -1L)).setRating(cursor.getInt(8)).setRatingTimestampUs(cursor.getLong(9)).setDurationMs(cursor.getLong(10)).build();
                arrayList.add(build);
                if (LOGV) {
                    String valueOf = String.valueOf(build);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
                    sb.append("Added track: ");
                    sb.append(valueOf);
                    Log.d("MusicWearProvider", sb.toString());
                }
            }
            return arrayList;
        } finally {
            cursor.close();
        }
    }

    private static ContainerDescriptor containerDescriptorForMediaList(WearMediaList mediaList) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[mediaList.type.ordinal()]) {
            case 1:
            case 2:
                return ContainerDescriptor.newAlbumDescriptor(mediaList.id, mediaList.title);
            case 3:
            case 4:
                return ContainerDescriptor.newPlaylistDescriptor(mediaList.id, mediaList.title);
            case 5:
                return ContainerDescriptor.newAutoPlaylistDescriptor(getAutoPlaylistTypeFromId(mediaList.id), mediaList.title);
            case 6:
                return ContainerDescriptor.newRadioDescriptor(mediaList.id, null, mediaList.title);
            default:
                String valueOf = String.valueOf(mediaList);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
                sb.append("Unable to parse container descriptor for: ");
                sb.append(valueOf);
                Log.e("MusicWearProvider", sb.toString());
                return null;
        }
    }

    private static ContainerDescriptor.Type getAutoPlaylistTypeFromId(long autoPlaylistId) {
        if (autoPlaylistId == -1) {
            return ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST;
        }
        if (autoPlaylistId == -4) {
            return ContainerDescriptor.Type.THUMBS_UP_PLAYLIST;
        }
        StringBuilder sb = new StringBuilder(50);
        sb.append("Unsupported auto playlist ID: ");
        sb.append(autoPlaylistId);
        throw new IllegalArgumentException(sb.toString());
    }

    private static String getAutoPlaylistSortOrder(long autoPlaylistId) {
        if (autoPlaylistId == -4) {
            return "RatingTimestampMicrosec DESC, CanonicalName";
        }
        if (autoPlaylistId == -1) {
            return "FileDate DESC";
        }
        return null;
    }

    private WearMediaList getWearMediaListForAutoPlaylist(long autoPlaylistId, boolean containerCompleted) {
        WearMediaList wearMediaList = new WearMediaList(autoPlaylistId, getNameForAutoPlaylist(autoPlaylistId), WearMediaList.MediaListType.AUTO_PLAYLIST, null, containerCompleted);
        if (LOGV) {
            String valueOf = String.valueOf(wearMediaList);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
            sb.append("Added auto playlist: ");
            sb.append(valueOf);
            Log.d("MusicWearProvider", sb.toString());
        }
        return wearMediaList;
    }

    private String getNameForAutoPlaylist(long autoPlaylistId) {
        if (autoPlaylistId == -1) {
            return this.mContext.getString(R.string.recentlyadded_title);
        }
        if (autoPlaylistId == -4) {
            return this.mContext.getString(R.string.thumbsup_list_title);
        }
        StringBuilder sb = new StringBuilder(49);
        sb.append("Unexpected auto playlist ID: ");
        sb.append(autoPlaylistId);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public boolean isNautilusStatusStale() {
        boolean z;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(this.mContext, obj);
        try {
            if (musicPreferences.isNautilusStatusStale()) {
                if (musicPreferences.isNautilusEnabled()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    private WearMediaList getWearMediaListForRadioStation(long radioStationId, boolean containerCompleted) {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, MusicContent.RadioStations.getRadioStationUri(radioStationId), RADIO_STATION_PROJECTION, null, null, null);
        if (query == null) {
            Log.e("MusicWearProvider", "Radio station query returned null cursor.");
            return null;
        }
        try {
            if (query.moveToNext()) {
                WearMediaList wearMediaList = new WearMediaList(radioStationId, query.getString(0), WearMediaList.MediaListType.RADIO, null, containerCompleted);
                if (LOGV) {
                    String valueOf = String.valueOf(wearMediaList);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                    sb.append("Added radio station: ");
                    sb.append(valueOf);
                    Log.d("MusicWearProvider", sb.toString());
                }
                return wearMediaList;
            }
            StringBuilder sb2 = new StringBuilder(54);
            sb2.append("Unable to load radio station with ");
            sb2.append(radioStationId);
            Log.e("MusicWearProvider", sb2.toString());
            return null;
        } finally {
            query.close();
        }
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public Set<String> getOptOutNodesForMediaList(WearMediaList list) {
        Preconditions.checkArgument(!list.isSideloaded());
        if (!Gservices.getBoolean(this.mContext.getContentResolver(), "music_sync_enable_management_ui_wear", true)) {
            return ImmutableSet.of();
        }
        try {
            ColumnIndexableCursor query = MusicUtils.query(this.mContext, KeepOnWearOptOutContract.getKeeponWearOptOutKeepOnId(getKeepOnIdForMediaList(list)), new String[]{"WearNodeId"}, null, null, null);
            if (query == null) {
                Log.e("MusicWearProvider", "Keep on ID query returned null cursor");
                return ImmutableSet.of();
            }
            return getNodeIdsAndClose(query);
        } catch (KeepOnIdNotFoundException e) {
            String valueOf = String.valueOf(list.type);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
            sb.append("Couldn't get keep on id for ");
            sb.append(valueOf);
            sb.append(" list");
            Log.e("MusicWearProvider", sb.toString());
            return ImmutableSet.of();
        }
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public Set<String> getOptInNodesForSideloadedMediaList(WearMediaList list) {
        Uri sideloadedWearOptInsAlbumId;
        Preconditions.checkArgument(list.isSideloaded());
        if (!Gservices.getBoolean(this.mContext.getContentResolver(), "music_sync_sideloaded_content_to_wear", true)) {
            return ImmutableSet.of();
        }
        if (list.type == WearMediaList.MediaListType.SIDELOADED_PLAYLIST) {
            sideloadedWearOptInsAlbumId = MusicContent.SideloadedWearOptIns.getSideloadedWearOptInsListId(list.id);
        } else {
            sideloadedWearOptInsAlbumId = MusicContent.SideloadedWearOptIns.getSideloadedWearOptInsAlbumId(list.id);
        }
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, sideloadedWearOptInsAlbumId, new String[]{"WearNodeId"}, null, null, null);
        if (query == null) {
            Log.e("MusicWearProvider", "Sideloaded opt-in query returned null cursor");
            return ImmutableSet.of();
        }
        return getNodeIdsAndClose(query);
    }

    private Set<String> getNodeIdsAndClose(Cursor cursor) {
        try {
            ImmutableSet.Builder builder = ImmutableSet.builder();
            while (cursor.moveToNext()) {
                builder.add((ImmutableSet.Builder) cursor.getString(0));
            }
            return builder.build();
        } finally {
            cursor.close();
        }
    }

    @Override // com.google.android.music.wear.WearUiDataProvider
    public void setSyncToWearEnabledForList(String nodeId, WearMediaList list, boolean sync) {
        if (list.isSideloaded()) {
            setSyncToWearForSideloaded(nodeId, list, sync);
        } else {
            setSyncToWearForKeepOn(nodeId, list, sync);
        }
    }

    private void setSyncToWearForKeepOn(String nodeId, WearMediaList list, boolean sync) {
        Preconditions.checkArgument(!list.isSideloaded());
        ContentResolver contentResolver = this.mContext.getContentResolver();
        try {
            long keepOnIdForMediaList = getKeepOnIdForMediaList(list);
            if (sync) {
                contentResolver.delete(KeepOnWearOptOutContract.getKeeponWearOptOutKeepOnIdNodeId(keepOnIdForMediaList, nodeId), null, null);
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("KeepOnId", Long.valueOf(keepOnIdForMediaList));
            contentValues.put("WearNodeId", nodeId);
            contentResolver.insert(KeepOnWearOptOutContract.CONTENT_URI, contentValues);
        } catch (KeepOnIdNotFoundException e) {
            String valueOf = String.valueOf(list.type);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
            sb.append("Couldn't get keep on id for ");
            sb.append(valueOf);
            sb.append(" list");
            Log.e("MusicWearProvider", sb.toString());
        }
    }

    private void setSyncToWearForSideloaded(String nodeId, WearMediaList list, boolean sync) {
        Uri sideloadedWearOptInsListIdNodeId;
        Preconditions.checkArgument(list.isSideloaded());
        ContentResolver contentResolver = this.mContext.getContentResolver();
        if (sync) {
            ContentValues contentValues = new ContentValues();
            if (list.type == WearMediaList.MediaListType.SIDELOADED_ALBUM) {
                contentValues.put("AlbumId", Long.valueOf(list.id));
            } else {
                contentValues.put("ListId", Long.valueOf(list.id));
            }
            contentValues.put("WearNodeId", nodeId);
            contentResolver.insert(MusicContent.SideloadedWearOptIns.CONTENT_URI, contentValues);
            return;
        }
        if (list.type == WearMediaList.MediaListType.SIDELOADED_ALBUM) {
            sideloadedWearOptInsListIdNodeId = MusicContent.SideloadedWearOptIns.getSideloadedWearOptInsNodeIdAlbumId(nodeId, list.id);
        } else {
            sideloadedWearOptInsListIdNodeId = MusicContent.SideloadedWearOptIns.getSideloadedWearOptInsListIdNodeId(nodeId, list.id);
        }
        contentResolver.delete(sideloadedWearOptInsListIdNodeId, null, null);
    }

    private long getKeepOnIdFromAlbumId(long albumId) throws KeepOnIdNotFoundException {
        return getKeepOnId(KeepOnContract.getKeeponAlbumUri(albumId));
    }

    private long getKeepOnIdFromAutoPlaylistId(long autoPlaylistId) throws KeepOnIdNotFoundException {
        return getKeepOnId(KeepOnContract.getKeeponAutoPlaylistUri(autoPlaylistId));
    }

    private long getKeepOnIdFromPlaylistId(long playlistId) throws KeepOnIdNotFoundException {
        return getKeepOnId(KeepOnContract.getKeeponPlaylistUri(playlistId));
    }

    private long getKeepOnIdFromRadioStationId(long radioStationId) throws KeepOnIdNotFoundException {
        return getKeepOnId(KeepOnContract.getKeeponRadioStationUri(radioStationId));
    }

    private long getKeepOnId(Uri uri) throws KeepOnIdNotFoundException {
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, uri, new String[]{"KeepOnId"}, null, null, null);
        if (query == null) {
            throw new KeepOnIdNotFoundException("Null cursor for keep on query");
        }
        try {
            if (query.moveToNext()) {
                return query.getLong(0);
            }
            throw new KeepOnIdNotFoundException("Empty result set");
        } finally {
            query.close();
        }
    }

    private static String cursorStringNullToEmpty(Cursor cursor, int columnIndex) {
        if (cursor.isNull(columnIndex)) {
            return "";
        }
        return cursor.getString(columnIndex);
    }

    private static long cursorLongNullToValue(Cursor cursor, int columnIndex, long nullValue) {
        if (cursor.isNull(columnIndex)) {
            return nullValue;
        }
        return cursor.getLong(columnIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class KeepOnIdNotFoundException extends Exception {
        public KeepOnIdNotFoundException(String message) {
            super(message);
        }
    }
}
