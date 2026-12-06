package com.google.android.music.innerjam.parser;

import android.database.MatrixCursor;
import com.google.android.music.log.Log;
import com.google.android.music.store.ProjectionUtils;
import com.google.common.base.Preconditions;
import com.google.internal.play.music.identifiers.v1.AlbumReleaseIdV1Proto;
import com.google.internal.play.music.identifiers.v1.ArtistIdV1Proto;
import com.google.internal.play.music.identifiers.v1.AudioIdV1Proto;
import com.google.internal.play.music.identifiers.v1.AudioListIdV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.identifiers.v1.PodcastEpisodeIdV1Proto;
import com.google.internal.play.music.identifiers.v1.PodcastSeriesIdV1Proto;
import com.google.internal.play.music.identifiers.v1.RadioSeedIdV1Proto;
import com.google.internal.play.music.identifiers.v1.TrackIdV1Proto;

/* loaded from: classes2.dex */
final class InnerjamPlayableItemIdProtoParser {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setPlayableItemIdForItem(MatrixCursor cursor, Object[] row, PlayableItemIdV1Proto.PlayableItemId playableItemId) {
        Preconditions.checkNotNull(cursor);
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(playableItemId);
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$PlayableItemIdV1Proto$PlayableItemId$TypeCase[playableItemId.getTypeCase().ordinal()];
        if (i == 1) {
            setAudioIdForItem(cursor, row, playableItemId.getAudio());
        } else if (i == 2) {
            setAudioListIdForItem(cursor, row, playableItemId.getAudioList());
        } else if (i == 3) {
            setRadioSeedIdForItem(cursor, row, playableItemId.getRadioSeed());
        } else if (i == 4) {
            setArtistIdForItem(cursor, row, playableItemId.getArtist());
        } else {
            Log.w("PlayableItemIdParser", "PlayableItemId type not set");
        }
    }

    static void setArtistIdForItem(MatrixCursor cursor, Object[] row, ArtistIdV1Proto.ArtistId artistId) {
        String metajamCompactKey;
        int i;
        Preconditions.checkNotNull(cursor);
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(artistId);
        if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$ArtistIdV1Proto$ArtistId$TypeCase[artistId.getTypeCase().ordinal()] == 1) {
            metajamCompactKey = artistId.getCatalog().getMetajamCompactKey();
            i = 7;
        } else {
            Log.w("PlayableItemIdParser", "PlayableItemId.ArtistId type not set");
            metajamCompactKey = null;
            i = 0;
        }
        InnerjamParserUtils.setFieldInRow(cursor, row, metajamCompactKey, "radio_seed_source_id");
        InnerjamParserUtils.setFieldInRow(cursor, row, Integer.valueOf(i), "radio_seed_source_type");
        InnerjamParserUtils.setFieldInRow(cursor, row, Long.valueOf(ProjectionUtils.generateStableFakeNumericIdForServerContent(String.format("%s-%s", Integer.valueOf(i), metajamCompactKey))), "radio_id");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setAudioIdForItem(MatrixCursor cursor, Object[] row, AudioIdV1Proto.AudioId audioId) {
        Preconditions.checkNotNull(cursor);
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(audioId);
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$AudioIdV1Proto$AudioId$TypeCase[audioId.getTypeCase().ordinal()];
        if (i == 1) {
            setTrackIdForItem(cursor, row, audioId.getTrack());
        } else if (i == 2) {
            setPodcastEpisodeIdForItem(cursor, row, audioId.getPodcastEpisode());
        } else {
            android.util.Log.w("PlayableItemIdParser", "AudioId type not set");
        }
    }

    static void setAudioListIdForItem(MatrixCursor cursor, Object[] row, AudioListIdV1Proto.AudioListId audioListId) {
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase[audioListId.getTypeCase().ordinal()];
        if (i == 1) {
            setAlbumReleaseIdForItem(cursor, row, audioListId.getAlbumRelease());
        } else if (i == 2) {
            setCuratedPlaylistIdForItem(cursor, row, audioListId.getCuratedPlaylist());
        } else if (i == 3) {
            setLockerPlaylistIdForItem(cursor, row, audioListId.getLockerPlaylist());
        } else if (i == 4) {
            setPodcastSeriesIdForItem(cursor, row, audioListId.getPodcastSeries());
        } else if (i == 5) {
            setPodlistIdForItem(cursor, row, audioListId.getCuratedPodcastEpisodePlaylist());
        } else {
            Log.w("PlayableItemIdParser", "AudioListId type not set");
        }
    }

