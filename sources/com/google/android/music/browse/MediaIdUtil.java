package com.google.android.music.browse;

import android.content.Context;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.AllSongsList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.NautilusRadioStationSongList;
import com.google.android.music.medialist.NautilusSingleSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.PodcastPodlistEpisodeList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.RadioStationSongList;
import com.google.android.music.medialist.RecentlyAddedSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.medialist.StoreSongList;
import com.google.android.music.medialist.ThumbsUpSongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.LabelUtils;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes.dex */
public final class MediaIdUtil {
    private static final ImmutableMap<Integer, MixDescriptor.Type> MEDIA_TYPE_MIX_TYPE_MAP = ImmutableMap.<Integer, MixDescriptor.Type>builder().put(9, MixDescriptor.Type.ARTIST_SEED).put(3, MixDescriptor.Type.ALBUM_SEED).put(4, MixDescriptor.Type.ALBUM_SEED).put(10, MixDescriptor.Type.TRACK_SEED).put(0, MixDescriptor.Type.PLAYLIST_SEED).put(15, MixDescriptor.Type.PLAYLIST_SEED).put(2, MixDescriptor.Type.PLAYLIST_SEED).build();
    private static final ImmutableSet<Integer> MEDIA_TYPES_SHUFFLE = ImmutableSet.of(3, 9, 1, 4, 0, 2, new Integer[]{15});
    static final ImmutableMap<ContainerDescriptor.Type, Integer> CONTAINER_TYPE_MEDIA_ID_TYPE_MAP = ImmutableMap.<ContainerDescriptor.Type, Integer>builder().put(ContainerDescriptor.Type.PLAYLIST, 0).put(ContainerDescriptor.Type.THUMBS_UP_PLAYLIST, 1).put(ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST, 1).put(ContainerDescriptor.Type.STORE_PLAYLIST, 0).put(ContainerDescriptor.Type.CACHED_MUSIC_PLAYLIST, 0).put(ContainerDescriptor.Type.KEPT_AND_CACHED_MUSIC_PLAYLIST, 0).put(ContainerDescriptor.Type.ALL_SIDELOADED, 1).put(ContainerDescriptor.Type.SHARED_WITH_ME_PLAYLIST, 15).put(ContainerDescriptor.Type.ALBUM, 3).put(ContainerDescriptor.Type.NAUTILUS_ALBUM, 4).put(ContainerDescriptor.Type.ARTIST, 9).put(ContainerDescriptor.Type.NAUTILUS_ARTIST, 9).put(ContainerDescriptor.Type.RADIO, 5).put(ContainerDescriptor.Type.LUCKY_RADIO, 6).put(ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY, 1).put(ContainerDescriptor.Type.ALL_SONGS_IN_A_GENRE, 1).put(ContainerDescriptor.Type.ARTIST_SHUFFLE, 5).put(ContainerDescriptor.Type.TOP_SONGS_ARTIST, 1).put(ContainerDescriptor.Type.TOP_SONGS_GENRE, 1).put(ContainerDescriptor.Type.TOP_SONGS_IN_ALL_ACCESS, 1).put(ContainerDescriptor.Type.SEARCH_RESULTS, -1).put(ContainerDescriptor.Type.SINGLE_SONG, 10).put(ContainerDescriptor.Type.NAUTILUS_SINGLE_SONG, 10).put(ContainerDescriptor.Type.WS_INSTANT_MIX, 6).put(ContainerDescriptor.Type.PODCAST_SERIES, 11).put(ContainerDescriptor.Type.SOUND_SEARCH_RESULT, -1).put(ContainerDescriptor.Type.SINGLE_PODCAST_EPISODE, 11).put(ContainerDescriptor.Type.PODCAST_PODLIST, 12).put(ContainerDescriptor.Type.UNKNOWN, -1).build();

    /* loaded from: classes.dex */
    public static abstract class RecentMediaItem {
        public abstract String artUri();

        public abstract Document document();

        public abstract MediaId mediaId();

        public abstract int mediaType();

        public abstract String name();

        public abstract String subtitle();

