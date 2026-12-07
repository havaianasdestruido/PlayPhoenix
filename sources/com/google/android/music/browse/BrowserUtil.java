package com.google.android.music.browse;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.api.MediaSessionConstants;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ArtType;
import com.google.android.music.art.BatchedArtFetcher;
import com.google.android.music.art.BatchedArtItem;
import com.google.android.music.browse.MediaIdUtil;
import com.google.android.music.browse.config.ClientConfiguration;
import com.google.android.music.cache.DiskCache;
import com.google.android.music.cache.Entry;
import com.google.android.music.cache.ReadPolicy;
import com.google.android.music.cloudclient.PodcastBrowseHierarchyJson;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.keepon.KeepOnException;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumArtContract;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.provider.contracts.MainstageContract;
import com.google.android.music.provider.contracts.PlaylistArtContract;
import com.google.android.music.provider.contracts.PodcastSeriesContract;
import com.google.android.music.provider.contracts.SituationContract;
import com.google.android.music.provider.contracts.SituationRadiosContract;
import com.google.android.music.provider.repositories.AdaptiveHomeContentProviderRepository;
import com.google.android.music.store.MediaArtUtils;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.utils.CollectionUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LabelUtils;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.common.base.Preconditions;
import com.google.play.music.entitybrowser.v1.BatchGetRootEntitiesResponse;
import com.google.play.music.entitybrowser.v1.Entity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class BrowserUtil {
    private static final ReadPolicy NO_EXPIRED;
    static final String[] PROJECTION_ALBUMS;
    static final String[] PROJECTION_ARTISTS;
    private static final String[] PROJECTION_NAUTILUS_ALBUMS;
    private static final String[] PROJECTION_PLAYLISTS;
    static final String[] PROJECTION_PODCAST_SERIES;
    static final String[] PROJECTION_PUBLIC_PLAYLISTS;
    static final String[] PROJECTION_RADIOSTATIONS_SITUATIONS;
    private static final String[] PROJECTION_SITUATION;
    private static final String[] PROJECTION_TRACK;
    BatchedArtFetcher mBatchedArtFetcher;
    private final AdaptiveHomeContentProviderRepository mContentProviderRepository;
    private final Context mContext;
    private final DiskCache mEntityBrowserCache;
    private final KeepOnManager mKeepOnManager;
    private final int mMaxNumItems;
    private final MusicPreferences mMusicPreferences;
    private final TagNormalizer mTagNormalizer = TagNormalizer.getDefaultInstance();
    private static final String TAG = BrowserUtil.class.getSimpleName();
    static final long LOAD_ALL_ART_REQUESTS_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(10);
    static final long LOAD_SINGLE_ART_REQUESTS_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(2);
    static final String[] MAINSTAGE_PROJECTION = {"playlist_id", "playlist_name", "playlist_type", "playlist_art_url", "playlist_share_token", "playlist_owner_name", "album_id", "album_name", "album_artist", "StoreAlbumId", "artworkUrl", "radio_id", "radio_name", "radio_art", "radio_seed_source_type", "radio_seed_source_id", "radio_source_id"};
    static final String[] RECENT_PROJECTION = {"playlist_id", "playlist_name", "playlist_type", "playlist_art_url", "playlist_share_token", "playlist_owner_name", "album_id", "album_name", "album_artist", "StoreAlbumId", "artworkUrl", "radio_id", "radio_name", "radio_art", "radio_seed_source_type", "radio_seed_source_id", "radio_source_id", "series_metajam_id", "series_title", "series_author", "series_art", "podlist_metajam_id", "podlist_title", "podlist_composite_art_square", "album_artist_id", "artist_metajam_id"};
    static final String[] PROJECTION_RADIOSTATIONS_LOCAL = {"radio_id", "radio_name", "radio_art", "radio_seed_source_type", "radio_seed_source_id", "radio_source_id", "KeepOnId", "keeponSongCount", "keeponDownloadedSongCount"};
    static final String[] PROJECTION_RADIOSTATIONS_REMOTE = {"radio_id", "radio_name", "radio_art", "radio_seed_source_type", "radio_seed_source_id", "radio_source_id", "KeepOnId", "keeponSongCount", "keeponDownloadedSongCount", "seedMetadata"};

    static {
        ArrayList arrayList = new ArrayList(Arrays.asList(PROJECTION_RADIOSTATIONS_LOCAL));
        arrayList.add("radio_content_type");
        PROJECTION_RADIOSTATIONS_SITUATIONS = (String[]) arrayList.toArray(new String[arrayList.size()]);
        PROJECTION_PLAYLISTS = new String[]{"_id", "playlist_name", "playlist_share_token", "playlist_type", "playlist_owner_name", "KeepOnId", "keeponSongCount", "keeponDownloadedSongCount"};
        PROJECTION_PUBLIC_PLAYLISTS = new String[]{"_id", "playlist_name", "name", "shareToken", "playlist_share_token", "playlist_type", "playlist_owner_name", "KeepOnId", "keeponSongCount", "keeponDownloadedSongCount", "type"};
        PROJECTION_SITUATION = new String[]{"situation_id", "situation_title", "situation_image_url", "situation_has_subsituations"};
        PROJECTION_ALBUMS = new String[]{"_id", "album_name", "album_artist", "StoreAlbumId", "artworkUrl", "KeepOnId", "keeponSongCount", "keeponDownloadedSongCount", "AlbumExplicitType", "ArtistMetajamId", "ArtistId"};
        PROJECTION_NAUTILUS_ALBUMS = new String[]{"_id", "album_name", "album_artist", "StoreAlbumId", "artworkUrl"};
        PROJECTION_ARTISTS = new String[]{"_id", "artist", "ArtistMetajamId", "artworkUrl"};
        PROJECTION_TRACK = new String[]{"audio_id", "title", "artist", "Nid", "album", "TrackExplicitType", "ArtistMetajamId", "artist_id", "album_id", "StoreAlbumId"};
        PROJECTION_PODCAST_SERIES = new String[]{"series_id", "series_title", "series_author", "series_art", "series_explicit_type"};
        NO_EXPIRED = ReadPolicy.newBuilder().allowExpired(false).build();
    }

    public BrowserUtil(Context context, KeepOnManager keepOnManager, MusicPreferences musicPreferences, AdaptiveHomeContentProviderRepository contentProviderRepository, DiskCache entityBrowserCache) {
        this.mContext = context;
        this.mKeepOnManager = keepOnManager;
        this.mMusicPreferences = musicPreferences;
        this.mContentProviderRepository = contentProviderRepository;
        if (MediaBrowserService.isTvUiMode(context.getResources())) {
            this.mMaxNumItems = Gservices.getInt(this.mContext.getContentResolver(), "music_browse_service_max_num_items_tv", Integer.MAX_VALUE);
        } else {
            this.mMaxNumItems = Gservices.getInt(this.mContext.getContentResolver(), "music_browse_service_max_num_items", 5000);
        }
        this.mBatchedArtFetcher = new BatchedArtFetcher(context, new Handler(context.getMainLooper()));
        this.mEntityBrowserCache = entityBrowserCache;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public BrowserContent retrieveContent(List<ClientConfiguration.BrowseItem.Content> contentList, Uri parentUri, boolean includeTracks, boolean includeArt, final float artRatio) {
        char c;
        Preconditions.checkArgument(artRatio > 0.0f, "'artRatio' must be positive value!");
        int i = (int) (artRatio * 216.0f);
        ArrayList arrayList = new ArrayList();
        for (ClientConfiguration.BrowseItem.Content content : contentList) {
            String str = TAG;
            String valueOf = String.valueOf(content.getContentType());
            Log.d(str, valueOf.length() != 0 ? "Loading content type: ".concat(valueOf) : new String("Loading content type: "));
            int max = content.getMax();
            int i2 = this.mMaxNumItems;
            if (max > i2) {
                max = i2;
            }
            Options options = new Options(includeTracks, includeArt, max, i);
            String contentType = content.getContentType();
            switch (contentType.hashCode()) {
                case -1881589157:
                    if (contentType.equals("RECENT")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -1803151310:
                    if (contentType.equals("PODCAST_SERIES")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -1740932923:
                    if (contentType.equals("MAINSTAGE")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1695743747:
                    if (contentType.equals("ALLSONGS")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1669567892:
                    if (contentType.equals("IFLRADIO")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -837015910:
                    if (contentType.equals("RADIOSTATIONS")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -336713599:
                    if (contentType.equals("AUTOPLAYLIST")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -21607073:
                    if (contentType.equals("WORKING_OUT_SITUATION")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -14379540:
                    if (contentType.equals("ARTISTS")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 275240991:
                    if (contentType.equals("RECENTRADIOSTATIONS")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 500123462:
                    if (contentType.equals("DRIVING_SITUATION")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 920766657:
                    if (contentType.equals("PLAYLISTS")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1933132772:
                    if (contentType.equals("ALBUMS")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    addMainstageItems(getCursorForMainstage(), arrayList, options);
                    break;
                case 1:
                    addAlbumItems(getCursorForAlbums(options.max), arrayList, options);
                    break;
                case 2:
                    addArtistItems(getCursorForArtists(options.max), arrayList, options);
                    break;
                case 3:
                    addTracks(getCursorForAllSongs(options.max), arrayList, getContainerId(getAllSongsAutoPlaylistsUriBuilder().build()), 1, includeTracks);
                    break;
                case 4:
                    addPlaylistItems(getCursorForPlaylists(options.max), arrayList, options);
                    break;
                case 5:
                    addAutoPlaylistItems(getCursorForAutoPlaylists(), arrayList, options);
                    break;
                case 6:
                    addIFLRadioItem(arrayList, options);
                    break;
                case 7:
                    addRecentItems(getCursorForRecents(options.max), arrayList, options);
                    break;
                case '\b':
                    addRadioItems(getCursorForUserRadio(options.max), arrayList, options);
                    break;
                case '\t':
                    addRadioItems(getCursorForRecentRadioStations(options.max), arrayList, options);
                    break;
                case '\n':
                    addSituations(arrayList, options, parentUri, "DRIVING_SITUATION");
                    break;
                case 11:
                    addPodcastSeriesItems(getCursorForPodcastSeries(options.max), arrayList, options);
                    break;
                case '\f':
                    addSituations(arrayList, options, parentUri, "WORKING_OUT_SITUATION");
                    break;
                default:
                    String str2 = TAG;
                    String valueOf2 = String.valueOf(content);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 26);
                    sb.append("Unrecognized content type ");
                    sb.append(valueOf2);
                    Log.e(str2, sb.toString());
                    break;
            }
        }
        return buildBrowserContent(arrayList, includeArt);
    }

    public BrowserContent getInnerjamContent(Uri parentUri, final float artRatio) {
        String str = TAG;
        String valueOf = String.valueOf(parentUri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
        sb.append("Handling Innerjam mediaId=");
        sb.append(valueOf);
        Log.v(str, sb.toString());
        char c = 0;
        Preconditions.checkArgument(artRatio > 0.0f, "'artRatio' must be positive value!");
        List<InternalMediaItem> arrayList = new ArrayList<>();
        Options options = new Options(false, true, 20, (int) (216.0f * artRatio));
        String lastPathSegment = parentUri.getLastPathSegment();
        if (((lastPathSegment.hashCode() == -1068784020 && lastPathSegment.equals("module")) ? (char) 65535 : (char) 65535) == 0) {
            String queryParameter = parentUri.getQueryParameter("moduleToken");
            if (TextUtils.isEmpty(queryParameter)) {
                String str2 = TAG;
                String valueOf2 = String.valueOf(parentUri);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 28);
                sb2.append("Invalid moduleToken for uri=");
                sb2.append(valueOf2);
                Log.w(str2, sb2.toString());
                return null;
            }
            List<InnerjamDocument> documentsForInnerjamModule = InnerjamToMediaItemMapper.getDocumentsForInnerjamModule(this.mContentProviderRepository, queryParameter, parentUri);
            if (documentsForInnerjamModule.isEmpty()) {
                String str3 = TAG;
                String valueOf3 = String.valueOf(queryParameter);
                Log.w(str3, valueOf3.length() != 0 ? "No content to show for module ".concat(valueOf3) : new String("No content to show for module "));
                return null;
            }
            for (InnerjamDocument innerjamDocument : documentsForInnerjamModule) {
                String str4 = TAG;
                String valueOf4 = String.valueOf(innerjamDocument.getTitle());
                Log.d(str4, valueOf4.length() != 0 ? "Processing InnerjamDocument ".concat(valueOf4) : new String("Processing InnerjamDocument "));
                Document document = innerjamDocument.getDocument();
                arrayList.add(createInternalMediaItem(InnerjamToMediaItemMapper.createMediaIdByDoc(document, options, this.mTagNormalizer), document, innerjamDocument.getTitle(), innerjamDocument.getSubtitle(), innerjamDocument.getImageUrl(), null, 0, 0, options, MediaItemExtras.matchMediaItemTypeByDocumentType(document.getType()), false));
            }
        } else {
            List<InternalMediaItem> innerjamHomePageMediaItems = InnerjamToMediaItemMapper.getInnerjamHomePageMediaItems(this.mContext, this.mContentProviderRepository, parentUri);
            if (innerjamHomePageMediaItems.isEmpty()) {
                return null;
            }
            arrayList.addAll(innerjamHomePageMediaItems);
        }
        return buildBrowserContent(arrayList, options.includeArt);
    }

    public BrowserContent getEntityBrowserContent(Uri parentUri, final float artRatio) {
        BatchGetRootEntitiesResponse batchGetRootEntitiesResponse;
        String str = TAG;
        String valueOf = String.valueOf(parentUri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
        sb.append("Handling entity browse mediaId=");
        sb.append(valueOf);
        Log.v(str, sb.toString());
        ArrayList arrayList = new ArrayList();
        Entry protoLiteEntry = this.mEntityBrowserCache.getProtoLiteEntry("entity", BatchGetRootEntitiesResponse.getDefaultInstance(), NO_EXPIRED);
        if (protoLiteEntry == null) {
            Log.v(TAG, "Retrieving response from EntityBrowser");
            batchGetRootEntitiesResponse = EntityBrowserSource.getRootEntities(this.mContext, parentUri);
            if (batchGetRootEntitiesResponse != null) {
                this.mEntityBrowserCache.putProtoLite("entity", batchGetRootEntitiesResponse, ConfigUtils.getEntityBrowserTTL());
            }
        } else {
            Log.v(TAG, "Retrieving response from entity cache");
            batchGetRootEntitiesResponse = (BatchGetRootEntitiesResponse) protoLiteEntry.value();
        }
        if (batchGetRootEntitiesResponse != null) {
            for (Entity entity : EntityBrowserSource.getEntitiesFromResponse(batchGetRootEntitiesResponse)) {
                InternalMediaItem createMediaIdFromEntity = EntityBrowserSource.createMediaIdFromEntity(this.mContext, entity, this.mTagNormalizer);
                if (createMediaIdFromEntity != null) {
                    arrayList.add(createMediaIdFromEntity);
                } else {
                    String str2 = TAG;
                    String valueOf2 = String.valueOf(entity);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 45);
                    sb2.append("Could not be parsed into internal media item ");
                    sb2.append(valueOf2);
                    Log.w(str2, sb2.toString());
                }
            }
            return buildBrowserContent(arrayList, true);
        }
        Log.w(TAG, "could not fetch entity browser content");
        return null;
    }

    private BrowserContent buildBrowserContent(List<InternalMediaItem> internalMediaItems, boolean fetchArtwork) {
        List<ArtRequest> arrayList;
        if (fetchArtwork) {
            arrayList = this.mBatchedArtFetcher.fetchArtwork(internalMediaItems, LOAD_ALL_ART_REQUESTS_TIMEOUT_MILLIS);
        } else {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList2 = new ArrayList();
        for (InternalMediaItem internalMediaItem : internalMediaItems) {
            arrayList2.add(internalMediaItem.buildMediaItem());
        }
        return new BrowserContent(arrayList2, arrayList);
    }

    public boolean isEmpty(List<ClientConfiguration.BrowseItem.Content> contentList, Uri configUri, boolean canAccessSituations) {
        for (ClientConfiguration.BrowseItem.Content content : contentList) {
            String str = TAG;
            String valueOf = String.valueOf(content.getContentType());
            Log.d(str, valueOf.length() != 0 ? "Checking content type: ".concat(valueOf) : new String("Checking content type: "));
            if (!isContentEmpty(content, configUri, canAccessSituations)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean isContentEmpty(ClientConfiguration.BrowseItem.Content content, Uri configUri, boolean canAccessSituations) {
        char c;
        String contentType = content.getContentType();
        switch (contentType.hashCode()) {
            case -1881589157:
                if (contentType.equals("RECENT")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case -1803151310:
                if (contentType.equals("PODCAST_SERIES")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -1740932923:
                if (contentType.equals("MAINSTAGE")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1695743747:
                if (contentType.equals("ALLSONGS")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1669567892:
                if (contentType.equals("IFLRADIO")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -837015910:
                if (contentType.equals("RADIOSTATIONS")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -336713599:
                if (contentType.equals("AUTOPLAYLIST")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -21607073:
                if (contentType.equals("WORKING_OUT_SITUATION")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -14379540:
                if (contentType.equals("ARTISTS")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 275240991:
                if (contentType.equals("RECENTRADIOSTATIONS")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 500123462:
                if (contentType.equals("DRIVING_SITUATION")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 920766657:
                if (contentType.equals("PLAYLISTS")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1933132772:
                if (contentType.equals("ALBUMS")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return checkCursorEmptyAndClose(getCursorForMainstage());
            case 1:
                return checkCursorEmptyAndClose(getCursorForAlbums(1));
            case 2:
                return checkCursorEmptyAndClose(getCursorForArtists(1));
            case 3:
                return checkCursorEmptyAndClose(getCursorForAllSongs(1));
            case 4:
                return checkCursorEmptyAndClose(getCursorForPlaylists(1));
            case 5:
                return checkCursorEmptyAndClose(getCursorForAutoPlaylists());
            case 6:
                return !shouldHideIFLRadio();
            case 7:
                return checkCursorEmptyAndClose(getCursorForRecents(1));
            case '\b':
                return checkCursorEmptyAndClose(getCursorForUserRadio(1));
            case '\t':
                return checkCursorEmptyAndClose(getCursorForRecentRadioStations(1));
            case '\n':
                return !canAccessSituations;
            case 11:
                return checkCursorEmptyAndClose(getCursorForPodcastSeries(1)) && checkCursorEmptyAndClose(getCursorForTopPodcasts(1));
            case '\f':
                return !canAccessSituations;
            default:
                String str = TAG;
                String valueOf = String.valueOf(content);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
                sb.append("Unrecognized content type ");
                sb.append(valueOf);
                Log.e(str, sb.toString());
                return true;
        }
    }

    private boolean checkCursorEmptyAndClose(Cursor cursor) {
        boolean z;
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    z = false;
                    return z;
                }
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
        z = true;
        return z;
    }

    public List<MediaBrowserCompat.MediaItem> getItems(Uri uri) {
        ArrayList arrayList = new ArrayList();
        if (uri == null) {
            Log.wtf(TAG, "Trying to retrieve items with empty uri.");
            return arrayList;
        }
        ArrayList<InternalMediaItem> arrayList2 = new ArrayList();
        String uri2 = uri.toString();
        String containerId = getContainerId(uri);
        if (uri2.startsWith(AlbumContract.CONTENT_URI.toString())) {
            if (MetajamIdUtils.isAlbum(AlbumContract.getAlbumIdFromUri(uri))) {
                addTracks(getCursorForTracks(uri, true), arrayList2, containerId, 4, true);
            } else {
                addTracks(getCursorForTracks(uri, false), arrayList2, containerId, 3, true);
            }
        } else if (uri2.startsWith(ArtistContract.CONTENT_URI.toString())) {
            addTracks(getCursorForTracks(uri, false), arrayList2, containerId, 9, true);
        } else if (uri2.startsWith(MusicContent.Playlists.CONTENT_URI.toString())) {
            addTracks(getCursorForTracks(uri, true), arrayList2, containerId, 0, true);
        } else if (uri2.startsWith(MusicContent.AutoPlaylists.CONTENT_URI.toString())) {
            addTracks(getCursorForTracks(uri, true), arrayList2, containerId, 1, true);
        } else if (uri2.startsWith(MusicContent.SharedWithMePlaylist.CONTENT_URI.toString())) {
            addTracks(getCursorForTracks(uri, true), arrayList2, containerId, 15, true);
        } else {
            String str = TAG;
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
            sb.append("Trying to retrieve items for unsupported uri: ");
            sb.append(valueOf);
            Log.wtf(str, sb.toString());
        }
        for (InternalMediaItem internalMediaItem : arrayList2) {
            arrayList.add(internalMediaItem.buildMediaItem());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<MediaBrowserCompat.MediaItem> getAlbumItems(final Uri uri, final float artRatio) {
        Preconditions.checkArgument(artRatio > 0.0f, "'artRatio' must be positive value!");
        int i = (int) (artRatio * 216.0f);
        ArrayList arrayList = new ArrayList();
        if (uri == null) {
            Log.wtf(TAG, "Trying to retrieve album MediaItems with empty uri.");
            return arrayList;
        }
        ArrayList<InternalMediaItem> arrayList2 = new ArrayList();
        String uri2 = uri.toString();
        if (uri2.startsWith(ArtistContract.CONTENT_URI.toString()) && uri2.endsWith("album")) {
            List<String> pathSegments = uri.getPathSegments();
            addAlbumItems(new ColumnIndexableCursor(performSafeQuery(uri, PROJECTION_ALBUMS, pathSegments.size() >= 2 ? !TextUtils.isDigitsOnly(pathSegments.get(pathSegments.size() - 2)) : true)), arrayList2, new Options(true, true, 1, i));
        } else {
            String str = TAG;
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
            sb.append("Trying to retrieve items for unsupported uri: ");
            sb.append(valueOf);
            Log.wtf(str, sb.toString());
        }
        for (InternalMediaItem internalMediaItem : arrayList2) {
            arrayList.add(internalMediaItem.buildMediaItem());
        }
        return arrayList;
    }

    public static String getContainerId(Uri uri) {
        int size;
        List<String> pathSegments = uri.getPathSegments();
        if (!CollectionUtils.isEmpty(pathSegments) && (size = pathSegments.size()) > 1) {
            String str = uri.getPathSegments().get(1);
            if ("members".equals(str) && size > 2) {
                return uri.getPathSegments().get(2);
            }
            return str;
        }
        return null;
    }

    public BrowserContent getMediaItem(MediaId mediaId, boolean includeArt, final float artRatio) {
        ColumnIndexableCursor cursorForAlbumByMetajamId;
        ColumnIndexableCursor cursorForNautilusRadioStationBySeedTypeAndSeedId;
        ColumnIndexableCursor cursorForArtistByMetajamId;
        Uri nautilusAudioUri;
        Preconditions.checkArgument(artRatio > 0.0f, "'artRatio' must be positive value!");
        int i = (int) (artRatio * 216.0f);
        ArrayList arrayList = new ArrayList();
        Options options = new Options(mediaId.getTracksUri() != null, includeArt, 1, i);
        switch (mediaId.getType()) {
            case 0:
                addPlaylistItems(getCursorForPlaylistByLocalId(mediaId.getLocalId()), arrayList, options);
                break;
            case 1:
                addAutoPlaylistItems(getCursorForAutoPlaylistByLocalId(mediaId.getLocalId()), arrayList, options);
                break;
            case 2:
                addPlaylistItems(getCursorForPublicPlaylistByShareToken(mediaId.getExtId()), arrayList, options);
                break;
            case 3:
                if (mediaId.getLocalId() > 0) {
                    cursorForAlbumByMetajamId = getCursorForAlbumByLocalId(mediaId.getLocalId());
                } else {
                    cursorForAlbumByMetajamId = getCursorForAlbumByMetajamId(mediaId.getMetajamId(), PROJECTION_ALBUMS);
                }
                findLocalId(cursorForAlbumByMetajamId, "_id");
                addAlbumItems(cursorForAlbumByMetajamId, arrayList, options);
                break;
            case 4:
                addNautilusAlbumItems(getCursorForAlbumByMetajamId(mediaId.getMetajamId(), PROJECTION_NAUTILUS_ALBUMS), arrayList, options);
                break;
            case 5:
                if (mediaId.getLocalId() > 0) {
                    cursorForNautilusRadioStationBySeedTypeAndSeedId = getCursorForRadioStationByLocalId(mediaId.getLocalId());
                } else if (!TextUtils.isEmpty(mediaId.getExtId()) && !TextUtils.isEmpty(mediaId.getExtData())) {
                    cursorForNautilusRadioStationBySeedTypeAndSeedId = getCursorForNautilusRadioStationBySeedTypeAndSeedId(mediaId.getExtId(), mediaId.getExtData());
                } else {
                    String str = TAG;
                    String valueOf = String.valueOf(mediaId);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
                    sb.append("Failed to fetch radio MediaItem ");
                    sb.append(valueOf);
                    Log.e(str, sb.toString());
                    return null;
                }
                addRadioItems(cursorForNautilusRadioStationBySeedTypeAndSeedId, arrayList, options);
                break;
            case 6:
                addIFLRadioItem(arrayList, options);
                break;
            case 7:
            case 8:
            default:
                String str2 = TAG;
                int type = mediaId.getType();
                StringBuilder sb2 = new StringBuilder(28);
                sb2.append("Unsupported type ");
                sb2.append(type);
                Log.e(str2, sb2.toString());
                break;
            case 9:
                if (mediaId.getLocalId() >= 0) {
                    cursorForArtistByMetajamId = getCursorForArtistByLocalId(mediaId.getLocalId());
                } else {
                    cursorForArtistByMetajamId = getCursorForArtistByMetajamId(mediaId.getMetajamId());
                }
                addArtistItems(cursorForArtistByMetajamId, arrayList, options);
                break;
            case 10:
                if (TextUtils.isEmpty(mediaId.getMetajamId())) {
                    nautilusAudioUri = AudioContract.getAudioUri(mediaId.getLocalId());
                } else {
                    nautilusAudioUri = AudioContract.getNautilusAudioUri(mediaId.getMetajamId());
                }
                addTrackItems(getCursorForTracks(nautilusAudioUri, true), arrayList, getContainerId(nautilusAudioUri), String.valueOf(10), options.includeTracks);
                break;
            case 11:
                ColumnIndexableCursor cursorForPodcastSeriesBySeriesId = getCursorForPodcastSeriesBySeriesId(mediaId.getMetajamId());
                if (cursorForPodcastSeriesBySeriesId != null && cursorForPodcastSeriesBySeriesId.moveToNext()) {
                    arrayList.add(addPodcastSeriesItem(cursorForPodcastSeriesBySeriesId, options));
                    break;
                } else {
                    String str3 = TAG;
                    String valueOf2 = String.valueOf(mediaId);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 38);
                    sb3.append("Cursor was null for podcast MediaItem ");
                    sb3.append(valueOf2);
                    Log.e(str3, sb3.toString());
                    break;
                }
                // unreachable: break;
        }
        if (arrayList.isEmpty()) {
            String str4 = TAG;
            String valueOf3 = String.valueOf(mediaId);
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 33);
            sb4.append("Failed to fetch MediaItem for ID ");
            sb4.append(valueOf3);
            Log.e(str4, sb4.toString());
            return null;
        }
        List<ArtRequest> fetchArtwork = this.mBatchedArtFetcher.fetchArtwork(arrayList, LOAD_SINGLE_ART_REQUESTS_TIMEOUT_MILLIS);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(((InternalMediaItem) arrayList.get(0)).buildMediaItem());
        if (arrayList2.size() > 1) {
            Log.w(TAG, "getMediaItem should only return one MediaItem");
        }
        return new BrowserContent(arrayList2, fetchArtwork);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0082 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:5:0x0007, B:7:0x000d, B:9:0x002d, B:21:0x0068, B:23:0x0082, B:25:0x008a, B:14:0x0044, B:17:0x0051, B:20:0x0060, B:26:0x00a6), top: B:34:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void addAutoPlaylistItems(com.google.android.music.utils.ColumnIndexableCursor r17, java.util.List<com.google.android.music.browse.BrowserUtil.InternalMediaItem> r18, com.google.android.music.browse.BrowserUtil.Options r19) {
        /*
            r16 = this;
            r13 = r16
            r14 = r17
            if (r14 != 0) goto L7
            return
        L7:
            boolean r0 = r17.moveToNext()     // Catch: java.lang.Throwable -> Lc9
            if (r0 == 0) goto Lc4
            java.lang.String r0 = "_id"
            r1 = -1
            long r3 = r14.getLong(r0, r1)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = "KeepOnId"
            java.lang.String r7 = r14.getString(r0)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = "keeponSongCount"
            int r8 = r14.getInt(r0)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = "keeponDownloadedSongCount"
            int r9 = r14.getInt(r0)     // Catch: java.lang.Throwable -> Lc9
            r5 = -4
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L3e
            android.content.Context r0 = r13.mContext     // Catch: java.lang.Throwable -> Lc9
            int r1 = com.google.android.music.R.string.thumbsup_list_title     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = r0.getString(r1)     // Catch: java.lang.Throwable -> Lc9
            com.google.android.music.preferences.MusicPreferences r1 = r13.mMusicPreferences     // Catch: java.lang.Throwable -> Lc9
            boolean r1 = r1.isWoodstockEnabled()     // Catch: java.lang.Throwable -> Lc9
            if (r1 == 0) goto L68
            goto L7
        L3e:
            r5 = -3
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L4d
            android.content.Context r0 = r13.mContext     // Catch: java.lang.Throwable -> Lc9
            int r1 = com.google.android.music.R.string.storemusic_list_title     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = r0.getString(r1)     // Catch: java.lang.Throwable -> Lc9
            goto L68
        L4d:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L5a
            android.content.Context r0 = r13.mContext     // Catch: java.lang.Throwable -> Lc9
            int r1 = com.google.android.music.R.string.recentlyadded     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = r0.getString(r1)     // Catch: java.lang.Throwable -> Lc9
            goto L68
        L5a:
            r0 = -2
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 != 0) goto La6
            android.content.Context r0 = r13.mContext     // Catch: java.lang.Throwable -> Lc9
            int r1 = com.google.android.music.R.string.all_songs_list     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r0 = r0.getString(r1)     // Catch: java.lang.Throwable -> Lc9
        L68:
            android.content.Context r1 = r13.mContext     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r2 = "playlist_owner_name"
            java.lang.String r2 = r14.getString(r2)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r5 = "playlist_type"
            int r5 = r14.getInt(r5)     // Catch: java.lang.Throwable -> Lc9
            com.google.android.music.preferences.MusicPreferences r6 = r13.mMusicPreferences     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r5 = com.google.android.music.utils.LabelUtils.getPlaylistDescription(r1, r2, r5, r6)     // Catch: java.lang.Throwable -> Lc9
            r15 = r19
            boolean r1 = r15.includeTracks     // Catch: java.lang.Throwable -> Lc9
            if (r1 == 0) goto L89
            java.lang.String r1 = "date"
            android.net.Uri r1 = com.google.android.music.store.MusicContent.AutoPlaylists.Members.getAutoPlaylistItemsUri(r3, r1)     // Catch: java.lang.Throwable -> Lc9
            goto L8a
        L89:
            r1 = 0
        L8a:
            com.google.android.music.browse.MediaId r2 = com.google.android.music.browse.MediaId.newAutoPlaylistMediaId(r3, r1)     // Catch: java.lang.Throwable -> Lc9
            com.google.android.music.document.Document r3 = com.google.android.music.document.DocumentFactory.makeAutoPlaylistDocument(r3)     // Catch: java.lang.Throwable -> Lc9
            r6 = 0
            r11 = 6
            r12 = 0
            r1 = r16
            r4 = r0
            r10 = r19
            com.google.android.music.browse.BrowserUtil$InternalMediaItem r0 = r1.createInternalMediaItem(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lc9
            r1 = r18
            r1.add(r0)     // Catch: java.lang.Throwable -> Lc9
            goto L7
        La6:
            r1 = r18
            r15 = r19
            java.lang.String r0 = com.google.android.music.browse.BrowserUtil.TAG     // Catch: java.lang.Throwable -> Lc9
            r2 = 50
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc9
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r2 = "Unrecognized autoplaylist ID: "
            r5.append(r2)     // Catch: java.lang.Throwable -> Lc9
            r5.append(r3)     // Catch: java.lang.Throwable -> Lc9
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> Lc9
            com.google.android.music.log.Log.e(r0, r2)     // Catch: java.lang.Throwable -> Lc9
            goto L7
        Lc4:
            com.google.android.music.utils.IOUtils.safeClose(r17)
            return
        Lc9:
            r0 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r17)
            goto Lcf
        Lce:
            throw r0
        Lcf:
            goto Lce
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.browse.BrowserUtil.addAutoPlaylistItems(com.google.android.music.utils.ColumnIndexableCursor, java.util.List, com.google.android.music.browse.BrowserUtil$Options):void");
    }

    private void addIFLRadioItem(List<InternalMediaItem> internalMediaItems, Options options) {
        String format;
        String string;
        ArtDescriptor<Document> artDescriptor;
        MusicUtils.assertNotMainThread();
        if (shouldHideIFLRadio()) {
            Log.d(TAG, "Hiding IFL since there is nothing to play");
            return;
        }
        boolean z = true;
        boolean z2 = MusicUtils.canStartImFeelingLucky(this.mContext) && (this.mMusicPreferences.hasImFeelingLuckyRadio() || AudioContract.hasServerAudio(this.mContext));
        if (!z2) {
            format = this.mContext.getString(R.string.shuffle_all);
        } else if (!this.mMusicPreferences.displayRadioAsInstantMix()) {
            format = String.format(this.mContext.getString(R.string.container_title_radio_station), this.mContext.getString(R.string.container_title_ifl));
        } else {
            format = String.format(this.mContext.getString(R.string.container_title_instant_mix), this.mContext.getString(R.string.container_title_ifl));
        }
        if (this.mMusicPreferences.hasStreamingAccount() && this.mMusicPreferences.isMusicServiceUser()) {
            z = false;
        }
        if (z2) {
            string = this.mContext.getString(R.string.radio_im_feeling_lucky_reason1_online);
        } else if (z) {
            string = this.mContext.getString(R.string.radio_im_feeling_lucky_reason2_offline_sideloaded);
        } else {
            string = this.mContext.getString(R.string.radio_im_feeling_lucky_reason2_offline_downloaded);
        }
        if (!options.includeArt) {
            artDescriptor = null;
        } else {
            Document document = new Document();
            document.setType(Document.Type.RADIO);
            document.setRadioSeedType(6);
            artDescriptor = Factory.getArtDescriptorFactory().createArtDescriptor(ArtType.PLAY_CARD, ArtDescriptor.SizeHandling.SLOPPY, options.artSize, 1.0f, document, false);
        }
        MediaId newLuckyRadioMediaId = MediaId.newLuckyRadioMediaId();
        internalMediaItems.add(new InternalMediaItem(new MediaDescriptionCompat.Builder().setMediaId(newLuckyRadioMediaId.exportAsString()).setTitle(format).setSubtitle(string).setIconUri(Uri.parse(getAndroidResourceUri(this.mContext.getResources(), R.drawable.bg_radio_lucky_lg))).setExtras(getExtras(newLuckyRadioMediaId, null, null)), 2, artDescriptor, 4));
    }

    void addAlbumItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        Uri uri;
        MediaId mediaId;
        if (cursor == null) {
            return;
        }
        while (cursor.moveToNext()) {
            try {
                long j = cursor.getLong("_id");
                String string = cursor.getString("StoreAlbumId");
                String albumName = LabelUtils.getAlbumName(this.mContext, cursor.getString("album_name"));
                String artistName = LabelUtils.getArtistName(this.mContext, cursor.getString("album_artist"));
                String string2 = cursor.getString("artworkUrl");
                String string3 = cursor.getString("KeepOnId");
                int i = cursor.getInt("keeponSongCount");
                int i2 = cursor.getInt("keeponDownloadedSongCount");
                long j2 = cursor.getLong("ArtistId", -1L);
                boolean isAlbum = MetajamIdUtils.isAlbum(string);
                if (options.includeTracks) {
                    uri = getAlbumTracksUri(j, string);
                } else {
                    uri = null;
                }
                if (!ProjectionUtils.isFauxNautilusId(j)) {
                    mediaId = MediaId.newAlbumMediaId(j, string, albumName, uri);
                } else if (isAlbum) {
                    mediaId = MediaId.newNautilusAlbumMediaId(this.mTagNormalizer, j, string, albumName, artistName, uri);
                } else {
                    String str = TAG;
                    StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 74);
                    sb.append("Could not create mediaId with albumId = ");
                    sb.append(j);
                    sb.append(", metajamId = ");
                    sb.append(string);
                    Log.wtf(str, sb.toString());
                    mediaId = null;
                }
                Document makeAlbumDocument = DocumentFactory.makeAlbumDocument(j, string, albumName, artistName, cursor.getString("ArtistMetajamId"), string2, false, true, j2);
                internalMediaItems.add(createInternalMediaItem(mediaId, makeAlbumDocument, albumName, artistName, makeAlbumDocument.getArtUrl(), string3, i, i2, options, 2, isExplicitType(cursor, "AlbumExplicitType")));
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    private void addNautilusAlbumItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        String str;
        ArtDescriptor artDescriptor;
        Uri uri;
        if (cursor == null) {
            return;
        }
        while (cursor.moveToNext()) {
            try {
                long j = cursor.getLong("_id");
                String string = cursor.getString("album_name", (String) null);
                String artistName = getArtistName(cursor.getString("album_artist"));
                String string2 = cursor.getString("StoreAlbumId");
                String string3 = cursor.getString("artworkUrl");
                MediaId newNautilusAlbumMediaId = MediaId.newNautilusAlbumMediaId(this.mTagNormalizer, j, string2, string, artistName, null);
                Log.v(TAG, string);
                if (!options.includeArt) {
                    str = artistName;
                    artDescriptor = null;
                    uri = null;
                } else {
                    str = artistName;
                    artDescriptor = getArtDescriptor(DocumentFactory.makeAlbumDocument(ProjectionUtils.generateFakeNumericIdForServerContent(), string2, string, str, null, string3, true), ArtType.PLAY_CARD, options.artSize);
                    uri = TextUtils.isEmpty(string3) ? null : Uri.parse(string3);
                }
                Bundle extras = getExtras(newNautilusAlbumMediaId, MediaIdUtil.getSongList(this.mContext, newNautilusAlbumMediaId, string, str), null);
                int i = 1;
                if (options.includeTracks) {
                    extras.putInt(MediaSessionConstants.EXTRA_BT_FOLDER_TYPE_HINT, 1);
                }
                MediaDescriptionCompat.Builder extras2 = new MediaDescriptionCompat.Builder().setTitle(string).setSubtitle(str).setIconUri(uri).setMediaId(newNautilusAlbumMediaId.exportAsString()).setExtras(extras);
                if (!options.includeTracks) {
                    i = 2;
                }
                internalMediaItems.add(new InternalMediaItem(extras2, i, artDescriptor, 2));
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    void addArtistItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        if (cursor == null) {
            return;
        }
        while (cursor.moveToNext()) {
            try {
                long j = cursor.getLong("_id", -1L);
                String artistName = LabelUtils.getArtistName(this.mContext, getArtistName(cursor.getString("artist")));
                String string = cursor.getString("ArtistMetajamId");
                String string2 = cursor.getString("artworkUrl");
                internalMediaItems.add(createInternalMediaItem(buildArtistMediaId(j, string, options.includeTracks, artistName), DocumentFactory.makeAllSongsArtistDocument(j, string, artistName, string2, false), artistName, null, string2, null, 0, 0, options, 3, false));
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    void addPlaylistItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        int i;
        String str;
        int i2;
        ArrayList arrayList;
        if (cursor == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        while (cursor.moveToNext() && i3 < options.max) {
            try {
                long j = cursor.getLong("_id", -1L);
                String string = cursor.getString("KeepOnId");
                int i4 = cursor.getInt("keeponSongCount");
                int i5 = cursor.getInt("keeponDownloadedSongCount");
                if (arrayList2.contains(Long.valueOf(j))) {
                    i2 = i3 - 1;
                    arrayList = arrayList2;
                } else {
                    arrayList2.add(Long.valueOf(j));
                    String string2 = cursor.getString("playlist_name");
                    if (cursor.isNull("playlist_type")) {
                        if (SyncablePlaylist.SHARED.equals(cursor.getString("type"))) {
                            i = 70;
                        } else {
                            i = -1;
                        }
                    } else {
                        i = cursor.getInt("playlist_type", -1);
                    }
                    if (i == -1) {
                        Log.w(TAG, "could not obtain playlist type!");
                        i2 = i3;
                        arrayList = arrayList2;
                    } else {
                        String string3 = cursor.getString("playlist_share_token");
                        String playlistDescription = LabelUtils.getPlaylistDescription(this.mContext, cursor.getString("playlist_owner_name"), i, this.mMusicPreferences);
                        if (options.includeArt) {
                            str = PlaylistArtContract.getPlaylistArtUri(j, options.artSize, options.artSize).toString();
                        } else {
                            str = null;
                        }
                        MediaId playableIdForPlaylist = getPlayableIdForPlaylist(i, j, string2, string3, str, MusicContent.Playlists.getPlaylistTracksUri(j, string3, i));
                        if (playableIdForPlaylist == null) {
                            i2 = i3;
                            arrayList = arrayList2;
                        } else {
                            i2 = i3;
                            arrayList = arrayList2;
                            internalMediaItems.add(createInternalMediaItem(playableIdForPlaylist, DocumentFactory.makePlaylistDocument(j, string2, i, string3, null), string2, playlistDescription, str, string, i4, i5, options, 6, false));
                        }
                    }
                }
                i3 = i2 + 1;
                arrayList2 = arrayList;
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    void addRecentItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        if (cursor == null) {
            Log.e(TAG, "Error querying Recent");
            return;
        }
        for (int i = 0; cursor.moveToNext() && i < options.max; i++) {
            try {
                addRecentItem(internalMediaItems, cursor, options);
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    void addMainstageItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        if (cursor == null) {
            Log.e(TAG, "Error querying Mainstage");
            return;
        }
        for (int i = 0; cursor.moveToNext() && i < options.max; i++) {
            try {
                addMainstageItem(internalMediaItems, cursor, options);
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    void addMainstageItem(List<InternalMediaItem> internalMediaItems, ColumnIndexableCursor cursor, Options options) {
        String string;
        String str;
        Document makeAlbumDocument;
        int i;
        String str2;
        MediaId mediaId;
        ArtDescriptor artDescriptor;
        if (!cursor.isNull("album_id")) {
            long j = cursor.getLong("album_id");
            String string2 = cursor.getString("StoreAlbumId", (String) null);
            String string3 = cursor.getString("album_name", (String) null);
            String artistName = getArtistName(cursor.getString("album_artist"));
            String uri = AlbumArtContract.getAlbumArtUri(j, false, options.artSize, options.artSize).toString();
            mediaId = MediaId.newAlbumMediaId(j, string2, string3, null);
            Document makeAlbumDocument2 = DocumentFactory.makeAlbumDocument(j, string2, string3, artistName, null, uri, false);
            str = uri;
            string = string3;
            i = 2;
            str2 = artistName;
            makeAlbumDocument = makeAlbumDocument2;
        } else if (!cursor.isNull("playlist_id")) {
            i = 6;
            long j2 = cursor.getLong("playlist_id");
            String string4 = cursor.getString("playlist_name", (String) null);
            String string5 = cursor.getString("playlist_owner_name");
            int i2 = cursor.getInt("playlist_type");
            String playlistDescription = LabelUtils.getPlaylistDescription(this.mContext, string5, i2, this.mMusicPreferences);
            str = cursor.getString("playlist_art_url", (String) null);
            String string6 = cursor.getString("playlist_share_token", (String) null);
            MediaId playableIdForPlaylist = getPlayableIdForPlaylist(i2, j2, string4, string6, str, null);
            if (playableIdForPlaylist == null) {
                return;
            }
            makeAlbumDocument = DocumentFactory.makePlaylistDocument(j2, string4, i2, string6, null);
            string = string4;
            str2 = playlistDescription;
            mediaId = playableIdForPlaylist;
        } else if (!cursor.isNull("radio_id")) {
            i = 4;
            long j3 = cursor.getLong("radio_id");
            string = cursor.getString("radio_name", (String) null);
            String string7 = cursor.getString("radio_art", (String) null);
            str2 = LabelUtils.getRadioDescription(this.mContext, this.mMusicPreferences);
            String string8 = cursor.getString("radio_source_id", (String) null);
            String string9 = cursor.getString("radio_seed_source_id", (String) null);
            int i3 = cursor.getInt("radio_seed_source_type", 0);
            MediaId newRadioMediaId = MediaId.newRadioMediaId(j3, string, string9, String.valueOf(i3));
            Document makeRadioStationDocument = DocumentFactory.makeRadioStationDocument(this.mContext, j3, string8, string9, i3, string, str2, string7, null, null, j3 <= 0);
            str = string7;
            mediaId = newRadioMediaId;
            makeAlbumDocument = makeRadioStationDocument;
        } else if (!cursor.isNull("StoreAlbumId")) {
            long j4 = cursor.getLong("album_id");
            String string10 = cursor.getString("StoreAlbumId", (String) null);
            string = cursor.getString("album_name", (String) null);
            String artistName2 = getArtistName(cursor.getString("album_artist"));
            String string11 = cursor.getString("artworkUrl", (String) null);
            MediaId newNautilusAlbumMediaId = MediaId.newNautilusAlbumMediaId(this.mTagNormalizer, j4, string10, string, artistName2, null);
            str = string11;
            makeAlbumDocument = DocumentFactory.makeAlbumDocument(ProjectionUtils.generateFakeNumericIdForServerContent(), string10, string, artistName2, null, string11, true);
            i = 2;
            str2 = artistName2;
            mediaId = newNautilusAlbumMediaId;
        } else {
            String str3 = TAG;
            String valueOf = String.valueOf(DatabaseUtils.dumpCursorToString(cursor));
            Log.e(str3, valueOf.length() != 0 ? "Unexpected mainstage item: ".concat(valueOf) : new String("Unexpected mainstage item: "));
            return;
        }
        if (options.includeArt) {
            artDescriptor = getArtDescriptor(makeAlbumDocument, ArtType.MAINSTAGE_CARD, options.artSize);
        } else {
            artDescriptor = null;
        }
        InternalMediaItem internalMediaItem = new InternalMediaItem(new MediaDescriptionCompat.Builder().setTitle(string).setSubtitle(str2).setIconUri(str == null ? null : Uri.parse(str)).setMediaId(mediaId.exportAsString()).setExtras(getExtras(mediaId, MediaIdUtil.getSongList(this.mContext, mediaId, string, str2), null)), 2, artDescriptor, i);
        String str4 = TAG;
        String valueOf2 = String.valueOf(string);
        Log.d(str4, valueOf2.length() != 0 ? "Adding Mainstage item: ".concat(valueOf2) : new String("Adding Mainstage item: "));
        internalMediaItems.add(internalMediaItem);
    }

    void addRecentItem(List<InternalMediaItem> internalMediaItems, ColumnIndexableCursor cursor, Options options) {
        ArtDescriptor artDescriptor;
        MediaIdUtil.RecentMediaItem recentMediaItem = MediaIdUtil.getRecentMediaItem(this.mContext, this.mTagNormalizer, cursor, this.mMusicPreferences, options.includeTracks);
        if (!options.includeArt) {
            artDescriptor = null;
        } else {
            artDescriptor = getArtDescriptor(recentMediaItem.document(), ArtType.PLAY_CARD, options.artSize);
        }
        Uri parse = recentMediaItem.artUri() != null ? Uri.parse(recentMediaItem.artUri()) : null;
        MediaId mediaId = recentMediaItem.mediaId();
        Bundle extras = getExtras(mediaId, MediaIdUtil.getSongList(this.mContext, mediaId, recentMediaItem.name(), recentMediaItem.subtitle()), mediaId.getType() == 4 ? parse : null);
        Document document = recentMediaItem.document();
        int mediaType = recentMediaItem.mediaType();
        int i = 2;
        if (mediaType == 2 && document != null && (!TextUtils.isEmpty(document.getArtistMetajamId()) || document.getArtistId() >= 0)) {
            extras.putString("com.google.android.music.mediasession.extra.EXTRA_MEDIA_ITEM_ARTIST_MEDIA_ID", buildArtistMediaId(document.getArtistId(), document.getArtistMetajamId(), options.includeTracks, document.getArtistName()).exportAsString());
        }
        MediaDescriptionCompat.Builder extras2 = new MediaDescriptionCompat.Builder().setTitle(recentMediaItem.name()).setSubtitle(recentMediaItem.subtitle()).setIconUri(parse).setMediaId(mediaId.exportAsString()).setExtras(extras);
        if (mediaId.getTracksUri() != null) {
            i = 3;
        }
        InternalMediaItem internalMediaItem = new InternalMediaItem(extras2, i, artDescriptor, mediaType);
        String str = TAG;
        String valueOf = String.valueOf(recentMediaItem.name());
        Log.d(str, valueOf.length() != 0 ? "Adding Recent item: ".concat(valueOf) : new String("Adding Recent item: "));
        internalMediaItems.add(internalMediaItem);
    }

    private void addRadioItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        HashSet hashSet = new HashSet();
        if (cursor == null) {
            return;
        }
        for (int i = 0; i < options.max && cursor.moveToNext(); i++) {
            try {
                long j = cursor.getLong("radio_id", -1L);
                if (!hashSet.contains(Long.valueOf(j))) {
                    if (j != -1) {
                        hashSet.add(Long.valueOf(j));
                    }
                    addRadioItem(internalMediaItems, cursor, options);
                }
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    void addRadioItem(List<InternalMediaItem> internalMediaItems, ColumnIndexableCursor cursor, Options options) {
        int i;
        boolean z;
        String str;
        Document makeRadioStationDocument;
        MediaId mediaId;
        long j = cursor.getLong("radio_id", -1L);
        String string = cursor.getString("radio_name");
        String string2 = cursor.getString("radio_art");
        String string3 = cursor.getString("radio_seed_source_id");
        int i2 = cursor.getInt("radio_seed_source_type", -1);
        String string4 = cursor.getString("radio_source_id");
        String string5 = cursor.getString("KeepOnId");
        int i3 = cursor.getInt("keeponSongCount");
        int i4 = cursor.getInt("keeponDownloadedSongCount");
        if (cursor.getColumnIndex("radio_content_type") != -1) {
            i = cursor.getInt("radio_content_type", 0);
        } else {
            i = 0;
        }
        if (2 == i) {
            MediaId newPodlistMediaId = MediaId.newPodlistMediaId(string, string3);
            str = this.mContext.getString(R.string.mainstage_radio_description);
            z = false;
            makeRadioStationDocument = DocumentFactory.makePodcastPodlistDocument(string3, string, null, null);
            mediaId = newPodlistMediaId;
        } else {
            MediaId newRadioMediaId = MediaId.newRadioMediaId(j, string, string3, String.valueOf(i2));
            String radioDescription = LabelUtils.getRadioDescription(this.mContext, this.mMusicPreferences);
            z = false;
            str = radioDescription;
            makeRadioStationDocument = DocumentFactory.makeRadioStationDocument(this.mContext, j, string4, string3, i2, string, radioDescription, string2, null, null, false);
            mediaId = newRadioMediaId;
        }
        String str2 = TAG;
        String valueOf = String.valueOf(mediaId);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("Adding radio: ");
        sb.append(valueOf);
        Log.v(str2, sb.toString());
        internalMediaItems.add(createInternalMediaItem(mediaId, makeRadioStationDocument, string, str, string2, string5, i3, i4, new Options(z, options.includeArt, options.max, options.artSize), 4, false));
    }

    void addPodcastSeriesItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, Options options) {
        HashSet hashSet = new HashSet(options.max);
        if (cursor == null) {
            Log.e(TAG, "Error querying podcasts");
            return;
        }
        while (cursor.moveToNext()) {
            try {
                String string = cursor.getString("series_id");
                if (TextUtils.isEmpty(string)) {
                    Log.e(TAG, "No metajam ID found for podcast series");
                } else {
                    hashSet.add(string);
                    internalMediaItems.add(addPodcastSeriesItem(cursor, options));
                }
            } catch (Throwable th) {
                IOUtils.safeClose(cursor);
                throw th;
            }
        }
        IOUtils.safeClose(cursor);
        if (internalMediaItems.size() >= options.max) {
            return;
        }
        addTopPodcasts(internalMediaItems, hashSet, options);
    }

    private void addTopPodcasts(List<InternalMediaItem> internalMediaItems, Set<String> addedPodcasts, Options options) {
        ColumnIndexableCursor cursorForTopPodcasts = getCursorForTopPodcasts(options.max);
        if (cursorForTopPodcasts == null) {
            Log.e(TAG, "Error querying Top Podcasts");
            return;
        }
        while (cursorForTopPodcasts.moveToNext() && internalMediaItems.size() < options.max) {
            try {
                String string = cursorForTopPodcasts.getString("series_id");
                if (TextUtils.isEmpty(string)) {
                    Log.e(TAG, "No metajam ID found for top podcast.");
                } else if (!addedPodcasts.contains(string)) {
                    addedPodcasts.add(string);
                    internalMediaItems.add(addPodcastSeriesItem(cursorForTopPodcasts, options));
                }
            } finally {
                IOUtils.safeClose(cursorForTopPodcasts);
            }
        }
    }

    private InternalMediaItem addPodcastSeriesItem(ColumnIndexableCursor cursor, Options options) {
        ArtDescriptor artDescriptor;
        String string = cursor.getString("series_id");
        String string2 = cursor.getString("series_title");
        String string3 = cursor.getString("series_author");
        MediaId newPodcastSeriesMediaId = MediaId.newPodcastSeriesMediaId(string2, string);
        Uri r5 = null;
        if (!options.includeArt) {
            artDescriptor = null;
        } else {
            String string4 = cursor.getString("series_art");
            r5 = TextUtils.isEmpty(string4) ? null : Uri.parse(string4);
            artDescriptor = getArtDescriptor(DocumentFactory.makePodcastSeriesDocument(string, string2, string4), ArtType.PLAY_CARD, options.artSize);
        }
        Log.d(TAG, string2);
        Bundle bundle = new Bundle();
        addExtras(bundle, newPodcastSeriesMediaId);
        bundle.putBoolean("com.google.android.music.mediasession.extra.EXTRA_MEDIA_IS_EXPLICIT", isExplicitType(cursor, "series_explicit_type"));
        return new InternalMediaItem(new MediaDescriptionCompat.Builder().setMediaId(newPodcastSeriesMediaId.exportAsString()).setTitle(string2).setSubtitle(string3).setIconUri(r5).setExtras(bundle), 2, artDescriptor, 9);
    }

    void addSituations(List<InternalMediaItem> internalMediaItems, Options options, Uri configUri, String type) {
        String topLevelDrivingSituationId;
        String queryParameter = configUri.getQueryParameter("situation_id");
        if (queryParameter != null) {
            addRadioItems(getCursorForSituationRadio(queryParameter, options.max), internalMediaItems, options);
            return;
        }
        char c = 65535;
        int hashCode = type.hashCode();
        if (hashCode != -21607073) {
            if (hashCode == 500123462 && type.equals("DRIVING_SITUATION")) {
                c = 0;
            }
        } else if (type.equals("WORKING_OUT_SITUATION")) {
            c = 1;
        }
        if (c == 0) {
            topLevelDrivingSituationId = getTopLevelDrivingSituationId(configUri, options);
        } else if (c == 1) {
            topLevelDrivingSituationId = getTopLevelWorkingOutSituationId(configUri, options);
        } else {
            String str = TAG;
            String valueOf = String.valueOf(type);
            Log.e(str, valueOf.length() != 0 ? "Unsupported situation type ".concat(valueOf) : new String("Unsupported situation type "));
            return;
        }
        if (TextUtils.isEmpty(topLevelDrivingSituationId)) {
            Log.e(TAG, "There are no situations available");
            return;
        }
        Uri uriFromClientConfiguration = ClientConfiguration.getUriFromClientConfiguration(topLevelDrivingSituationId);
        if (uriFromClientConfiguration == null) {
            Log.e(TAG, "Failed to parse situation uri");
            return;
        }
        String str2 = TAG;
        String valueOf2 = String.valueOf(uriFromClientConfiguration);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 31);
        sb.append("Retrieved top level situation: ");
        sb.append(valueOf2);
        Log.v(str2, sb.toString());
        String queryParameter2 = uriFromClientConfiguration.getQueryParameter("situation_id");
        if (Boolean.parseBoolean(uriFromClientConfiguration.getQueryParameter("has_subsituation"))) {
            addSubSituationItems(internalMediaItems, uriFromClientConfiguration, options);
        } else {
            addRadioItems(getCursorForSituationRadio(queryParameter2, options.max), internalMediaItems, options);
        }
    }

    private String getTopLevelDrivingSituationId(Uri configUri, Options options) {
        Uri drivingSituationsUri = SituationContract.getDrivingSituationsUri();
        ArrayList arrayList = new ArrayList();
        addTopOrSubSituationItems(arrayList, drivingSituationsUri, configUri, options);
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((InternalMediaItem) arrayList.get(0)).buildMediaItem().getMediaId();
    }

    private String getTopLevelWorkingOutSituationId(Uri configUri, Options options) {
        Uri fitnessSituationsUri = SituationContract.getFitnessSituationsUri();
        ArrayList arrayList = new ArrayList();
        addTopOrSubSituationItems(arrayList, fitnessSituationsUri, configUri, options);
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((InternalMediaItem) arrayList.get(0)).buildMediaItem().getMediaId();
    }

    private void addSubSituationItems(List<InternalMediaItem> internalMediaItems, Uri mediaUri, Options options) {
        Uri subSituationsUri = SituationContract.getSubSituationsUri(mediaUri.getQueryParameter("situation_id"));
        if (options.includeArt) {
            options = new Options(options.includeTracks, false, options.max, options.artSize);
        }
        addTopOrSubSituationItems(internalMediaItems, subSituationsUri, mediaUri, options);
    }

    private void addTopOrSubSituationItems(List<InternalMediaItem> internalMediaItems, final Uri queryUri, final Uri mediaUri, Options options) {
        String str;
        ColumnIndexableCursor performSafeQuery = performSafeQuery(queryUri, PROJECTION_SITUATION, true);
        if (performSafeQuery != null) {
            for (int i = 0; performSafeQuery.moveToNext() && i < options.max; i++) {
                try {
                    String string = performSafeQuery.getString("situation_id");
                    String string2 = performSafeQuery.getString("situation_title");
                    if (options.includeArt) {
                        str = performSafeQuery.getString("situation_image_url");
                    } else {
                        str = null;
                    }
                    int i2 = performSafeQuery.getInt("situation_has_subsituations", 0);
                    String uri = mediaUri.toString();
                    int lastIndexOf = uri.lastIndexOf("?");
                    if (lastIndexOf != -1) {
                        uri = uri.substring(0, lastIndexOf);
                    }
                    Uri.Builder buildUpon = Uri.parse(uri).buildUpon();
                    buildUpon.appendQueryParameter("situation_id", string);
                    buildUpon.appendQueryParameter("has_subsituation", String.valueOf(i2 == 1));
                    Bundle bundle = new Bundle();
                    bundle.putInt(MediaSessionConstants.EXTRA_BT_FOLDER_TYPE_HINT, 0);
                    InternalMediaItem internalMediaItem = new InternalMediaItem(new MediaDescriptionCompat.Builder().setTitle(string2).setIconUri(str != null ? Uri.parse(str) : null).setMediaId(buildUpon.toString()).setExtras(bundle), 1, null, 0);
                    String str2 = TAG;
                    String valueOf = String.valueOf(buildUpon);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                    sb.append("Adding situation: ");
                    sb.append(valueOf);
                    Log.d(str2, String.format(sb.toString(), new Object[0]));
                    internalMediaItems.add(internalMediaItem);
                } finally {
                    IOUtils.safeClose(performSafeQuery);
                }
            }
            return;
        }
        Log.e(TAG, "Error querying situations");
    }

    void addTracks(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, String containerId, int containerType, final boolean includeNestedArtistOrAlbumTracks) {
        String str;
        String str2 = TAG;
        String valueOf = String.valueOf(cursor);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
        sb.append("addTracks, Cursor = ");
        sb.append(valueOf);
        sb.append(", containerType = ");
        sb.append(containerType);
        Log.d(str2, sb.toString());
        if (cursor == null || cursor.getCount() < 1) {
            return;
        }
        if (1 != containerType) {
            str = containerId;
        } else {
            str = String.valueOf(MusicContent.AutoPlaylists.uriIdToAutoPlaylistId(Long.parseLong(containerId)));
        }
        addTrackItems(cursor, internalMediaItems, str, String.valueOf(containerType), includeNestedArtistOrAlbumTracks);
    }

    private ArtDescriptor getArtDescriptor(Document document, ArtType artType, final int artSize) {
        if (document == null) {
            return null;
        }
        return Factory.getArtDescriptorFactory().createArtDescriptor(artType, artSize, 1.0f, document);
    }

    private InternalMediaItem createInternalMediaItem(MediaId mediaId, Document document, String title, String subtitle, String artUriString, String keepOnId, int songCount, int downloadedSongCount, Options options, final int mediaType, final boolean isExplicit) {
        ArtDescriptor artDescriptor;
        ArtType artType;
        Log.v(TAG, title);
        SongList songList = MediaIdUtil.getSongList(this.mContext, mediaId, title, subtitle);
        if (options.includeArt) {
            if ((songList instanceof ArtistSongList) || (songList instanceof NautilusArtistSongList)) {
                artType = ArtType.ARTIST_CONTAINER_HEADER;
            } else {
                artType = ArtType.PLAY_CARD;
            }
            artDescriptor = getArtDescriptor(document, artType, options.artSize);
        } else {
            artDescriptor = null;
        }
        Uri parse = TextUtils.isEmpty(artUriString) ? null : Uri.parse(artUriString);
        ArtDescriptor artDescriptor2 = artDescriptor;
        Bundle extras = getExtras(mediaId, keepOnId, songCount, downloadedSongCount, songList, parse);
        if (keepOnId == null && mediaId.getType() == 5) {
            Bundle extras2 = getExtras(mediaId, songList, null);
            extras.putBoolean(MediaSessionConstants.EXTRA_USER_SELECTED_FOR_DOWNLOAD, extras2.getBoolean(MediaSessionConstants.EXTRA_USER_SELECTED_FOR_DOWNLOAD));
            extras.putInt(MediaSessionConstants.EXTRA_PERCENT_DOWNLOADED, extras2.getInt(MediaSessionConstants.EXTRA_PERCENT_DOWNLOADED));
        }
        if (options.includeTracks) {
            extras.putInt(MediaSessionConstants.EXTRA_BT_FOLDER_TYPE_HINT, 1);
        }
        if (isExplicit) {
            extras.putBoolean("com.google.android.music.mediasession.extra.EXTRA_MEDIA_IS_EXPLICIT", isExplicit);
        }
        addArtistMediaIdToExtras(extras, document.getArtistId(), document.getArtistMetajamId(), options.includeTracks, document.getArtistName(), mediaType);
        return new InternalMediaItem(new MediaDescriptionCompat.Builder().setTitle(title).setSubtitle(subtitle).setIconUri(parse).setMediaId(mediaId.exportAsString()).setExtras(extras), options.includeTracks ? 1 : 2, artDescriptor2, mediaType);
    }

    ColumnIndexableCursor getCursorForMainstage() {
        return performSafeQuery(MainstageContract.CONTENT_URI, MAINSTAGE_PROJECTION, true);
    }

    ColumnIndexableCursor getCursorForAlbums(int max) {
        Uri.Builder buildUpon = AlbumContract.getAllAlbumsUri().buildUpon();
        addMaxQueryParamToUri(buildUpon, max);
        return performSafeQuery(buildUpon.build(), PROJECTION_ALBUMS, false);
    }

    private ColumnIndexableCursor getCursorForAlbumByLocalId(long localId) {
        return performSafeQuery(AlbumContract.getAlbumsUri(localId), PROJECTION_ALBUMS, false);
    }

    private ColumnIndexableCursor getCursorForAlbumByMetajamId(final String metajamId, final String[] projection) {
        return performSafeQuery(AlbumContract.getNautilusAlbumsUri(metajamId), projection, false);
    }

    ColumnIndexableCursor getCursorForArtists(int max) {
        Uri.Builder buildUpon = ArtistContract.getAllArtistsUri().buildUpon();
        addMaxQueryParamToUri(buildUpon, max);
        return performSafeQuery(buildUpon.build(), PROJECTION_ARTISTS, false);
    }

    private ColumnIndexableCursor getCursorForArtistByLocalId(long localId) {
        return performSafeQuery(ArtistContract.getArtistsUri(localId), PROJECTION_ARTISTS, false);
    }

    private ColumnIndexableCursor getCursorForArtistByMetajamId(final String metajamId) {
        return performSafeQuery(ArtistContract.getNautilusArtistsUri(metajamId), PROJECTION_ARTISTS, false);
    }

    ColumnIndexableCursor getCursorForAllSongs(int max) {
        Uri.Builder allSongsAutoPlaylistsUriBuilder = getAllSongsAutoPlaylistsUriBuilder();
        addMaxQueryParamToUri(allSongsAutoPlaylistsUriBuilder, max);
        return performSafeQuery(allSongsAutoPlaylistsUriBuilder.build(), PROJECTION_TRACK, false);
    }

    Uri.Builder getAllSongsAutoPlaylistsUriBuilder() {
        return MusicContent.AutoPlaylists.Members.getAutoPlaylistItemsUri(-2L, "name").buildUpon();
    }

    ColumnIndexableCursor getCursorForPlaylists(int max) {
        Uri.Builder buildUpon = MusicContent.Playlists.RECENTS_URI.buildUpon();
        addMaxQueryParamToUri(buildUpon, max);
        ColumnIndexableCursor performSafeQuery = performSafeQuery(buildUpon.build(), PROJECTION_PLAYLISTS, true);
        Uri.Builder buildUpon2 = MusicContent.Playlists.CONTENT_URI.buildUpon();
        addMaxQueryParamToUri(buildUpon2, max);
        return ColumnIndexableCursor.newCursor(new MergeCursor(new Cursor[]{performSafeQuery, performSafeQuery(buildUpon2.build(), PROJECTION_PLAYLISTS, true)}));
    }

    private ColumnIndexableCursor getCursorForPlaylistByLocalId(long localId) {
        return performSafeQuery(MusicContent.Playlists.getPlaylistUri(localId), PROJECTION_PLAYLISTS, true);
    }

    private ColumnIndexableCursor getCursorForPublicPlaylistByShareToken(String extId) {
        return performSafeQuery(MusicContent.SharedWithMePlaylist.getUri(extId), PROJECTION_PUBLIC_PLAYLISTS, true);
    }

    private ColumnIndexableCursor getCursorForPodcastSeriesBySeriesId(String seriesId) {
        return performSafeQuery(PodcastSeriesContract.getSeriesUri(seriesId), PROJECTION_PODCAST_SERIES, true);
    }

    private ColumnIndexableCursor getCursorForAutoPlaylists() {
        return performSafeQuery(MusicContent.AutoPlaylists.CONTENT_URI, PROJECTION_PLAYLISTS, true);
    }

    private ColumnIndexableCursor getCursorForAutoPlaylistByLocalId(long localId) {
        return performSafeQuery(MusicContent.AutoPlaylists.getAutoPlaylistUri(localId), PROJECTION_PLAYLISTS, true);
    }

    private ColumnIndexableCursor getCursorForUserRadio(int radioMax) {
        int i = 10;
        if (radioMax < 10) {
            i = radioMax;
        }
        ColumnIndexableCursor cursorForRecentRadioStations = getCursorForRecentRadioStations(i);
        Uri.Builder buildUpon = MusicContent.RadioStations.getInLibraryRadioStationUri().buildUpon();
        addMaxQueryParamToUri(buildUpon, radioMax);
        return ColumnIndexableCursor.newCursor(new MergeCursor(new Cursor[]{cursorForRecentRadioStations, performSafeQuery(buildUpon.build(), PROJECTION_RADIOSTATIONS_LOCAL, true)}));
    }

    private ColumnIndexableCursor getCursorForRadioStationByLocalId(long localId) {
        return performSafeQuery(MusicContent.RadioStations.getRadioStationUri(localId), PROJECTION_RADIOSTATIONS_LOCAL, true);
    }

    private ColumnIndexableCursor getCursorForNautilusRadioStationBySeedTypeAndSeedId(String extId, String extData) {
        return performSafeQuery(MusicContent.RadioStations.getRadioStationAnnotationUri(extId, MusicContent.RadioStations.getMixDescriptorSeedType(Integer.parseInt(extData))), PROJECTION_RADIOSTATIONS_REMOTE, true);
    }

    private ColumnIndexableCursor getCursorForRecentRadioStations(int max) {
        return performSafeQuery(MusicContent.RadioStations.getRecentRadioStationUri(max), PROJECTION_RADIOSTATIONS_LOCAL, true);
    }

    ColumnIndexableCursor getCursorForRecents(int max) {
        Uri.Builder buildUpon = MusicContent.Recent.CONTENT_URI.buildUpon();
        addMaxQueryParamToUri(buildUpon, max);
        return performSafeQuery(buildUpon.build(), RECENT_PROJECTION, true);
    }

    ColumnIndexableCursor getCursorForPodcastSeries(int max) {
        Uri.Builder buildUpon = PodcastSeriesContract.getSubscribedAndPinnedSeriesUri().buildUpon();
        addMaxQueryParamToUri(buildUpon, max);
        return performSafeQuery(buildUpon.build(), PROJECTION_PODCAST_SERIES, false);
    }

    ColumnIndexableCursor getCursorForTopPodcasts(int max) {
        PodcastBrowseHierarchyJson browseHierarchy = PodcastUtils.getBrowseHierarchy();
        if (browseHierarchy.groups == null || browseHierarchy.groups.isEmpty()) {
            Log.e(TAG, "Failed to retrieve podcast browse hierarchy");
            return null;
        }
        Uri.Builder buildUpon = PodcastSeriesContract.getBrowseUri(browseHierarchy.groups.get(0).id).buildUpon();
        addMaxQueryParamToUri(buildUpon, max);
        return performSafeQuery(buildUpon.build(), PROJECTION_PODCAST_SERIES, false);
    }

    private ColumnIndexableCursor getCursorForSituationRadio(String radioId, int max) {
        Uri.Builder buildUpon = SituationRadiosContract.getRadioStationsUri(radioId).buildUpon();
        addMaxQueryParamToUri(buildUpon, max);
        return performSafeQuery(buildUpon.build(), ConfigUtils.isPodcastsEnabled() ? PROJECTION_RADIOSTATIONS_SITUATIONS : PROJECTION_RADIOSTATIONS_LOCAL, true);
    }

    private ColumnIndexableCursor getCursorForTracks(Uri uri, boolean shouldIncludeExternal) {
        Uri.Builder buildUpon = uri.buildUpon();
        addMaxQueryParamToUri(buildUpon, this.mMaxNumItems);
        return performSafeQuery(buildUpon.build(), PROJECTION_TRACK, shouldIncludeExternal);
    }

    void addTrackItems(ColumnIndexableCursor cursor, List<InternalMediaItem> internalMediaItems, final String containerId, final String containerType, final boolean includeNestedArtistOrAlbumTracks) {
        if (cursor == null) {
            return;
        }
        int i = 0;
        while (cursor.moveToNext()) {
            try {
                internalMediaItems.add(createInternalTrackMediaItem(cursor, i, containerId, containerType, includeNestedArtistOrAlbumTracks));
                i++;
            } finally {
                IOUtils.safeClose(cursor);
            }
        }
    }

    static void findLocalId(ColumnIndexableCursor cursor, String idColumn) {
        if (cursor.getColumnIndex(idColumn) == -1) {
            String str = TAG;
            StringBuilder sb = new StringBuilder(String.valueOf(idColumn).length() + 31);
            sb.append("Column ");
            sb.append(idColumn);
            sb.append(" is not found in cursor.");
            Log.e(str, sb.toString());
        }
        while (cursor.moveToNext()) {
            if (cursor.getLong(idColumn) > 0) {
                cursor.move(-1);
                return;
            }
        }
        cursor.moveToPosition(-1);
    }

    private boolean isCachedSongsEmpty() {
        return !MusicContent.existsContent(this.mContext, MusicContent.AutoPlaylists.Members.getAutoPlaylistItemsUri(-5L, "cacheDate"), null, true, true);
    }

    private boolean isAllSongsEmpty() {
        return !MusicContent.existsContent(this.mContext, getAllSongsAutoPlaylistsUriBuilder().build(), null, true, true);
    }

    private boolean shouldHideIFLRadio() {
        return this.mMusicPreferences.isDownloadedOnlyMode() && isCachedSongsEmpty() && isAllSongsEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaId getPlayableIdForPlaylist(int listType, long playlistId, String name, String shareToken, String artUri, Uri tracksUri) {
        if (MusicContent.Playlists.isSharedPlaylist(listType)) {
            if (TextUtils.isEmpty(shareToken)) {
                String str = TAG;
                StringBuilder sb = new StringBuilder(57);
                sb.append("Empty share token provided for playlist type: ");
                sb.append(listType);
                Log.e(str, sb.toString());
                return null;
            }
            return MediaId.newSharedWithMePlaylistMediaId(shareToken, name, artUri, tracksUri);
        }
        return MediaId.newPlaylistMediaId(playlistId, name, String.valueOf(listType), tracksUri, shareToken);
    }

    private Bundle getExtras(MediaId mediaId, String keepOnId, int songCount, int downloadedSongCount, SongList songList, Uri artUri) {
        Bundle bundle = new Bundle();
        addCanonicalIdExtra(bundle, mediaId);
        if (Feature.get().isMbsDownloadEnabled()) {
            int i = 0;
            boolean supportsOfflineCaching = songList == null ? false : songList.supportsOfflineCaching(this.mContext);
            boolean z = !TextUtils.isEmpty(keepOnId);
            if (songCount != 0) {
                double d = downloadedSongCount;
                double d2 = songCount;
                Double.isNaN(d);
                Double.isNaN(d2);
                i = (int) ((d / d2) * 100.0d);
            }
            bundle.putBoolean(MediaSessionConstants.EXTRA_DOWNLOADABLE, supportsOfflineCaching);
            bundle.putBoolean(MediaSessionConstants.EXTRA_USER_SELECTED_FOR_DOWNLOAD, z);
            bundle.putInt(MediaSessionConstants.EXTRA_PERCENT_DOWNLOADED, i);
        }
        addExtras(bundle, mediaId, artUri);
        return bundle;
    }

    private Bundle getExtras(MediaId mediaId, SongList songList, Uri artUri) {
        boolean z;
        KeepOnManager.ItemState queryItemStateForSongList = null;
        Bundle bundle = new Bundle();
        addCanonicalIdExtra(bundle, mediaId);
        if (!Feature.get().isMbsDownloadEnabled() || songList == null) {
            return bundle;
        }
        boolean supportsOfflineCaching = songList.supportsOfflineCaching(this.mContext);
        int i = 0;
        if (!supportsOfflineCaching) {
            z = false;
        } else {
            try {
                queryItemStateForSongList = this.mKeepOnManager.queryItemStateForSongList(songList);
                z = queryItemStateForSongList.getIsPinned();
            } catch (KeepOnException e) {
                z = false;
            } catch (UnsupportedOperationException e2) {
                z = false;
            }
            try {
                if (false) { throw (KeepOnException) null; }
                i = (int) (queryItemStateForSongList.getDownloadFraction() * 100.0f);
            } catch (KeepOnException e3) {
                Log.e(TAG, "Error querying for item state");
                bundle.putBoolean(MediaSessionConstants.EXTRA_DOWNLOADABLE, supportsOfflineCaching);
                bundle.putBoolean(MediaSessionConstants.EXTRA_USER_SELECTED_FOR_DOWNLOAD, z);
                bundle.putInt(MediaSessionConstants.EXTRA_PERCENT_DOWNLOADED, i);
                addExtras(bundle, mediaId, artUri);
                return bundle;
            } catch (UnsupportedOperationException e4) {
                supportsOfflineCaching = false;
                bundle.putBoolean(MediaSessionConstants.EXTRA_DOWNLOADABLE, supportsOfflineCaching);
                bundle.putBoolean(MediaSessionConstants.EXTRA_USER_SELECTED_FOR_DOWNLOAD, z);
                bundle.putInt(MediaSessionConstants.EXTRA_PERCENT_DOWNLOADED, i);
                addExtras(bundle, mediaId, artUri);
                return bundle;
            }
        }
        bundle.putBoolean(MediaSessionConstants.EXTRA_DOWNLOADABLE, supportsOfflineCaching);
        bundle.putBoolean(MediaSessionConstants.EXTRA_USER_SELECTED_FOR_DOWNLOAD, z);
        bundle.putInt(MediaSessionConstants.EXTRA_PERCENT_DOWNLOADED, i);
        addExtras(bundle, mediaId, artUri);
        return bundle;
    }

    private void addCanonicalIdExtra(Bundle bundle, MediaId mediaId) {
        String canonicalIdFromMediaId = new CanonicalIdConverter(this.mContext, this.mTagNormalizer).getCanonicalIdFromMediaId(mediaId);
        if (!TextUtils.isEmpty(canonicalIdFromMediaId)) {
            bundle.putString(MediaSessionConstants.EXTRA_CANONICAL_ID, canonicalIdFromMediaId);
        }
    }

    public static void addExtras(Bundle bundle, MediaId mediaId) {
        addExtras(bundle, mediaId, null);
    }

    public static void addExtras(Bundle bundle, MediaId mediaId, Uri artUri) {
        if (artUri == null) {
            artUri = MediaArtUtils.buildArtUri(mediaId.exportAsString());
        }
        bundle.putParcelable("com.google.android.music.mediasession.extra.EXTRA_ART_URI", artUri);
        bundle.putBoolean(MediaSessionConstants.EXTRA_CAN_SEED_RADIO, MediaIdUtil.isConvertibleToRadio(mediaId));
        bundle.putBoolean(MediaSessionConstants.EXTRA_CAN_SHUFFLE, MediaIdUtil.isShuffledPlaybackSupported(mediaId.getType()));
    }

    private static String getAndroidResourceUri(Resources resources, int resourceId) {
        String valueOf = String.valueOf("android.resource://");
        String valueOf2 = String.valueOf(resources.getResourceName(resourceId).replace(":", "/"));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private static void addMaxQueryParamToUri(Uri.Builder uri, int max) {
        uri.appendQueryParameter("limit", Integer.toString(max));
    }

    private String getArtistName(String name) {
        if (MusicUtils.isUnknown(name)) {
            return this.mContext.getResources().getString(R.string.unknown_artist_name);
        }
        return name;
    }

    ColumnIndexableCursor performSafeQuery(Uri uri, String[] projection, boolean includeExternal) {
        return MusicUtils.query(this.mContext, uri, projection, null, null, null, true, includeExternal);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Options {
        public final int artSize;
        public final boolean includeArt;
        public final boolean includeTracks;
        public final int max;

        public Options(boolean includeTracks, boolean includeArt, int max, final int artSize) {
            this.includeTracks = includeTracks;
            this.includeArt = includeArt;
            this.max = max;
            this.artSize = artSize;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<MediaBrowserCompat.MediaItem> combineSubscriptionResults(final List<MediaBrowserCompat.MediaItem> tracks, final List<MediaBrowserCompat.MediaItem> albums, final boolean provideClusterMapping) {
        int size = tracks == null ? 0 : tracks.size();
        int size2 = albums != null ? albums.size() : 0;
        String str = TAG;
        StringBuilder sb = new StringBuilder(76);
        sb.append("combineSubscriptionResults, numTracks = ");
        sb.append(size);
        sb.append(", numAlbums = ");
        sb.append(size2);
        Log.d(str, sb.toString());
        int i = size + size2;
        if (i == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(i + (provideClusterMapping ? 1 : 0));
        if (provideClusterMapping) {
            ArrayList arrayList2 = new ArrayList(2);
            createAndAddMediaClusterMappingInfo(arrayList2, "A", size2, createAndAddMediaClusterMappingInfo(arrayList2, "T", size, 1));
            arrayList.add(MediaBrowserSearchConverter.createClusterInfoMediaItem(arrayList2));
        }
        arrayList.addAll(tracks);
        arrayList.addAll(albums);
        return arrayList;
    }

    static int createAndAddMediaClusterMappingInfo(ArrayList<MediaClusterMappingInfo> list, final String title, final int num, final int start) {
        Preconditions.checkArgument(start >= 0);
        Preconditions.checkArgument(num >= 0);
        if (num == 0) {
            return start;
        }
        int i = num + start;
        list.add(MediaClusterMappingInfo.newBuilder().setStartIndex(start).setEndIndex(i).setTitle(title).build());
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class InternalMediaItem implements BatchedArtItem {
        private final ArtDescriptor mArtDescriptor;
        private final MediaDescriptionCompat.Builder mBuilder;
        private final int mFlag;
        private final int mMediaType;

        public InternalMediaItem(MediaDescriptionCompat.Builder builder, int flag, ArtDescriptor descriptor, final int mediaType) {
            if (builder == null) {
                throw new IllegalArgumentException("MediaDescription.Builder cannot be null");
            }
            this.mBuilder = builder;
            this.mFlag = flag;
            this.mArtDescriptor = descriptor;
            this.mMediaType = mediaType;
        }

        public MediaDescriptionCompat.Builder getMediaDescriptionBuilder() {
            return this.mBuilder;
        }

        @Override // com.google.android.music.art.BatchedArtItem
        public ArtDescriptor getArtDescriptor() {
            return this.mArtDescriptor;
        }

        @Override // com.google.android.music.art.BatchedArtItem
        public void onArtRequestComplete(ArtRequest artRequest) {
            getMediaDescriptionBuilder().setIconBitmap(artRequest.getResultBitmap());
        }

        public MediaBrowserCompat.MediaItem buildMediaItem() {
            MediaDescriptionCompat build = this.mBuilder.build();
            MediaItemExtras.addMediaType(build, this.mMediaType);
            return BrowserUtil.createMediaItem(build, this.mFlag);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaBrowserCompat.MediaItem createMediaItem(final MediaDescriptionCompat mediaDescription, final int mediaItemFlag) {
        MediaItemExtras.checkMediaType(mediaDescription);
        return new MediaBrowserCompat.MediaItem(mediaDescription, mediaItemFlag);
    }

    private InternalMediaItem createInternalTrackMediaItem(final ColumnIndexableCursor cursor, final int trackPosition, final String containerId, final String containerType, final boolean includeNestedArtistOrAlbumTracks) {
        long j = cursor.getLong("audio_id", -1L);
        String string = cursor.getString("title");
        String artistName = LabelUtils.getArtistName(this.mContext, cursor.getString("artist"));
        String albumName = cursor.isNull("album") ? null : LabelUtils.getAlbumName(this.mContext, cursor.getString("album"));
        String string2 = cursor.getString("Nid");
        long j2 = cursor.getLong("artist_id", -1L);
        long j3 = cursor.getLong("album_id", -1L);
        String string3 = cursor.getString("StoreAlbumId", (String) null);
        MediaId newTrackMediaId = MediaId.newTrackMediaId(j, trackPosition, string, containerId, containerType, string2);
        Bundle bundle = new Bundle();
        addExtras(bundle, newTrackMediaId);
        bundle.putBoolean("com.google.android.music.mediasession.extra.EXTRA_MEDIA_IS_EXPLICIT", isExplicitType(cursor, "TrackExplicitType"));
        String str = albumName;
        addArtistMediaIdToExtras(bundle, j2, cursor.getString("ArtistMetajamId"), includeNestedArtistOrAlbumTracks, artistName, 1);
        addAlbumMediaIdToExtras(bundle, j3, string3, includeNestedArtistOrAlbumTracks, str);
        return new InternalMediaItem(new MediaDescriptionCompat.Builder().setTitle(string).setSubtitle(artistName).setDescription(str).setMediaId(newTrackMediaId.exportAsString()).setExtras(bundle), 2, null, 1);
    }

    private static boolean isExplicitType(final ColumnIndexableCursor cursor, final String explicitTypeColumnName) {
        return cursor.getInt(explicitTypeColumnName, 0) == 1;
    }

    private static MediaId buildArtistMediaId(final long artistId, final String metajamId, final boolean includeTracks, final String name) {
        Uri uri;
        Uri uri2;
        if (includeTracks && MetajamIdUtils.isArtist(metajamId)) {
            Uri topSongsByArtistUri = ArtistContract.getTopSongsByArtistUri(metajamId);
            uri2 = ArtistContract.getAlbumsByNautilusArtistsUri(metajamId);
            uri = topSongsByArtistUri;
        } else if (includeTracks && artistId >= 0) {
            Uri audioByArtistUri = ArtistContract.getAudioByArtistUri(artistId, "name");
            uri2 = ArtistContract.getAlbumsByArtistsUri(artistId);
            uri = audioByArtistUri;
        } else {
            if (includeTracks) {
                String str = TAG;
                StringBuilder sb = new StringBuilder(String.valueOf(metajamId).length() + 82);
                sb.append("Cannot create artistTracksUri: Invalid metajamid ");
                sb.append(metajamId);
                sb.append(" or artistId ");
                sb.append(artistId);
                Log.w(str, sb.toString());
            }
            uri = null;
            uri2 = null;
        }
        return MediaId.newArtistMediaId(artistId, name, metajamId, uri, uri2);
    }

    private static void addArtistMediaIdToExtras(final Bundle extras, final long artistId, final String artistMetajamId, final boolean includeNestedArtistOrAlbumTracks, final String artistName, final int mediaType) {
        if (mediaType == 2 || mediaType == 1) {
            if (!TextUtils.isEmpty(artistMetajamId) || artistId >= 0) {
                extras.putString("com.google.android.music.mediasession.extra.EXTRA_MEDIA_ITEM_ARTIST_MEDIA_ID", buildArtistMediaId(artistId, artistMetajamId, includeNestedArtistOrAlbumTracks, artistName).exportAsString());
            }
        }
    }

    private static void addAlbumMediaIdToExtras(final Bundle extras, final long albumId, final String albumMetajamId, final boolean includeNestedArtistOrAlbumTracks, final String albumName) {
        Uri uri;
        if (!TextUtils.isEmpty(albumMetajamId) || albumId >= 0) {
            if (includeNestedArtistOrAlbumTracks) {
                uri = getAlbumTracksUri(albumId, albumMetajamId);
            } else {
                uri = null;
            }
            extras.putString("com.google.android.music.mediasession.extra.EXTRA_MEDIA_ITEM_ALBUM_MEDIA_ID", MediaId.newAlbumMediaId(albumId, albumMetajamId, albumName, uri).exportAsString());
        }
    }

    private static Uri getAlbumTracksUri(final long albumId, final String albumMetajamId) {
        if (albumId >= 0) {
            return AlbumContract.getAudioInAlbumUri(albumId);
        }
        if (MetajamIdUtils.isAlbum(albumMetajamId)) {
            return AlbumContract.getAudioInNautilusAlbumUri(albumMetajamId);
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder(String.valueOf(albumMetajamId).length() + 86);
        sb.append("Cannot construct tracksUri of album with, albumId = ");
        sb.append(albumId);
        sb.append(", metajamId = ");
        sb.append(albumMetajamId);
        Log.w(str, sb.toString());
        return null;
    }
}
