package com.google.android.music.art;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.provider.contracts.GenreContract;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.provider.contracts.PodcastPodlistContract;
import com.google.android.music.provider.contracts.PodcastSeriesContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.utils.collections.Sets;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class ArtDescriptorHandler {
    protected final Context mAppContext;
    static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    private static final String[] XAUDIO_COLUMNS = {"AlbumArtLocation", "album_id"};
    private static final String[] ALBUM_ART_COLUMNS = {"album_art"};
    private static final String[] NAUTILUS_ART_COLUMNS = {"artworkUrl"};
    private static final String[] RADIO_COLUMNS = {"radio_art", "radio_seed_source_type", "radio_seed_source_id"};
    private static final String[] ALBUM_ID_COLUMNS = {"album_id"};
    private static final String[] PODCAST_EPISODE_ART_COLUMNS = {"episode_art"};
    private static final String[] PODCAST_SERIES_ART_COLUMNS = {"series_art"};
    private static final String[] PODCAST_PODLIST_WIDE_ART_COLUMNS = {"podlist_composite_art_wide"};
    private static final String[] PODCAST_PODLIST_SQUARE_ART_COLUMNS = {"podlist_composite_art_square"};
    private static final String[] PODCAST_PODLIST_ARTWORK_LOCATION_COLUMNS = {"podlist_artwork_location"};

    /* loaded from: classes.dex */
    protected enum PlaylistArtType {
        USER,
        AUTOPLAYLIST,
        SHARED_WITH_ME
    }

    protected abstract void fillNeededItemsImpl(ArtRequest request);

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtDescriptorHandler(Context context) {
        this.mAppContext = context.getApplicationContext();
    }

    public boolean fillNeededItems(ArtRequest request) {
        if (!request.externalChangeState(11)) {
            return false;
        }
        fillNeededItemsImpl(request);
        if (request.getDescriptor().useDefaultIfMissing) {
            request.setDefaultArtDescriptor(createStaticArtDescriptor(request, getDefaultArtId(request.getDescriptor()), ArtResolverImpl.DEFAULT_CONFIG));
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getDefaultArtId(ArtDescriptor descriptor) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$art$ArtType[descriptor.artType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return 201;
            case 5:
                return 405;
            case 6:
            case 7:
            case 8:
                return 202;
            case 9:
                return 303;
            case 10:
                return 101;
            default:
                String valueOf = String.valueOf(descriptor.artType);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 64);
                sb.append("ArtType must be explicitly handled or handled in subclass, type=");
                sb.append(valueOf);
                Log.wtf(sb.toString(), new Throwable());
                return -1;
        }
    }

    public ArtPostProcessor getPostProcessor(ArtDescriptor descriptor) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$art$ArtType[descriptor.artType.ordinal()];
        if (i != 5) {
            if (i == 9) {
                return CircularCropPostProcessor.getInstance();
            }
            if (i == 10) {
                return QueueHeaderPostProcessor.getInstance();
            }
        } else if (Math.abs(descriptor.aspectRatio - 1.0f) < 0.01f) {
            return AvatarCropPostProcessor.getInstance(this.mAppContext.getResources());
        }
        return SingleImageCropPostProcessor.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int addMultiUrlStringItems(ArtRequest request, String multiUrl) {
        return addMultiUrlStringItems(request, multiUrl, 8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int addMultiUrlStringItems(ArtRequest request, String multiUrl, int limit) {
        Preconditions.checkNotNull(multiUrl);
        boolean z = limit > 0 && limit <= 8;
        StringBuilder sb = new StringBuilder(32);
        sb.append("limit out of bounds: ");
        sb.append(limit);
        Preconditions.checkArgument(z, sb.toString());
        String[] enforceCompositeItemLimit = enforceCompositeItemLimit(MusicUtils.decodeStringArray(multiUrl));
        for (String str : enforceCompositeItemLimit) {
            addRequiredUrlDescriptor(request, str);
        }
        return enforceCompositeItemLimit.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addArtByTrackId(ArtRequest request, long trackId, String trackMetajamId) {
        int i;
        if (TextUtils.isEmpty(trackMetajamId)) {
            i = 0;
        } else {
            i = addUrlsFromUri(request, AudioContract.getNautilusAudioUri(trackMetajamId), true, XAUDIO_COLUMNS, 1);
        }
        if (i < 1 && trackId >= 0 && addUrlsFromUri(request, AudioContract.getAudioUri(trackId), true, XAUDIO_COLUMNS, 1) < 1 && LOGV) {
            String valueOf = String.valueOf(request);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
            sb.append("Got invalid track id for request=");
            sb.append(valueOf);
            Log.w("ArtDescriptorHandler", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addArtByAlbumId(ArtRequest request, long albumId) {
        ColumnIndexableCursor columnIndexableCursor;
        if (albumId < 0) {
            if (LOGV) {
                String valueOf = String.valueOf(request);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
                sb.append("Got invalid album id for request=");
                sb.append(valueOf);
                Log.w("ArtDescriptorHandler", sb.toString());
                return;
            }
            return;
        }
        String str = null;
        try {
            columnIndexableCursor = MusicUtils.query(this.mAppContext, AlbumContract.getAlbumsUri(albumId), ALBUM_ART_COLUMNS, null, null, null);
            while (columnIndexableCursor != null) {
                try {
                    if (!columnIndexableCursor.moveToNext() || !TextUtils.isEmpty(str)) {
                        break;
                    } else if (!columnIndexableCursor.isNull(0)) {
                        str = columnIndexableCursor.getString(0);
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            if (!TextUtils.isEmpty(str)) {
                addRequiredUrlDescriptor(request, str);
                return;
            }
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("Unable to resolve album id '");
            sb2.append(albumId);
            sb2.append("' to a URL. No art will be shown");
            Log.w("ArtDescriptorHandler", sb2.toString());
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addArtByArtistId(ArtRequest request, long artistId, String artistMetajamId) {
        long j;
        if (TextUtils.isEmpty(artistMetajamId) && artistId < 0) {
            Log.w("ArtDescriptorHandler", "artistId and metajamId are both empty. Unable to look up artist art.");
            return;
        }
        if (TextUtils.isEmpty(artistMetajamId)) {
            j = 0;
        } else {
            j = addUrlsFromUri(request, ArtistContract.getNautilusArtistsUri(artistMetajamId), true, NAUTILUS_ART_COLUMNS, 1) + 0;
        }
        if (j == 0 && artistId >= 0) {
            j += addUrlsFromUri(request, ArtistContract.getArtistsUri(artistId), true, NAUTILUS_ART_COLUMNS, 1);
        }
        if (j == 0 && artistId >= 0) {
            addUrlsFromUri(request, ArtistContract.getAlbumsByArtistsUri(artistId), true, ALBUM_ART_COLUMNS, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addArtByPodcastEpisodeId(ArtRequest request, String podcastEpisodeId) {
        if (TextUtils.isEmpty(podcastEpisodeId)) {
            Log.w("ArtDescriptorHandler", "podcastEpisodeId is empty. Unable to look up podcast episode art.");
        } else {
            addUrlsFromUri(request, PodcastEpisodeContract.getEpisodeUri(podcastEpisodeId), true, PODCAST_EPISODE_ART_COLUMNS, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addArtByPodcastSeriesId(ArtRequest request, String podcastSeriesId) {
        if (TextUtils.isEmpty(podcastSeriesId)) {
            Log.w("ArtDescriptorHandler", "podcastSeriesId is empty. Unable to look up podcast series art.");
        } else {
            addUrlsFromUri(request, PodcastSeriesContract.getSeriesUri(podcastSeriesId), true, PODCAST_SERIES_ART_COLUMNS, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addWideArtByPodcastPodlistId(ArtRequest request, String podcastPodlistId) {
        if (TextUtils.isEmpty(podcastPodlistId)) {
            Log.w("ArtDescriptorHandler", "podcastPodlistId is empty. Unable to look up podcast podlist art.");
        } else {
            addUrlsFromUri(request, PodcastPodlistContract.getPodlistUri(podcastPodlistId), true, PODCAST_PODLIST_WIDE_ART_COLUMNS, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addSquareArtByPodcastPodlistId(ArtRequest request, String podcastPodlistId) {
        if (TextUtils.isEmpty(podcastPodlistId)) {
            Log.w("ArtDescriptorHandler", "podcastPodlistId is empty. Unable to look up podcast podlist art.");
        } else {
            addUrlsFromUri(request, PodcastPodlistContract.getPodlistUri(podcastPodlistId), true, PODCAST_PODLIST_SQUARE_ART_COLUMNS, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void addAllArtByPodcastPodlistId(ArtRequest request, String podcastPodlistId) {
        if (TextUtils.isEmpty(podcastPodlistId)) {
            Log.w("ArtDescriptorHandler", "podcastPodlistId is empty. Unable to look up podcast podlist art.");
        } else {
            addUrlsFromUri(request, PodcastPodlistContract.getPodlistUri(podcastPodlistId), true, PODCAST_PODLIST_ARTWORK_LOCATION_COLUMNS, 4);
        }
    }

    protected final int addUrlsFromUri(ArtRequest request, Uri uri, boolean includeExternal, String[] projection) {
        return addUrlsFromUri(request, uri, includeExternal, projection, 8);
    }

    protected final int addUrlsFromUri(ArtRequest request, Uri uri, boolean includeExternal, String[] projection, int limit) {
        HashSet hashSet;
        Preconditions.checkNotNull(projection);
        Preconditions.checkArgument(projection.length >= 1 && !TextUtils.isEmpty(projection[0]));
        Preconditions.checkArgument(projection.length == 1 || (projection.length == 2 && !TextUtils.isEmpty(projection[1])));
        if (limit <= 0) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Invalid limit specified: ");
            sb.append(limit);
            throw new IllegalArgumentException(sb.toString());
        }
        int min = Math.min(limit, 8);
        boolean z = projection.length == 2;
        HashSet<String> newHashSet = Sets.newHashSet();
        ColumnIndexableCursor columnIndexableCursor = null;
        if (z) {
            hashSet = Sets.newHashSet();
        } else {
            hashSet = null;
        }
        try {
            HashSet hashSet2 = hashSet;
            columnIndexableCursor = MusicUtils.query(this.mAppContext, uri, projection, null, null, null, true, includeExternal);
            if (columnIndexableCursor != null) {
                while (columnIndexableCursor.moveToNext() && newHashSet.size() < min) {
                    if (columnIndexableCursor.isNull(0)) {
                        String valueOf = String.valueOf(uri);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 33);
                        sb2.append("!! failed to resolve art url for ");
                        sb2.append(valueOf);
                        Log.d("ArtDescriptorHandler", sb2.toString());
                    } else {
                        String string = columnIndexableCursor.getString(0);
                        if (!TextUtils.isEmpty(string) && (!z || columnIndexableCursor.isNull(1) || !hashSet2.contains(Long.valueOf(columnIndexableCursor.getLong(1))))) {
                            for (String str : enforceCompositeItemLimit(MusicUtils.decodeStringArray(string))) {
                                if (newHashSet.add(str) && z) {
                                    hashSet2.add(Long.valueOf(columnIndexableCursor.getLong(1)));
                                }
                            }
                        }
                    }
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            for (String str2 : newHashSet) {
                addRequiredUrlDescriptor(request, str2);
            }
            return newHashSet.size();
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int playlistLookup(ArtRequest request, PlaylistArtType artType, long playlistId, String shareToken) {
        Uri playlistItemsUri;
        if (LOGV) {
            String valueOf = String.valueOf(artType);
            StringBuilder sb = new StringBuilder(String.valueOf(shareToken).length() + 71 + String.valueOf(valueOf).length());
            sb.append("playlistLookup: playlistId=");
            sb.append(playlistId);
            sb.append(", shareToken=\"");
            sb.append(shareToken);
            sb.append("\" artType=");
            sb.append(valueOf);
            Log.d("ArtDescriptorHandler", sb.toString());
        }
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$art$ArtDescriptorHandler$PlaylistArtType[artType.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                playlistItemsUri = MusicContent.Playlists.Members.getPlaylistItemsUri(playlistId);
            } else if (i == 3) {
                Object obj = new Object();
                try {
                    AutoPlaylistSongList autoPlaylist = AutoPlaylistSongList.getAutoPlaylist(playlistId, false, MusicPreferences.getMusicPreferences(this.mAppContext, obj));
                    playlistItemsUri = autoPlaylist.getContentUri(this.mAppContext);
                    z = autoPlaylist.mayIncludeExternalContent();
                } finally {
                    MusicPreferences.releaseMusicPreferences(obj);
                }
            } else {
                String valueOf2 = String.valueOf(artType);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 29);
                sb2.append("Unsupported PlaylistArtType: ");
                sb2.append(valueOf2);
                throw new IllegalArgumentException(sb2.toString());
            }
        } else if (!TextUtils.isEmpty(shareToken)) {
            playlistItemsUri = MusicContent.SharedWithMePlaylist.Members.getUri(shareToken);
        } else if (ProjectionUtils.isFauxNautilusId(playlistId)) {
            Log.e("ArtDescriptorHandler", "Attempting to look up shared playlist w/o share token or real id!");
            return 0;
        } else {
            playlistItemsUri = MusicContent.Playlists.Members.getPlaylistItemsUri(playlistId);
        }
        return addUrlsFromUri(request, playlistItemsUri, z, XAUDIO_COLUMNS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.art.ArtDescriptorHandler$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$art$ArtDescriptorHandler$PlaylistArtType;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$art$ArtType;

        static {
            int[] iArr = new int[PlaylistArtType.values().length];
            $SwitchMap$com$google$android$music$art$ArtDescriptorHandler$PlaylistArtType = iArr;
            try {
                iArr[PlaylistArtType.SHARED_WITH_ME.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtDescriptorHandler$PlaylistArtType[PlaylistArtType.USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtDescriptorHandler$PlaylistArtType[PlaylistArtType.AUTOPLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[ArtType.values().length];
            $SwitchMap$com$google$android$music$art$ArtType = iArr2;
            try {
                iArr2[ArtType.MAINSTAGE_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.PLAY_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.NOTIFICATION.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.APP_WIDGET.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.AVATAR.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.ARTIST_CONTAINER_HEADER.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.USER_QUIZ_ARTIST.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.CONTAINER_HEADER.ordinal()] = 8;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.USER_QUIZ_GENRE.ordinal()] = 9;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.QUEUE_HEADER.ordinal()] = 10;
            } catch (NoSuchFieldError e13) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int localRadioLookup(ArtRequest request, long stationId) {
        Uri radioStationUri = MusicContent.RadioStations.getRadioStationUri(stationId);
        HashSet<String> newHashSet = Sets.newHashSet();
        try {
            ColumnIndexableCursor query = MusicUtils.query(this.mAppContext, radioStationUri, RADIO_COLUMNS, null, null, null);
            if (query != null && query.moveToNext()) {
                String string = query.isNull(0) ? "" : query.getString(0);
                int i = query.getInt(1);
                String string2 = query.getString(2);
                String[] enforceCompositeItemLimit = enforceCompositeItemLimit(MusicUtils.decodeStringArray(string));
                if (i != 8 || enforceCompositeItemLimit.length != 0) {
                    for (String str : enforceCompositeItemLimit) {
                        if (!TextUtils.isEmpty(str)) {
                            newHashSet.add(str);
                        }
                    }
                    for (String str2 : newHashSet) {
                        addRequiredUrlDescriptor(request, str2);
                    }
                    int size = newHashSet.size();
                    IOUtils.safeClose(query);
                    return size;
                }
                long lookupPlaylistRadioFallbackId = lookupPlaylistRadioFallbackId(string2);
                if (lookupPlaylistRadioFallbackId != -1) {
                    int playlistLookup = playlistLookup(request, PlaylistArtType.USER, lookupPlaylistRadioFallbackId, null);
                    IOUtils.safeClose(query);
                    return playlistLookup;
                }
            }
            IOUtils.safeClose(query);
            return 0;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long lookupPlaylistRadioFallbackId(String seedSourceId) {
        long j;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = MusicUtils.query(this.mAppContext, MusicContent.Playlists.getPlaylistUriByRemoteSourceId(seedSourceId), new String[]{"playlist_id"}, null, null, null);
            if (LOGV) {
                int count = columnIndexableCursor.getCount();
                StringBuilder sb = new StringBuilder(String.valueOf(seedSourceId).length() + 64);
                sb.append("lookupPlaylistRadioFallbackId seedSourceId=");
                sb.append(seedSourceId);
                sb.append(", results=");
                sb.append(count);
                Log.v("ArtDescriptorHandler", sb.toString());
            }
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j = columnIndexableCursor.getLong(0);
            } else {
                j = -1;
            }
            return j;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void genreLookup(ArtRequest request, long genreId) {
        addUrlsFromUri(request, GenreContract.getAlbumsOfGenreUri(genreId), false, ALBUM_ART_COLUMNS);
    }

    protected String[] enforceCompositeItemLimit(String[] items) {
        Preconditions.checkNotNull(items);
        if (items.length > 8) {
            if (LOGV) {
                int length = items.length;
                StringBuilder sb = new StringBuilder(51);
                sb.append("Enforcing item limit on items from ");
                sb.append(length);
                sb.append(" to ");
                sb.append(8);
                Log.v("ArtDescriptorHandler", sb.toString());
            }
            return (String[]) Arrays.copyOfRange(items, 0, 8);
        }
        return items;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addAlbumArtsByArtistId(ArtRequest request, long artistId, String artistMetajamId) {
        Uri albumsByArtistsUri;
        if (TextUtils.isEmpty(artistMetajamId) && artistId < 0) {
            Log.w("ArtDescriptorHandler", "artistId and metajamId are both empty. Unable to look up artist art.");
            return;
        }
        if (!TextUtils.isEmpty(artistMetajamId)) {
            albumsByArtistsUri = ArtistContract.getAlbumsByNautilusArtistsUri(artistMetajamId);
        } else {
            albumsByArtistsUri = ArtistContract.getAlbumsByArtistsUri(artistId);
        }
        addUrlsFromUri(request, albumsByArtistsUri, false, NAUTILUS_ART_COLUMNS);
        int size = request.getNeededItems().size();
        if (size < 8) {
            if (artistId < 0) {
                String valueOf = String.valueOf(artistMetajamId);
                Log.w("ArtDescriptorHandler", valueOf.length() != 0 ? "No artUri available and artist ID is fake. Unable to look up art for artist".concat(valueOf) : new String("No artUri available and artist ID is fake. Unable to look up art for artist"));
                return;
            }
            addUrlsFromUri(request, ArtistContract.getAlbumsByArtistsUri(artistId), true, ALBUM_ART_COLUMNS, 8 - size);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addArtByTrackSourceId(ArtRequest request, String sourceId) {
        Preconditions.checkArgument(!TextUtils.isEmpty(sourceId), "sourceId must be non-empty");
        ColumnIndexableCursor query = MusicUtils.query(this.mAppContext, AudioContract.CONTENT_URI, XAUDIO_COLUMNS, "SourceId=?", new String[]{sourceId}, null, false, true);
        if (query != null) {
            try {
                if (query.moveToFirst() && !query.isNull(0)) {
                    String string = query.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        addRequiredUrlDescriptor(request, string);
                    }
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addArtBySuggestedMixId(com.google.android.music.art.ArtRequest r7, long r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.mAppContext
            android.net.Uri r1 = com.google.android.music.store.MusicContent.SuggestedSeeds.getSeedUri(r8)
            r8 = 1
            java.lang.String[] r2 = new java.lang.String[r8]
            java.lang.String r8 = "SeedTrackSourceId"
            r9 = 0
            r2[r9] = r8
            r3 = 0
            r4 = 0
            r5 = 0
            com.google.android.music.utils.ColumnIndexableCursor r8 = com.google.android.music.utils.MusicUtils.query(r0, r1, r2, r3, r4, r5)
            if (r8 == 0) goto L2d
            boolean r0 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L2d
            boolean r0 = r8.isNull(r9)     // Catch: java.lang.Throwable -> L28
            if (r0 != 0) goto L2d
            java.lang.String r9 = r8.getString(r9)     // Catch: java.lang.Throwable -> L28
            goto L2e
        L28:
            r7 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r8)
            throw r7
        L2d:
            r9 = 0
        L2e:
            com.google.android.music.utils.IOUtils.safeClose(r8)
            boolean r8 = android.text.TextUtils.isEmpty(r9)
            if (r8 != 0) goto L3b
            r6.addArtByTrackSourceId(r7, r9)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.art.ArtDescriptorHandler.addArtBySuggestedMixId(com.google.android.music.art.ArtRequest, long):void");
    }

    private static ArtDescriptor createSingleUrlArtDescriptor(ArtRequest request, String artUrl) {
        ArtDescriptor descriptor = request.getDescriptor();
        return Factory.getArtDescriptorFactory().createUrlArtDescriptor(createMaxUnboundedSizeHandling(descriptor.sizeHandling), descriptor.width, descriptor.aspectRatio, artUrl, request.getPostProcessor().getConfig(descriptor));
    }

    private static StaticArtDescriptor createStaticArtDescriptor(ArtRequest request, int staticArtId, Bitmap.Config config) {
        ArtDescriptor descriptor = request.getDescriptor();
        return Factory.getArtDescriptorFactory().createStaticArtDescriptor(staticArtId, createMaxUnboundedSizeHandling(descriptor.sizeHandling), descriptor.width, descriptor.aspectRatio, config);
    }

    private static ArtDescriptor.SizeHandling createMaxUnboundedSizeHandling(ArtDescriptor.SizeHandling sizeHandling) {
        return new ArtDescriptor.SizeHandling(sizeHandling.mMinPercent, 20.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void addRequiredUrlDescriptor(ArtRequest request, String url) {
        request.addRequiredDescriptor(createSingleUrlArtDescriptor(request, url), ArtRequest.ItemType.URL);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void addRequiredStaticArtDescriptor(ArtRequest request, int staticArtId) {
        addRequiredStaticArtDescriptor(request, staticArtId, Bitmap.Config.RGB_565);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void addRequiredStaticArtDescriptor(ArtRequest request, int staticArtId, Bitmap.Config config) {
        request.addRequiredDescriptor(createStaticArtDescriptor(request, staticArtId, config), ArtRequest.ItemType.STATIC_ART);
    }
}
