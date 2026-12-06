package com.google.android.music.ui;

import android.content.res.Resources;
import android.support.v4.app.FragmentActivity;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.ui.cardlib.PlayCardMenuHandler;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.dialogs.AddToPlaylistFragment;
import com.google.android.music.ui.utils.FragmentUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class ScreenMenuHandler extends DocumentMenuHandler {
    private final ScreenMenuType mScreenMenuType;

    /* loaded from: classes2.dex */
    public enum ScreenMenuType {
        NOW_PLAYING,
        NOW_PLAYING_RESTRICTED,
        TRACK_CONTAINER,
        RADIO_CONTAINER
    }

    public ScreenMenuHandler(MusicFragment fragment, Document doc, ScreenMenuType type) {
        super(fragment, doc, null);
        this.mScreenMenuType = type;
    }

    /* renamed from: com.google.android.music.ui.ScreenMenuHandler$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$ScreenMenuHandler$ScreenMenuType;

        static {
            int[] iArr = new int[ScreenMenuType.values().length];
            $SwitchMap$com$google$android$music$ui$ScreenMenuHandler$ScreenMenuType = iArr;
            try {
                iArr[ScreenMenuType.NOW_PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ScreenMenuHandler$ScreenMenuType[ScreenMenuType.NOW_PLAYING_RESTRICTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ScreenMenuHandler$ScreenMenuType[ScreenMenuType.TRACK_CONTAINER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ScreenMenuHandler$ScreenMenuType[ScreenMenuType.RADIO_CONTAINER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            int[] iArr2 = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr2;
            try {
                iArr2[Document.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_ARTIST.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_GENRE.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 6;
            } catch (NoSuchFieldError e10) {
            }
        }
    }

    @Override // com.google.android.music.ui.cardlib.model.DocumentMenuHandler
    public void addMenuEntries(List<PlayCardMenuHandler.MenuEntry> entries) {
        Resources resources = this.mContext.getResources();
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$ui$ScreenMenuHandler$ScreenMenuType[this.mScreenMenuType.ordinal()];
        if (i == 1) {
            addSubscribeEntry(resources, entries);
            addGoToPodcastSeries(resources, entries);
            addStartRadio(resources, entries);
            addAddToPlaylist(resources, entries);
            addGoToArtist(resources, entries);
            addGoToAlbum(resources, entries);
            addAddToMyLibraryEntry(resources, entries);
            addShareTrackEntry(resources, entries);
            addClearQueue(resources, entries);
            addSaveQueue(resources, entries);
            addBuyEntry(resources, entries);
            if (UIStateManager.getInstance().getPrefs().isFindVideoEnabled()) {
                addFindVideo(resources, entries);
            }
        } else if (i == 2) {
            addClearQueue(resources, entries);
        } else if (i != 3) {
            if (i == 4) {
                addKeepOnDeviceEntry(resources, entries);
                addGoToArtist(resources, entries);
                addGoToAlbum(resources, entries);
                addAddToMyLibraryEntry(resources, entries);
                addRemoveFromLibraryEntry(resources, entries);
                addShareRadioEntry(this.mContext, resources, entries);
                addDeleteEntry(resources, entries);
                return;
            }
            Log.wtf("ScreenMenuHandler", "Unsupported screen type");
        } else {
            switch (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[this.mDoc.getType().ordinal()]) {
                case 1:
                    addStartRadio(resources, entries);
                    addStartWSInstantMix(resources, entries);
                    addShuffleEntry(resources, entries);
                    addPlayNextEntry(resources, entries);
                    addAddToQueueEntry(resources, entries);
                    addAddToPlaylist(resources, entries);
                    addGoToArtist(resources, entries);
                    addAddToMyLibraryEntry(resources, entries);
                    addRemoveFromLibraryEntry(resources, entries);
                    addShareAlbumEntry(resources, entries);
                    addShopArtistEntry(resources, entries);
                    addBuyEntry(resources, entries);
                    return;
                case 2:
                    addStartRadio(resources, entries);
                    addStartWSInstantMix(resources, entries);
                    addShuffleEntry(resources, entries);
                    addPlayNextEntry(resources, entries);
                    addAddToQueueEntry(resources, entries);
                    addAddToPlaylist(resources, entries);
                    addShopArtistEntry(resources, entries);
                    return;
                case 3:
                    int playlistType = this.mDoc.getPlaylistType();
                    if (Document.isRadioSupportedForPlaylistType(this.mContext, playlistType)) {
                        addStartRadio(resources, entries);
                        addStartWSInstantMix(resources, entries);
                    }
                    addShuffleEntry(resources, entries);
                    addPlayNextEntry(resources, entries);
                    addAddToQueueEntry(resources, entries);
                    if (playlistType != 100) {
                        addAddToPlaylist(resources, entries);
                    }
                    if (playlistType == 0) {
                        addEditPlaylist(resources, entries);
                    }
                    if (playlistType == 70) {
                        addFollowSharedPlaylist(resources, entries);
                    }
                    addSharePlaylistEntry(resources, entries);
                    addClearCacheEntry(resources, entries);
                    addDeleteEntry(resources, entries);
                    return;
                case 4:
                    addShuffleEntry(resources, entries);
                    addPlayNextEntry(resources, entries);
                    addAddToQueueEntry(resources, entries);
                    addAddToPlaylist(resources, entries);
                    return;
                case 5:
                    addSubscribeEntry(resources, entries);
                    addSharePodcastEntry(resources, entries);
                    return;
                case 6:
                    addSharePodcastEntry(resources, entries);
                    return;
                default:
                    String valueOf = String.valueOf(this.mDoc.getType());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
                    sb.append("Unhandled document type: ");
                    sb.append(valueOf);
                    Log.wtf("ScreenMenuHandler", sb.toString());
                    return;
            }
        }
    }

    private void addClearQueue(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        entries.add(new ClearQueue(res));
    }

    private void addSaveQueue(Resources res, List<PlayCardMenuHandler.MenuEntry> entries) {
        if (!this.mPreferences.isWoodstockRadioMode() && this.mDoc.getType() != Document.Type.PODCAST_EPISODE) {
            entries.add(new SaveQueue(res));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ClearQueue extends PlayCardMenuHandler.UIThreadMenuEntry {
        ClearQueue(Resources res) {
            super(res, R.id.menu_clear_queue, R.string.clear_queue);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            PlaybackClient.getInstance(ScreenMenuHandler.this.mMusicFragment.getFragment().getActivity()).clearQueue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SaveQueue extends PlayCardMenuHandler.UIThreadMenuEntry {
        SaveQueue(Resources res) {
            super(res, R.id.menu_save_queue, R.string.save_play_queue_as_playlist);
        }

        @Override // com.google.android.music.ui.cardlib.layout.PlayPopupMenu.OnActionSelectedListener
        public void onActionSelected() {
            FragmentActivity activity = ScreenMenuHandler.this.mMusicFragment.getFragment().getActivity();
            if (activity != null) {
                FragmentUtils.addFragment(activity, AddToPlaylistFragment.createInstance(new CaqPlayQueueSongList(), -1L), null);
            }
        }
    }
}
