package com.google.android.music.ui.cardlib.model;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.NautilusSingleSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.SoundSearchCardActivity;
import com.google.android.music.ui.TrackContainerActivity;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.cardlib.utils.DocumentPlayer;
import com.google.android.music.ui.dialogs.SoundSearchUnavailableTrackDialogFragment;
import com.google.android.music.ui.mylibrary.ArtistPageActivity;
import com.google.android.music.ui.mylibrary.GenreAlbumGridActivity;
import com.google.android.music.ui.mylibrary.PodcastEpisodeContainerActivity;
import com.google.android.music.ui.navigation.ShortcutTrampolineActivity;
import com.google.android.music.ui.playback.PlaybackUtils;
import com.google.android.music.ui.songza.SituationActivity;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.ui.utils.UpsellDialogUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.android.music.youtube.YouTubeUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.security.InvalidParameterException;

/* loaded from: classes2.dex */
public class DocumentClickHandler implements View.OnClickListener {
    private static final long MINIMUM_TAP_TIME_MILLIS = ViewConfiguration.getDoubleTapTimeout() * 2;
    private static long sLastTapTime;
    private final ContainerStartContext mContainerStartContext;
    private final Context mContext;
    private final Document mDoc;
    private final MusicEventLogger mMusicEventLogger;
    private final MusicPreferences mMusicPreferences;
    private final PlaybackClientInterface mPlaybackClient;

