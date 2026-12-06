package com.google.android.music.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import com.google.android.music.R;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.DocumentPlaybackStateListener;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.utils.DocumentPlayer;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class PlayButtonBase extends ImageButton implements View.OnClickListener {
    protected static final int[] STATE_LOADING = {R.attr.state_loading};
    protected static final int[] STATE_PLAYING = {R.attr.state_playing};
    private Optional<ContainerStartContext> mContainerStartContext;
    protected State mCurrentState;
    private Document mDocument;
    private DocumentPlaybackStateListener mDocumentPlaybackStateListener;
    private DocumentPlayer mDocumentPlayer;
    protected boolean mIsLoading;
    private boolean mIsOnlySupportingSimpleFunctionality;
    protected boolean mIsPlaying;
    protected MusicEventLogger mLogger;
    protected PlaybackClientInterface mPlaybackClient;
    protected MusicPreferences mPrefs;
    private DocumentPlaybackStateListener.StateChangeListener mStateChangeListener;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public enum State {
        INITIAL_STATE,
        PLAY_REQUESTED,
        PREPARING_OR_BUFFERING,
        PLAYING,
        PAUSED
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PlayButtonBase(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mIsLoading = false;
        this.mIsPlaying = false;
        this.mIsOnlySupportingSimpleFunctionality = true;
        this.mStateChangeListener = new DocumentPlaybackStateListener.StateChangeListener() { // from class: com.google.android.music.ui.PlayButtonBase.1
            @Override // com.google.android.music.playback2.DocumentPlaybackStateListener.StateChangeListener
            public void onPlaybackStateMatchingDocument(int playerState) {
                PlayButtonBase.this.setVisualStateFromPlaybackState(playerState);
            }

            @Override // com.google.android.music.playback2.DocumentPlaybackStateListener.StateChangeListener
            public void onPlaybackStateMatchingNotMatchingDocument(int playerState) {
                if (playerState != 0) {
                    PlayButtonBase.this.setNewState(State.INITIAL_STATE);
                }
            }

            @Override // com.google.android.music.playback2.DocumentPlaybackStateListener.StateChangeListener
            public void onMixGenerationFinished(boolean success) {
                if (!success) {
                    PlayButtonBase.this.setNewState(State.INITIAL_STATE);
                }
            }
        };
        this.mCurrentState = State.INITIAL_STATE;
        setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PlayButtonBase(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mIsLoading = false;
        this.mIsPlaying = false;
        this.mIsOnlySupportingSimpleFunctionality = true;
        this.mStateChangeListener = new DocumentPlaybackStateListener.StateChangeListener() { // from class: com.google.android.music.ui.PlayButtonBase.1
            @Override // com.google.android.music.playback2.DocumentPlaybackStateListener.StateChangeListener
            public void onPlaybackStateMatchingDocument(int playerState) {
                PlayButtonBase.this.setVisualStateFromPlaybackState(playerState);
            }

            @Override // com.google.android.music.playback2.DocumentPlaybackStateListener.StateChangeListener
            public void onPlaybackStateMatchingNotMatchingDocument(int playerState) {
                if (playerState != 0) {
                    PlayButtonBase.this.setNewState(State.INITIAL_STATE);
                }
            }

            @Override // com.google.android.music.playback2.DocumentPlaybackStateListener.StateChangeListener
            public void onMixGenerationFinished(boolean success) {
                if (!success) {
                    PlayButtonBase.this.setNewState(State.INITIAL_STATE);
                }
            }
        };
        this.mCurrentState = State.INITIAL_STATE;
        setOnClickListener(this);
    }

    public void setBackgroundDiscColor(int newBackgroundColor) {
    }

    public void setRingColor(int newRingColor) {
    }

    public void setForegroundColor(int newForegroundColor) {
    }

    public void bind(Document doc, MusicEventLogger logger, PlaybackClientInterface playbackClient, Optional<ContainerStartContext> containerStartContext, MusicPreferences prefs) {
        Preconditions.checkNotNull(doc);
        Preconditions.checkNotNull(logger);
        Preconditions.checkNotNull(prefs);
        Preconditions.checkNotNull(playbackClient);
        this.mDocument = doc;
        this.mLogger = logger;
        this.mPrefs = prefs;
        this.mPlaybackClient = playbackClient;
        this.mContainerStartContext = containerStartContext;
        this.mDocumentPlayer = new DocumentPlayer(getContext(), this.mPlaybackClient, this.mPrefs, this.mLogger);
        if (this.mDocumentPlaybackStateListener != null) {
            unregisterPlaybackReceiver();
            this.mDocumentPlaybackStateListener = null;
        }
        this.mDocumentPlaybackStateListener = new DocumentPlaybackStateListener(getContext(), doc, this.mPlaybackClient, this.mStateChangeListener);
        registerPlaybackReceiver();
        this.mIsOnlySupportingSimpleFunctionality = false;
        this.mDocumentPlaybackStateListener.queryForPlaybackStateAndUpdateListenerNow();
        updateContentDescription();
        checkForPlayableContent(doc);
    }

    private void checkForPlayableContent(final Document document) {
        Preconditions.checkNotNull(document);
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.PlayButtonBase.2
            boolean hasPlayableContent = false;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                SongList songList;
                if (document.equals(PlayButtonBase.this.mDocument) && (songList = document.getSongList(PlayButtonBase.this.getContext())) != null && songList.containsPlayableItems(PlayButtonBase.this.getContext())) {
                    this.hasPlayableContent = true;
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (document.equals(PlayButtonBase.this.mDocument)) {
                    PlayButtonBase.this.updateVisibility(this.hasPlayableContent);
                }
            }
        });
    }

    public void reset() {
        this.mDocument = null;
        this.mLogger = null;
        this.mContainerStartContext = Optional.absent();
        if (this.mDocumentPlaybackStateListener != null) {
            unregisterPlaybackReceiver();
            this.mDocumentPlaybackStateListener = null;
        }
        this.mPlaybackClient = null;
        this.mDocumentPlayer = null;
        setNewState(State.INITIAL_STATE);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        registerPlaybackReceiver();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterPlaybackReceiver();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mDocument == null) {
            Log.w("PlayButtonBase", "No document attached to the StatefulPlayButton.");
            clickParentPlayCard();
            return;
        }
        playDocument();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void playDocument() {
        this.mLogger.logCardPlayIconClickedAsync(this.mDocument);
        if (isOnlySupportingSimpleFunctionality()) {
            tryToPlayFromStart();
            return;
        }
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$ui$PlayButtonBase$State[this.mCurrentState.ordinal()];
        if (i == 1) {
            if (tryToPlayFromStart()) {
                setNewState(State.PLAY_REQUESTED);
            }
        } else if (i != 2) {
            if (i == 3 || i == 4 || i == 5) {
                pauseThis();
            }
        } else if (this.mDocumentPlaybackStateListener.isDocumentCurrentlyPaused()) {
            this.mPlaybackClient.play();
        } else if (tryToPlayFromStart()) {
            setNewState(State.PLAY_REQUESTED);
        } else {
            setNewState(State.INITIAL_STATE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.PlayButtonBase$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$PlayButtonBase$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$com$google$android$music$ui$PlayButtonBase$State = iArr;
            try {
                iArr[State.INITIAL_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$PlayButtonBase$State[State.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$PlayButtonBase$State[State.PLAY_REQUESTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$PlayButtonBase$State[State.PREPARING_OR_BUFFERING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$PlayButtonBase$State[State.PLAYING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int extraSpace) {
        int[] onCreateDrawableState = super.onCreateDrawableState(extraSpace + 1);
        if (this.mIsLoading) {
            return mergeDrawableStates(onCreateDrawableState, STATE_LOADING);
        }
        if (this.mIsPlaying) {
            return mergeDrawableStates(onCreateDrawableState, STATE_PLAYING);
        }
        return super.onCreateDrawableState(extraSpace);
    }

    protected void setLoading(boolean isLoading) {
        this.mIsLoading = isLoading;
    }

    protected void setPlaying(boolean isPlaying) {
        this.mIsPlaying = isPlaying;
    }

    protected void updateContentDescription() {
        Resources resources = getResources();
        if (this.mDocument == null) {
            setContentDescription(resources.getString(R.string.accessibility_play));
        } else if (this.mIsPlaying) {
            setContentDescription(resources.getString(R.string.accessibility_pause_with_title, this.mDocument.getTitle()));
        } else if (this.mIsLoading) {
            setContentDescription(resources.getString(R.string.accessibility_stop_loading_with_title, this.mDocument.getTitle()));
        } else {
            setContentDescription(resources.getString(R.string.accessibility_play_with_title, this.mDocument.getTitle()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVisibility(boolean visible) {
        setVisibility(visible ? 0 : 8);
    }

    private boolean isOnlySupportingSimpleFunctionality() {
        if (this.mDocument == null || this.mIsOnlySupportingSimpleFunctionality) {
            Log.v("PlayButtonBase", "Only supporting simple functionality");
            return true;
        }
        return false;
    }

    private void registerPlaybackReceiver() {
        DocumentPlaybackStateListener documentPlaybackStateListener = this.mDocumentPlaybackStateListener;
        if (documentPlaybackStateListener != null) {
            documentPlaybackStateListener.startListening();
        }
    }

    private void unregisterPlaybackReceiver() {
        DocumentPlaybackStateListener documentPlaybackStateListener = this.mDocumentPlaybackStateListener;
        if (documentPlaybackStateListener != null) {
            documentPlaybackStateListener.stopListening();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setVisualStateFromPlaybackState(int playerState) {
        if (PlayerConstants.isError(playerState)) {
            setNewState(State.INITIAL_STATE);
        } else if (playerState == 0) {
            setNewState(State.INITIAL_STATE);
        } else if (playerState == 4) {
            setNewState(State.PAUSED);
        } else if (playerState == 1 || playerState == 5) {
            setNewState(State.PREPARING_OR_BUFFERING);
        } else if (playerState == 3) {
            setNewState(State.PLAYING);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setNewState(State newState) {
        if (this.mCurrentState == newState) {
            return;
        }
        this.mCurrentState = newState;
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$ui$PlayButtonBase$State[newState.ordinal()];
        if (i == 1) {
            setLoading(false);
            setPlaying(false);
        } else if (i == 2) {
            setLoading(false);
            setPlaying(false);
        } else if (i == 3 || i == 4) {
            setLoading(true);
            setPlaying(false);
        } else if (i == 5) {
            setLoading(false);
            setPlaying(true);
        }
        updateContentDescription();
        refreshDrawableState();
    }

    private boolean tryToPlayFromStart() {
        if (DocumentPlayer.documentTypeSupported(this.mDocument)) {
            return this.mDocumentPlayer.startPlayingDocument(this.mDocument, this.mContainerStartContext);
        }
        clickParentPlayCard();
        return false;
    }

    private void pauseThis() {
        if (this.mDocumentPlaybackStateListener.isDocumentCurrentlyPlaying()) {
            this.mPlaybackClient.pause();
        }
    }

    private void clickParentPlayCard() {
        PlayCardView playCardFromChildView = ViewUtils.getPlayCardFromChildView(this);
        if (playCardFromChildView != null) {
            playCardFromChildView.performClick();
        }
    }
}
