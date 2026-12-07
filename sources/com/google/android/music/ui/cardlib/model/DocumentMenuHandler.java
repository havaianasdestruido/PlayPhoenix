package com.google.android.music.ui.cardlib.model;

import android.accounts.Account;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.Pair;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.download.IntentConstants;
import com.google.android.music.download.cache.ArtCacheService;
import com.google.android.music.download.cache.TrackCacheService;
import com.google.android.music.keepon.KeepOnException;
import com.google.android.music.keepon.models.KeepOnToggleResult;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.CachedMusicSongList;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.NautilusRadioStationSongList;
import com.google.android.music.medialist.NautilusSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SharedSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.playback2.client.PlaybackState;
import com.google.android.music.playback2.client.PlaybackStateListener;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.provider.contracts.PlaylistShareStateContract;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.store.AddToLibraryHelper;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.GPlusShareActivity;
import com.google.android.music.ui.ModifyPlaylistFragment;
import com.google.android.music.ui.MusicFragment;
import com.google.android.music.ui.TrackContainerActivity;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.adaptivehome.InnerjamContextMenuInjector;
import com.google.android.music.ui.cardlib.PlayCardMenuHandler;
import com.google.android.music.ui.cardlib.layout.LegacyPopupMenu;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.layout.PlayPopupMenu;
import com.google.android.music.ui.dialogs.AddToPlaylistFragment;
import com.google.android.music.ui.dialogs.DeleteDialogFragment;
import com.google.android.music.ui.dialogs.SharePlaylistDialogFragment;
import com.google.android.music.ui.keepon.KeepOnPhoneUserInterfaceHelper;
import com.google.android.music.ui.mylibrary.ArtistContainerFragment;
import com.google.android.music.ui.mylibrary.ArtistPageActivity;
import com.google.android.music.ui.mylibrary.MyLibraryFragment;
import com.google.android.music.ui.mylibrary.PodcastEpisodeContainerActivity;
import com.google.android.music.ui.mylibrary.PodcastEpisodeContainerFragment;
import com.google.android.music.ui.mylibrary.TrackContainerFragment;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.nowplaying2.NowPlayingControllerFragment;
import com.google.android.music.ui.playback.PlaybackUtils;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PermissionUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.android.music.youtube.YouTubeUtils;
import com.google.common.collect.Lists;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class DocumentMenuHandler implements DialogInterface.OnDismissListener, PlayCardMenuHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private static final LoggableHandler sMenuBuildingHandler = new LoggableHandler("DocumentMenuHandler");
    protected boolean mCanClearCache;
    protected boolean mCanFollowSharedPlaylist;
    protected boolean mCanTrackStartRadio;
    protected Activity mContext;
    protected final Document mDoc;
    private InnerjamContextMenuInjector mInnerjamContextMenuInjector;
    protected boolean mIsSelectedForOfflineCaching;
    protected KeepOnManager mKeepOnManager;
    protected int mKeepOnSupportStatus;
    protected final MusicFragment mMusicFragment;
    private PlayCardView mPlayCardView;
    private LegacyPopupMenu mPopupMenu;
    protected MusicPreferences mPreferences;
    protected boolean mSubscribed;

    /* loaded from: classes2.dex */
    public static class DocumentContextMenuDelegate implements PlayCardView.ContextMenuDelegate {
        private InnerjamContextMenuInjector mInnerjamContextMenuInjector;
        private DocumentMenuHandler mMenuHandler;
        private final MusicFragment mMusicFragment;

        public DocumentContextMenuDelegate(MusicFragment fragment) {
            this.mMusicFragment = fragment;
        }

        public DocumentContextMenuDelegate(MusicFragment fragment, InnerjamContextMenuInjector innerjamContextMenuInjector) {
            this.mInnerjamContextMenuInjector = innerjamContextMenuInjector;
            this.mMusicFragment = fragment;
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayCardView.ContextMenuDelegate
        public void onContextMenuPressed(PlayCardView cardView, View anchor) {
            DocumentMenuHandler documentMenuHandler = new DocumentMenuHandler(this.mMusicFragment, cardView.getDocument(), cardView, this.mInnerjamContextMenuInjector);
            this.mMenuHandler = documentMenuHandler;
            documentMenuHandler.showPopupMenu(anchor);
        }

        public void dismissContextMenu() {
            DocumentMenuHandler documentMenuHandler = this.mMenuHandler;
            if (documentMenuHandler != null) {
                documentMenuHandler.dismissPopupMenu();
                this.mMenuHandler = null;
            }
        }
    }

    public DocumentMenuHandler(MusicFragment fragment, Document doc, PlayCardView cardView) {
        this(fragment, doc, cardView, null);
    }

    public DocumentMenuHandler(MusicFragment fragment, Document doc, PlayCardView cardView, InnerjamContextMenuInjector innerjamContextMenuInjector) {
        this.mKeepOnSupportStatus = 0;
        this.mMusicFragment = fragment;
        this.mContext = fragment.getFragment().getActivity();
        this.mDoc = new Document(doc);
        this.mPlayCardView = cardView;
        this.mPreferences = UIStateManager.getInstance().getPrefs();
        this.mKeepOnManager = KeepOnManager.getInstance(fragment.getFragment().getContext().getApplicationContext());
        this.mInnerjamContextMenuInjector = innerjamContextMenuInjector;
    }

    public void dismissPopupMenu() {
        LegacyPopupMenu.dismiss();
        this.mPopupMenu = null;
    }

    @Override // com.google.android.music.ui.cardlib.PlayCardMenuHandler
    public void showPopupMenu(final View anchor) {
        LegacyPopupMenu createInstance = LegacyPopupMenu.createInstance(anchor);
        this.mPopupMenu = createInstance;
        if (createInstance == null) {
            return;
        }
        createInstance.setOnDismissListener(this);
        sMenuBuildingHandler.removeCallbacksAndMessages(null);
        sMenuBuildingHandler.post(new Runnable() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.1
            private final Runnable mTaskCompletedRunnable = new Runnable() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (DocumentMenuHandler.this.mPopupMenu == null) {
                        return;
                    }
                    DocumentMenuHandler.this.mContext = DocumentMenuHandler.this.mMusicFragment.getFragment().getActivity();
                    if (!MusicUtils.isContextValid(DocumentMenuHandler.this.mContext)) {
                        DocumentMenuHandler.this.dismissPopupMenu();
                        return;
                    }
                    ArrayList<PlayCardMenuHandler.MenuEntry> newArrayList = Lists.newArrayList();
                    DocumentMenuHandler.this.addMenuEntries(newArrayList);
                    if (newArrayList.isEmpty()) {
                        DocumentMenuHandler.this.dismissPopupMenu();
                        return;
                    }
                    for (final PlayCardMenuHandler.MenuEntry menuEntry : newArrayList) {
                        DocumentMenuHandler.this.mPopupMenu.addMenuItem(menuEntry.menuTitle, menuEntry.isEnabled, new PlayPopupMenu.OnActionSelectedListener() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.1.1.1
                            @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
                            public void onActionSelected() {
                                if (menuEntry.shouldRunAsync()) {
                                    MusicUtils.runAsync(new PlayCardMenuHandler.MenuTask(menuEntry));
                                } else {
                                    menuEntry.onActionSelected();
                                }
                            }
                        });
                    }
                    DocumentMenuHandler.this.mPopupMenu.show();
                }
            };

            @Override // java.lang.Runnable
            public void run() {
                DocumentMenuHandler documentMenuHandler = DocumentMenuHandler.this;
                documentMenuHandler.mContext = documentMenuHandler.mMusicFragment.getFragment().getActivity();
                if (!MusicUtils.isContextValid(DocumentMenuHandler.this.mContext)) {
                    return;
                }
                SongList songList = DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext);
                DocumentMenuHandler.this.mIsSelectedForOfflineCaching = false;
                if (Feature.get().isDownloadForOfflineUseAvailable(DocumentMenuHandler.this.mContext) && songList != null && songList.supportsOfflineCaching(DocumentMenuHandler.this.mContext)) {
                    try {
                        DocumentMenuHandler.this.mIsSelectedForOfflineCaching = DocumentMenuHandler.this.mKeepOnManager.queryItemStateForSongList(songList).getIsPinned();
                    } catch (KeepOnException e) {
                        Log.e("DocumentMenuHandler", String.format("Unable to if %s is selectedForOfflineCaching", songList), e);
                    }
                    DocumentMenuHandler documentMenuHandler2 = DocumentMenuHandler.this;
                    documentMenuHandler2.mKeepOnSupportStatus = documentMenuHandler2.mKeepOnManager.getKeepOnSupportStatus(DocumentMenuHandler.this.mContext, songList);
                }
                DocumentMenuHandler documentMenuHandler3 = DocumentMenuHandler.this;
                documentMenuHandler3.mCanTrackStartRadio = !documentMenuHandler3.getIsSideloaded();
                if (DocumentMenuHandler.this.mDoc.isNautilus()) {
                    if ((songList instanceof NautilusSongList) && !(songList instanceof NautilusArtistSongList)) {
                        boolean isAnyPersistentNautilusInLibrary = ((NautilusSongList) songList).isAnyPersistentNautilusInLibrary(DocumentMenuHandler.this.mContext);
                        DocumentMenuHandler.this.mDoc.setCanRemoveFromLibrary(isAnyPersistentNautilusInLibrary);
                        DocumentMenuHandler.this.mDoc.setCanAddToLibrary(!isAnyPersistentNautilusInLibrary);
                    }
                } else if (songList instanceof AlbumSongList) {
                    DocumentMenuHandler.this.mDoc.setCanRemoveFromLibrary(((AlbumSongList) songList).hasPersistentNautilus(DocumentMenuHandler.this.mContext));
                }
                if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                    DocumentMenuHandler.this.mDoc.setCanRemoveFromLibrary(DocumentMenuHandler.this.getIsAllNautilus());
                }
                if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.RADIO) {
                    boolean isRadioInLibrary = MusicContent.RadioStations.isRadioInLibrary(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getRadioSeedId(), DocumentMenuHandler.this.mDoc.getRadioSeedType());
                    DocumentMenuHandler.this.mDoc.setCanAddToLibrary(!isRadioInLibrary);
                    DocumentMenuHandler.this.mDoc.setCanRemoveFromLibrary(isRadioInLibrary);
                    long radioIdIfAvailable = MusicContent.RadioStations.getRadioIdIfAvailable(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getRadioSeedId(), DocumentMenuHandler.this.mDoc.getRadioSeedType());
                    if (radioIdIfAvailable == -1 && (songList instanceof NautilusRadioStationSongList)) {
                        DocumentMenuHandler.this.mDoc.setIsNautilus(true);
                    }
                    DocumentMenuHandler.this.mDoc.setId(radioIdIfAvailable);
                    if (DocumentMenuHandler.this.mDoc.getRadioSeedType() == 1 && TextUtils.isEmpty(DocumentMenuHandler.this.mDoc.getRadioTrackSeedMetajamId())) {
                        DocumentMenuHandler.this.mDoc.setRadioTrackSeedMetajamId(MusicContent.RadioStations.getTrackMetajamIdFromLockerId(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getRadioSeedId()));
                    }
                }
                if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.PODCAST_EPISODE && DocumentMenuHandler.this.mDoc.getPodcastSeriesId() == null) {
                    DocumentMenuHandler.this.mDoc.setPodcastSeriesId(PodcastUtils.getSeriesIdForEpisode(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getPodcastEpisodeId()));
                }
                if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.PODCAST_SERIES || DocumentMenuHandler.this.mDoc.getType() == Document.Type.PODCAST_EPISODE) {
                    DocumentMenuHandler documentMenuHandler4 = DocumentMenuHandler.this;
                    documentMenuHandler4.mSubscribed = PodcastUtils.isSeriesSubscribed(documentMenuHandler4.mContext, DocumentMenuHandler.this.mDoc.getPodcastSeriesId());
                }
                DocumentMenuHandler.this.mCanFollowSharedPlaylist = false;
                if (songList instanceof SharedWithMeSongList) {
                    DocumentMenuHandler documentMenuHandler5 = DocumentMenuHandler.this;
                    documentMenuHandler5.mCanFollowSharedPlaylist = ((SharedWithMeSongList) songList).canFollow(documentMenuHandler5.mContext);
                }
                DocumentMenuHandler.this.mCanClearCache = false;
                if (songList instanceof CachedMusicSongList) {
                    DocumentMenuHandler.this.mCanClearCache = true;
                }
                if (songList != null) {
                    DocumentMenuHandler.this.mDoc.setHasPlayableContent(songList.containsPlayableItems(DocumentMenuHandler.this.mContext));
                }
                MusicUtils.runOnUiThread(this.mTaskCompletedRunnable, DocumentMenuHandler.this.mContext);
            }
        });
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        dismissPopupMenu();
    }

    public void addMenuEntries(List<PlayCardMenuHandler.MenuEntry> entries) {
        if (LOGV) {
            String valueOf = String.valueOf(this.mDoc);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
            sb.append("Displaying menu for: ");
            sb.append(valueOf);
            Log.d("DocumentMenuHandler", sb.toString());
        }
        Resources resources = this.mContext.getResources();
        InnerjamContextMenuInjector innerjamContextMenuInjector = this.mInnerjamContextMenuInjector;
        if (innerjamContextMenuInjector != null) {
            innerjamContextMenuInjector.inject(entries);
        }
        boolean z = false;
        if (this.mDoc.getType() == Document.Type.ALBUM) {
            if (!((this.mDoc.getAlbumId() == 0 || TextUtils.isEmpty(this.mDoc.getAlbumMetajamId())) ? true : true)) {
                addStartRadio(resources, entries);
                addStartWSInstantMix(resources, entries);
            }
            addShuffleEntry(resources, entries);
            addPlayNextEntry(resources, entries);
            addAddToQueueEntry(resources, entries);
            addAddToPlaylist(resources, entries);
            addKeepOnDeviceEntry(resources, entries);
            addGoToArtist(resources, entries);
            addAddToMyLibraryEntry(resources, entries);
            addRemoveFromLibraryEntry(resources, entries);
            addShareAlbumEntry(resources, entries);
            addShopArtistEntry(resources, entries);
            addBuyEntry(resources, entries);
            addDismissEntry(resources, entries);
        } else if (this.mDoc.getType() == Document.Type.ARTIST) {
            if (!((this.mDoc.getArtistId() == 0 || TextUtils.isEmpty(this.mDoc.getArtistMetajamId())) ? true : true)) {
                addStartRadio(resources, entries);
                addStartWSInstantMix(resources, entries);
                addShopArtistEntry(resources, entries);
                addShareArtistEntry(resources, entries);
            }
            addShuffleArtistEntry(resources, entries);
        } else if (this.mDoc.getType() == Document.Type.PLAYLIST) {
            int playlistType = this.mDoc.getPlaylistType();
            if (Document.isRadioSupportedForPlaylistType(this.mContext, playlistType)) {
                addStartRadio(resources, entries);
                addStartWSInstantMix(resources, entries);
            }
            if (playlistType != 50) {
                addShuffleEntry(resources, entries);
                addPlayNextEntry(resources, entries);
                addAddToQueueEntry(resources, entries);
            }
            if (!this.mDoc.isNautilus() && (playlistType == 0 || playlistType == 100 || playlistType == 80 || playlistType == 71)) {
                addKeepOnDeviceEntry(resources, entries);
            }
            addAddToPlaylist(resources, entries);
            if (this.mDoc.getPlaylistType() == 0) {
                addEditPlaylist(resources, entries);
            }
            addSharePlaylistEntry(resources, entries);
            addDeleteEntry(resources, entries);
            if (this.mDoc.getPlaylistType() == 70) {
                addFollowSharedPlaylist(resources, entries);
                addKeepOnDeviceEntry(resources, entries);
            }
            addClearCacheEntry(resources, entries);
            addDismissEntry(resources, entries);
        } else if (this.mDoc.getType() == Document.Type.TRACK) {
            if (this.mCanTrackStartRadio) {
                addStartRadio(resources, entries);
                addStartWSInstantMix(resources, entries);
            }
            addPlayNextEntry(resources, entries);
            addAddToQueueEntry(resources, entries);
            addAddToPlaylist(resources, entries);
            addGoToArtist(resources, entries);
            addGoToAlbum(resources, entries);
            addAddToMyLibraryEntry(resources, entries);
            addDeleteEntry(resources, entries);
            addWatchVideo(resources, entries);
            addShareTrackEntry(resources, entries);
            addShopArtistEntry(resources, entries);
            addBuyEntry(resources, entries);
            if (this.mPreferences.isFindVideoEnabled() && !shouldHideForWoodstock()) {
                addFindVideo(resources, entries);
            }
        } else if (this.mDoc.getType() == Document.Type.GENRE) {
            if (isShowingMyLibrary()) {
                addPlayNextEntry(resources, entries);
                addAddToQueueEntry(resources, entries);
            }
        } else if (this.mDoc.getType() == Document.Type.RADIO) {
            addKeepOnDeviceEntry(resources, entries);
            if (this.mDoc.isArtistRadioSeedType()) {
                addGoToArtist(resources, entries);
            }
            addGoToAlbum(resources, entries);
            addAddToMyLibraryEntry(resources, entries);
            addRemoveFromLibraryEntry(resources, entries);
            addShareRadioEntry(this.mContext, resources, entries);
            addDismissEntry(resources, entries);
        } else if (this.mDoc.getType() == Document.Type.SITUATION) {
            addShareSituationEntry(resources, entries);
        } else if (this.mDoc.getType() == Document.Type.PODCAST_EPISODE) {
            addKeepOnDeviceEntry(resources, entries);
            addSubscribeEntry(resources, entries);
            addGoToPodcastSeries(resources, entries);
            addShareEpisodeEntry(resources, entries);
        } else if (this.mDoc.getType() == Document.Type.PODCAST_SERIES) {
            addSubscribeEntry(resources, entries);
            addShareSeriesEntry(resources, entries);
            addDismissEntry(resources, entries);
        } else if (this.mDoc.getType() == Document.Type.PODCAST_PODLIST) {
            addSharePodlistEntry(resources, entries);
            addDismissEntry(resources, entries);
        } else {
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    private <T extends Fragment> boolean isSubFragmentOf(Class<T> fragmentClass) {
        for (Fragment fragment = this.mMusicFragment.getFragment(); fragment != null; fragment = fragment.getParentFragment()) {
            if (fragmentClass.isInstance(fragment)) {
                return true;
            }
        }
        return false;
    }

    private boolean isShowingMyLibrary() {
        return isSubFragmentOf(MyLibraryFragment.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getIsAllNautilus() {
        boolean z = true;
        boolean z2 = false;
        String[] strArr = {"isAllPersistentNautilus"};
        if (!this.mDoc.isNautilus()) {
            ColumnIndexableCursor query = MusicUtils.query(this.mContext, AudioContract.getAudioUri(this.mDoc.getId()), strArr, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        if (query.getInt(0) == 0) {
                            z = false;
                        }
                        z2 = z;
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
            long id = this.mDoc.getId();
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown track id: ");
            sb.append(id);
            Log.e("DocumentMenuHandler", sb.toString());
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getIsSideloaded() {
        long j;
        Uri audioUri;
        boolean z = false;
        if (this.mDoc.getId() < 0 || this.mDoc.isNautilus() || !this.mDoc.getHasLocal()) {
            return false;
        }
        String[] strArr = {"hasRemote"};
        int i = AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[this.mDoc.getType().ordinal()];
        if (i == 1) {
            long id = this.mDoc.getId();
            j = id;
            audioUri = AudioContract.getAudioUri(id);
        } else if (i == 2) {
            long albumId = this.mDoc.getAlbumId();
            j = albumId;
            audioUri = AlbumContract.getAlbumsUri(albumId);
        } else if (i != 3) {
            return false;
        } else {
            long artistId = this.mDoc.getArtistId();
            j = artistId;
            audioUri = ArtistContract.getArtistsUri(artistId);
        }
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, audioUri, strArr, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    if (query.getInt(0) == 0) {
                        z = true;
                    }
                    return z;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        StringBuilder sb = new StringBuilder(41);
        sb.append("Unknown document id: ");
        sb.append(j);
        Log.e("DocumentMenuHandler", sb.toString());
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.cardlib.model.DocumentMenuHandler$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.TRACK.ordinal()] = 1;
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
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private boolean shouldHideGoToAlbum() {
        boolean isSubFragmentOf = isSubFragmentOf(TrackContainerFragment.class);
        if (this.mDoc.isNautilus()) {
            String albumMetajamId = this.mMusicFragment.getAlbumMetajamId();
            String albumMetajamId2 = this.mDoc.getAlbumMetajamId();
            return TextUtils.isEmpty(albumMetajamId2) || (isSubFragmentOf && albumMetajamId != null && albumMetajamId.equals(albumMetajamId2)) || this.mPreferences.isWoodstockEnabled();
        }
        long albumId = this.mMusicFragment.getAlbumId();
        long albumId2 = this.mDoc.getAlbumId();
        return albumId2 == -1 || (isSubFragmentOf && albumId == albumId2);
    }

    private boolean shouldHideGoToArtist() {
        if (this.mDoc.getType() == Document.Type.PODCAST_EPISODE || this.mDoc.getType() == Document.Type.PODCAST_PODLIST || this.mDoc.getType() == Document.Type.PODCAST_SERIES) {
            return true;
        }
        boolean isSubFragmentOf = isSubFragmentOf(ArtistContainerFragment.class);
        if (this.mDoc.isNautilus()) {
            String artistMetajamId = this.mMusicFragment.getArtistMetajamId();
            return (isSubFragmentOf && artistMetajamId != null && artistMetajamId.equals(this.mDoc.getArtistMetajamId())) || this.mPreferences.isWoodstockEnabled() || this.mPreferences.isDownloadedOnlyMode();
        }
        long artistId = this.mMusicFragment.getArtistId();
        long artistId2 = this.mDoc.getArtistId();
        if (artistId2 != -1) {
            return isSubFragmentOf && artistId == artistId2;
        }
        return true;
    }

    private boolean shouldHideGoToPodcastSeries() {
        return TextUtils.isEmpty(this.mDoc.getPodcastSeriesId()) || isSubFragmentOf(PodcastEpisodeContainerFragment.class);
    }

    private boolean isShowingPlayQueue() {
        return isSubFragmentOf(NowPlayingControllerFragment.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startVideo() {
        String videoId = this.mDoc.getVideoId();
        Account streamingAccount = this.mPreferences.getStreamingAccount();
        if (streamingAccount == null) {
            Log.e("DocumentMenuHandler", "Missing account");
        } else {
            YouTubeUtils.startVideo(this.mContext, videoId, streamingAccount.name, 0);
        }
    }

    private boolean shouldHideForWoodstock() {
        return this.mDoc.isNautilus() && this.mPreferences.isWoodstockEnabled();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addAddToPlaylist(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        SongList songList = this.mDoc.getSongList(this.mContext);
        if (songList != null && songList.supportsAppendToPlaylist() && !shouldHideForWoodstock()) {
            entries.add(new AddToPlaylist(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addEditPlaylist(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        entries.add(new EditPlaylist(res));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addSharePlaylistEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (isSharePlaylistAvailable()) {
            entries.add(new SharePlaylist(res));
        }
    }

    protected boolean isSharePlaylistAvailable() {
        if (Factory.getNetworkConnectivityMonitor(this.mContext).isConnected()) {
            int playlistType = this.mDoc.getPlaylistType();
            return playlistType != 0 ? playlistType == 70 || playlistType == 71 : this.mDoc.getSourceAccount() != 0 && Feature.get().isMyPlaylistSharingEnabled(this.mContext);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDownloadedOnlyMode() {
        return Factory.getMusicPreferences(this.mContext).isDownloadedOnlyMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotAvailableToast() {
        Activity activity = this.mContext;
        Toast.makeText(activity, activity.getString(R.string.content_not_available_offline), 1).show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addAddToMyLibraryEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mDoc.canAddToLibrary()) {
            if (!shouldHideForWoodstock() || this.mDoc.getType() == Document.Type.RADIO) {
                entries.add(new AddToMyLibrary(res));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addFindVideo(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        entries.add(new FindVideo(res));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addFollowSharedPlaylist(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mCanFollowSharedPlaylist) {
            entries.add(new FollowPlaylist(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addPlayNextEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        PlaybackState playbackState = PlaybackClient.getInstance(this.mContext).getPlaybackState();
        if (this.mDoc.hasPlayableContent() && !shouldHideForWoodstock() && playbackState.isQueueEnabled) {
            entries.add(new PlayNext(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addKeepOnDeviceEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mKeepOnSupportStatus == 2) {
            entries.add(new KeepOnDevice(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addClearCacheEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mCanClearCache) {
            entries.add(new AddClearCache(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addAddToQueueEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        PlaybackState playbackState = PlaybackClient.getInstance(this.mContext).getPlaybackState();
        if (this.mDoc.hasPlayableContent() && !shouldHideForWoodstock() && !isShowingPlayQueue() && playbackState.isQueueEnabled) {
            entries.add(new AddToQueue(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addShuffleEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!shouldHideForWoodstock() && this.mDoc.hasPlayableContent()) {
            entries.add(new Shuffle(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addDeleteEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.UNKNOWN_CLICKED_OPTION;
        if (shouldHideForWoodstock()) {
            return;
        }
        int i = 0;
        if (this.mDoc.getType() == Document.Type.TRACK) {
            MediaList fragmentMediaList = this.mMusicFragment.getFragmentMediaList();
            if (fragmentMediaList instanceof CaqPlayQueueSongList) {
                i = R.string.athome_remove_menu;
                clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.REMOVE_FROM_QUEUE;
            } else {
                if (fragmentMediaList instanceof PlaylistSongList) {
                    PlaylistSongList playlistSongList = (PlaylistSongList) fragmentMediaList;
                    if (playlistSongList.getPlaylistType() != 71 && playlistSongList.getPlaylistType() != 80) {
                        i = R.string.remove_from_playlist;
                        clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.DELETE;
                    }
                }
                if (!(fragmentMediaList instanceof SharedSongList)) {
                    if (this.mDoc.canRemoveFromLibrary()) {
                        i = R.string.menu_remove_from_my_library;
                        clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.REMOVE_FROM_MY_LIBRARY;
                    } else if (!this.mDoc.isNautilus()) {
                        i = R.string.menu_delete;
                        clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.DELETE;
                    }
                }
            }
        } else if (this.mDoc.getType() == Document.Type.PLAYLIST) {
            int playlistType = this.mDoc.getPlaylistType();
            if (playlistType == 0 || playlistType == 1) {
                i = R.string.menu_delete;
                clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.DELETE;
            } else if (playlistType != 50 && playlistType != 51 && playlistType != 70) {
                if (playlistType == 71) {
                    i = R.string.unsubscribe_playlist;
                    clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.UNSUBSCRIBE_FROM_PLAYLIST;
                } else if (playlistType != 80 && playlistType != 100) {
                    int playlistType2 = this.mDoc.getPlaylistType();
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Unexpected playlist type: ");
                    sb.append(playlistType2);
                    Log.wtf("DocumentMenuHandler", sb.toString());
                }
            }
        } else if (this.mDoc.getType() != Document.Type.RADIO) {
            i = R.string.menu_delete;
            clickedOption = PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.DELETE;
        }
        if (i != 0) {
            entries.add(new Delete(res, i, clickedOption));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addRemoveFromLibraryEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mDoc.canRemoveFromLibrary() && !shouldHideForWoodstock()) {
            entries.add(new RemoveFromMyLibrary(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addSharePodcastEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        entries.add(new Share(res));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addShareTrackEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mPreferences.isNautilusEnabled() || this.mPreferences.isWoodstockEnabled()) {
            if (!TextUtils.isEmpty(this.mDoc.getTrackMetajamId())) {
                entries.add(new Share(res));
            }
        } else if (this.mDoc.getSongStoreId() != null && GPlusShareActivity.isSharingSupported(this.mContext)) {
            entries.add(new Share(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addShareAlbumEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mPreferences.isNautilusOrWoodstockUser() && !TextUtils.isEmpty(this.mDoc.getAlbumMetajamId())) {
            entries.add(new Share(res));
        }
    }

    protected void addShareArtistEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mPreferences.isNautilusOrWoodstockUser() && !TextUtils.isEmpty(this.mDoc.getArtistMetajamId())) {
            entries.add(new Share(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addShareRadioEntry(Context context, Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mPreferences.isNautilusOrWoodstockUser() && this.mDoc.isRadioSharable(context)) {
            entries.add(new ShareRadio(res));
        }
    }

    protected void addShareSituationEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mPreferences.isNautilusOrWoodstockUser() && this.mDoc.isNautilus()) {
            entries.add(new Share(res));
        }
    }

    protected void addShareSeriesEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!TextUtils.isEmpty(this.mDoc.getPodcastSeriesId())) {
            entries.add(new Share(res));
        }
    }

    protected void addShareEpisodeEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!TextUtils.isEmpty(this.mDoc.getPodcastEpisodeId())) {
            entries.add(new Share(res));
        }
    }

    protected void addSharePodlistEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!TextUtils.isEmpty(this.mDoc.getPodcastPodlistId())) {
            entries.add(new Share(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addGoToAlbum(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!shouldHideGoToAlbum()) {
            entries.add(new GoToAlbum(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addGoToArtist(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!shouldHideGoToArtist()) {
            entries.add(new GoToArtist(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addStartRadio(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        PlayCardMenuHandler.MenuEntry startRadio;
        if (!this.mPreferences.hasStreamingAccount() || this.mDoc.getType() == Document.Type.PODCAST_EPISODE || this.mDoc.getType() == Document.Type.PODCAST_SERIES || this.mDoc.getType() == Document.Type.UNKNOWN) {
            return;
        }
        if (this.mPreferences.displayRadioAsInstantMix()) {
            startRadio = new StartInstantMix(this, res);
        } else {
            startRadio = new StartRadio(res);
        }
        entries.add(startRadio);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addStartWSInstantMix(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!this.mPreferences.isWoodstockEnabled() || this.mDoc.isNautilus()) {
            return;
        }
        entries.add(new StartWSInstantMix(res));
    }

    protected void addWatchVideo(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (Feature.get().isYouTubeContentAvailableAndNotCasting(this.mContext) && !TextUtils.isEmpty(this.mDoc.getVideoId()) && !shouldHideForWoodstock()) {
            entries.add(new WatchVideo(res));
        }
    }

    protected void addShuffleArtistEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mPreferences.hasStreamingAccount()) {
            entries.add(new ShuffleArtist(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addBuyEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mPreferences.isNautilusOrWoodstockUser() && !TextUtils.isEmpty(this.mDoc.getAlbumMetajamId())) {
            entries.add(new Buy(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addShopArtistEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if ((this.mPreferences.hasStreamingAccount() && !this.mPreferences.isNautilusEnabled()) && !shouldHideForWoodstock()) {
            entries.add(new ShopArtist(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addGoToPodcastSeries(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!shouldHideGoToPodcastSeries()) {
            entries.add(new GoToPodcastSeries(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addSubscribeEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!TextUtils.isEmpty(this.mDoc.getPodcastSeriesId())) {
            if (!this.mSubscribed) {
                entries.add(new Subscribe(res, this.mContext, this.mDoc));
            } else {
                entries.add(new ManageSubscription(res, this.mContext, this.mDoc));
            }
        }
    }

    protected void addDismissEntry(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (this.mDoc.getCanDismiss() && !shouldHideForWoodstock()) {
            entries.add(new Dismiss(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ShuffleArtist extends PlayCardMenuHandler.AsyncMenuEntry {
        ShuffleArtist(Resources res) {
            super(res, R.id.menu_shuffle_artist, R.string.menu_shuffle_artist, !DocumentMenuHandler.this.isDownloadedOnlyMode());
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.SHUFFLE_ARTIST);
            if (DocumentMenuHandler.this.isDownloadedOnlyMode()) {
                DocumentMenuHandler.this.showNotAvailableToast();
            } else if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ARTIST) {
                PlaybackUtils.playArtistShuffle(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext), UIStateManager.getInstance(DocumentMenuHandler.this.mContext).getPrefs());
            } else {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class StartRadio extends PlayCardMenuHandler.AsyncMenuEntry {
        StartRadio(Resources res) {
            super(res, R.id.menu_start_radio, R.string.menu_start_radio, !DocumentMenuHandler.this.isDownloadedOnlyMode());
        }

        StartRadio(Resources res, int menu, int text) {
            super(res, menu, text, !DocumentMenuHandler.this.isDownloadedOnlyMode());
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.START_RADIO);
            if (DocumentMenuHandler.this.isDownloadedOnlyMode()) {
                DocumentMenuHandler.this.showNotAvailableToast();
                return;
            }
            PlaybackUtils.playRadio(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class StartInstantMix extends StartRadio {
        StartInstantMix(final DocumentMenuHandler this$0, Resources res) {
            super(res, R.id.menu_start_instant_mix, R.string.menu_start_instant_mix);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class StartWSInstantMix extends PlayCardMenuHandler.AsyncMenuEntry {
        StartWSInstantMix(Resources res) {
            super(res, R.id.menu_start_instant_mix, R.string.menu_start_instant_mix, !DocumentMenuHandler.this.isDownloadedOnlyMode());
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.START_WS_INSTANT_MIX);
            if (DocumentMenuHandler.this.isDownloadedOnlyMode()) {
                DocumentMenuHandler.this.showNotAvailableToast();
                return;
            }
            SongList songList = DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext);
            if (DocumentMenuHandler.this.mPreferences.isDownloadedOnlyMode()) {
                PlaybackClient.getInstance(DocumentMenuHandler.this.mContext).playSongList(songList, 0, true, true);
            } else {
                PlaybackUtils.playWSInstantMix(DocumentMenuHandler.this.mContext, songList, DocumentMenuHandler.this.mPreferences);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class WatchVideo extends PlayCardMenuHandler.UIThreadMenuEntry {
        WatchVideo(Resources res) {
            super(res, R.id.menu_start_video, R.string.menu_start_video);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.WATCH_VIDEO);
            DocumentMenuHandler.this.startVideo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class PlayNext extends PlayCardMenuHandler.UIThreadMenuEntry {
        PlayNext(Resources res) {
            super(res, R.id.menu_play_next, R.string.menu_play_next);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            int i;
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.PLAY_NEXT);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ARTIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALL_SONGS_ARTIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.PLAYLIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK || DocumentMenuHandler.this.mDoc.getType() == Document.Type.GENRE || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALL_SONGS_GENRE) {
                SongList songList = DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext);
                if (DocumentMenuHandler.this.mDoc.getQueueItemId() == -1) {
                    i = -1;
                } else {
                    i = DocumentMenuHandler.this.mDoc.getPosition();
                }
                PlaybackClientInterface playbackClient = PlaybackClient.getInstance(DocumentMenuHandler.this.mContext);
                if (i == -1) {
                    playbackClient.playNext(songList);
                    return;
                }
                int i2 = playbackClient.getPlaybackState().queuePosition;
                if (i == i2) {
                    playbackClient.playNext(songList);
                    return;
                }
                if (i2 <= i) {
                    i2++;
                }
                playbackClient.moveItem(i, i2);
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Shuffle extends PlayCardMenuHandler.UIThreadMenuEntry {
        Shuffle(Resources res) {
            super(res, R.id.menu_shuffle, R.string.shuffle);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.SHUFFLE);
            PlaybackClient.getInstance(DocumentMenuHandler.this.mContext).playSongList(DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext), 0, true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AddToQueue extends PlayCardMenuHandler.UIThreadMenuEntry {
        AddToQueue(Resources res) {
            super(res, R.id.menu_add_to_queue, R.string.add_to_queue);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.ADD_TO_QUEUE);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ARTIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALL_SONGS_ARTIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.PLAYLIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK || DocumentMenuHandler.this.mDoc.getType() == Document.Type.GENRE || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALL_SONGS_GENRE) {
                PlaybackClient.getInstance(DocumentMenuHandler.this.mContext).addToQueue(DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext));
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class FindVideo extends PlayCardMenuHandler.UIThreadMenuEntry {
        FindVideo(Resources res) {
            super(res, R.id.menu_find_video, R.string.menu_find_video);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                MusicUtils.startVideoSearchActivity(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getTitle(), DocumentMenuHandler.this.mDoc.getArtistName());
            } else {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AddClearCache extends PlayCardMenuHandler.AsyncMenuEntry {
        public AddClearCache(Resources res) {
            super(res, R.id.menu_clear_cache, R.string.menu_clear_cache);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            TrackCacheService.clearCache(DocumentMenuHandler.this.mContext);
            ArtCacheService.clearCache(DocumentMenuHandler.this.mContext);
            Toast.makeText(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mContext.getResources().getString(R.string.clearing_cache), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AddToPlaylist extends PlayCardMenuHandler.UIThreadMenuEntry {
        AddToPlaylist(Resources res) {
            super(res, R.id.menu_add_to_playlist, R.string.add_to_playlist);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.ADD_TO_PLAYLIST);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ARTIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALL_SONGS_ARTIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.PLAYLIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.GENRE || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALL_SONGS_GENRE || DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                FragmentActivity activity = DocumentMenuHandler.this.mMusicFragment.getFragment().getActivity();
                if (MusicUtils.isContextValid(activity)) {
                    FragmentUtils.addFragment(activity, AddToPlaylistFragment.createInstance(DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext), DocumentMenuHandler.this.mDoc.getType() == Document.Type.PLAYLIST ? DocumentMenuHandler.this.mDoc.getId() : -1L), null);
                    return;
                }
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class EditPlaylist extends PlayCardMenuHandler.UIThreadMenuEntry {
        EditPlaylist(Resources res) {
            super(res, R.id.menu_edit_playlist, R.string.edit_playlist);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.EDIT_PLAYLIST);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.PLAYLIST) {
                FragmentActivity activity = DocumentMenuHandler.this.mMusicFragment.getFragment().getActivity();
                if (MusicUtils.isContextValid(activity)) {
                    ModifyPlaylistFragment.editPlaylistDialog((PlaylistSongList) DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext), !UIStateManager.getInstance().getPrefs().hasStreamingAccount() || DocumentMenuHandler.this.mDoc.getSourceAccount() == 0).show(activity.getSupportFragmentManager(), "ModifyPlaylistFragment");
                    return;
                }
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class FollowPlaylist extends PlayCardMenuHandler.AsyncMenuEntry {
        FollowPlaylist(Resources res) {
            super(res, R.id.menu_follow_playlist, R.string.follow__playlist);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.SUBSCRIBE_TO_PLAYLIST);
            SongList songList = DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext);
            if (songList == null) {
                Log.w("DocumentMenuHandler", "SongList was null");
            } else if (!(songList instanceof SharedWithMeSongList)) {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type");
            } else {
                ((SharedWithMeSongList) songList).followPlaylist(DocumentMenuHandler.this.mContext);
                Toast.makeText(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mContext.getString(R.string.followed_playlist), 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ShopArtist extends PlayCardMenuHandler.UIThreadMenuEntry {
        ShopArtist(Resources res) {
            super(res, R.id.menu_shop_this_artist, R.string.menu_shop_this_artist);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.SHOP_ARTIST);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.ARTIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                DocumentMenuHandler.this.mContext.startActivity(IntentConstants.getShopForArtistIntent(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getArtistName()));
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class KeepOnDevice extends PlayCardMenuHandler.UIThreadMenuEntry implements View.OnClickListener {
        private SongList mSongList;

        KeepOnDevice(Resources res) {
            super(res, R.id.menu_keep_on_device, DocumentMenuHandler.this.mIsSelectedForOfflineCaching ? R.string.menu_remove_download : R.string.menu_download);
            this.mSongList = DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.DOWNLOAD);
            new KeepOnPhoneUserInterfaceHelper(DocumentMenuHandler.this.mKeepOnManager, DocumentMenuHandler.this.mPreferences, Factory.getNetworkPolicyMonitor(DocumentMenuHandler.this.mContext)).toggleForSongList(DocumentMenuHandler.this.mContext, this.mSongList, true, new KeepOnManager.ToggleCallback() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.KeepOnDevice.1
                @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
                public void onSuccess(KeepOnToggleResult.Success successDetails) {
                    if (successDetails != null && !successDetails.songList().equals(KeepOnDevice.this.mSongList)) {
                        Log.w("DocumentMenuHandler", String.format("Ignoring KeepOnToggleCallback.onSongListChanged event.Event was associated with a previously bound SongList", new Object[0]));
                    } else if (successDetails != null && successDetails.replacementSongList() != null) {
                        KeepOnDevice.this.mSongList = successDetails.replacementSongList();
                    }
                }

                @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
                public void onError(KeepOnToggleResult.Error errorDetails) {
                }
            });
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            onActionSelected();
            DocumentMenuHandler.this.dismissPopupMenu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AddToMyLibrary extends PlayCardMenuHandler.AsyncMenuEntry {
        AddToMyLibrary(Resources res) {
            super(res, R.id.menu_add_to_my_library, R.string.menu_add_to_my_library);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.ADD_TO_MY_LIBRARY);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                AddToLibraryHelper.addToLibrary(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext)).showAnyMessageAsToast(DocumentMenuHandler.this.mContext);
            } else if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.RADIO) {
                final String radioSeedId = DocumentMenuHandler.this.mDoc.getRadioSeedId();
                final int radioSeedType = DocumentMenuHandler.this.mDoc.getRadioSeedType();
                final String title = DocumentMenuHandler.this.mDoc.getTitle();
                final String artUrl = DocumentMenuHandler.this.mDoc.getArtUrl();
                final String radioBylineText = DocumentMenuHandler.this.mDoc.getRadioBylineText();
                final String orNull = DocumentMenuHandler.this.mDoc.getRadioContentCategory().orNull();
                MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.AddToMyLibrary.1
                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void backgroundTask() {
                        if (!TextUtils.isEmpty(radioSeedId)) {
                            long radioIdIfAvailable = MusicContent.RadioStations.getRadioIdIfAvailable(DocumentMenuHandler.this.mContext, radioSeedId, radioSeedType);
                            if (radioIdIfAvailable == -1) {
                                radioIdIfAvailable = MusicContent.RadioStations.createLocalRadioStation(DocumentMenuHandler.this.mContext, title, radioSeedId, radioSeedType, artUrl, radioBylineText, orNull);
                            }
                            if (radioIdIfAvailable != -1) {
                                DocumentMenuHandler.this.mDoc.setId(radioIdIfAvailable);
                            }
                        }
                    }

                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void taskCompleted() {
                        if (!MusicUtils.isContextValid(DocumentMenuHandler.this.mContext)) {
                            return;
                        }
                        AddToLibraryHelper.addToLibrary(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext)).showAnyMessageAsToast(DocumentMenuHandler.this.mContext);
                    }
                });
            } else {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class RemoveFromMyLibrary extends PlayCardMenuHandler.AsyncMenuEntry {
        RemoveFromMyLibrary(Resources res) {
            super(res, R.id.menu_remove_from_my_library, R.string.menu_remove_from_my_library);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.REMOVE_FROM_MY_LIBRARY);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.RADIO) {
                SongList songList = DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext);
                if (songList != null) {
                    if (songList.supportsRemoveFromLibrary()) {
                        songList.removeFromLibrary(DocumentMenuHandler.this.mContext);
                        return;
                    }
                    String valueOf = String.valueOf(songList);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
                    sb.append("Remove is not supported for songList: ");
                    sb.append(valueOf);
                    Log.wtf("DocumentMenuHandler", sb.toString(), new Throwable());
                    return;
                }
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class GoToArtist extends PlayCardMenuHandler.UIThreadMenuEntry {
        GoToArtist(Resources res) {
            super(res, R.id.menu_go_to_artist, R.string.menu_go_to_artist);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.GO_TO_ARTIST);
            int i = AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[DocumentMenuHandler.this.mDoc.getType().ordinal()];
            if (i == 1 || i == 2 || i == 4) {
                if (DocumentMenuHandler.this.mDoc.isNautilus()) {
                    if (!TextUtils.isEmpty(DocumentMenuHandler.this.mDoc.getArtistMetajamId())) {
                        ArtistPageActivity.showNautilusArtist(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getArtistMetajamId());
                        return;
                    } else if (!TextUtils.isEmpty(DocumentMenuHandler.this.mDoc.getAlbumMetajamId())) {
                        ArtistPageActivity.showArtistForAlbum(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getAlbumMetajamId());
                        return;
                    } else {
                        Log.wtf("DocumentMenuHandler", "Neither album id or artist id is provided");
                        return;
                    }
                }
                ArtistPageActivity.showArtist(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getArtistId());
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Share extends PlayCardMenuHandler.UIThreadMenuEntry {
        Share(Resources res) {
            super(res, R.id.menu_share, R.string.menu_share);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.SHARE);
            if (DocumentMenuHandler.this.mPreferences.isNautilusOrWoodstockUser()) {
                AppNavigation.shareMetajamItem(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc);
            } else if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                String name = DocumentMenuHandler.this.mDoc.getSongList(DocumentMenuHandler.this.mContext).getName(DocumentMenuHandler.this.mContext);
                GPlusShareActivity.share(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getSongStoreId(), name);
            } else if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.PLAYLIST) {
                Log.wtf("DocumentMenuHandler", "not implemented");
            } else {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ShareRadio extends PlayCardMenuHandler.UIThreadMenuEntry {
        ShareRadio(Resources res) {
            super(res, R.id.menu_share, R.string.menu_share);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.SHARE);
            if (DocumentMenuHandler.this.mDoc.getType() != Document.Type.RADIO) {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type for share radio");
            } else {
                MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.ShareRadio.1
                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void backgroundTask() {
                        Pair<String, Integer> radioPageSeed;
                        if (!TextUtils.isEmpty(DocumentMenuHandler.this.mDoc.getRadioRemoteId()) && TextUtils.isEmpty(DocumentMenuHandler.this.mDoc.getRadioSeedId()) && (radioPageSeed = MusicContent.RadioStations.getRadioPageSeed(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getId())) != null && !TextUtils.isEmpty(radioPageSeed.first)) {
                            DocumentMenuHandler.this.mDoc.setRadioSeedId(radioPageSeed.first);
                            DocumentMenuHandler.this.mDoc.setRadioSeedType(radioPageSeed.second.intValue());
                        }
                        if (!TextUtils.isEmpty(DocumentMenuHandler.this.mDoc.getRadioSeedId())) {
                            String artistNameForRadio = DocumentMenuHandler.this.getArtistNameForRadio();
                            if (!TextUtils.isEmpty(artistNameForRadio)) {
                                DocumentMenuHandler.this.mDoc.setArtistName(artistNameForRadio);
                            }
                        }
                    }

                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void taskCompleted() {
                        AppNavigation.shareMetajamItem(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getArtistNameForRadio() {
        ColumnIndexableCursor columnIndexableCursor;
        ColumnIndexableCursor columnIndexableCursor2 = null;
        String r0 = null;
        r0 = null;
        String string = null;
        try {
            if (this.mDoc.getRadioSeedType() == 3) {
                columnIndexableCursor = MusicUtils.query(this.mContext, AlbumContract.getNautilusAlbumsUri(this.mDoc.getRadioSeedId()), new String[]{"album_artist"}, null, null, null);
            } else if (this.mDoc.getRadioSeedType() == 2) {
                columnIndexableCursor = MusicUtils.query(this.mContext, AudioContract.getNautilusAudioUri(this.mDoc.getRadioSeedId()), new String[]{"artist"}, null, null, null);
            } else if (this.mDoc.getRadioSeedType() != 1) {
                columnIndexableCursor = null;
            } else {
                columnIndexableCursor = MusicUtils.query(this.mContext, AudioContract.getTrackUriByMetajamId(this.mDoc.getRadioTrackSeedMetajamId()), new String[]{"artist"}, null, null, null);
            }
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst() && !columnIndexableCursor.isNull(0)) {
                        string = columnIndexableCursor.getString(0);
                    }
                } catch (Throwable th) {
                    ColumnIndexableCursor columnIndexableCursor3 = columnIndexableCursor;
                    th = th;
                    columnIndexableCursor2 = columnIndexableCursor3;
                    IOUtils.safeClose(columnIndexableCursor2);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return string;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SharePlaylist extends PlayCardMenuHandler.UIThreadMenuEntry {
        SharePlaylist(Resources res) {
            super(res, R.id.menu_buy, R.string.share_playlist);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.SHARE);
            if (DocumentMenuHandler.this.mDoc.getPlaylistType() == 70 || DocumentMenuHandler.this.mDoc.getPlaylistType() == 71) {
                MusicUtils.sharePlaylistWithExternalApps(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc);
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(DocumentMenuHandler.this.mContext);
            ProgressBar progressBar = new ProgressBar(DocumentMenuHandler.this.mContext);
            progressBar.setIndeterminate(true);
            builder.setView(progressBar);
            final AlertDialog show = builder.show();
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.SharePlaylist.1
                final FragmentActivity activity;
                final Context appContext;
                private volatile int mShareState;

                {
                    this.appContext = DocumentMenuHandler.this.mContext.getApplicationContext();
                    this.activity = DocumentMenuHandler.this.mMusicFragment.getFragment().getActivity();
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    this.mShareState = PlaylistShareStateContract.getPlaylistShareState(this.appContext, DocumentMenuHandler.this.mDoc.getId());
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    if (MusicUtils.isContextValid(DocumentMenuHandler.this.mContext)) {
                        show.dismiss();
                        if (this.mShareState == 2) {
                            MusicUtils.sharePlaylistWithExternalApps(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc);
                            return;
                        }
                        FragmentUtils.addFragment(this.activity, SharePlaylistDialogFragment.newInstance(DocumentMenuHandler.this.mDoc), null);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Buy extends PlayCardMenuHandler.UIThreadMenuEntry {
        Buy(Resources res) {
            super(res, R.id.menu_buy, R.string.menu_buy);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.BUY);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.ALBUM || DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                DocumentMenuHandler.this.mContext.startActivity(IntentConstants.getStoreBuyIntent(DocumentMenuHandler.this.mContext, Finsky.getBuyAlbumUri(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getAlbumMetajamId(), DocumentMenuHandler.this.mDoc.getSongStoreId()).toString()));
                return;
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Delete extends PlayCardMenuHandler.AsyncMenuEntry {
        final PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption mClickedOption;

        Delete(Resources res, int titleId, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption clickedOption) {
            super(res, R.id.menu_delete, titleId);
            this.mClickedOption = clickedOption;
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            FragmentActivity activity = DocumentMenuHandler.this.mMusicFragment.getFragment().getActivity();
            if (!MusicUtils.isContextValid(activity)) {
                return;
            }
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, this.mClickedOption);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.PLAYLIST || DocumentMenuHandler.this.mDoc.getType() == Document.Type.RADIO) {
                FragmentUtils.addFragment(activity, DeleteDialogFragment.newInstance(activity, DocumentMenuHandler.this.mDoc, false), null);
            } else if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK) {
                MediaList fragmentMediaList = DocumentMenuHandler.this.mMusicFragment.getFragmentMediaList();
                if (fragmentMediaList instanceof PlaylistSongList) {
                    if (DocumentMenuHandler.this.mContext.getContentResolver().delete(MusicContent.Playlists.Members.getPlaylistItemUri(((PlaylistSongList) fragmentMediaList).getId(), DocumentMenuHandler.this.mDoc.getIdInParent()), null, null) != 0) {
                        Toast.makeText(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mContext.getString(R.string.removed_from_playlist, new Object[]{DocumentMenuHandler.this.mDoc.getTitle()}), 0).show();
                        return;
                    }
                    Log.w("DocumentMenuHandler", "Could not remove item from playlist");
                } else if (!(fragmentMediaList instanceof CaqPlayQueueSongList)) {
                    if (!DocumentMenuHandler.this.getIsAllNautilus()) {
                        if (!PermissionUtils.checkWriteStoragePermission(activity)) {
                            PermissionUtils.requestDefaultMusicPermissions(activity);
                            return;
                        } else {
                            FragmentUtils.addFragment(activity, DeleteDialogFragment.newInstance(activity, DocumentMenuHandler.this.mDoc, !DocumentMenuHandler.this.getIsSideloaded()), null);
                            return;
                        }
                    }
                    DocumentMenuHandler.this.mContext.getContentResolver().delete(AudioContract.getAudioUri(DocumentMenuHandler.this.mDoc.getId()), null, null);
                } else {
                    PlaybackClient.getInstance(DocumentMenuHandler.this.mContext).registerListener(new ExpectQueueItemDeletionListener(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getTitle()));
                    PlaybackClient.getInstance(DocumentMenuHandler.this.mContext).deleteByQueueItemId(DocumentMenuHandler.this.mDoc.getQueueItemId());
                }
            } else {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type");
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class ExpectQueueItemDeletionListener extends PlaybackStateListener {
        private final Context mContext;
        private final String mDeletedItemTitle;

        private ExpectQueueItemDeletionListener(Context context, String deletedItemTitle) {
            this.mContext = context;
            this.mDeletedItemTitle = deletedItemTitle;
        }

        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onQueueChanged() {
            showItemDeletedToast(this.mContext, this.mDeletedItemTitle);
            PlaybackClient.getInstance(this.mContext).unregisterListener(this);
        }

        private static void showItemDeletedToast(Context context, String deletedItemTitle) {
            Toast.makeText(context, context.getString(R.string.removed_from_play_queue, deletedItemTitle), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class GoToAlbum extends PlayCardMenuHandler.UIThreadMenuEntry {
        GoToAlbum(Resources res) {
            super(res, R.id.menu_go_to_album, R.string.menu_go_to_album);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.GO_TO_ALBUM);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.TRACK || DocumentMenuHandler.this.mDoc.getType() == Document.Type.RADIO) {
                if (DocumentMenuHandler.this.mDoc.isNautilus()) {
                    TrackContainerActivity.showNautilusAlbum(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getAlbumMetajamId(), null, null);
                    return;
                } else {
                    TrackContainerActivity.showAlbum(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getAlbumId(), null, true, null);
                    return;
                }
            }
            Log.wtf("DocumentMenuHandler", "Unexpected doc type");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class GoToPodcastSeries extends PlayCardMenuHandler.UIThreadMenuEntry {
        GoToPodcastSeries(Resources res) {
            super(res, R.id.menu_go_to_podcast_series, R.string.menu_go_to_podcast_series);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.UNKNOWN_CLICKED_OPTION);
            if (DocumentMenuHandler.this.mDoc.getType() == Document.Type.PODCAST_EPISODE) {
                PodcastEpisodeContainerActivity.showSeries(DocumentMenuHandler.this.mContext, DocumentMenuHandler.this.mDoc.getPodcastSeriesId());
            } else {
                Log.wtf("DocumentMenuHandler", "Unexpected doc type");
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class Subscribe extends PlayCardMenuHandler.UIThreadMenuEntry {
        private Context mContext;
        private Document mDoc;

        Subscribe(Resources res, Context context, Document doc) {
            super(res, R.id.menu_subscribe, R.string.menu_subscribe);
            this.mContext = context;
            this.mDoc = doc;
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            PodcastUtils.manageSubscription(this.mContext, new PodcastSeriesEpisodeList(this.mDoc.getPodcastSeriesId()));
        }
    }

    /* loaded from: classes2.dex */
    public static class ManageSubscription extends PlayCardMenuHandler.UIThreadMenuEntry {
        private Context mContext;
        private Document mDoc;

        ManageSubscription(Resources res, Context context, Document doc) {
            super(res, R.id.menu_manage_subscription, R.string.menu_manage_subscription);
            this.mContext = context;
            this.mDoc = doc;
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            PodcastUtils.manageSubscription(this.mContext, new PodcastSeriesEpisodeList(this.mDoc.getPodcastSeriesId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Dismiss extends PlayCardMenuHandler.AsyncMenuEntry {
        Dismiss(Resources res) {
            super(res, R.id.menu_dismiss, Feature.get().isAdaptiveHomeEnabled() ? R.string.menu_dismiss_thriller : R.string.menu_dismiss);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            Factory.getMusicEventLogger(DocumentMenuHandler.this.mContext).logMenuItemClickedAsync(DocumentMenuHandler.this.mDoc, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.ClickedOption.NOT_INTERESTED);
            if (DocumentMenuHandler.this.mPlayCardView != null) {
                MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.Dismiss.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DocumentMenuHandler.this.mPlayCardView.animate().alpha(0.1f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: com.google.android.music.ui.cardlib.model.DocumentMenuHandler.Dismiss.1.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animation) {
                                DocumentMenuHandler.this.mDoc.dismissFromMainstage(DocumentMenuHandler.this.mContext.getContentResolver());
                                DocumentMenuHandler.this.mPlayCardView = null;
                            }
                        });
                    }
                }, DocumentMenuHandler.this.mContext);
            } else {
                DocumentMenuHandler.this.mDoc.dismissFromMainstage(DocumentMenuHandler.this.mContext.getContentResolver());
            }
        }
    }
}
