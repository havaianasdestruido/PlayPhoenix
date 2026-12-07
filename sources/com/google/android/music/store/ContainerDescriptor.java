package com.google.android.music.store;

import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.store.C$AutoValue_ContainerDescriptor;

/* loaded from: classes2.dex */
public abstract class ContainerDescriptor implements Parcelable {
    private static final Type[] TYPE_VALUES = Type.values();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract ContainerDescriptor build();

        public abstract Builder setExternalData(String externalData);

        public abstract Builder setExternalId(String externalId);

        public abstract Builder setLocalId(long localId);

        public abstract Builder setName(String name);

        public abstract Builder setType(Type type);
    }

    public abstract String getExternalData();

    public abstract String getExternalId();

    public abstract long getLocalId();

    public abstract String getName();

    public abstract Type getType();

    private static Builder newBuilder() {
        return new C$AutoValue_ContainerDescriptor.Builder().setLocalId(42L);
    }

    /* loaded from: classes2.dex */
    public enum Type {
        PLAYLIST(1),
        THUMBS_UP_PLAYLIST(2),
        RECENTLY_ADDED_PLAYLIST(3),
        STORE_PLAYLIST(4),
        CACHED_MUSIC_PLAYLIST(28),
        KEPT_AND_CACHED_MUSIC_PLAYLIST(29),
        ALL_SIDELOADED(30),
        SHARED_WITH_ME_PLAYLIST(6),
        ALBUM(7),
        NAUTILUS_ALBUM(8),
        ARTIST(9),
        NAUTILUS_ARTIST(10),
        RADIO(11),
        LUCKY_RADIO(12),
        ALL_SONGS_MY_LIBRARY(13),
        ALL_SONGS_IN_A_GENRE(14),
        ARTIST_SHUFFLE(15),
        TOP_SONGS_ARTIST(16),
        TOP_SONGS_GENRE(17),
        TOP_SONGS_IN_ALL_ACCESS(18),
        SEARCH_RESULTS(19),
        SINGLE_SONG(21),
        NAUTILUS_SINGLE_SONG(22),
        WS_INSTANT_MIX(23),
        PODCAST_SERIES(24),
        SOUND_SEARCH_RESULT(25),
        SINGLE_PODCAST_EPISODE(26),
        PODCAST_PODLIST(27),
        UNKNOWN(0);
        
        private final int mDbValue;

        Type(int dbValue) {
            this.mDbValue = dbValue;
        }

        public int getDBValue() {
            return this.mDbValue;
        }

        public static Type fromDBValue(int value) {
            Type[] typeArr;
            for (Type type : ContainerDescriptor.TYPE_VALUES) {
                if (type.mDbValue == value) {
                    return type;
                }
            }
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown value: ");
            sb.append(value);
            throw new IllegalArgumentException(sb.toString());
        }

        public static boolean isDynamic(int dbValue) {
            if (dbValue == 1 || dbValue == 2 || dbValue == 3 || dbValue == 4 || dbValue == 6 || dbValue == 7 || dbValue == 8 || dbValue == 28) {
                return true;
            }
            return false;
        }

        public boolean isRadio() {
            int i = AnonymousClass1.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ordinal()];
            return i == 1 || i == 2;
        }

        public boolean isAutoPlaylist() {
            switch (this) {
                case CACHED_MUSIC_PLAYLIST:
                case RECENTLY_ADDED_PLAYLIST:
                case STORE_PLAYLIST:
                case THUMBS_UP_PLAYLIST:
                case ALL_SONGS_MY_LIBRARY:
                case KEPT_AND_CACHED_MUSIC_PLAYLIST:
                case ALL_SIDELOADED:
                    return true;
                default:
                    return false;
            }
        }
    }

    public static ContainerDescriptor newPlaylistDescriptor(long id, String name) {
        return newBuilder().setType(Type.PLAYLIST).setLocalId(id).setName(name).build();
    }

    public static ContainerDescriptor newAutoPlaylistDescriptor(Type type, String name) {
        if (!type.isAutoPlaylist()) {
            String valueOf = String.valueOf(type);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
            sb.append("Invalid auto playlist descriptor type: ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        return newBuilder().setType(type).setName(name).build();
    }

    public static ContainerDescriptor newNautilusSingleSongDescriptor(String nautilusTrackId, String title) {
        if (TextUtils.isEmpty(nautilusTrackId)) {
            throw new IllegalArgumentException("Nautilus track id is required");
        }
        return newBuilder().setType(Type.NAUTILUS_SINGLE_SONG).setName(title).setExternalId(nautilusTrackId).build();
    }

    public static ContainerDescriptor newSingleSongDescriptor(long trackId, String title) {
        return newBuilder().setType(Type.SINGLE_SONG).setLocalId(trackId).setName(title).build();
    }

    public static ContainerDescriptor newSharedWithMePlaylistDescriptor(String sharedToken, String name, String artUrl) {
        if (TextUtils.isEmpty(sharedToken)) {
            throw new IllegalArgumentException("sharedToken is required");
        }
        return newBuilder().setType(Type.SHARED_WITH_ME_PLAYLIST).setName(name).setExternalId(sharedToken).setExternalData(artUrl).build();
    }

    public static ContainerDescriptor newAlbumDescriptor(long albumId, String name) {
        return newBuilder().setType(Type.ALBUM).setLocalId(albumId).setName(name).build();
    }

    public static ContainerDescriptor newNautilusAlbumDescriptor(long albumId, String nautilusAlbumId, String name) {
        if (TextUtils.isEmpty(nautilusAlbumId)) {
            throw new IllegalArgumentException("nautilusAlbumId is required");
        }
        return newBuilder().setType(Type.NAUTILUS_ALBUM).setLocalId(albumId).setName(name).setExternalId(nautilusAlbumId).build();
    }

    public static ContainerDescriptor newArtistDescriptor(long artistId, String name) {
        return newBuilder().setType(Type.ARTIST).setLocalId(artistId).setName(name).build();
    }

    public static ContainerDescriptor newNautilusArtistDescriptor(long artistId, String nautilusArtistId, String name) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            throw new IllegalArgumentException("nautilusArtistId is required");
        }
        return newBuilder().setType(Type.NAUTILUS_ARTIST).setLocalId(artistId).setName(name).setExternalId(nautilusArtistId).build();
    }

    public static ContainerDescriptor newLuckyRadioDescriptor() {
        return newBuilder().setType(Type.LUCKY_RADIO).build();
    }

    public static ContainerDescriptor newRadioDescriptor(long localRadioId, String seedRemoteId, String name) {
        return newBuilder().setType(Type.RADIO).setLocalId(localRadioId).setExternalId(seedRemoteId).setName(name).build();
    }

    public static ContainerDescriptor newAllSongsInGenreDescriptor(long genreId, String genreName) {
        return newBuilder().setType(Type.ALL_SONGS_IN_A_GENRE).setLocalId(genreId).setName(genreName).build();
    }

    public static ContainerDescriptor newArtistShuffleDescriptor(String artistMetajamId, String artistName) {
        return newBuilder().setType(Type.ARTIST_SHUFFLE).setName(artistName).setExternalId(artistMetajamId).build();
    }

    public static ContainerDescriptor newWSInstantMixDescriptor(String title, String seedId, int seedType) {
        if (TextUtils.isEmpty(seedId)) {
            throw new IllegalArgumentException("seedId is required");
        }
        if (seedType <= 0) {
            throw new IllegalArgumentException("valid seed type is required");
        }
        return newBuilder().setType(Type.WS_INSTANT_MIX).setName(title).setExternalId(seedId).setExternalData(String.valueOf(seedType)).build();
    }

    public static ContainerDescriptor newTopSongsArtistDescriptor(String artistMetajamId, String artistName) {
        if (TextUtils.isEmpty(artistMetajamId)) {
            throw new IllegalArgumentException("artistMetajamId is required");
        }
        return newBuilder().setType(Type.TOP_SONGS_ARTIST).setName(artistName).setExternalId(artistMetajamId).build();
    }

    public static ContainerDescriptor newTopSongsGenreDescriptor(String genreId, String genreName) {
        if (TextUtils.isEmpty(genreId)) {
            throw new IllegalArgumentException("genreId is required");
        }
        return newBuilder().setType(Type.TOP_SONGS_GENRE).setName(genreName).setExternalId(genreId).build();
    }

    public static ContainerDescriptor newTopSongsInAllAccessDescriptor() {
        return newBuilder().setType(Type.TOP_SONGS_IN_ALL_ACCESS).build();
    }

    public static ContainerDescriptor newSearchResultsDescriptor(long musicId, String searchString) {
        return newBuilder().setType(Type.SEARCH_RESULTS).setLocalId(musicId).setName(searchString).build();
    }

    public static ContainerDescriptor newSearchResultsDescriptor(String trackMetajamId, String searchString) {
        if (TextUtils.isEmpty(trackMetajamId)) {
            throw new IllegalArgumentException("trackMetajamId is required");
        }
        return newBuilder().setType(Type.SEARCH_RESULTS).setName(searchString).setExternalId(trackMetajamId).build();
    }

    public static ContainerDescriptor newSeriesDescriptor(String seriesId, String title) {
        if (TextUtils.isEmpty(seriesId)) {
            throw new IllegalArgumentException("seriesId is required");
        }
        return newBuilder().setType(Type.PODCAST_SERIES).setName(title).setExternalId(seriesId).build();
    }

    public static ContainerDescriptor newSingleEpisodeDescriptor(String episodeId, String title) {
        if (TextUtils.isEmpty(episodeId)) {
            throw new IllegalArgumentException("episodeId is required");
        }
        return newBuilder().setType(Type.SINGLE_PODCAST_EPISODE).setName(title).setExternalId(episodeId).build();
    }

    public static ContainerDescriptor newPodlistDescriptor(String podlistMetajamId, String title) {
        if (TextUtils.isEmpty(podlistMetajamId)) {
            throw new IllegalArgumentException("podlistMetajamId is required");
        }
        return newBuilder().setType(Type.PODCAST_PODLIST).setName(title).setExternalId(podlistMetajamId).build();
    }

    public static ContainerDescriptor newUnknownContainerDescriptor() {
        Log.w("ContainerDescriptor", "Using unknown descriptor type");
        return newBuilder().setType(Type.UNKNOWN).build();
    }

    public static ContainerDescriptor newUnvalidatedDescriptor(Type type, long id, String name, String extId, String extData) {
        return newBuilder().setType(type).setLocalId(id).setName(name).setExternalId(extId).setExternalData(extData).build();
    }

    public static ContainerDescriptor newSoundSearchResultContainerDescriptor(String trackMetajamId) {
        return newBuilder().setType(Type.SOUND_SEARCH_RESULT).setExternalId(trackMetajamId).build();
    }

    public static ContainerDescriptor newSoundSearchResultContainerDescriptor(long musicId) {
        return newBuilder().setType(Type.SOUND_SEARCH_RESULT).setLocalId(musicId).build();
    }

    public static ContainerDescriptor parseFromExportString(String s) {
        if (s == null || s.length() < 2) {
            throw new IllegalArgumentException("String too short");
        }
        String[] split = s.substring(1, s.length() - 1).split(",");
        if (split == null || split.length != 5) {
            throw new IllegalStateException("Invalid number of items");
        }
        Type fromDBValue = Type.fromDBValue(Integer.parseInt(split[0].trim()));
        long parseLong = Long.parseLong(split[1].trim());
        String decode = decode(split[2].trim());
        String decode2 = decode(split[3].trim());
        return newBuilder().setType(fromDBValue).setLocalId(parseLong).setName(decode).setExternalId(decode2).setExternalData(decode(split[4].trim())).build();
    }

    public static Type getAutoPlaylistTypeFromId(long localId) {
        if (localId == -4) {
            return Type.THUMBS_UP_PLAYLIST;
        }
        if (localId == -3) {
            return Type.STORE_PLAYLIST;
        }
        if (localId == -1) {
            return Type.RECENTLY_ADDED_PLAYLIST;
        }
        if (localId == -2) {
            return Type.ALL_SONGS_MY_LIBRARY;
        }
        if (localId == -5) {
            return Type.CACHED_MUSIC_PLAYLIST;
        }
        if (localId == -6) {
            return Type.KEPT_AND_CACHED_MUSIC_PLAYLIST;
        }
        if (localId == -7) {
            return Type.ALL_SIDELOADED;
        }
        StringBuilder sb = new StringBuilder(50);
        sb.append("Unrecognized autoplaylist ID: ");
        sb.append(localId);
        throw new IllegalArgumentException(sb.toString());
    }

    public Uri getContainerUpdateUri() {
        if (AnonymousClass1.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[getType().ordinal()] == 10) {
            return PodcastEpisodeContract.getEpisodesListBaseUri();
        }
        Log.w("ContainerDescriptor", "Warning: update URI requested from unsupported container");
        return null;
    }

    public String toString() {
        return "[" + getType().getDBValue() + ", " + getLocalId() + ", " + encode(getName()) + ", " + encode(getExternalId()) + ", " + encode(getExternalData()) + "]";
    }

    private static String encode(String value) {
        if (value == null) {
            return "<null>";
        }
        return Uri.encode(value);
    }

    private static String decode(String encodedValue) {
        if (!encodedValue.equals("<null>")) {
            return Uri.decode(encodedValue);
        }
        return null;
    }

    private boolean isValid() {
        return getType() != Type.NAUTILUS_ALBUM || getLocalId() >= 0;
    }

    public Document asDocument() {
        Document document = new Document();
        if (!isValid()) {
            return document;
        }
        document.setId(getLocalId());
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[getType().ordinal()]) {
            case 1:
                document.setType(Document.Type.RADIO);
                document.setTitle(getName());
                break;
            case 2:
                document.setType(Document.Type.RADIO);
                document.setRadioSeedType(6);
                document.setTitle(getName());
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                populateDocumentForAutoPlaylist(document, getType());
                break;
            case 10:
                document.setType(Document.Type.PODCAST_SERIES);
                document.setTitle(getName());
                document.setPodcastSeriesId(getExternalId());
                break;
            case 11:
                document.setIsNautilus(true);
            case 12:
                document.setType(Document.Type.ALBUM);
                document.setAlbumName(getName());
                break;
            case 13:
                document.setIsNautilus(true);
            case 14:
            case 15:
            case 16:
                document.setType(Document.Type.ARTIST);
                document.setArtistMetajamId(getExternalId());
                document.setArtistName(getName());
                break;
            case 17:
                populateDocumentForPlaylist(document, 70);
                break;
            case 18:
                populateDocumentForPlaylist(document, 0);
                break;
            case 19:
                document.setType(Document.Type.GENRE);
                document.setGenreId(getExternalId());
                break;
            case 20:
                document.setIsNautilus(true);
            case 21:
            case 22:
                document.setType(Document.Type.TRACK);
                document.setTrackMetajamId(getExternalId());
                document.setTitle(getName());
                break;
            case 23:
                document.setType(Document.Type.PODCAST_EPISODE);
                document.setTitle(getName());
                document.setPodcastEpisodeId(getExternalId());
                break;
            case 24:
                document.setType(Document.Type.PODCAST_PODLIST);
                document.setTitle(getName());
                document.setPodcastPodlistId(getExternalId());
                break;
        }
        return document;
    }

    private void populateDocumentForPlaylist(Document document, int playlistType) {
        document.setType(Document.Type.PLAYLIST);
        document.setPlaylistType(playlistType);
        document.setPlaylistShareToken(getExternalId());
        document.setPlaylistName(getName());
    }

    private void populateDocumentForAutoPlaylist(Document document, Type type) {
        long j;
        populateDocumentForPlaylist(document, 100);
        switch (type) {
            case CACHED_MUSIC_PLAYLIST:
                j = -5;
                break;
            case RECENTLY_ADDED_PLAYLIST:
                j = -1;
                break;
            case STORE_PLAYLIST:
                j = -3;
                break;
            case THUMBS_UP_PLAYLIST:
                j = -4;
                break;
            case ALL_SONGS_MY_LIBRARY:
                j = -2;
                break;
            case KEPT_AND_CACHED_MUSIC_PLAYLIST:
                j = -6;
                break;
            case ALL_SIDELOADED:
                j = -7;
                break;
            default:
                String valueOf = String.valueOf(type);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
                sb.append("Invalid auto playlist descriptor type: ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
        }
        document.setId(j);
    }

    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type = new int[Type.values().length];
        static {
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.RADIO.ordinal()] = 1; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.LUCKY_RADIO.ordinal()] = 2; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.CACHED_MUSIC_PLAYLIST.ordinal()] = 3; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.RECENTLY_ADDED_PLAYLIST.ordinal()] = 4; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.STORE_PLAYLIST.ordinal()] = 5; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.THUMBS_UP_PLAYLIST.ordinal()] = 6; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.ALL_SONGS_MY_LIBRARY.ordinal()] = 7; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.KEPT_AND_CACHED_MUSIC_PLAYLIST.ordinal()] = 8; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.ALL_SIDELOADED.ordinal()] = 9; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.PODCAST_SERIES.ordinal()] = 10; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.NAUTILUS_ALBUM.ordinal()] = 11; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.ALBUM.ordinal()] = 12; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.NAUTILUS_ARTIST.ordinal()] = 13; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.ARTIST.ordinal()] = 14; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.ARTIST_SHUFFLE.ordinal()] = 15; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.TOP_SONGS_ARTIST.ordinal()] = 16; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.SHARED_WITH_ME_PLAYLIST.ordinal()] = 17; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.PLAYLIST.ordinal()] = 18; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.ALL_SONGS_IN_A_GENRE.ordinal()] = 19; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.NAUTILUS_SINGLE_SONG.ordinal()] = 20; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.SINGLE_SONG.ordinal()] = 21; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.SEARCH_RESULTS.ordinal()] = 22; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.SINGLE_PODCAST_EPISODE.ordinal()] = 23; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.PODCAST_PODLIST.ordinal()] = 24; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.TOP_SONGS_GENRE.ordinal()] = 25; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.TOP_SONGS_IN_ALL_ACCESS.ordinal()] = 26; } catch (NoSuchFieldError ignored) {}
            try { $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[Type.WS_INSTANT_MIX.ordinal()] = 27; } catch (NoSuchFieldError ignored) {}
        }
    }
}