    static void setRadioSeedIdForItem(MatrixCursor cursor, Object[] row, RadioSeedIdV1Proto.RadioSeedId radioSeedId) {
        int i;
        String str = null;
        switch (AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[radioSeedId.getTypeCase().ordinal()]) {
            case 1:
                if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$AlbumReleaseIdV1Proto$AlbumReleaseId$TypeCase[radioSeedId.getAlbumRelease().getTypeCase().ordinal()] == 1) {
                    str = radioSeedId.getAlbumRelease().getCatalog().getMetajamCompactKey();
                    i = 3;
                    break;
                } else {
                    Log.w("PlayableItemIdParser", "RadioSeedId.AlbumReleaseId type not set");
                    i = 0;
                    break;
                }
            case 2:
                if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$ArtistIdV1Proto$ArtistId$TypeCase[radioSeedId.getArtist().getTypeCase().ordinal()] == 1) {
                    str = radioSeedId.getArtist().getCatalog().getMetajamCompactKey();
                    i = 4;
                    break;
                } else {
                    Log.w("PlayableItemIdParser", "RadioSeedId.ArtistId type not set");
                    i = 0;
                    break;
                }
            case 3:
                str = radioSeedId.getCurated().getMetajamCompactKey();
                i = 9;
                break;
            case 4:
                i = 6;
                break;
            case 5:
                str = radioSeedId.getGenre().getId();
                i = 5;
                break;
            case 6:
                str = radioSeedId.getLockerPlaylist().getPlaylistToken();
                i = 8;
                break;
            case 7:
                int i2 = AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$TrackIdV1Proto$TrackId$TypeCase[radioSeedId.getTrack().getTypeCase().ordinal()];
                if (i2 == 1) {
                    str = radioSeedId.getTrack().getCatalog().getMetajamCompactKey();
                    i = 2;
                    break;
                } else if (i2 == 2) {
                    str = radioSeedId.getTrack().getUploaded().getLockerId();
                    i = 1;
                    break;
                } else {
                    Log.w("PlayableItemIdParser", "RadioSeedId.TrackId type not set");
                    i = 0;
                    break;
                }
            default:
                Log.w("PlayableItemIdParser", "RadioSeedId type not set");
                i = 0;
                break;
        }
        InnerjamParserUtils.setFieldInRow(cursor, row, str, "radio_seed_source_id");
        InnerjamParserUtils.setFieldInRow(cursor, row, Integer.valueOf(i), "radio_seed_source_type");
        InnerjamParserUtils.setFieldInRow(cursor, row, Long.valueOf(ProjectionUtils.generateStableFakeNumericIdForServerContent(String.format("%s-%s", Integer.valueOf(i), str))), "radio_id");
    }

    static void setTrackIdForItem(MatrixCursor cursor, Object[] row, TrackIdV1Proto.TrackId trackId) {
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$TrackIdV1Proto$TrackId$TypeCase[trackId.getTypeCase().ordinal()];
        if (i == 1) {
            InnerjamParserUtils.setFieldInRow(cursor, row, trackId.getCatalog().getMetajamCompactKey(), "Nid");
        } else if (i == 2) {
            InnerjamParserUtils.setFieldInRow(cursor, row, trackId.getUploaded().getLockerId(), "innerjam_track_locker_id");
        } else {
            Log.w("PlayableItemIdParser", "TrackId type not set");
        }
    }

    static void setPodcastEpisodeIdForItem(MatrixCursor cursor, Object[] row, PodcastEpisodeIdV1Proto.PodcastEpisodeId podcastEpisodeId) {
        if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastEpisodeIdV1Proto$PodcastEpisodeId$TypeCase[podcastEpisodeId.getTypeCase().ordinal()] == 1) {
            InnerjamParserUtils.setFieldInRow(cursor, row, podcastEpisodeId.getCatalog().getMetajamCompactKey(), "episode_id");
        } else {
            Log.w("PlayableItemIdParser", "PodcastEpisodeId type not set");
        }
    }

    static void setAlbumReleaseIdForItem(MatrixCursor cursor, Object[] row, AlbumReleaseIdV1Proto.AlbumReleaseId albumReleaseId) {
        if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$AlbumReleaseIdV1Proto$AlbumReleaseId$TypeCase[albumReleaseId.getTypeCase().ordinal()] == 1) {
            InnerjamParserUtils.setFieldInRow(cursor, row, albumReleaseId.getCatalog().getMetajamCompactKey(), "StoreAlbumId");
            InnerjamParserUtils.setFieldInRow(cursor, row, Long.valueOf(ProjectionUtils.generateStableFakeNumericIdForServerContent(albumReleaseId.getCatalog().getMetajamCompactKey())), "album_id");
            return;
        }
        Log.w("PlayableItemIdParser", "AlbumReleaseId type not set");
    }

    static void setCuratedPlaylistIdForItem(MatrixCursor cursor, Object[] row, AudioListIdV1Proto.CuratedPlaylistId curatedPlaylistId) {
        InnerjamParserUtils.setFieldInRow(cursor, row, curatedPlaylistId.getMetajamCompactKey(), "radio_seed_source_id");
        InnerjamParserUtils.setFieldInRow(cursor, row, 9, "radio_seed_source_type");
        InnerjamParserUtils.setFieldInRow(cursor, row, Long.valueOf(ProjectionUtils.generateStableFakeNumericIdForServerContent(curatedPlaylistId.getMetajamCompactKey())), "radio_id");
    }

    static void setLockerPlaylistIdForItem(MatrixCursor cursor, Object[] row, AudioListIdV1Proto.LockerPlaylistId lockerPlaylistId) {
        InnerjamParserUtils.setFieldInRow(cursor, row, lockerPlaylistId.getPlaylistToken(), "playlist_share_token");
        InnerjamParserUtils.setFieldInRow(cursor, row, 51, "playlist_type");
        InnerjamParserUtils.setFieldInRow(cursor, row, Long.valueOf(ProjectionUtils.generateStableFakeNumericIdForServerContent(lockerPlaylistId.getPlaylistToken())), "playlist_id");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.innerjam.parser.InnerjamPlayableItemIdProtoParser$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$AlbumReleaseIdV1Proto$AlbumReleaseId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$ArtistIdV1Proto$ArtistId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioIdV1Proto$AudioId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$PlayableItemIdV1Proto$PlayableItemId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastEpisodeIdV1Proto$PodcastEpisodeId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastSeriesIdV1Proto$PodcastSeriesId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$identifiers$v1$TrackIdV1Proto$TrackId$TypeCase;

        static {
            int[] iArr = new int[PodcastSeriesIdV1Proto.PodcastSeriesId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastSeriesIdV1Proto$PodcastSeriesId$TypeCase = iArr;
            try {
                iArr[PodcastSeriesIdV1Proto.PodcastSeriesId.TypeCase.CATALOG.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastSeriesIdV1Proto$PodcastSeriesId$TypeCase[PodcastSeriesIdV1Proto.PodcastSeriesId.TypeCase.TYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            int[] iArr2 = new int[PodcastEpisodeIdV1Proto.PodcastEpisodeId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastEpisodeIdV1Proto$PodcastEpisodeId$TypeCase = iArr2;
            try {
                iArr2[PodcastEpisodeIdV1Proto.PodcastEpisodeId.TypeCase.CATALOG.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastEpisodeIdV1Proto$PodcastEpisodeId$TypeCase[PodcastEpisodeIdV1Proto.PodcastEpisodeId.TypeCase.TYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            int[] iArr3 = new int[RadioSeedIdV1Proto.RadioSeedId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase = iArr3;
            try {
                iArr3[RadioSeedIdV1Proto.RadioSeedId.TypeCase.ALBUM_RELEASE.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[RadioSeedIdV1Proto.RadioSeedId.TypeCase.ARTIST.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[RadioSeedIdV1Proto.RadioSeedId.TypeCase.CURATED.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[RadioSeedIdV1Proto.RadioSeedId.TypeCase.FEELING_LUCKY.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[RadioSeedIdV1Proto.RadioSeedId.TypeCase.GENRE.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[RadioSeedIdV1Proto.RadioSeedId.TypeCase.LOCKER_PLAYLIST.ordinal()] = 6;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[RadioSeedIdV1Proto.RadioSeedId.TypeCase.TRACK.ordinal()] = 7;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$RadioSeedIdV1Proto$RadioSeedId$TypeCase[RadioSeedIdV1Proto.RadioSeedId.TypeCase.TYPE_NOT_SET.ordinal()] = 8;
            } catch (NoSuchFieldError e12) {
            }
            int[] iArr4 = new int[TrackIdV1Proto.TrackId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$TrackIdV1Proto$TrackId$TypeCase = iArr4;
            try {
                iArr4[TrackIdV1Proto.TrackId.TypeCase.CATALOG.ordinal()] = 1;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$TrackIdV1Proto$TrackId$TypeCase[TrackIdV1Proto.TrackId.TypeCase.UPLOADED.ordinal()] = 2;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$TrackIdV1Proto$TrackId$TypeCase[TrackIdV1Proto.TrackId.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError e15) {
            }
            int[] iArr5 = new int[AlbumReleaseIdV1Proto.AlbumReleaseId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$AlbumReleaseIdV1Proto$AlbumReleaseId$TypeCase = iArr5;
            try {
                iArr5[AlbumReleaseIdV1Proto.AlbumReleaseId.TypeCase.CATALOG.ordinal()] = 1;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AlbumReleaseIdV1Proto$AlbumReleaseId$TypeCase[AlbumReleaseIdV1Proto.AlbumReleaseId.TypeCase.TYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e17) {
            }
            int[] iArr6 = new int[AudioListIdV1Proto.AudioListId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase = iArr6;
            try {
                iArr6[AudioListIdV1Proto.AudioListId.TypeCase.ALBUM_RELEASE.ordinal()] = 1;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase[AudioListIdV1Proto.AudioListId.TypeCase.CURATED_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase[AudioListIdV1Proto.AudioListId.TypeCase.LOCKER_PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase[AudioListIdV1Proto.AudioListId.TypeCase.PODCAST_SERIES.ordinal()] = 4;
            } catch (NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase[AudioListIdV1Proto.AudioListId.TypeCase.CURATED_PODCAST_EPISODE_PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioListIdV1Proto$AudioListId$TypeCase[AudioListIdV1Proto.AudioListId.TypeCase.TYPE_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError e23) {
            }
            int[] iArr7 = new int[AudioIdV1Proto.AudioId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioIdV1Proto$AudioId$TypeCase = iArr7;
            try {
                iArr7[AudioIdV1Proto.AudioId.TypeCase.TRACK.ordinal()] = 1;
            } catch (NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioIdV1Proto$AudioId$TypeCase[AudioIdV1Proto.AudioId.TypeCase.PODCAST_EPISODE.ordinal()] = 2;
            } catch (NoSuchFieldError e25) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$AudioIdV1Proto$AudioId$TypeCase[AudioIdV1Proto.AudioId.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError e26) {
            }
            int[] iArr8 = new int[ArtistIdV1Proto.ArtistId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$ArtistIdV1Proto$ArtistId$TypeCase = iArr8;
            try {
                iArr8[ArtistIdV1Proto.ArtistId.TypeCase.CATALOG.ordinal()] = 1;
            } catch (NoSuchFieldError e27) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$ArtistIdV1Proto$ArtistId$TypeCase[ArtistIdV1Proto.ArtistId.TypeCase.TYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e28) {
            }
            int[] iArr9 = new int[PlayableItemIdV1Proto.PlayableItemId.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$identifiers$v1$PlayableItemIdV1Proto$PlayableItemId$TypeCase = iArr9;
            try {
                iArr9[PlayableItemIdV1Proto.PlayableItemId.TypeCase.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError e29) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$PlayableItemIdV1Proto$PlayableItemId$TypeCase[PlayableItemIdV1Proto.PlayableItemId.TypeCase.AUDIO_LIST.ordinal()] = 2;
            } catch (NoSuchFieldError e30) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$PlayableItemIdV1Proto$PlayableItemId$TypeCase[PlayableItemIdV1Proto.PlayableItemId.TypeCase.RADIO_SEED.ordinal()] = 3;
            } catch (NoSuchFieldError e31) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$PlayableItemIdV1Proto$PlayableItemId$TypeCase[PlayableItemIdV1Proto.PlayableItemId.TypeCase.ARTIST.ordinal()] = 4;
            } catch (NoSuchFieldError e32) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$identifiers$v1$PlayableItemIdV1Proto$PlayableItemId$TypeCase[PlayableItemIdV1Proto.PlayableItemId.TypeCase.TYPE_NOT_SET.ordinal()] = 5;
            } catch (NoSuchFieldError e33) {
            }
        }
    }

    static void setPodcastSeriesIdForItem(MatrixCursor cursor, Object[] row, PodcastSeriesIdV1Proto.PodcastSeriesId podcastSeriesId) {
        if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$identifiers$v1$PodcastSeriesIdV1Proto$PodcastSeriesId$TypeCase[podcastSeriesId.getTypeCase().ordinal()] == 1) {
            InnerjamParserUtils.setFieldInRow(cursor, row, podcastSeriesId.getCatalog().getMetajamCompactKey(), "series_metajam_id");
        } else {
            Log.w("PlayableItemIdParser", "PodcastSeriesId type not set");
        }
    }

    static void setPodlistIdForItem(MatrixCursor cursor, Object[] row, AudioListIdV1Proto.CuratedPodcastEpisodePlaylistId podlistId) {
        InnerjamParserUtils.setFieldInRow(cursor, row, podlistId.getMetajamCompactKey(), "podlist_metajam_id");
    }
}
