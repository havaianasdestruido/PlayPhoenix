package com.google.android.music.store;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.BaseColumns;
import android.support.v4.util.Pair;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.api.MusicContentApi;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.FetchRadioStationAnnotationResponseJson;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class MusicContent extends MusicContentApi {
    public static final Uri STREAM_URI = Uri.withAppendedPath(CONTENT_URI, "play");
    public static final Uri KEEP_ON_URI = Uri.withAppendedPath(CONTENT_URI, "KeepOn");
    public static final Uri KEEP_ON_WEAR_OPT_OUTS_URI = Uri.withAppendedPath(CONTENT_URI, "KeepOnWearOptOuts");
    public static final Uri SIDELOADED_WEAR_OPT_INS_URI = Uri.withAppendedPath(CONTENT_URI, "SideloadedWearOptIns");
    public static final Uri DOWNLOAD_QUEUE_URI = Uri.withAppendedPath(CONTENT_URI, "DownloadQueue");
    public static final Uri CLOUD_QUEUE_RECEIVER_REFRESH_URI = Uri.withAppendedPath(CONTENT_URI, "refreshcloudqueue");
    public static final String PARAM_FILTER_USER_AND_EXTERNAL_ALL = Integer.toString(0);
    public static final String PARAM_FILTER_USER_AND_EXTERNAL_LOCAL_AND_KEPT = Integer.toString(1);
    public static final String PARAM_FILTER_USER_AND_EXTERNAL_LOCAL_KEPT_AND_CACHED = Integer.toString(2);
    public static final String PARAM_FILTER_USER_ALL = Integer.toString(3);
    public static final String PARAM_FILTER_USER_LOCAL = Integer.toString(6);
    public static final String PARAM_FILTER_USER_LOCAL_AND_KEPT = Integer.toString(4);
    public static final String PARAM_FILTER_USER_LOCAL_KEPT_AND_CACHED = Integer.toString(5);
    private static final String[] COUNT_COLUMNS = {"_count"};

    /* loaded from: classes2.dex */
    public interface PlaylistMemberColumns extends BaseColumns {
    }

    /* loaded from: classes2.dex */
    public static class Queue implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "queue");
    }

    public static int getNautilusCount(Context context, Uri uri, String metajamColumnId, boolean shouldFilter) {
        ColumnIndexableCursor query = MusicUtils.query(context, uri, new String[]{metajamColumnId}, null, null, null, shouldFilter, true);
        if (query != null) {
            try {
                return query.getCount();
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return 0;
    }

    public static boolean existsContent(Context context, Uri uri, String[] projection, boolean shouldFilter, boolean shouldIncludeExternal) {
        ColumnIndexableCursor query = MusicUtils.query(context, uri.buildUpon().appendQueryParameter("limit", Integer.toString(1)).build(), projection, null, null, null, shouldFilter, shouldIncludeExternal);
        if (query == null) {
            return false;
        }
        try {
            return query.moveToFirst();
        } finally {
            query.close();
        }
    }

    public static void deleteAllRemoteContent(ContentResolver resolver) {
        resolver.delete(Uri.withAppendedPath(CONTENT_URI, "remote"), null, null);
    }

    public static void deletePersistentNautilusContentFromAlbum(Context context, long albumId) {
        context.getContentResolver().delete(AlbumContract.getAlbumsUri(albumId).buildUpon().appendQueryParameter("deleteMode", "NAUTILUS").build(), null, null);
    }

    public static Uri appendFilter(Context context, Uri uri, boolean shouldFilter, boolean includeExternal) {
        if (shouldFilter || !includeExternal) {
            return uri.buildUpon().appendQueryParameter("filter", Integer.toString(Filters.getMusicFilterIndex(context, shouldFilter, includeExternal))).build();
        }
        return uri;
    }

    public static Uri appendVoiceActionParameters(Uri uri, String focus) {
        Uri.Builder buildUpon = uri.buildUpon();
        if (!TextUtils.isEmpty(focus)) {
            buildUpon.appendQueryParameter("vaFocus", focus);
        }
        return buildUpon.appendQueryParameter("filter", PARAM_FILTER_USER_AND_EXTERNAL_ALL).build();
    }

    public static long[] addExternalSongsToStore(Context context, Uri uri, boolean addToLibrary) {
        if (uri == null) {
            Log.w("MusicContent", "Uri is empty.");
            return null;
        }
        Uri insert = context.getContentResolver().insert(uri.buildUpon().appendQueryParameter("addToLibrary", Boolean.toString(addToLibrary)).build(), new ContentValues());
        if (insert == null) {
            Log.w("MusicContent", "New Uri is null");
            return null;
        }
        String lastPathSegment = insert.getLastPathSegment();
        if (!TextUtils.isEmpty(lastPathSegment)) {
            String[] split = lastPathSegment.split(",\\s*");
            long[] jArr = new long[split.length];
            for (int i = 0; i < split.length; i++) {
                jArr[i] = Long.parseLong(split[i]);
            }
            return jArr;
        }
        String valueOf = String.valueOf(insert);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
        sb.append("Last path segment doesn't contain the localIds: ");
        sb.append(valueOf);
        Log.i("MusicContent", sb.toString());
        return new long[0];
    }

    public static Uri addLimitParam(Uri uri, int offset, int length) {
        Uri.Builder buildUpon = uri.buildUpon();
        StringBuilder sb = new StringBuilder(23);
        sb.append(offset);
        sb.append(",");
        sb.append(length);
        return buildUpon.appendQueryParameter("limit", sb.toString()).build();
    }

    public static Uri addNotifyParam(Uri uri) {
        return uri.buildUpon().appendQueryParameter("notify_on_delete", "false").build();
    }

    /* loaded from: classes2.dex */
    public static final class AutoPlaylists implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "auto_playlists");

        public static boolean isAutoPlaylistId(long id) {
            return id <= -1 && id >= -7;
        }

        public static long uriIdToAutoPlaylistId(long id) {
            if (id < 0) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Invalid uri id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
            }
            return -id;
        }

        private static long autoPlaylistIdToUriId(long id) {
            if (id >= 0) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Invalid auto-playlist id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
            }
            return -id;
        }

        public static Uri getAutoPlaylistUri(long autoPlaylistId) {
            return ContentUris.withAppendedId(CONTENT_URI, autoPlaylistIdToUriId(autoPlaylistId));
        }

        /* loaded from: classes2.dex */
        public static final class Members implements PlaylistMemberColumns {
            public static Uri getAutoPlaylistItemsUri(long playlistId, String sortParam) {
                Uri.Builder buildUpon = Uri.withAppendedPath(AutoPlaylists.getAutoPlaylistUri(playlistId), "members").buildUpon();
                if (!TextUtils.isEmpty(sortParam)) {
                    buildUpon.appendQueryParameter("order", sortParam);
                }
                return buildUpon.build();
            }

            public static Uri getAutoPlaylistItemUri(long playlistId, String storeSongId) {
                if (TextUtils.isEmpty(storeSongId)) {
                    throw new IllegalArgumentException("Missing song store id");
                }
                Uri.Builder buildUpon = getAutoPlaylistItemsUri(playlistId, null).buildUpon();
                buildUpon.appendQueryParameter("storeSongId", storeSongId);
                return buildUpon.build();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class Playlists implements BaseColumns {
        public static final Uri CONTENT_URI;
        public static final Uri RECENTS_URI;

        static {
            Uri withAppendedPath = Uri.withAppendedPath(MusicContent.CONTENT_URI, "playlists");
            CONTENT_URI = withAppendedPath;
            RECENTS_URI = withAppendedPath.buildUpon().appendEncodedPath("recent").build();
        }

        public static Uri getPlaylistUri(long playlistId) {
            if (playlistId < 1) {
                StringBuilder sb = new StringBuilder(40);
                sb.append("Invalid playlist id:");
                sb.append(playlistId);
                throw new IllegalArgumentException(sb.toString());
            }
            return ContentUris.withAppendedId(CONTENT_URI, playlistId);
        }

        public static Uri getPlaylistUri(String name) {
            if (name == null || name.length() == 0) {
                throw new IllegalArgumentException("Empty playlist name");
            }
            return CONTENT_URI.buildUpon().appendQueryParameter("name", name).build();
        }

        public static Uri getPlaylistUriByRemoteSourceId(String sourceId) {
            if (TextUtils.isEmpty(sourceId)) {
                String valueOf = String.valueOf(sourceId);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid playlist source id:".concat(valueOf) : new String("Invalid playlist source id:"));
            }
            return CONTENT_URI.buildUpon().appendQueryParameter("sourceId", sourceId).build();
        }

        public static Uri getPlaylistUriByShareToken(String shareToken) {
            if (TextUtils.isEmpty(shareToken)) {
                String valueOf = String.valueOf(shareToken);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid playlist shareToken:".concat(valueOf) : new String("Invalid playlist shareToken:"));
            }
            return CONTENT_URI.buildUpon().appendQueryParameter("shareToken", shareToken).build();
        }

        public static Uri getSuggestedMixesUri() {
            return Uri.withAppendedPath(CONTENT_URI, "suggested");
        }

        public static Uri getPlaylistsUri(boolean excludeFollowed) {
            return CONTENT_URI.buildUpon().appendQueryParameter("excludeFollowed", Boolean.toString(excludeFollowed)).build();
        }

        public static Uri getRecentPlaylistUri(int i, boolean excludeFollowed) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath("recent");
            if (i > 0) {
                appendPath.appendQueryParameter("limit", Integer.toString(i));
            } else if (i != -1) {
                StringBuilder sb = new StringBuilder(25);
                sb.append("Invalid limit:");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
            appendPath.appendQueryParameter("excludeFollowed", Boolean.toString(excludeFollowed));
            return appendPath.build();
        }

        public static Uri createPlaylist(ContentResolver resolver, String name, String description, int shareState) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("playlist_name", name);
            contentValues.put("playlist_description", description);
            return resolver.insert(CONTENT_URI.buildUpon().appendQueryParameter("sharedstate", Integer.toString(shareState)).build(), contentValues);
        }

        public static int updatePlaylist(ContentResolver resolver, long playlistId, String name, String description, int shareState) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("playlist_name", name);
            contentValues.put("playlist_description", description);
            return resolver.update(getPlaylistUri(playlistId).buildUpon().appendQueryParameter("sharedstate", Integer.toString(shareState)).build(), contentValues, description, null);
        }

        public static Uri followSharedPlaylist(ContentResolver resolver, String name, String description, String ownerName, String shareToken, String artUrl) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("playlist_name", name);
            contentValues.put("playlist_description", description);
            contentValues.put("playlist_owner_name", ownerName);
            contentValues.put("playlist_share_token", shareToken);
            contentValues.put("playlist_art_url", artUrl);
            contentValues.put("playlist_type", (Integer) 71);
            return resolver.insert(CONTENT_URI, contentValues);
        }

        public static int appendItemToPlayList(ContentResolver resolver, long playlistId, long musicId, int dupeAction) {
            if (dupeAction == 0) {
                if (hasDuplicateItem(resolver, playlistId, new long[]{musicId}, dupeAction)) {
                    return Integer.MAX_VALUE;
                }
                dupeAction = 1;
            }
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("audio_id", Long.valueOf(musicId));
            Uri.Builder buildUpon = Members.getPlaylistItemsUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            Uri insert = resolver.insert(buildUpon.build(), contentValues);
            if (insert == null) {
                return RecyclerView.UNDEFINED_DURATION;
            }
            return Long.parseLong(insert.getPathSegments().get(3)) == 0 ? 0 : 1;
        }

        public static int appendItemsToPlayList(ContentResolver resolver, long playlistId, long[] musicIds, int dupeAction) {
            if (musicIds.length == 0) {
                return 0;
            }
            if (dupeAction == 0) {
                if (hasDuplicateItem(resolver, playlistId, musicIds, dupeAction)) {
                    return Integer.MAX_VALUE;
                }
                dupeAction = 1;
            }
            Uri.Builder buildUpon = Members.getPlaylistItemsUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            Uri build = buildUpon.build();
            ContentValues contentValues = new ContentValues(1);
            int i = 0;
            for (long j : musicIds) {
                contentValues.put("audio_id", Long.valueOf(j));
                Uri insert = resolver.insert(build, contentValues);
                if (insert == null) {
                    return i > 0 ? i : RecyclerView.UNDEFINED_DURATION;
                }
                if (Long.parseLong(insert.getPathSegments().get(3)) != 0) {
                    i++;
                }
            }
            return i;
        }

        private static boolean hasDuplicateItem(ContentResolver resolver, long playlistId, long[] musicIds, int dupeAction) {
            Uri.Builder buildUpon = Members.getPlaylistItemsUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            Uri build = buildUpon.build();
            ContentValues contentValues = new ContentValues(1);
            for (long j : musicIds) {
                contentValues.put("audio_id", Long.valueOf(j));
                Uri insert = resolver.insert(build, contentValues);
                if (insert != null && Long.parseLong(insert.getPathSegments().get(3)) == 2147483647L) {
                    return true;
                }
            }
            return false;
        }

        public static int appendAlbumToPlayList(ContentResolver resolver, long playlistId, long albumId, int dupeAction) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("album_id", Long.valueOf(albumId));
            Uri.Builder buildUpon = getPlaylistUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("action", "album");
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            return resolver.update(buildUpon.build(), contentValues, null, null);
        }

        public static int appendArtistToPlayList(ContentResolver resolver, long playlistId, long artistId, int dupeAction) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("AlbumArtistId", Long.valueOf(artistId));
            Uri.Builder buildUpon = getPlaylistUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("action", "artist");
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            return resolver.update(buildUpon.build(), contentValues, null, null);
        }

        public static int appendGenreToPlayList(ContentResolver resolver, long playlistId, long genreId, int dupeAction) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("GenreId", Long.valueOf(genreId));
            Uri.Builder buildUpon = getPlaylistUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("action", "genre");
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            return resolver.update(buildUpon.build(), contentValues, null, null);
        }

        public static int appendPlaylistToPlayList(ContentResolver resolver, long playlistId, long sourcePlaylistId, int dupeAction) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("playlist_id", Long.valueOf(sourcePlaylistId));
            Uri.Builder buildUpon = getPlaylistUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("action", "playlist");
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            return resolver.update(buildUpon.build(), contentValues, null, null);
        }

        public static int appendPlayQueueToPlayList(ContentResolver resolver, long playlistId, int dupeAction) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("playlist_id", Long.valueOf(playlistId));
            Uri.Builder buildUpon = getPlaylistUri(playlistId).buildUpon();
            buildUpon.appendQueryParameter("action", "playqueue");
            buildUpon.appendQueryParameter("dupeAction", String.valueOf(dupeAction));
            return resolver.update(buildUpon.build(), contentValues, null, null);
        }

        public static void movePlaylistItem(ContentResolver resolver, long playlistId, long itemToMove, long desiredPreviousItem) {
            ContentValues contentValues = new ContentValues(1);
            Uri.Builder buildUpon = Members.getPlaylistItemUri(playlistId, itemToMove).buildUpon();
            buildUpon.appendQueryParameter("moveBefore", String.valueOf(desiredPreviousItem));
            resolver.update(buildUpon.build(), contentValues, null, null);
        }

        public static boolean isSharedPlaylist(int type) {
            return type == 71 || type == 70 || type == 51;
        }

        /* loaded from: classes2.dex */
        public static final class Members implements PlaylistMemberColumns {
            public static Uri getPlaylistItemsUri(long playlistId) {
                return Uri.withAppendedPath(Playlists.getPlaylistUri(playlistId), "members");
            }

            public static Uri getPlaylistItemsLongTermCacheUri(long playlistId) {
                return getPlaylistItemsUri(playlistId).buildUpon().appendQueryParameter("longTermCacheCopy", TrackJson.MEDIA_TYPE_TRACK).build();
            }

            public static Uri getPlaylistItemUri(long playlistId, long itemId) {
                return ContentUris.withAppendedId(getPlaylistItemsUri(playlistId), itemId);
            }

            public static boolean playlistHasItems(Context context, long playlistId, boolean shouldFilter) {
                return MusicContent.existsContent(context, getPlaylistItemsUri(playlistId), new String[]{"_id"}, shouldFilter, true);
            }
        }

        public static PlayList queryPlaylistByShareToken(final Context context, final String shareToken) {
            ColumnIndexableCursor columnIndexableCursor;
            try {
                columnIndexableCursor = MusicUtils.query(context, getPlaylistUriByShareToken(shareToken), new String[]{"playlist_id", "playlist_type"}, null, null, null);
                if (columnIndexableCursor != null) {
                    try {
                        if (columnIndexableCursor.moveToFirst()) {
                            PlayList playList = new PlayList();
                            playList.setShareToken(shareToken);
                            playList.setId(columnIndexableCursor.getLong(0));
                            playList.setType(columnIndexableCursor.getInt(1));
                            IOUtils.safeClose(columnIndexableCursor);
                            return playList;
                        }
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.safeClose(columnIndexableCursor);
                        throw th;
                    }
                }
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
                columnIndexableCursor = null;
            }
            return null;
        }

        public static Uri getPlaylistTracksUri(final long playlistId, final String shareToken, final int type) {
            if (type != 0) {
                if (type == 51 || type == 70 || type == 71) {
                    return SharedWithMePlaylist.Members.getUri(shareToken);
                }
                StringBuilder sb = new StringBuilder(34);
                sb.append("Invalid playlistType = ");
                sb.append(type);
                Log.w("MusicContent", sb.toString());
                return null;
            }
            return Members.getPlaylistItemsUri(playlistId);
        }
    }

    /* loaded from: classes2.dex */
    public static final class TopCharts implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "topcharts");

        public static Uri getTopChartUri(String type, String genreId) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath(type);
            if (!TextUtils.isEmpty(genreId)) {
                appendPath.appendQueryParameter("genreid", genreId);
            }
            return appendPath.build();
        }
    }

    /* loaded from: classes2.dex */
    public static final class Search implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "search");
        public static final Uri SUGGEST_DATA_ALBUM_ARTIST = Uri.withAppendedPath(MusicContent.CONTENT_URI, "albumartist");
        public static final Uri SUGGEST_DATA_ARTIST = Uri.withAppendedPath(MusicContent.CONTENT_URI, "artist");
        public static final Uri SUGGEST_DATA_ALBUM = Uri.withAppendedPath(MusicContent.CONTENT_URI, "album");
        public static final Uri SUGGEST_DATA_PLAYLIST = Uri.withAppendedPath(MusicContent.CONTENT_URI, "playlist");
        public static final Uri SUGGEST_DATA_TRACK = Uri.withAppendedPath(MusicContent.CONTENT_URI, "track");
        public static final String[] PROJECTION_CLUSTERED_SEARCH = {"_id", "searchType", "searchName", "artworkUrl", "Nid", "StoreAlbumId", "ArtistMetajamId", "Description", PublicContentProviderConstants.Account.NAME_COLUMN, "OwnerName", "OwnerProfilePhotoUrl", "ShareToken", "ListType", "genreArtUris", "genreServerId", "name", "parentGenreId", "subgenreCount", "AlbumId", "SongId", "Album", "Artist", "AlbumArtist", "hasRemote", "radio_name", "radio_seed_source_id", "radio_seed_source_type", "series_id", "series_title", "radio_content_category"};

        public static Uri getClusteredSearchUri(String query, int timeoutMs) {
            return CONTENT_URI.buildUpon().appendPath("clustered").appendPath(query).appendQueryParameter("timeout", String.valueOf(timeoutMs)).build();
        }
    }

    /* loaded from: classes2.dex */
    public static final class SideloadedWearOptIns {
        public static final Uri CONTENT_URI = MusicContent.SIDELOADED_WEAR_OPT_INS_URI;
        private static final Uri LIST_ID_URI = Uri.withAppendedPath(MusicContent.SIDELOADED_WEAR_OPT_INS_URI, "playlists");
        private static final Uri ALBUM_ID_URI = Uri.withAppendedPath(MusicContent.SIDELOADED_WEAR_OPT_INS_URI, "album");

        public static Uri getSideloadedWearOptInsAlbumId(long albumId) {
            return ALBUM_ID_URI.buildUpon().appendPath(String.valueOf(albumId)).build();
        }

        public static Uri getSideloadedWearOptInsListId(long listId) {
            return LIST_ID_URI.buildUpon().appendPath(String.valueOf(listId)).build();
        }

        public static Uri getSideloadedWearOptInsNodeIdAlbumId(String nodeId, long albumId) {
            return ALBUM_ID_URI.buildUpon().appendPath(String.valueOf(albumId)).appendPath("nodeid").appendPath(nodeId).build();
        }

        public static Uri getSideloadedWearOptInsListIdNodeId(String nodeId, long listId) {
            return LIST_ID_URI.buildUpon().appendPath(String.valueOf(listId)).appendPath("nodeid").appendPath(nodeId).build();
        }
    }

    /* loaded from: classes2.dex */
    public static final class Recent implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "Recent");

        public static Uri getRecentUri(int maxRecents) {
            return CONTENT_URI.buildUpon().appendQueryParameter("maxRecents", String.valueOf(maxRecents)).build();
        }
    }

    /* loaded from: classes2.dex */
    public static final class SuggestedSeeds implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "seeds");

        public static Uri getSeedUri(long seedListId) {
            return ContentUris.withAppendedId(CONTENT_URI, seedListId);
        }
    }

    /* loaded from: classes2.dex */
    public static final class Explore implements BaseColumns {
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "explore");

        public static Uri getExploreNewReleasesUri(long id, String genreId) {
            Uri.Builder appendId = ContentUris.appendId(CONTENT_URI.buildUpon().appendPath("newreleases"), id);
            if (!TextUtils.isEmpty(genreId)) {
                appendId.appendQueryParameter("genreid", genreId);
            }
            return appendId.build();
        }

        public static Uri getRecommendedNewReleasesUri() {
            return CONTENT_URI.buildUpon().appendPath("recommended_newreleases").build();
        }
    }

    /* loaded from: classes2.dex */
    public static final class RadioStations {
        public static final Uri CONTENT_URI;
        public static final Uri RECENTS_URI;

        static {
            Uri withAppendedPath = Uri.withAppendedPath(MusicContent.CONTENT_URI, "radio_stations");
            CONTENT_URI = withAppendedPath;
            RECENTS_URI = withAppendedPath.buildUpon().appendEncodedPath("recent").build();
        }

        public static int getRadioContentTypeFromServerContentType(int serverVal) {
            if (serverVal != 1) {
                return serverVal != 2 ? 0 : 2;
            }
            return 1;
        }

        /* loaded from: classes2.dex */
        public enum ContainerPageClusterType {
            ARTIST(FetchRadioStationAnnotationResponseJson.RelatedGroup.GroupType.ARTIST.getRemoteValue()),
            STATION(FetchRadioStationAnnotationResponseJson.RelatedGroup.GroupType.STATION.getRemoteValue());
            
            private final int mValue;

            ContainerPageClusterType(int value) {
                this.mValue = value;
            }

            public int getValue() {
                return this.mValue;
            }

            public static ContainerPageClusterType fromRemoteValue(int value) {
                ContainerPageClusterType[] values;
                for (ContainerPageClusterType containerPageClusterType : values()) {
                    if (value == containerPageClusterType.getValue()) {
                        return containerPageClusterType;
                    }
                }
                return null;
            }
        }

        public static final Uri getInLibraryRadioStationUri() {
            Uri.Builder buildUpon = CONTENT_URI.buildUpon();
            buildUpon.appendQueryParameter("radio_is_in_library", Integer.toString(1));
            return buildUpon.build();
        }

        public static Uri getRadioStationUri(long radioStationId) {
            return ContentUris.withAppendedId(CONTENT_URI, radioStationId);
        }

        public static Uri getRadioStationUri(String seedId, int seedType) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath("seed");
            if (TextUtils.isEmpty(seedId)) {
                String valueOf = String.valueOf(seedId);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "No valid seed id: ".concat(valueOf) : new String("No valid seed id: "));
            } else if (seedType <= 0) {
                StringBuilder sb = new StringBuilder(31);
                sb.append("No valid seed type: ");
                sb.append(seedType);
                throw new IllegalArgumentException(sb.toString());
            } else {
                appendPath.appendQueryParameter("seedId", seedId);
                appendPath.appendQueryParameter("seedType", Integer.toString(seedType));
                return appendPath.build();
            }
        }

        public static Uri getRecentRadioStationUri(int i) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath("recent");
            if (i > 0) {
                appendPath.appendQueryParameter("limit", Integer.toString(i));
            } else if (i != -1) {
                StringBuilder sb = new StringBuilder(25);
                sb.append("Invalid limit:");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
            return appendPath.build();
        }

        public static long createLocalRadioStation(Context context, String name, String seedId, int seedType, String urls, String byline, String contentCategory) {
            Preconditions.checkState(!TextUtils.isEmpty(name));
            Preconditions.checkState(!TextUtils.isEmpty(seedId));
            Preconditions.checkArgument(seedType >= 0);
            long radioIdIfAvailable = getRadioIdIfAvailable(context, seedId, seedType);
            if (radioIdIfAvailable == -1) {
                ContentValues contentValues = new ContentValues(1);
                contentValues.put("radio_name", name);
                contentValues.put("radio_seed_source_id", seedId);
                contentValues.put("radio_seed_source_type", Integer.valueOf(seedType));
                contentValues.put("radio_art", urls);
                contentValues.put("radio_byline_text", byline);
                contentValues.put("radio_content_category", contentCategory);
                Uri insert = context.getContentResolver().insert(CONTENT_URI, contentValues);
                if (insert != null) {
                    return Long.parseLong(insert.getLastPathSegment());
                }
                return radioIdIfAvailable;
            }
            return radioIdIfAvailable;
        }

        public static boolean addRadioToLibrary(ContentResolver resolver, long radioStationId) {
            return addOrRemoveRadioToLibrary(resolver, radioStationId, true);
        }

        public static boolean removeRadioFromLibrary(ContentResolver resolver, long radioStationId) {
            return addOrRemoveRadioToLibrary(resolver, radioStationId, false);
        }

        private static boolean addOrRemoveRadioToLibrary(ContentResolver resolver, long radioStationId, boolean inLibrary) {
            Preconditions.checkArgument(radioStationId >= 0, "local radio Id cannot be negative");
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("radio_is_in_library", Integer.valueOf(inLibrary ? 1 : 0));
            return resolver.update(getRadioStationUri(radioStationId), contentValues, null, null) == 1;
        }

        public static boolean isRadioInLibrary(int value) {
            return value == 1;
        }

        public static boolean isRadioDownloaded(Context context, String seedId, int seedType) {
            Uri radioStationUri = getRadioStationUri(seedId, seedType);
            boolean z = false;
            ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.appendFilter(context, radioStationUri, true, false), new String[]{"_id"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        z = true;
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
            return z;
        }

        public static boolean isRadioInLibrary(Context context, String seedId, int seedType) {
            Uri radioStationUri = getRadioStationUri(seedId, seedType);
            int i = 0;
            ColumnIndexableCursor query = MusicUtils.query(context, radioStationUri, new String[]{"radio_is_in_library"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        i = query.getInt(0);
                    }
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            return isRadioInLibrary(i);
        }

        public static long getRadioIdIfAvailable(Context context, String seedId, int seedType) {
            long j;
            ColumnIndexableCursor query = MusicUtils.query(context, getRadioStationUri(seedId, seedType), new String[]{"_id"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        j = query.getLong(0);
                        return j;
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
            j = -1;
            return j;
        }

        public static MixDescriptor.Type getMixDescriptorSeedType(int radioSeedType) {
            switch (radioSeedType) {
                case 1:
                case 2:
                    return MixDescriptor.Type.TRACK_SEED;
                case 3:
                    return MixDescriptor.Type.ALBUM_SEED;
                case 4:
                    return MixDescriptor.Type.ARTIST_SEED;
                case 5:
                    return MixDescriptor.Type.GENRE_SEED;
                case 6:
                    return MixDescriptor.Type.LUCKY_RADIO;
                case 7:
                    return MixDescriptor.Type.ARTIST_SHUFFLE_SEED;
                case 8:
                    return MixDescriptor.Type.PLAYLIST_SEED;
                case 9:
                    return MixDescriptor.Type.CURATED_SEED;
                default:
                    StringBuilder sb = new StringBuilder(32);
                    sb.append("Bad radio seed type: ");
                    sb.append(radioSeedType);
                    throw new IllegalArgumentException(sb.toString());
            }
        }

        public static Uri getRadioStationAnnotationUri(String seedId, MixDescriptor.Type seedType) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath("radio_annotation");
            if (TextUtils.isEmpty(seedId)) {
                String valueOf = String.valueOf(seedId);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "No valid seed id: ".concat(valueOf) : new String("No valid seed id: "));
            }
            appendPath.appendQueryParameter("seedId", seedId);
            appendPath.appendQueryParameter("seedType", seedType.name());
            return appendPath.build();
        }

        public static Uri getRadioStationAnnotationClustersUri(String seedId, MixDescriptor.Type seedType) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath("radio_annotation");
            appendPath.appendPath("clusters");
            if (TextUtils.isEmpty(seedId)) {
                String valueOf = String.valueOf(seedId);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "No valid seed id: ".concat(valueOf) : new String("No valid seed id: "));
            }
            appendPath.appendQueryParameter("seedId", seedId);
            appendPath.appendQueryParameter("seedType", seedType.name());
            return appendPath.build();
        }

        public static Uri getArtistClusterUri(String seedId, MixDescriptor.Type seedType, int clusterIndex, int clusterSize) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath("artist_cluster");
            if (TextUtils.isEmpty(seedId)) {
                String valueOf = String.valueOf(seedId);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "No valid seed id: ".concat(valueOf) : new String("No valid seed id: "));
            }
            appendPath.appendQueryParameter("seedId", seedId);
            appendPath.appendQueryParameter("seedType", seedType.name());
            appendPath.appendQueryParameter("index", String.valueOf(clusterIndex));
            appendPath.appendQueryParameter("size", String.valueOf(clusterSize));
            return appendPath.build();
        }

        public static Uri getStationClusterUri(String seedId, MixDescriptor.Type seedType, int clusterIndex, int clusterSize) {
            Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath("station_cluster");
            if (TextUtils.isEmpty(seedId)) {
                String valueOf = String.valueOf(seedId);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "No valid seed id: ".concat(valueOf) : new String("No valid seed id: "));
            }
            appendPath.appendQueryParameter("seedId", seedId);
            appendPath.appendQueryParameter("seedType", seedType.name());
            appendPath.appendQueryParameter("index", String.valueOf(clusterIndex));
            appendPath.appendQueryParameter("size", String.valueOf(clusterSize));
            return appendPath.build();
        }

        public static Pair<String, Integer> getRadioPageSeed(Context context, long localRadioId) {
            ColumnIndexableCursor columnIndexableCursor;
            String string;
            int i;
            Preconditions.checkArgument(localRadioId >= 0, "local radio id cannot be negative");
            String[] strArr = {"radio_seed_source_id", "radio_seed_source_type"};
            String[] _unusedCols = {"Nid"};
            try {
                columnIndexableCursor = MusicUtils.query(context, getRadioStationUri(localRadioId), strArr, null, null, null);
                if (columnIndexableCursor != null) {
                    try {
                        if (columnIndexableCursor.moveToFirst()) {
                            string = columnIndexableCursor.isNull(0) ? null : columnIndexableCursor.getString(0);
                            i = columnIndexableCursor.isNull(1) ? -1 : columnIndexableCursor.getInt(1);
                            if (!TextUtils.isEmpty(string) && i != -1) {
                                if (!TextUtils.isEmpty(string) || i <= 0) {
                                    IOUtils.safeClose(columnIndexableCursor);
                                    return null;
                                }
                                Pair<String, Integer> pair = new Pair<>(string, Integer.valueOf(i));
                                IOUtils.safeClose(columnIndexableCursor);
                                return pair;
                            }
                            StringBuilder sb = new StringBuilder(58);
                            sb.append("Error getting radio page seed for id: ");
                            sb.append(localRadioId);
                            Log.e("MusicContent", sb.toString());
                            IOUtils.safeClose(columnIndexableCursor);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.safeClose(columnIndexableCursor);
                        throw th;
                    }
                }
                string = null;
                i = -1;
                if (!TextUtils.isEmpty(string)) {
                    if (TextUtils.isEmpty(string)) {
                    }
                    IOUtils.safeClose(columnIndexableCursor);
                    return null;
                }
                StringBuilder sb2 = new StringBuilder(58);
                sb2.append("Error getting radio page seed for id: ");
                sb2.append(localRadioId);
                Log.e("MusicContent", sb2.toString());
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
                columnIndexableCursor = null;
            }
            return null;
        }

        public static String getTrackMetajamIdFromLockerId(Context context, String trackLockerId) {
            MusicUtils.assertNotMainThread();
            ColumnIndexableCursor columnIndexableCursor = null;
            try {
                ColumnIndexableCursor query = MusicUtils.query(context, AudioContract.CONTENT_URI, new String[]{"Nid"}, "SourceId=?", new String[]{trackLockerId}, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst() && !query.isNull(0)) {
                            String string = query.getString(0);
                            IOUtils.safeClose(query);
                            return string;
                        }
                    } catch (Throwable th) {
                        th = th;
                        columnIndexableCursor = query;
                        IOUtils.safeClose(columnIndexableCursor);
                        throw th;
                    }
                }
                IOUtils.safeClose(query);
                return null;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
            }
            return null;
        }

        public static boolean isLockerTrackStation(MixDescriptor.Type type, String id) {
            return type == MixDescriptor.Type.TRACK_SEED && !MetajamIdUtils.isTrack(id);
        }

        public static final MixDescriptor.Type getTypeFromMetajamId(String metajamId) {
            if (TextUtils.isEmpty(metajamId)) {
                Log.e("MusicContent", "empty metajam id");
                return null;
            } else if (MetajamIdUtils.isTrack(metajamId)) {
                return MixDescriptor.Type.TRACK_SEED;
            } else {
                if (MetajamIdUtils.isAlbum(metajamId)) {
                    return MixDescriptor.Type.ALBUM_SEED;
                }
                if (MetajamIdUtils.isArtist(metajamId)) {
                    return MixDescriptor.Type.ARTIST_SEED;
                }
                if (MetajamIdUtils.isCuratedStation(metajamId)) {
                    return MixDescriptor.Type.CURATED_SEED;
                }
                String valueOf = String.valueOf(metajamId);
                Log.e("MusicContent", valueOf.length() != 0 ? "unknown metjam id type: ".concat(valueOf) : new String("unknown metjam id type: "));
                return null;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class SharedWithMePlaylist implements BaseColumns {
        public static String CREATION_TIMESTAMP = "creationTimestamp";
        public static String LAST_MODIFIED_TIMESTAMP = "lastModifiedTimestamp";
        public static String NAME = "name";
        public static String SHARE_TOKEN = "shareToken";
        public static String OWNER_NAME = "ownerName";
        public static String DESCRIPTION = "description";
        public static String ART_URL = "artUrl";
        public static String OWNER_PROFILE_PHOTO_URL = "ownerProfilePhotoUrl";
        public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "shared_with_me_playlist");

        public static Uri getUri(String shareToken) {
            return Uri.withAppendedPath(CONTENT_URI, shareToken);
        }

        /* loaded from: classes2.dex */
        public static final class Members implements PlaylistMemberColumns {
            public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "shared_with_me_playlist/members");

            public static Uri getUri(String shareToken) {
                return Uri.withAppendedPath(CONTENT_URI, shareToken);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class MusicUserContentArt {
        private static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "music_user_content");

        public static Uri getPromoteNautilusArtUri() {
            return CONTENT_URI;
        }
    }

    /* loaded from: classes2.dex */
    public static final class DistilledContext {
        public static Uri getDistilledContextUri() {
            return Uri.withAppendedPath(MusicContent.CONTENT_URI, "distilledcontext");
        }
    }
}