    public DocumentClickHandler(Context context, Document doc, ContainerStartContext containerStartContext, MusicEventLogger musicEventLogger, MusicPreferences musicPreferences, PlaybackClientInterface playbackClient) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(doc);
        Preconditions.checkNotNull(musicEventLogger);
        Preconditions.checkNotNull(musicPreferences);
        this.mContext = context;
        this.mDoc = doc;
        this.mContainerStartContext = containerStartContext;
        this.mMusicEventLogger = musicEventLogger;
        this.mMusicPreferences = musicPreferences;
        this.mPlaybackClient = playbackClient;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        onDocumentClick(v);
    }

    public void onDocumentClick(View view) {
        if (!debounceTap()) {
            return;
        }
        if (this.mDoc.isRemoteSearchResult() && this.mMusicPreferences.isNonWoodstockUserAndEligibleForSubscription()) {
            UpsellDialogUtils.showUpsellDialog(this.mDoc, this.mContext, SignupNavigationContext.UPSELL_SEARCH_RESULT);
            return;
        }
        switch (AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[this.mDoc.getType().ordinal()]) {
            case 1:
                onAlbumClicked(view);
                break;
            case 2:
                onArtistClicked();
                break;
            case 3:
                onPlaylistClicked();
                break;
            case 4:
                onTrackClicked();
                break;
            case 5:
                onGenreClicked();
                break;
            case 6:
                onRadioClicked();
                break;
            case 7:
                onSituationClicked();
                break;
            case 8:
                onNautilusGenreClicked(view);
                break;
            case 9:
            case 10:
                onAllSongsClicked();
                break;
            case 11:
                onVideoClicked();
                break;
            case 12:
                onBrowseCategoryClicked();
                break;
            case 13:
                onPodcastSeriesClicked();
                break;
            case 14:
                onPodcastEpisodeClicked();
                break;
            case 15:
                onPodcastPodlistClicked();
                break;
            default:
                throw new InvalidParameterException();
        }
        this.mMusicEventLogger.logCardClickedAsync(this.mDoc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.cardlib.model.DocumentClickHandler$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.GENRE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.SITUATION.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.NAUTILUS_GENRE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_ARTIST.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_GENRE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.VIDEO.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.BROWSE_CATEGORY.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_EPISODE.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
        }
    }

    private void onAlbumClicked(View view) {
        if (this.mDoc.isNautilus()) {
            if (this.mDoc.isOwned(this.mMusicPreferences)) {
                Context context = this.mContext;
                String albumMetajamId = this.mDoc.getAlbumMetajamId();
                Document document = this.mDoc;
                TrackContainerActivity.showNautilusAlbum(context, albumMetajamId, document, document.getTrackMetajamId(), view);
                return;
            }
            UpsellDialogUtils.showUpsellDialogForAlbums(this.mDoc, this.mContext);
            return;
        }
        TrackContainerActivity.showAlbum(this.mContext, this.mDoc.getAlbumId(), this.mDoc, true, view);
    }

    private void onArtistClicked() {
        if (this.mDoc.isNautilus()) {
            if (this.mMusicPreferences.isNautilusEnabled()) {
                ArtistPageActivity.showNautilusArtist(this.mContext, this.mDoc.getArtistMetajamId());
                return;
            } else {
                UpsellDialogUtils.showUpsellDialogForArtists(this.mDoc, this.mContext);
                return;
            }
        }
        ArtistPageActivity.showArtist(this.mContext, this.mDoc.getArtistId());
    }

    private void onPlaylistClicked() {
        if (this.mDoc.isNautilus() && !this.mMusicPreferences.isNautilusEnabled()) {
            UpsellDialogUtils.showUpsellDialogForPlaylists(this.mDoc, this.mContext);
        } else if (this.mDoc.getPlaylistType() == 50) {
            PlaybackUtils.launchSuggestedMixRadioPage(this.mContext, this.mDoc);
        } else if (this.mDoc.getPlaylistType() == 80) {
            if (this.mContext.getPackageManager().resolveActivity(new Intent("com.google.android.googlequicksearchbox.MUSIC_SEARCH"), 0) == null) {
                TrackContainerActivity.showPlaylist(this.mContext, this.mDoc);
            } else {
                openSoundSearch();
            }
        } else {
            TrackContainerActivity.showPlaylist(this.mContext, this.mDoc);
        }
    }

    private void onTrackClicked() {
        ContainerDescriptor containerDescriptor;
        SongList songList = null;
        if (this.mDoc.isFromSearch()) {
            if (this.mDoc.isNautilus()) {
                containerDescriptor = ContainerDescriptor.newSearchResultsDescriptor(this.mDoc.getTrackMetajamId(), this.mDoc.getSearchString());
            } else {
                containerDescriptor = ContainerDescriptor.newSearchResultsDescriptor(this.mDoc.getId(), this.mDoc.getSearchString());
            }
        } else if (!this.mDoc.isFromSoundSearch()) {
            containerDescriptor = null;
        } else if (this.mDoc.isNautilus()) {
            containerDescriptor = ContainerDescriptor.newSoundSearchResultContainerDescriptor(this.mDoc.getTrackMetajamId());
        } else {
            containerDescriptor = ContainerDescriptor.newSoundSearchResultContainerDescriptor(this.mDoc.getId());
        }
        if (this.mDoc.isNautilus()) {
            if (containerDescriptor == null) {
                containerDescriptor = ContainerDescriptor.newNautilusSingleSongDescriptor(this.mDoc.getTrackMetajamId(), this.mDoc.getTitle());
            }
            if (this.mDoc.isOwned(this.mMusicPreferences) && this.mDoc.isAvailableForSubscription()) {
                songList = new NautilusSingleSongList(containerDescriptor, this.mDoc.getTrackMetajamId(), this.mDoc.getTitle());
            } else if (this.mDoc.isFromSoundSearch()) {
                if (this.mDoc.isUnavailableSoundSearchResult(this.mMusicPreferences)) {
                    FragmentUtils.addFragment((FragmentActivity) this.mContext, SoundSearchUnavailableTrackDialogFragment.newInstance(this.mDoc), null);
                } else {
                    songList = new NautilusSingleSongList(containerDescriptor, this.mDoc.getTrackMetajamId(), this.mDoc.getTitle());
                }
            } else {
                UpsellDialogUtils.showUpsellDialogForTracks(this.mDoc, this.mContext);
            }
        } else {
            if (containerDescriptor == null) {
                containerDescriptor = ContainerDescriptor.newSingleSongDescriptor(this.mDoc.getId(), this.mDoc.getTitle());
            }
            songList = new SingleSongList(containerDescriptor, this.mDoc.getId(), this.mDoc.getTitle());
        }
        if (songList != null) {
            this.mPlaybackClient.playSongList(songList);
        }
    }

    private void onGenreClicked() {
        GenreAlbumGridActivity.showAlbumsOfGenre(this.mContext, this.mDoc.getId(), true);
    }

    private void onRadioClicked() {
        if (this.mDoc.getRadioSeedType() == 6) {
            if (Build.VERSION.SDK_INT >= 25) {
                ShortcutTrampolineActivity.logShortcutActionTaken(this.mContext, ShortcutTrampolineActivity.StaticShortcut.START_IFL);
            }
            new DocumentPlayer(this.mContext, this.mPlaybackClient, this.mMusicPreferences, this.mMusicEventLogger).startPlayingDocument(this.mDoc, Optional.fromNullable(this.mContainerStartContext));
        } else if (!TextUtils.isEmpty(this.mDoc.getRadioRemoteId())) {
            PlaybackUtils.launchRadioPage(this.mContext, this.mDoc.getId(), this.mDoc.getTitle(), this.mDoc);
        } else {
            PlaybackUtils.launchRecommendedRadioPage(this.mContext, this.mDoc.getRadioSeedId(), this.mDoc.getRadioSeedType(), this.mDoc.getTitle(), this.mDoc.getArtUrl(), this.mDoc.getRadioContentCategory().orNull(), Optional.fromNullable(this.mContainerStartContext), this.mDoc);
        }
    }

    private void onSituationClicked() {
        String situationId = this.mDoc.getSituationId();
        String title = this.mDoc.getTitle();
        String situationWideArtUrl = this.mDoc.getSituationWideArtUrl();
        SituationActivity.showSituation(this.mContext, situationId, title, this.mDoc.getDescription(), situationWideArtUrl);
    }

    private void onNautilusGenreClicked(View view) {
        String valueOf = String.valueOf(view);
        String valueOf2 = String.valueOf(this.mContext);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 150 + String.valueOf(valueOf2).length());
        sb.append("Unexpected click on Nautilus Genre. This will no-op to prevent a crash. Some additional information about what the card is is provided: view=");
        sb.append(valueOf);
        sb.append("mContext=");
        sb.append(valueOf2);
        Log.e("DocumentClickHandler", sb.toString());
    }

    private void onAllSongsClicked() {
        SongList songList = this.mDoc.getSongList(this.mContext);
        if (songList == null) {
            return;
        }
        this.mContext.startActivity(TrackContainerActivity.buildStartIntent(this.mContext, songList, this.mDoc));
    }

    private void onVideoClicked() {
        String videoId = this.mDoc.getVideoId();
        Account streamingAccount = UIStateManager.getInstance().getPrefs().getStreamingAccount();
        if (streamingAccount == null) {
            return;
        }
        YouTubeUtils.startVideo((Activity) this.mContext, videoId, streamingAccount.name, 0);
    }

    private void onBrowseCategoryClicked() {
        CategoryDocumentClickHandler.onClick(this.mContext, this.mDoc);
    }

    private void onPodcastSeriesClicked() {
        PodcastEpisodeContainerActivity.showSeries(this.mContext, this.mDoc.getPodcastSeriesId());
    }

    private void onPodcastEpisodeClicked() {
        PodcastEpisodeContainerActivity.showEpisode(this.mContext, this.mDoc.getPodcastEpisodeId(), false);
    }

    private void onPodcastPodlistClicked() {
        PodcastEpisodeContainerActivity.showPodlist(this.mContext, this.mDoc.getPodcastPodlistId());
    }

    private void openSoundSearch() {
        final PlaylistSongList playlistSongList = (PlaylistSongList) this.mDoc.getSongList(this.mContext);
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.cardlib.model.DocumentClickHandler.1
            private boolean mHasSongs;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mHasSongs = MusicContent.Playlists.Members.playlistHasItems(DocumentClickHandler.this.mContext, playlistSongList.getId(), false);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (this.mHasSongs) {
                    TrackContainerActivity.showPlaylist(DocumentClickHandler.this.mContext, DocumentClickHandler.this.mDoc);
                } else {
                    SoundSearchCardActivity.showSoundSearchTutorialCard(DocumentClickHandler.this.mContext);
                }
            }
        });
    }

    private static boolean debounceTap() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = sLastTapTime;
        if (j != 0 && elapsedRealtime - j < MINIMUM_TAP_TIME_MILLIS) {
            return false;
        }
        sLastTapTime = elapsedRealtime;
        return true;
    }
}
