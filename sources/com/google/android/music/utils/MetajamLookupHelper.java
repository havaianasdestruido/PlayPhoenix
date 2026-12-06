package com.google.android.music.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.ArtistAlbumList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.PodcastPodlistEpisodeList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.provider.contracts.SituationContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.AutoValue_MetajamLookupHelper_Result;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class MetajamLookupHelper {
    private final Context mContext;
    private final MusicPreferences mMusicPreferences;
    private final OnLaunchTutorialCallback mOnLaunchTutorialCallback;
    private final OnOpenMusicPreviewCallback mOnOpenMusicPreviewCallback;
    private final OpenMetajamItemCallback mOpenMetajamItemCallback;
    public static final String[] LOCKER_TRACK_COLS = {"title", "album_id", "SongId", "_id"};
    public static final String[] LOCKER_ALBUM_COLS = {"album_name", "album_id"};
    public static final String[] LOCKER_ARTIST_COLS = {"artist", "_id"};
    public static final String[] REMOTE_TRACK_COLS = {"title", "artworkUrl", "StoreAlbumId", "trackAvailableForSubscription"};
    public static final String[] REMOTE_ALBUM_COLS = {"album_name"};
    public static final String[] REMOTE_ARTIST_COLS = {"artist", "artworkUrl"};
    public static final String[] CURATED_STATION_COLS = {"radio_content_type"};
    public static final String[] REMOTE_EPISODE_COLS = {"episode_series_id"};
    public static final String[] REMOTE_SITUATION_COLS = {"situation_title", "situation_description", "situation_wide_image_url"};
    public static final String[] RADIO_STATION_COLS = {"radio_name", "radio_art"};

    /* loaded from: classes2.dex */
    public interface OnLaunchTutorialCallback {
        boolean onLaunchTutorialToTryNautilusWithMetajamIdDestination();
    }

    /* loaded from: classes2.dex */
    public interface OnOpenMusicPreviewCallback {
        void onOpenMusicPreview(final String metajamId);
    }

    public MetajamLookupHelper(final Context context, final OpenMetajamItemCallback openMetajamItemCallback, final MusicPreferences musicPreferences, final OnOpenMusicPreviewCallback onOpenMusicPreviewCallback, final OnLaunchTutorialCallback onLaunchTutorialCallback) {
        this.mContext = context;
        this.mOpenMetajamItemCallback = openMetajamItemCallback;
        this.mMusicPreferences = musicPreferences;
        this.mOnOpenMusicPreviewCallback = onOpenMusicPreviewCallback;
        this.mOnLaunchTutorialCallback = onLaunchTutorialCallback;
    }

    public Result process(final OpenMetajamItemInfo openMetajamItemInfo) {
        String itemId = openMetajamItemInfo.getItemId();
        String valueOf = String.valueOf(itemId);
        Log.d("MetajamLookupHelper", valueOf.length() != 0 ? "process, itemId = ".concat(valueOf) : new String("process, itemId = "));
        if ((ConfigUtils.shouldForceSignUp(openMetajamItemInfo.isSignUpForced(), openMetajamItemInfo.isSignUpNonFamily()) || this.mMusicPreferences.getSyncAccount() == null) && this.mOnLaunchTutorialCallback.onLaunchTutorialToTryNautilusWithMetajamIdDestination()) {
            this.mOpenMetajamItemCallback.onSuccess();
            return Result.newBuilder().setTutorialLaunched(true).build();
        } else if (openMetajamItemInfo.isRadio()) {
            return retrieveMetajamStationResultFromServer(openMetajamItemInfo);
        } else {
            if (MetajamIdUtils.isTrack(itemId)) {
                return retrieveTrackFromLocker(openMetajamItemInfo);
            }
            if (MetajamIdUtils.isAlbum(itemId)) {
                return retrieveAlbumFromLocker(openMetajamItemInfo);
            }
            if (MetajamIdUtils.isArtist(itemId)) {
                return retrieveArtistFromLocker(openMetajamItemInfo);
            }
            if (MetajamIdUtils.isCuratedStation(itemId)) {
                return retrieveMetajamStationResultFromServer(openMetajamItemInfo);
            }
            if (MetajamIdUtils.isPodcastSeries(itemId)) {
                return retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
            }
            if (MetajamIdUtils.isPodcastEpisode(itemId)) {
                return retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
            }
            if (MetajamIdUtils.isSituation(openMetajamItemInfo.getItemId())) {
                return retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
            }
            if (MetajamIdUtils.isLockerTrackId(itemId)) {
                return retrieveTrackFromLockerBySourceId(itemId);
            }
            return null;
        }
    }

    private Result retrieveMetajamTrackResultFromServer(final String metajamId) {
        ColumnIndexableCursor columnIndexableCursor;
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, AudioContract.getNautilusAudioUri(metajamId), REMOTE_TRACK_COLS, null, null, null);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                IOUtils.safeClose(null);
                throw th;
            }
            try {
                Result transformTrackFromServerCursor = transformTrackFromServerCursor(columnIndexableCursor, metajamId);
                if (transformTrackFromServerCursor == null) {
                    String valueOf = String.valueOf(metajamId);
                    Log.e("MetajamLookupHelper", valueOf.length() != 0 ? "Track not found for metajam id: ".concat(valueOf) : new String("Track not found for metajam id: "));
                    this.mOpenMetajamItemCallback.onTrackError();
                } else {
                    this.mOpenMetajamItemCallback.onSuccess();
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformTrackFromServerCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onTrackError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    private Result retrieveMetajamAlbumResultFromServer(final String metajamId) {
        ColumnIndexableCursor columnIndexableCursor;
        ?? r1 = AlbumContract.getAudioInNautilusAlbumCount(this.mContext, metajamId, false) > 0 ? 1 : 0;
        if (r1 == 0) {
            this.mOpenMetajamItemCallback.onAlbumError();
            return null;
        }
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, AlbumContract.getNautilusAlbumsUri(metajamId), REMOTE_ALBUM_COLS, null, null, null);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                r1 = 0;
                IOUtils.safeClose(r1);
                throw th;
            }
            try {
                Result transformAlbumFromServerCursor = transformAlbumFromServerCursor(columnIndexableCursor, metajamId);
                if (transformAlbumFromServerCursor == null) {
                    String valueOf = String.valueOf(metajamId);
                    Log.d("MetajamLookupHelper", valueOf.length() != 0 ? "Album not found for metajam id: ".concat(valueOf) : new String("Album not found for metajam id: "));
                    this.mOpenMetajamItemCallback.onAlbumError();
                } else {
                    this.mOpenMetajamItemCallback.onSuccess();
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformAlbumFromServerCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onAlbumError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(r1);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    private Result retrieveMetajamArtistResultFromServer(final String metajamId) {
        ColumnIndexableCursor columnIndexableCursor;
        ?? r1 = 0;
        r1 = (ArtistContract.getTopSongsCountByArtist(this.mContext, metajamId, false) > 0 || ArtistContract.getAlbumsByNautilusArtistCount(this.mContext, metajamId, false) > 0) ? 1 : 1;
        if (r1 == 0) {
            this.mOpenMetajamItemCallback.onArtistError();
            return null;
        }
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, ArtistContract.getNautilusArtistsUri(metajamId), REMOTE_ARTIST_COLS, null, null, null);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                r1 = 0;
                IOUtils.safeClose(r1);
                throw th;
            }
            try {
                Result transformArtistFromServerCursor = transformArtistFromServerCursor(columnIndexableCursor, metajamId);
                if (transformArtistFromServerCursor == null) {
                    String valueOf = String.valueOf(metajamId);
                    Log.i("MetajamLookupHelper", valueOf.length() != 0 ? "Artist not found for metajam id: ".concat(valueOf) : new String("Artist not found for metajam id: "));
                    this.mOpenMetajamItemCallback.onArtistError();
                } else {
                    this.mOpenMetajamItemCallback.onSuccess();
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformArtistFromServerCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onArtistError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(r1);
            throw th;
        }
    }

    private Result retrieveAlbumFromLocker(final OpenMetajamItemInfo openMetajamItemInfo) {
        try {
            try {
                Uri lockerAlbumUri = AlbumContract.getLockerAlbumUri(openMetajamItemInfo.getItemId());
                ColumnIndexableCursor safeQuery = MusicUtils.safeQuery(this.mContext, openMetajamItemInfo.isLockerOnly() ? lockerAlbumUri.buildUpon().appendQueryParameter("lockerOnly", String.valueOf(true)).build() : lockerAlbumUri, LOCKER_ALBUM_COLS, null, null, null, false, false);
                Result transformAlbumCursor = transformAlbumCursor(safeQuery, openMetajamItemInfo.getItemId());
                if (transformAlbumCursor == null) {
                    Result retrieveMetajamTransformationResultFromServer = retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
                    IOUtils.safeClose(safeQuery);
                    return retrieveMetajamTransformationResultFromServer;
                }
                this.mOpenMetajamItemCallback.onSuccess();
                IOUtils.safeClose(safeQuery);
                return transformAlbumCursor;
            } catch (MusicUtils.QueryException e) {
                Result retrieveMetajamTransformationResultFromServer2 = retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
                IOUtils.safeClose(null);
                return retrieveMetajamTransformationResultFromServer2;
            }
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    private Result retrieveArtistFromLocker(final OpenMetajamItemInfo openMetajamItemInfo) {
        try {
            try {
                Uri lockerArtistUri = ArtistContract.getLockerArtistUri(openMetajamItemInfo.getItemId());
                ColumnIndexableCursor safeQuery = MusicUtils.safeQuery(this.mContext, openMetajamItemInfo.isLockerOnly() ? lockerArtistUri.buildUpon().appendQueryParameter("lockerOnly", String.valueOf(true)).build() : lockerArtistUri, LOCKER_ARTIST_COLS, null, null, null, false, false);
                Result transformArtistCursor = transformArtistCursor(safeQuery, openMetajamItemInfo.getItemId());
                if (transformArtistCursor == null) {
                    Result retrieveMetajamTransformationResultFromServer = retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
                    IOUtils.safeClose(safeQuery);
                    return retrieveMetajamTransformationResultFromServer;
                }
                String valueOf = String.valueOf(transformArtistCursor.getArtistId());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
                sb.append("Found artist in locker: ");
                sb.append(valueOf);
                Log.d("MetajamLookupHelper", sb.toString());
                this.mOpenMetajamItemCallback.onSuccess();
                IOUtils.safeClose(safeQuery);
                return transformArtistCursor;
            } catch (MusicUtils.QueryException e) {
                Result retrieveMetajamTransformationResultFromServer2 = retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
                IOUtils.safeClose(null);
                return retrieveMetajamTransformationResultFromServer2;
            }
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.music.mix.MixDescriptor$Type] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    private Result retrieveMetajamStationResultFromServer(final OpenMetajamItemInfo openMetajamItemInfo) {
        ColumnIndexableCursor columnIndexableCursor;
        ?? typeFromMetajamId = MusicContent.RadioStations.getTypeFromMetajamId(openMetajamItemInfo.getItemId());
        if (typeFromMetajamId != MixDescriptor.Type.CURATED_SEED) {
            return retrieveMetajamStationResult(openMetajamItemInfo);
        }
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, MusicContent.RadioStations.getRadioStationAnnotationUri(openMetajamItemInfo.getItemId(), typeFromMetajamId), CURATED_STATION_COLS, null, null, null);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                typeFromMetajamId = 0;
                IOUtils.safeClose(typeFromMetajamId);
                throw th;
            }
            try {
                Result transformStationFromServerCursor = transformStationFromServerCursor(columnIndexableCursor, openMetajamItemInfo.getItemId());
                if (transformStationFromServerCursor == null) {
                    this.mOpenMetajamItemCallback.onStationError();
                } else if (transformStationFromServerCursor.getRadioType().intValue() != 2) {
                    Result retrieveMetajamStationResult = retrieveMetajamStationResult(openMetajamItemInfo);
                    IOUtils.safeClose(columnIndexableCursor);
                    return retrieveMetajamStationResult;
                } else {
                    PodcastPodlistEpisodeList podcastPodlistEpisodeList = (PodcastPodlistEpisodeList) transformStationFromServerCursor.getSongList();
                    if (Feature.get().isPodcastsEnabled() && podcastPodlistEpisodeList.hasValidMetadata(this.mContext)) {
                        this.mOpenMetajamItemCallback.onSuccess();
                    } else {
                        this.mOpenMetajamItemCallback.onStationError();
                    }
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformStationFromServerCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onStationError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(typeFromMetajamId);
            throw th;
        }
    }

    private Result retrieveTrackFromLocker(final OpenMetajamItemInfo openMetajamItemInfo) {
        try {
            try {
                ColumnIndexableCursor safeQuery = MusicUtils.safeQuery(this.mContext, AudioContract.getTrackUriByMetajamId(openMetajamItemInfo.getItemId()), LOCKER_TRACK_COLS, null, null, null, false, false);
                Result transformTrackCursor = transformTrackCursor(safeQuery, openMetajamItemInfo.getItemId());
                if (transformTrackCursor == null) {
                    Result retrieveMetajamTransformationResultFromServer = retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
                    IOUtils.safeClose(safeQuery);
                    return retrieveMetajamTransformationResultFromServer;
                }
                this.mOpenMetajamItemCallback.onSuccess();
                IOUtils.safeClose(safeQuery);
                return transformTrackCursor;
            } catch (MusicUtils.QueryException e) {
                Result retrieveMetajamTransformationResultFromServer2 = retrieveMetajamTransformationResultFromServer(openMetajamItemInfo);
                IOUtils.safeClose(null);
                return retrieveMetajamTransformationResultFromServer2;
            }
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public Result retrieveTrackFromLockerBySourceId(String sourceId) {
        ColumnIndexableCursor columnIndexableCursor;
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, AudioContract.getTrackUriBySourceId(sourceId), LOCKER_TRACK_COLS, null, null, null, false, false);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                IOUtils.safeClose(null);
                throw th;
            }
            try {
                Result transformTrackCursor = transformTrackCursor(columnIndexableCursor, sourceId);
                if (transformTrackCursor == null) {
                    this.mOpenMetajamItemCallback.onTrackError();
                } else {
                    this.mOpenMetajamItemCallback.onSuccess();
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformTrackCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onTrackError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    private Result retrieveMetajamStationResult(final OpenMetajamItemInfo openMetajamItemInfo) {
        ColumnIndexableCursor columnIndexableCursor;
        ?? isNautilusOrWoodstockUser = this.mMusicPreferences.isNautilusOrWoodstockUser();
        if (isNautilusOrWoodstockUser == 0) {
            this.mOpenMetajamItemCallback.onStationError();
            return null;
        }
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, MusicContent.RadioStations.getRadioStationAnnotationUri(openMetajamItemInfo.getItemId(), MusicContent.RadioStations.getTypeFromMetajamId(openMetajamItemInfo.getItemId())), RADIO_STATION_COLS, null, null, null);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                isNautilusOrWoodstockUser = 0;
                IOUtils.safeClose(isNautilusOrWoodstockUser);
                throw th;
            }
            try {
                Result transformCuratedStationCursor = transformCuratedStationCursor(columnIndexableCursor, openMetajamItemInfo.getItemId(), openMetajamItemInfo.getLink());
                if (transformCuratedStationCursor == null) {
                    this.mOpenMetajamItemCallback.onStationError();
                } else {
                    this.mOpenMetajamItemCallback.onSuccess();
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformCuratedStationCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onStationError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(isNautilusOrWoodstockUser);
            throw th;
        }
    }

    private Result retrieveMetajamEpisodeResultFromServer(final String metajamId) {
        ColumnIndexableCursor columnIndexableCursor;
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, PodcastEpisodeContract.getEpisodeUri(metajamId), REMOTE_EPISODE_COLS, null, null, null);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                IOUtils.safeClose(null);
                throw th;
            }
            try {
                Result transformPodcastSeriesCursor = transformPodcastSeriesCursor(columnIndexableCursor, metajamId);
                if (transformPodcastSeriesCursor == null) {
                    String valueOf = String.valueOf(metajamId);
                    Log.i("MetajamLookupHelper", valueOf.length() != 0 ? "Series not found for episode metajam id: ".concat(valueOf) : new String("Series not found for episode metajam id: "));
                    this.mOpenMetajamItemCallback.onEpisodeError();
                } else {
                    String valueOf2 = String.valueOf(transformPodcastSeriesCursor.getEpisodeSeries());
                    Log.d("MetajamLookupHelper", valueOf2.length() != 0 ? "Found episode series: ".concat(valueOf2) : new String("Found episode series: "));
                    this.mOpenMetajamItemCallback.onSuccess();
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformPodcastSeriesCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onEpisodeError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(null);
            throw th;
        }
    }

    private Result retrieveSituationResult(final String metajamId) {
        ColumnIndexableCursor columnIndexableCursor;
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(this.mContext, SituationContract.getSituationUri(metajamId), REMOTE_SITUATION_COLS, null, null, null);
            } catch (MusicUtils.QueryException e) {
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                IOUtils.safeClose(null);
                throw th;
            }
            try {
                Result transformSituationCursor = transformSituationCursor(columnIndexableCursor, metajamId);
                if (transformSituationCursor == null) {
                    this.mOpenMetajamItemCallback.onSituationError();
                } else {
                    this.mOpenMetajamItemCallback.onSuccess();
                }
                IOUtils.safeClose(columnIndexableCursor);
                return transformSituationCursor;
            } catch (MusicUtils.QueryException e2) {
                this.mOpenMetajamItemCallback.onSituationError();
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            IOUtils.safeClose(null);
            throw th;
        }
    }

    private Result retrieveMetajamTransformationResultFromServer(final OpenMetajamItemInfo metajamItemInfo) {
        String itemId = metajamItemInfo.getItemId();
        if (TextUtils.isEmpty(itemId) || !Factory.getNetworkConnectivityMonitor(this.mContext).isConnected()) {
            this.mOpenMetajamItemCallback.onConnectionError();
            return null;
        }
        if (MetajamIdUtils.isTrack(itemId)) {
            if (canShowSubscriptionDetailsPage()) {
                return retrieveMetajamTrackResultFromServer(itemId);
            }
            if (metajamItemInfo.isSignUpIfNeeded()) {
                if (this.mOnLaunchTutorialCallback.onLaunchTutorialToTryNautilusWithMetajamIdDestination()) {
                    this.mOpenMetajamItemCallback.onSuccess();
                    return null;
                }
            } else if (metajamItemInfo.isGSASoundSearch()) {
                OnOpenMusicPreviewCallback onOpenMusicPreviewCallback = this.mOnOpenMusicPreviewCallback;
                if (onOpenMusicPreviewCallback != null) {
                    onOpenMusicPreviewCallback.onOpenMusicPreview(itemId);
                }
            } else {
                this.mOpenMetajamItemCallback.onTrackError();
            }
        } else if (MetajamIdUtils.isAlbum(itemId)) {
            if (canShowSubscriptionDetailsPage()) {
                return retrieveMetajamAlbumResultFromServer(itemId);
            }
            if (metajamItemInfo.isSignUpIfNeeded()) {
                if (this.mOnLaunchTutorialCallback.onLaunchTutorialToTryNautilusWithMetajamIdDestination()) {
                    this.mOpenMetajamItemCallback.onSuccess();
                    return null;
                }
            } else {
                this.mOpenMetajamItemCallback.onAlbumError();
            }
        } else if (MetajamIdUtils.isArtist(itemId)) {
            if (canShowSubscriptionDetailsPage()) {
                return retrieveMetajamArtistResultFromServer(itemId);
            }
            if (metajamItemInfo.isSignUpIfNeeded()) {
                if (this.mOnLaunchTutorialCallback.onLaunchTutorialToTryNautilusWithMetajamIdDestination()) {
                    this.mOpenMetajamItemCallback.onSuccess();
                    return null;
                }
            } else {
                this.mOpenMetajamItemCallback.onArtistError();
            }
        } else if (MetajamIdUtils.isPodcastSeries(itemId)) {
            if (this.mMusicPreferences.isPodcastsEnabled()) {
                this.mOpenMetajamItemCallback.onSuccess();
                return Result.newBuilder().setMetajamId(itemId).setFromServer(true).setMetajamType(MetajamIdUtils.IdType.PODCAST_SERIES).build();
            }
            this.mOpenMetajamItemCallback.onSeriesError();
        } else if (MetajamIdUtils.isPodcastEpisode(itemId)) {
            if (this.mMusicPreferences.isPodcastsEnabled()) {
                return retrieveMetajamEpisodeResultFromServer(itemId);
            }
            this.mOpenMetajamItemCallback.onEpisodeError();
        } else if (MetajamIdUtils.isSituation(itemId)) {
            if (this.mMusicPreferences.isNautilusOrWoodstockUser()) {
                return retrieveSituationResult(itemId);
            }
            this.mOpenMetajamItemCallback.onSituationError();
        } else {
            String valueOf = String.valueOf(itemId);
            Log.wtf("MetajamLookupHelper", valueOf.length() != 0 ? "Metajam id started with unknown prefix: ".concat(valueOf) : new String("Metajam id started with unknown prefix: "));
            this.mOpenMetajamItemCallback.onLookupError();
        }
        return null;
    }

    private boolean canShowSubscriptionDetailsPage() {
        return this.mMusicPreferences.isNautilusEnabled();
    }

    private Result transformPodcastSeriesCursor(final ColumnIndexableCursor cursor, final String metajamId) {
        if (cursor.moveToFirst() && !cursor.isNull("episode_series_id")) {
            return Result.newBuilder().setEpisodeSeries(cursor.getString("episode_series_id")).setMetajamType(MetajamIdUtils.IdType.PODCAST_SERIES).setMetajamId(metajamId).build();
        }
        return null;
    }

    private Result transformSituationCursor(final ColumnIndexableCursor cursor, final String metajamId) {
        if (cursor.moveToFirst()) {
            return Result.newBuilder().setTitle(cursor.getString("situation_title")).setSituationDescription(cursor.getString("situation_description")).setArtUrl(cursor.getString("situation_wide_image_url")).setMetajamType(MetajamIdUtils.IdType.SITUATION).setMetajamId(metajamId).build();
        }
        return null;
    }

    private Result transformCuratedStationCursor(final ColumnIndexableCursor cursor, final String metajamId, final String link) {
        if (cursor.moveToFirst()) {
            return Result.newBuilder().setMixDescriptor(MixDescriptor.forRemoteSeed(metajamId, MusicContent.RadioStations.getTypeFromMetajamId(metajamId), cursor.getString("radio_name"), cursor.getString("radio_art"), true, null)).setMetajamType(MetajamIdUtils.IdType.CURATED_STATION).setLinkText(TextUtils.isEmpty(link) ? null : Uri.parse(link).getQueryParameter("t")).setLink(link).setSeedId(metajamId).setMetajamId(metajamId).build();
        }
        return null;
    }

    private Result transformArtistCursor(ColumnIndexableCursor cursor, final String metajamId) {
        while (cursor.moveToNext()) {
            if (!TextUtils.isEmpty(cursor.getString("artist", (String) null)) && !cursor.isNull("_id")) {
                long j = cursor.getLong("_id");
                String string = cursor.getString("artist");
                return Result.newBuilder().setArtistId(Long.valueOf(j)).setArtistAlbumList(new ArtistAlbumList(j, string, true)).setMetajamType(MetajamIdUtils.IdType.ARTIST).setMetajamId(metajamId).setSongList(getArtistSongList(j, metajamId, string)).build();
            }
        }
        return null;
    }

    private Result transformTrackCursor(ColumnIndexableCursor cursor, final String metajamId) {
        if (!cursor.moveToFirst() || cursor.isNull("album_id") || cursor.isNull("SongId")) {
            return null;
        }
        ContainerDescriptor newSingleSongDescriptor = ContainerDescriptor.newSingleSongDescriptor(cursor.getLong("_id"), cursor.getString("title", (String) null));
        return Result.newBuilder().setId(Long.valueOf(cursor.getLong("SongId"))).setAlbumId(Long.valueOf(cursor.getLong("album_id"))).setSongList(new SingleSongList(newSingleSongDescriptor, newSingleSongDescriptor.getLocalId(), newSingleSongDescriptor.getName())).setMetajamType(MetajamIdUtils.IdType.TRACK).setMetajamId(metajamId).build();
    }

    private Result transformTrackFromServerCursor(final ColumnIndexableCursor cursor, final String metajamId) {
        if (cursor.moveToFirst() && !cursor.isNull("title") && cursor.getInt("trackAvailableForSubscription", 0) == 1) {
            String string = cursor.getString("artworkUrl", (String) null);
            String string2 = cursor.getString("title");
            return Result.newBuilder().setArtUrl(string).setTitle(string2).setFromServer(true).setMetajamId(cursor.getString("StoreAlbumId")).setMetajamType(MetajamIdUtils.IdType.TRACK).setMixDescriptor(MixDescriptor.forRemoteSeed(metajamId, MixDescriptor.Type.TRACK_SEED, string2, string, true, null)).build();
        }
        return null;
    }

    private Result transformAlbumCursor(ColumnIndexableCursor cursor, final String metajamId) {
        if (cursor.moveToFirst() && !cursor.isNull("album_id")) {
            long j = cursor.getLong("album_id");
            return Result.newBuilder().setAlbumId(Long.valueOf(j)).setMetajamType(MetajamIdUtils.IdType.ALBUM).setSongList(new AlbumSongList(j, false)).setMetajamId(metajamId).build();
        }
        return null;
    }

    private Result transformAlbumFromServerCursor(final ColumnIndexableCursor cursor, final String metajamId) {
        if (cursor.moveToFirst()) {
            return Result.newBuilder().setSongList(new NautilusAlbumSongList(metajamId)).setMetajamId(metajamId).setFromServer(true).setMetajamType(MetajamIdUtils.IdType.ALBUM).build();
        }
        return null;
    }

    private Result transformArtistFromServerCursor(final ColumnIndexableCursor cursor, final String metajamId) {
        if (cursor.moveToFirst() && !cursor.isNull("artist")) {
            String string = cursor.getString("artist");
            return Result.newBuilder().setFromServer(true).setArtist(string).setMetajamId(metajamId).setSongList(new NautilusArtistSongList(metajamId, string)).setMetajamType(MetajamIdUtils.IdType.ARTIST).build();
        }
        return null;
    }

    private Result transformStationFromServerCursor(final ColumnIndexableCursor cursor, final String metajamId) {
        if (cursor.moveToFirst() && !cursor.isNull("radio_content_type")) {
            int i = cursor.getInt(0);
            Result.Builder newBuilder = Result.newBuilder();
            newBuilder.setRadioType(Integer.valueOf(i)).setFromServer(true);
            if (i == 2) {
                newBuilder.setSongList(new PodcastPodlistEpisodeList(metajamId));
            }
            return newBuilder.setMetajamType(MetajamIdUtils.IdType.PODCAST_EPISODE).setMetajamId(metajamId).build();
        }
        return null;
    }

    private SongList getArtistSongList(final long artistId, final String metajamId, final String name) {
        if (artistId > 0) {
            return new NautilusArtistSongList(metajamId, name);
        }
        return new ArtistSongList(artistId, name, 0, true);
    }

    /* loaded from: classes2.dex */
    public static abstract class Result {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract Result build();

            public abstract Builder setAlbumId(Long albumId);

            public abstract Builder setArtUrl(final String imageUrl);

            public abstract Builder setArtist(final String artist);

            public abstract Builder setArtistAlbumList(final ArtistAlbumList artistAlbumList);

            public abstract Builder setArtistId(Long artistId);

            public abstract Builder setEpisodeSeries(final String episodeSeries);

            public abstract Builder setFromServer(final Boolean fromServer);

            public abstract Builder setId(Long trackId);

            public abstract Builder setLink(final String link);

            public abstract Builder setLinkText(final String linkText);

            public abstract Builder setMetajamId(final String metajamId);

            public abstract Builder setMetajamType(final MetajamIdUtils.IdType type);

            public abstract Builder setMixDescriptor(final MixDescriptor mixDescriptor);

            public abstract Builder setRadioType(final Integer radioType);

            public abstract Builder setSeedId(final String seedId);

            public abstract Builder setSituationDescription(final String description);

            public abstract Builder setSongList(final SongList songList);

            public abstract Builder setTitle(final String title);

            public abstract Builder setTutorialLaunched(final boolean tutorialLaunched);
        }

        public abstract Long getAlbumId();

        public abstract String getArtUrl();

        public abstract String getArtist();

        public abstract ArtistAlbumList getArtistAlbumList();

        public abstract Long getArtistId();

        public abstract String getEpisodeSeries();

        public abstract Boolean getFromServer();

        public abstract Long getId();

        public abstract String getLink();

        public abstract String getLinkText();

        public abstract String getMetajamId();

        public abstract MetajamIdUtils.IdType getMetajamType();

        public abstract MixDescriptor getMixDescriptor();

        public abstract Integer getRadioType();

        public abstract String getSeedId();

        public abstract String getSituationDescription();

        public abstract SongList getSongList();

        public abstract String getTitle();

        public abstract boolean getTutorialLaunched();

        public static Builder newBuilder() {
            AutoValue_MetajamLookupHelper_Result.Builder builder = new AutoValue_MetajamLookupHelper_Result.Builder();
            builder.setTutorialLaunched(false);
            return builder;
        }
    }
}
