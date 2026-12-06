package com.google.android.music.ui.cardlib.utils;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.medialist.SongList;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;
import com.google.android.music.ui.playback.PlaybackUtils;
import com.google.android.music.ui.utils.UpsellDialogUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class DocumentPlayer {
    private final Context mContext;
    private final MusicEventLogger mLogger;
    private final MusicPreferences mMusicPreferences;
    private final PlaybackClientInterface mPlaybackClient;

    public DocumentPlayer(Context context, PlaybackClientInterface playbackClient, MusicPreferences preferences, MusicEventLogger logger) {
        this.mContext = context;
        this.mPlaybackClient = playbackClient;
        this.mMusicPreferences = preferences;
        this.mLogger = logger;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.cardlib.utils.DocumentPlayer$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 7;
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
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.GENRE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
        }
    }

    public static boolean documentTypeSupported(Document doc) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return true;
            default:
                return false;
        }
    }

    public boolean startPlayingDocument(Document doc, Optional<ContainerStartContext> containerStartContext) {
        if (doc.isRemoteSearchResult() && this.mMusicPreferences.isNonWoodstockUserAndEligibleForSubscription()) {
            UpsellDialogUtils.showUpsellDialog(doc, this.mContext, SignupNavigationContext.UPSELL_SEARCH_RESULT);
            return false;
        }
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()]) {
            case 1:
                return playRadioDocument(doc, containerStartContext);
            case 2:
                return playAlbumDocument(doc);
            case 3:
                return playArtistDocument(doc);
            case 4:
            case 7:
                return playPodcastDocument(doc);
            case 5:
            case 8:
            case 9:
            case 10:
                return playSonglist(doc);
            case 6:
                return playTrackDocument(doc);
            default:
                throw new UnsupportedOperationException("Attempting to play a Document not supported by this class");
        }
    }

    private boolean playRadioDocument(Document doc, Optional<ContainerStartContext> containerStartContext) {
        if (doc.isImFeelingLuckyRadio()) {
            if (MusicUtils.canStartImFeelingLucky(this.mContext)) {
                PlaybackUtils.playImFeelingLuckyRadio(this.mContext, false);
                return true;
            }
            this.mPlaybackClient.shuffleAllSongsOnDevice();
            return true;
        } else if (TextUtils.isEmpty(doc.getRadioRemoteId())) {
            PlaybackUtils.playRecommendedRadio(this.mContext, doc.getRadioSeedId(), doc.getRadioSeedType(), doc.getTitle(), doc.getArtUrl(), doc.getRadioContentCategory().orNull(), doc.getSearchEntryContext(), containerStartContext);
            return true;
        } else {
            PlaybackUtils.playRadio(this.mContext, doc.getId(), doc.getRadioSeedId(), doc.getTitle(), doc.getRadioContentCategory().orNull(), doc.getHasLocal());
            return true;
        }
    }

    private boolean playAlbumDocument(Document doc) {
        if (doc.isOwned(this.mMusicPreferences)) {
            this.mPlaybackClient.playSongList(doc.getSongList(this.mContext), doc.getTrackNumber());
            return true;
        }
        UpsellDialogUtils.showUpsellDialogForAlbums(doc, this.mContext);
        return false;
    }

    private boolean playArtistDocument(Document doc) {
        Context context = this.mContext;
        PlaybackUtils.playArtistShuffle(context, doc.getSongList(context), this.mMusicPreferences);
        return true;
    }

    private boolean playPodcastDocument(Document doc) {
        if (this.mMusicPreferences.isDownloadedOnlyMode() && !doc.getHasLocal()) {
            showNotAvailableToast();
            return false;
        }
        return playSonglist(doc);
    }

    private boolean playSonglist(Document doc) {
        SongList songList = doc.getSongList(this.mContext);
        if (songList != null) {
            this.mPlaybackClient.playSongList(songList);
            return true;
        }
        return false;
    }

    private boolean playTrackDocument(Document doc) {
        if (!doc.isNautilus()) {
            return playSonglist(doc);
        }
        new DocumentClickHandler(this.mContext, doc, null, this.mLogger, this.mMusicPreferences, this.mPlaybackClient).onClick(null);
        return true;
    }

    private void showNotAvailableToast() {
        Context context = this.mContext;
        Toast.makeText(context, context.getString(R.string.content_not_available_offline), 1).show();
    }
}