        public static RecentMediaItem create(MediaId mediaId, Document document, String name, String subtitle, String artUri, final int mediaType) {
            return new AutoValue_MediaIdUtil_RecentMediaItem(mediaId, document, name, subtitle, artUri, mediaType);
        }
    }

    public static SongList getSongList(Context context, MediaId mediaId, String title, String subtitle) {
        AlbumSongList albumSongList = null;
        if (mediaId == null) {
            return null;
        }
        switch (mediaId.getType()) {
            case 0:
                return new PlaylistSongList(mediaId.getLocalId(), mediaId.getName(), Integer.parseInt(mediaId.getExtId()), null, null, null, null, null, false);
            case 1:
                try {
                    return AutoPlaylistSongList.getAutoPlaylist(mediaId.getLocalId(), false, MusicPreferences.getMusicPreferences(context, mediaId));
                } finally {
                    MusicPreferences.releaseMusicPreferences(mediaId);
                }
            case 2:
                return new SharedWithMeSongList(mediaId.getLocalId(), mediaId.getExtId(), mediaId.getName(), null, null, mediaId.getExtData(), null);
            case 3:
                return new AlbumSongList(mediaId.getLocalId(), title, subtitle, false);
            case 4:
                return new NautilusAlbumSongList(mediaId.getMetajamId(), null, title, subtitle, null, null, null);
            case 5:
                if (mediaId.getLocalId() == -1) {
                    return new NautilusRadioStationSongList(mediaId.getExtId(), Integer.parseInt(mediaId.getExtData()), mediaId.getName(), null, null, null, null);
                }
                return new RadioStationSongList(mediaId.getLocalId(), mediaId.getExtId(), mediaId.getName(), null, null, null, null);
            case 6:
            case 7:
            case 8:
            default:
                String valueOf = String.valueOf(mediaId);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
                sb.append("Unrecognized type for : ");
                sb.append(valueOf);
                Log.e("MediaIdUtil", sb.toString());
                return null;
            case 9:
                if (mediaId.getLocalId() >= 0) {
                    return new ArtistSongList(mediaId.getLocalId(), mediaId.getName(), 0, true);
                }
                return new NautilusArtistSongList(mediaId.getMetajamId(), mediaId.getName());
            case 10:
                int parseInt = Integer.parseInt(mediaId.getExtData());
                if (parseInt == 0) {
                    return new PlaylistSongList(Long.parseLong(mediaId.getExtId()), null, 0, null, null, null, mediaId.getExtData(), null, true);
                } else if (parseInt == 1) {
                    long parseLong = Long.parseLong(mediaId.getExtId());
                    if (parseLong == -2) {
                        return new AllSongsList(1, true);
                    }
                    if (parseLong == -4) {
                        return new ThumbsUpSongList(4);
                    }
                    if (parseLong == -1) {
                        return new RecentlyAddedSongList(4);
                    }
                    if (parseLong == -3) {
                        return new StoreSongList(4, true);
                    }
                    StringBuilder sb2 = new StringBuilder(50);
                    sb2.append("Unrecognized autoplaylist id: ");
                    sb2.append(parseLong);
                    throw new IllegalArgumentException(sb2.toString());
                } else if (parseInt != 3) {
                    if (parseInt != 4) {
                        if (parseInt == 9) {
                            String extId = mediaId.getExtId();
                            if (TextUtils.isDigitsOnly(extId)) {
                                return new ArtistSongList(Long.parseLong(extId), mediaId.getName(), 1, true);
                            }
                            return new NautilusArtistSongList(extId, mediaId.getName());
                        } else if (parseInt == 10) {
                            if (TextUtils.isEmpty(mediaId.getMetajamId())) {
                                return new SingleSongList(ContainerDescriptor.newSearchResultsDescriptor(mediaId.getLocalId(), ""), mediaId.getLocalId(), mediaId.getName());
                            }
                            return new NautilusSingleSongList(ContainerDescriptor.newSearchResultsDescriptor(mediaId.getMetajamId(), ""), mediaId.getMetajamId(), mediaId.getName());
                        } else if (parseInt == 15) {
                            return new SharedWithMeSongList(mediaId.getLocalId(), mediaId.getExtId(), mediaId.getName(), "", "", null, mediaId.getExtData());
                        } else {
                            StringBuilder sb3 = new StringBuilder(64);
                            sb3.append("Cannot play track with unrecognized container type = ");
                            sb3.append(parseInt);
                            throw new IllegalArgumentException(sb3.toString());
                        }
                    }
                    return new NautilusAlbumSongList(mediaId.getExtId());
                } else {
                    String extId2 = mediaId.getExtId();
                    if (TextUtils.isEmpty(extId2)) {
                        String name = AlbumSongList.class.getName();
                        String name2 = MediaId.class.getName();
                        String valueOf2 = String.valueOf(mediaId);
                        StringBuilder sb4 = new StringBuilder(String.valueOf(name).length() + 60 + String.valueOf(name2).length() + String.valueOf(valueOf2).length());
                        sb4.append("Cannot create instance of ");
                        sb4.append(name);
                        sb4.append(" due to suspicious instance of ");
                        sb4.append(name2);
                        sb4.append(" = ");
                        sb4.append(valueOf2);
                        Log.wtf("MediaIdUtil", sb4.toString());
                        return null;
                    }
                    try {
                        albumSongList = new AlbumSongList(Long.parseLong(extId2), true);
                    } catch (NumberFormatException e) {
                        String valueOf3 = String.valueOf(extId2);
                        Log.w("MediaIdUtil", valueOf3.length() != 0 ? "Cannot parse albumId = ".concat(valueOf3) : new String("Cannot parse albumId = "));
                    }
                    if (albumSongList == null && MetajamIdUtils.isAlbum(extId2)) {
                        return new NautilusAlbumSongList(extId2);
                    }
                    return albumSongList;
                }
            case 11:
                return new PodcastSeriesEpisodeList(mediaId.getMetajamId());
            case 12:
                return new PodcastPodlistEpisodeList(mediaId.getMetajamId());
        }
    }

