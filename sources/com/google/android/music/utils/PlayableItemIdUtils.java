package com.google.android.music.utils;

import android.text.TextUtils;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.internal.play.music.identifiers.v1.AlbumReleaseIdV1Proto;
import com.google.internal.play.music.identifiers.v1.ArtistIdV1Proto;
import com.google.internal.play.music.identifiers.v1.AudioListIdV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.identifiers.v1.RadioSeedIdV1Proto;
import com.google.internal.play.music.identifiers.v1.TrackIdV1Proto;

/* loaded from: classes2.dex */
public class PlayableItemIdUtils {
    public static PlayableItemIdV1Proto.PlayableItemId newCatalogAlbumId(String metajamCompactKey) {
        return PlayableItemIdV1Proto.PlayableItemId.newBuilder().setAudioList(AudioListIdV1Proto.AudioListId.newBuilder().setAlbumRelease(AlbumReleaseIdV1Proto.AlbumReleaseId.newBuilder().setCatalog(AlbumReleaseIdV1Proto.CatalogAlbumReleaseId.newBuilder().setMetajamCompactKey(metajamCompactKey)))).build();
    }

    private static PlayableItemIdV1Proto.PlayableItemId newRadio(RadioSeedIdV1Proto.RadioSeedId radioSeedId) {
        return PlayableItemIdV1Proto.PlayableItemId.newBuilder().setRadioSeed(radioSeedId).build();
    }

    public static PlayableItemIdV1Proto.PlayableItemId newCatalogAlbumRadio(String metajamCompactKey) {
        return newRadio(RadioSeedIdV1Proto.RadioSeedId.newBuilder().setAlbumRelease(AlbumReleaseIdV1Proto.AlbumReleaseId.newBuilder().setCatalog(AlbumReleaseIdV1Proto.CatalogAlbumReleaseId.newBuilder().setMetajamCompactKey(metajamCompactKey))).build());
    }

    public static PlayableItemIdV1Proto.PlayableItemId newCatalogArtistRadio(String metajamCompactKey) {
        return newRadio(RadioSeedIdV1Proto.RadioSeedId.newBuilder().setArtist(ArtistIdV1Proto.ArtistId.newBuilder().setCatalog(ArtistIdV1Proto.CatalogArtistId.newBuilder().setMetajamCompactKey(metajamCompactKey))).build());
    }

    public static PlayableItemIdV1Proto.PlayableItemId newCatalogArtistShuffle(String metajamCompactKey) {
        return PlayableItemIdV1Proto.PlayableItemId.newBuilder().setArtist(ArtistIdV1Proto.ArtistId.newBuilder().setCatalog(ArtistIdV1Proto.CatalogArtistId.newBuilder().setMetajamCompactKey(metajamCompactKey))).build();
    }

    public static PlayableItemIdV1Proto.PlayableItemId newCuratedRadio(String metajamCompactKey) {
        return newRadio(RadioSeedIdV1Proto.RadioSeedId.newBuilder().setCurated(AudioListIdV1Proto.CuratedPlaylistId.newBuilder().setMetajamCompactKey(metajamCompactKey)).build());
    }

    public static PlayableItemIdV1Proto.PlayableItemId newIFLRadio() {
        return newRadio(RadioSeedIdV1Proto.RadioSeedId.newBuilder().setFeelingLucky(RadioSeedIdV1Proto.FeelingLuckySeedId.newBuilder().setFeelingLucky(RadioSeedIdV1Proto.FeelingLuckySeedId.FeelingLucky.IFL)).build());
    }

    public static PlayableItemIdV1Proto.PlayableItemId newUploadedTrackRadio(String lockerTrackId) {
        return newRadio(RadioSeedIdV1Proto.RadioSeedId.newBuilder().setTrack(TrackIdV1Proto.TrackId.newBuilder().setUploaded(TrackIdV1Proto.UploadedTrackId.newBuilder().setLockerId(lockerTrackId))).build());
    }

    public static PlayableItemIdV1Proto.PlayableItemId newPlaylist(String shareToken) {
        return PlayableItemIdV1Proto.PlayableItemId.newBuilder().setAudioList(AudioListIdV1Proto.AudioListId.newBuilder().setLockerPlaylist(AudioListIdV1Proto.LockerPlaylistId.newBuilder().setPlaylistToken(shareToken))).build();
    }

    public static PlayableItemIdV1Proto.PlayableItemId newCatalogTrackRadio(String metajamCompactKey) {
        return newRadio(RadioSeedIdV1Proto.RadioSeedId.newBuilder().setTrack(TrackIdV1Proto.TrackId.newBuilder().setCatalog(TrackIdV1Proto.CatalogTrackId.newBuilder().setMetajamCompactKey(metajamCompactKey))).build());
    }

    /* renamed from: com.google.android.music.utils.PlayableItemIdUtils$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.ARTIST.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.GENRE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALBUM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.NAUTILUS_GENRE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_GENRE.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.VIDEO.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.SITUATION.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_EPISODE.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.BROWSE_CATEGORY.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.HERO_VIEW.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.MBS_BROWSABLE_CARD.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
        }
    }

    public static PlayableItemIdV1Proto.PlayableItemId fromDocument(Document document) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
        if (i == 3) {
            if (TextUtils.isEmpty(document.getAlbumMetajamId())) {
                return null;
            }
            return newCatalogAlbumId(document.getAlbumMetajamId());
        } else if (i == 4) {
            if (TextUtils.isEmpty(document.getPlaylistShareToken())) {
                return null;
            }
            return newPlaylist(document.getPlaylistShareToken());
        } else if (i != 5) {
            return null;
        } else {
            String radioSeedId = document.getRadioSeedId();
            int radioSeedType = document.getRadioSeedType();
            switch (radioSeedType) {
                case 1:
                    return newUploadedTrackRadio(radioSeedId);
                case 2:
                    return newCatalogTrackRadio(radioSeedId);
                case 3:
                    return newCatalogAlbumRadio(radioSeedId);
                case 4:
                    return newCatalogArtistRadio(radioSeedId);
                case 5:
                    return null;
                case 6:
                    return newIFLRadio();
                case 7:
                    return newCatalogArtistShuffle(radioSeedId);
                case 8:
                    return null;
                case 9:
                    return newCuratedRadio(radioSeedId);
                default:
                    StringBuilder sb = new StringBuilder(88);
                    sb.append("Unable to convert document to playable item id: unsupported radio seed type: ");
                    sb.append(radioSeedType);
                    Log.w("PlayableItemIdUtils", sb.toString());
                    return null;
            }
        }
    }
}
