package com.google.android.music.ui.mylibrary;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.ui.ScreenMenuHandler;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;

/* loaded from: classes2.dex */
public abstract class PlayableObjectContainerHeaderView extends ContainerHeaderView {
    protected Document mContainerDocument;
    private View.OnClickListener mFabPlayOnClickListener;
    protected boolean mHasPlayableContent;
    protected KeepOnManager mKeepOnManager;
    private View.OnClickListener mOverflowMenuOnClickListener;

    protected abstract SongList getSongList();

    protected abstract void setAndShowSongCount(int count);

    protected abstract void setSongList(SongList songList);

    protected abstract boolean shouldShowSongCount();

    public PlayableObjectContainerHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mHasPlayableContent = true;
        this.mFabPlayOnClickListener = new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.PlayableObjectContainerHeaderView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PlayableObjectContainerHeaderView.this.getSongList() != null) {
                    PlaybackClient.getInstance(PlayableObjectContainerHeaderView.this.getContext()).playSongList(PlayableObjectContainerHeaderView.this.getSongList());
                }
            }
        };
        this.mOverflowMenuOnClickListener = new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.PlayableObjectContainerHeaderView.2
            @Override // android.view.View.OnClickListener
            public void onClick(final View view) {
                if (PlayableObjectContainerHeaderView.this.mContainerDocument != null) {
                    new ScreenMenuHandler(PlayableObjectContainerHeaderView.this.mFragment, PlayableObjectContainerHeaderView.this.mContainerDocument, ScreenMenuHandler.ScreenMenuType.TRACK_CONTAINER).showPopupMenu(view);
                } else {
                    MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.PlayableObjectContainerHeaderView.2.1
                        @Override // com.google.android.music.utils.async.AsyncRunner
                        public void backgroundTask() {
                            PlayableObjectContainerHeaderView.this.mContainerDocument = PlayableObjectContainerHeaderView.this.getSongList().makeDocument(PlayableObjectContainerHeaderView.this.getContext());
                        }

                        @Override // com.google.android.music.utils.async.AsyncRunner
                        public void taskCompleted() {
                            if (PlayableObjectContainerHeaderView.this.mFragment.getFragment().getActivity() == null || PlayableObjectContainerHeaderView.this.mContainerDocument.getType() == null) {
                                return;
                            }
                            new ScreenMenuHandler(PlayableObjectContainerHeaderView.this.mFragment, PlayableObjectContainerHeaderView.this.mContainerDocument, ScreenMenuHandler.ScreenMenuType.TRACK_CONTAINER).showPopupMenu(view);
                        }
                    });
                }
            }
        };
        this.mKeepOnManager = KeepOnManager.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.mylibrary.ContainerHeaderView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setFabPlayOnClickListener(this.mFabPlayOnClickListener);
        setOverflowOnClickListener(this.mOverflowMenuOnClickListener);
    }

    protected void setContainerDocument(Document document) {
        this.mContainerDocument = document;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setup(SongList list, Document containerDocument) {
        setSongList(list);
        setContainerDocument(containerDocument);
        setupPlayAndPinButtons();
        if (this.mContainerArt != null) {
            if (this.mContainerDocument != null) {
                this.mContainerArt.bind(this.mContainerDocument, ArtType.CONTAINER_HEADER);
            } else {
                this.mContainerArt.reset();
            }
        }
        if (getSongList() != null && this.mContainerDocument != null) {
            if (!TextUtils.isEmpty(getSongList().getAvatar()) && TextUtils.isEmpty(this.mContainerDocument.getProfilePhotoUrl())) {
                this.mContainerDocument.setProfilePhotoUrl(getSongList().getAvatar());
            }
            setAvatar(this.mContainerDocument);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCursor(Cursor c) {
        if (c == null) {
            return;
        }
        boolean hasCount = MusicUtils.hasCount(c);
        if (this.mSongCount != null) {
            if (this.mContainerMetadata != null && this.mContainerMetadata.totalNumItems >= 0) {
                maybeSetAndShowSongCount(this.mContainerMetadata.totalNumItems);
            } else if (hasCount) {
                maybeSetAndShowSongCount(c.getCount());
            }
        }
        setupPlayAndPinButtons();
    }

    private void maybeSetAndShowSongCount(int count) {
        if (shouldShowSongCount()) {
            setAndShowSongCount(count);
            return;
        }
        this.mSongCount.setVisibility(8);
        this.mSongCount.setText((CharSequence) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enablePinning() {
        this.mPinButton.setVisibility(0);
        this.mPinButton.setSongList(getSongList());
        this.mPinButton.setInformationalOnly(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disablePinning() {
        this.mPinButton.setVisibility(8);
        this.mPinButton.setInformationalOnly(true);
    }

    protected void setupPlayAndPinButtons() {
        final Context context = getContext();
        if (getSongList() != null) {
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.PlayableObjectContainerHeaderView.3
                boolean mHideButtons;
                int mKeepOnSupportStatus = 0;

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    if (context != null) {
                        this.mKeepOnSupportStatus = PlayableObjectContainerHeaderView.this.mKeepOnManager.getKeepOnSupportStatus(context, PlayableObjectContainerHeaderView.this.getSongList());
                        PlayableObjectContainerHeaderView playableObjectContainerHeaderView = PlayableObjectContainerHeaderView.this;
                        playableObjectContainerHeaderView.mHasPlayableContent = playableObjectContainerHeaderView.getSongList().containsPlayableItems(context);
                        if (!UIStateManager.getInstance().getPrefs().isNautilusEnabled()) {
                            if (PlayableObjectContainerHeaderView.this.getSongList() instanceof PlaylistSongList) {
                                if (((PlaylistSongList) PlayableObjectContainerHeaderView.this.getSongList()).getPlaylistType() == 71) {
                                    this.mHideButtons = true;
                                }
                            } else if (PlayableObjectContainerHeaderView.this.getSongList() instanceof SharedWithMeSongList) {
                                SharedWithMeSongList sharedWithMeSongList = (SharedWithMeSongList) PlayableObjectContainerHeaderView.this.getSongList();
                                this.mHideButtons = true;
                            }
                        }
                    }
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    if (PlayableObjectContainerHeaderView.this.mFragment.getFragment().getActivity() == null) {
                        return;
                    }
                    if (PlayableObjectContainerHeaderView.this.mPinButton != null) {
                        if (this.mHideButtons || this.mKeepOnSupportStatus != 2) {
                            PlayableObjectContainerHeaderView.this.disablePinning();
                        } else {
                            PlayableObjectContainerHeaderView.this.enablePinning();
                        }
                    }
                    if (PlayableObjectContainerHeaderView.this.mFabPlay != null) {
                        if (!this.mHideButtons && PlayableObjectContainerHeaderView.this.mHasPlayableContent) {
                            PlayableObjectContainerHeaderView.this.mFabPlay.setVisibility(0);
                            PlayableObjectContainerHeaderView.this.mOverflow.setVisibility(0);
                            return;
                        }
                        PlayableObjectContainerHeaderView.this.mFabPlay.setVisibility(8);
                        PlayableObjectContainerHeaderView.this.mOverflow.setVisibility(8);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.mylibrary.ContainerHeaderView
    public Document getDocument() {
        return this.mContainerDocument;
    }
}