    public static SongList getSongList(MediaId mediaId, Context context) {
        return getSongList(context, mediaId, null, null);
    }

    public static RecentMediaItem getRecentMediaItem(Context context, TagNormalizer normalizer, ColumnIndexableCursor cursor, MusicPreferences preferences, final boolean includeTracks) {
        String str;
        String str2;
        Document makePodcastPodlistDocument;
        String str3;
        MediaId mediaId;
        int i;
        if (hasAlbumMetajamId(cursor) && !hasLocalAlbumId(cursor)) {
            String string = cursor.getString("StoreAlbumId");
            String albumName = LabelUtils.getAlbumName(context, cursor.getString("album_name", (String) null));
            String artistName = LabelUtils.getArtistName(context, cursor.getString("album_artist"));
            String string2 = cursor.getString("artworkUrl", (String) null);
            MediaId newNautilusAlbumMediaId = MediaId.newNautilusAlbumMediaId(normalizer, 0L, string, albumName, artistName, includeTracks ? AlbumContract.getAudioInNautilusAlbumUri(string) : null);
            Document makeAlbumDocument = DocumentFactory.makeAlbumDocument(ProjectionUtils.generateFakeNumericIdForServerContent(), string, albumName, artistName, cursor.getString("artist_metajam_id", (String) null), string2, true);
            makeAlbumDocument.setArtistId(cursor.getLong("album_artist_id", -1L));
            str = artistName;
            makePodcastPodlistDocument = makeAlbumDocument;
            str3 = albumName;
            str2 = string2;
            mediaId = newNautilusAlbumMediaId;
            i = 2;
        } else if (!cursor.isNull("album_id")) {
            long j = cursor.getLong("album_id");
            String string3 = cursor.getString("StoreAlbumId", (String) null);
            String albumName2 = LabelUtils.getAlbumName(context, cursor.getString("album_name", (String) null));
            String artistName2 = LabelUtils.getArtistName(context, cursor.getString("album_artist"));
            MediaId newAlbumMediaId = MediaId.newAlbumMediaId(j, string3, albumName2, includeTracks ? AlbumContract.getAudioInAlbumUri(j) : null);
            Document makeAlbumDocument2 = DocumentFactory.makeAlbumDocument(j, string3, albumName2, artistName2, cursor.getString("artist_metajam_id", (String) null), null, false);
            makeAlbumDocument2.setArtistId(cursor.getLong("album_artist_id", -1L));
            str = artistName2;
            str2 = null;
            str3 = albumName2;
            mediaId = newAlbumMediaId;
            i = 2;
            makePodcastPodlistDocument = makeAlbumDocument2;
        } else if (!cursor.isNull("playlist_id")) {
            long j2 = cursor.getLong("playlist_id");
            String string4 = cursor.getString("playlist_name", (String) null);
            int i2 = cursor.getInt("playlist_type");
            str = LabelUtils.getPlaylistDescription(context, cursor.getString("playlist_owner_name"), i2, preferences);
            str2 = cursor.getString("playlist_art_url", (String) null);
            String string5 = cursor.getString("playlist_share_token", (String) null);
            MediaId playableIdForPlaylist = getPlayableIdForPlaylist(i2, j2, string4, string5, str2, includeTracks);
            if (playableIdForPlaylist == null) {
                return null;
            }
            mediaId = playableIdForPlaylist;
            str3 = string4;
            i = 6;
            makePodcastPodlistDocument = DocumentFactory.makePlaylistDocument(j2, string4, i2, string5, null);
        } else if (!cursor.isNull("radio_id")) {
            long j3 = cursor.getLong("radio_id");
            String string6 = cursor.getString("radio_name", (String) null);
            String string7 = cursor.getString("radio_art", (String) null);
            String radioDescription = LabelUtils.getRadioDescription(context, preferences);
            String string8 = cursor.getString("radio_source_id", (String) null);
            String string9 = cursor.getString("radio_seed_source_id", (String) null);
            int i3 = cursor.getInt("radio_seed_source_type", 0);
            mediaId = MediaId.newRadioMediaId(j3, string6, String.valueOf(string9), String.valueOf(i3));
            i = 4;
            str3 = string6;
            makePodcastPodlistDocument = DocumentFactory.makeRadioStationDocument(context, j3, string8, string9, i3, string6, radioDescription, string7, null, null, j3 <= 0);
            str2 = string7;
            str = radioDescription;
        } else if (!cursor.isNull("series_metajam_id")) {
            String string10 = cursor.getString("series_metajam_id", (String) null);
            String string11 = cursor.getString("series_title", (String) null);
            String artistName3 = LabelUtils.getArtistName(context, cursor.getString("series_author"));
            String string12 = cursor.getString("series_art", (String) null);
            MediaId newPodcastSeriesMediaId = MediaId.newPodcastSeriesMediaId(string11, string10);
            str = artistName3;
            str2 = string12;
            makePodcastPodlistDocument = DocumentFactory.makePodcastSeriesDocument(string10, string11, string12);
            str3 = string11;
            mediaId = newPodcastSeriesMediaId;
            i = 9;
        } else if (!cursor.isNull("podlist_metajam_id")) {
            String string13 = cursor.getString("podlist_metajam_id", (String) null);
            String string14 = cursor.getString("podlist_title", (String) null);
            String string15 = context.getString(R.string.mainstage_radio_description);
            String string16 = cursor.getString("podlist_composite_art_square");
            MediaId newPodlistMediaId = MediaId.newPodlistMediaId(string14, string13);
            str = string15;
            str2 = string16;
            makePodcastPodlistDocument = DocumentFactory.makePodcastPodlistDocument(string13, string14, null, null);
            str3 = string14;
            mediaId = newPodlistMediaId;
            i = 9;
        } else {
            String valueOf = String.valueOf(DatabaseUtils.dumpCursorToString(cursor));
            Log.e("MediaIdUtil", valueOf.length() != 0 ? "Unexpected Recent item: ".concat(valueOf) : new String("Unexpected Recent item: "));
            return null;
        }
        return RecentMediaItem.create(mediaId, makePodcastPodlistDocument, str3, str, str2, i);
    }

