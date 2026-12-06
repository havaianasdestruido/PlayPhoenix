package com.google.android.music.browse;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.browse.BrowserUtil;
import com.google.android.music.document.Document;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamScreen;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.repositories.AdaptiveHomeContentProviderRepository;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class InnerjamToMediaItemMapper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.BROWSE);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getInnerjamRootMediaId(String clientPkgName, int uiModeType) {
        return Uri.parse("com.google.android.music.innerjam").buildUpon().appendQueryParameter("caller", clientPkgName).appendQueryParameter("uiModeType", String.valueOf(uiModeType)).toString();
    }

    static String getInnerjamModuleMediaId(Uri rootMediaId, String moduleToken, String version) {
        return rootMediaId.buildUpon().appendPath("module").appendQueryParameter("moduleToken", moduleToken).appendQueryParameter("version", version).toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.google.android.music.browse.BrowserUtil.InternalMediaItem> getInnerjamHomePageMediaItems(android.content.Context r16, com.google.android.music.provider.repositories.AdaptiveHomeContentProviderRepository r17, final android.net.Uri r18) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.browse.InnerjamToMediaItemMapper.getInnerjamHomePageMediaItems(android.content.Context, com.google.android.music.provider.repositories.AdaptiveHomeContentProviderRepository, android.net.Uri):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<InnerjamDocument> getDocumentsForInnerjamModule(AdaptiveHomeContentProviderRepository contentProviderRepository, String moduleToken, final Uri parentUri) {
        Preconditions.checkNotNull(parentUri);
        InnerjamScreen adaptiveHomeModuleByToken = contentProviderRepository.getAdaptiveHomeModuleByToken(getClientTypeFromUri(parentUri), moduleToken, parentUri.getQueryParameter("version"));
        if (adaptiveHomeModuleByToken != null && adaptiveHomeModuleByToken.getPageCount() >= 1 && !adaptiveHomeModuleByToken.getPage(0).getClusterList().isEmpty()) {
            return adaptiveHomeModuleByToken.getPage(0).getClusterList().get(0).getDocumentList();
        }
        Log.w("IJToMediaItemMapper", "Unexpected format for InnerjamScreen.");
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaId createMediaIdByDoc(final Document doc, final BrowserUtil.Options options, final TagNormalizer normalizer) {
        Uri uri;
        Uri uri2;
        if (LOGV) {
            String valueOf = String.valueOf(doc);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
            sb.append("createMediaIdByDoc, Document = ");
            sb.append(valueOf);
            Log.d("IJToMediaItemMapper", sb.toString());
        }
        boolean z = options.includeTracks && supportsTrackLevelData(doc.getType());
        MediaId newArtistMediaId = null;
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()]) {
            case 1:
                newArtistMediaId = MediaId.newArtistMediaId(doc.getArtistId(), doc.getArtistName(), doc.getArtistMetajamId(), z ? ArtistContract.getAudioByArtistUri(doc.getArtistId(), "name") : null);
                break;
            case 2:
                if (doc.getAlbumId() < 0) {
                    String albumMetajamId = doc.getAlbumMetajamId();
                    if (z) {
                        uri = AlbumContract.getAudioInNautilusAlbumUri(albumMetajamId);
                    } else {
                        uri = null;
                    }
                    newArtistMediaId = MediaId.newNautilusAlbumMediaId(normalizer, doc.getAlbumId(), albumMetajamId, doc.getAlbumName(), doc.getArtistName(), uri);
                    break;
                } else {
                    newArtistMediaId = MediaId.newAlbumMediaId(doc.getAlbumId(), doc.getAlbumMetajamId(), doc.getAlbumName(), z ? AlbumContract.getAudioInAlbumUri(doc.getAlbumId()) : null);
                    break;
                }
            case 3:
                if (MusicContent.Playlists.isSharedPlaylist(doc.getPlaylistType())) {
                    newArtistMediaId = MediaId.newSharedWithMePlaylistMediaId(doc.getPlaylistShareToken(), doc.getPlaylistName(), doc.getArtUrl(), z ? MusicContent.SharedWithMePlaylist.Members.getUri(doc.getPlaylistShareToken()) : null);
                    break;
                } else {
                    if (z) {
                        uri2 = MusicContent.Playlists.Members.getPlaylistItemsUri(doc.getId());
                    } else {
                        uri2 = null;
                    }
                    newArtistMediaId = MediaId.newPlaylistMediaId(doc.getId(), doc.getPlaylistName(), String.valueOf(doc.getPlaylistType()), uri2, doc.getPlaylistShareToken());
                    break;
                }
            case 4:
                if (doc.isImFeelingLuckyRadio()) {
                    newArtistMediaId = MediaId.newLuckyRadioMediaId();
                    break;
                } else {
                    String radioSeedId = doc.getRadioSeedId();
                    if (TextUtils.isEmpty(radioSeedId)) {
                        throw new IllegalArgumentException("No seed ID provided for radio document.");
                    }
                    newArtistMediaId = MediaId.newRadioMediaId(doc.getId(), doc.getRadioBylineText(), radioSeedId, String.valueOf(doc.getRadioSeedType()));
                    break;
                }
            case 5:
                newArtistMediaId = MediaId.newWoodstockMediaId(doc.getTrackMetajamId(), doc.getTitle(), null);
                break;
            case 6:
                newArtistMediaId = MediaId.newPodlistMediaId(doc.getTitle(), doc.getPodcastPodlistId());
                break;
            case 7:
                newArtistMediaId = MediaId.newPodcastSeriesMediaId(doc.getTitle(), doc.getPodcastEpisodeId());
                break;
            case 8:
                newArtistMediaId = MediaId.newPodcastSeriesMediaId(doc.getPodcastSeriesTitle(), doc.getPodcastSeriesId());
                break;
            default:
                String valueOf2 = String.valueOf(doc.getType().name());
                Log.w("IJToMediaItemMapper", valueOf2.length() != 0 ? "Cannot create mediaId. Type = ".concat(valueOf2) : new String("Cannot create mediaId. Type = "));
                break;
        }
        if (LOGV) {
            String valueOf3 = String.valueOf(newArtistMediaId);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 30);
            sb2.append("createMediaIdByDoc, MediaId = ");
            sb2.append(valueOf3);
            Log.d("IJToMediaItemMapper", sb2.toString());
        }
        return newArtistMediaId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.browse.InnerjamToMediaItemMapper$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.ARTIST.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_EPISODE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    static boolean supportsTrackLevelData(final Document.Type type) {
        return Document.Type.ALBUM == type || Document.Type.PLAYLIST == type;
    }

    private static ClientContextV1Proto.ClientType getClientTypeFromUri(Uri mediaId) {
        try {
            int parseInt = Integer.parseInt(mediaId.getQueryParameter("uiModeType"));
            if (parseInt != 3) {
                if (parseInt != 4) {
                    if (parseInt == 6) {
                        return ClientContextV1Proto.ClientType.ANDROID_WEAR;
                    }
                    return ClientContextV1Proto.ClientType.ANDROID;
                }
                return ClientContextV1Proto.ClientType.ANDROID_WEAR;
            }
            return ClientContextV1Proto.ClientType.ANDROID_AUTO;
        } catch (NumberFormatException e) {
            Log.w("IJToMediaItemMapper", "Uri provided did not have a valid UI_MODE_TYPE for mapping to ClientType.");
            return ClientContextV1Proto.ClientType.CLIENT_TYPE_UNSPECIFIED;
        }
    }
}