    public static MixDescriptor.Type getSeedType(int type) {
        return MEDIA_TYPE_MIX_TYPE_MAP.get(Integer.valueOf(type));
    }

    public static boolean isConvertibleToRadio(MediaId mediaId) {
        int type = mediaId.getType();
        return !((type == 9 || type == 3) && mediaId.getMetajamId() == null) && MEDIA_TYPE_MIX_TYPE_MAP.containsKey(Integer.valueOf(type));
    }

    public static boolean isShuffledPlaybackSupported(int type) {
        return MEDIA_TYPES_SHUFFLE.contains(Integer.valueOf(type));
    }

    public static MediaId createMediaId(PlayQueueItem queueItem) {
        String externalId;
        String str;
        String valueOf;
        ContainerDescriptor containerDescriptor = queueItem.getContainerDescriptor();
        ContentIdentifier id = queueItem.getId();
        if (containerDescriptor == null) {
            String valueOf2 = String.valueOf(queueItem);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 60);
            sb.append("'PlayQueueItem' does not have 'ContainerDescriptor', item = ");
            sb.append(valueOf2);
            Log.wtf("MediaIdUtil", sb.toString());
            str = null;
            valueOf = null;
        } else {
            int convertContainerDescriptorTypeToMediaIdType = convertContainerDescriptorTypeToMediaIdType(containerDescriptor.getType());
            if (convertContainerDescriptorTypeToMediaIdType == ContainerDescriptor.Type.ALBUM.ordinal()) {
                externalId = String.valueOf(containerDescriptor.getLocalId());
            } else {
                externalId = containerDescriptor.getExternalId();
            }
            str = externalId;
            valueOf = String.valueOf(convertContainerDescriptorTypeToMediaIdType);
        }
        return MediaId.newTrackMediaId(id != null ? id.getId() : -1L, queueItem.getPosition(), queueItem.getTitle(), str, valueOf, queueItem.getTrackMetajamId());
    }

    static int convertContainerDescriptorTypeToMediaIdType(ContainerDescriptor.Type type) {
        String valueOf = String.valueOf(type);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
        sb.append("Unexpected ContainerDescriptor.Type: ");
        sb.append(valueOf);
        Preconditions.checkNotNull(sb.toString());
        return CONTAINER_TYPE_MEDIA_ID_TYPE_MAP.get(type).intValue();
    }

    private static MediaId getPlayableIdForPlaylist(int listType, long playlistId, String name, String shareToken, String artUri, final boolean includeTracks) {
        Uri uri;
        Uri uri2 = null;
        if (listType != 0 && listType != 1 && listType != 50) {
            if (listType == 51 || listType == 70) {
                if (TextUtils.isEmpty(shareToken)) {
                    StringBuilder sb = new StringBuilder(57);
                    sb.append("Empty share token provided for playlist type: ");
                    sb.append(listType);
                    Log.e("MediaIdUtil", sb.toString());
                } else {
                    if (includeTracks) {
                        uri2 = MusicContent.SharedWithMePlaylist.Members.getUri(shareToken);
                    }
                    return MediaId.newSharedWithMePlaylistMediaId(shareToken, name, artUri, uri2);
                }
            } else if (listType != 71 && listType != 80) {
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Unexpected playlist type: ");
                sb2.append(listType);
                Log.e("MediaIdUtil", sb2.toString());
            }
            return null;
        }
        if (includeTracks) {
            uri = MusicContent.Playlists.Members.getPlaylistItemsUri(playlistId);
        } else {
            uri = null;
        }
        return MediaId.newPlaylistMediaId(playlistId, name, String.valueOf(listType), uri, shareToken);
    }

    private static boolean hasAlbumMetajamId(ColumnIndexableCursor cursor) {
        return (cursor.isNull("StoreAlbumId") || TextUtils.isEmpty(cursor.getString("StoreAlbumId"))) ? false : true;
    }

    private static boolean hasLocalAlbumId(ColumnIndexableCursor cursor) {
        return (cursor.isNull("album_id") || cursor.getLong("album_id") == 0) ? false : true;
    }
}
