package com.google.android.music.playback2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.players.PlayerController;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Optional;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PlayPositionManager {
    private Offloader mOffloader;
    private PlayerController mPlayerController;
    private PlaybackServiceState mState;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    public static final long DELAYED_START_MILLIS = (int) TimeUnit.SECONDS.toMillis(3);
    public static final long PERIODIC_MILLIS = (int) TimeUnit.SECONDS.toMillis(30);
    private Optional<Event> mCurrentPlaybackPositionEvent = Optional.absent();
    private Optional<Event> mNextEventToIgnore = Optional.absent();
    private DelayedEventHandler mDelayedEventHandler = new DelayedEventHandler();

    public PlayPositionManager(Offloader offloader, PlayerController playerController, PlaybackServiceState state) {
        this.mOffloader = offloader;
        this.mPlayerController = playerController;
        this.mState = state;
    }

    public void setPlayerController(PlayerController playerController) {
        cancelPendingPositionUpdates();
        this.mPlayerController = playerController;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updatePlayPosition(Event event) {
        updatePlayPosition(event, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updatePlayPosition(Event event, Long position, PlayQueueItem playQueueItem) {
        if (this.mNextEventToIgnore.isPresent() && event == this.mNextEventToIgnore.get()) {
            this.mNextEventToIgnore = Optional.absent();
        } else if (event.isDelay()) {
            if (position != null || playQueueItem != null) {
                logw("position or pqi was provided for a delayed playposition event, ignoring");
            }
            if (this.mCurrentPlaybackPositionEvent.isPresent()) {
                logd(String.format("canceling scheduled playposition (%s) to schedule (%s)", this.mCurrentPlaybackPositionEvent.get().name(), event));
            } else {
                logd(String.format("scheduling playposition (%s)", event));
            }
            this.mCurrentPlaybackPositionEvent = Optional.of(event);
            this.mDelayedEventHandler.sendDelayedPlaybackPositionMessage(event.getDelayDurationMillis());
        } else {
            if (this.mCurrentPlaybackPositionEvent.isPresent()) {
                logd(String.format("canceling scheduled playposition (%s) to perform (%s)", this.mCurrentPlaybackPositionEvent.get().name(), event));
                this.mDelayedEventHandler.cancelDelayedPlaybackPositionMessage();
                this.mCurrentPlaybackPositionEvent = Optional.absent();
            } else {
                logd(String.format("performing playposition (%s)", event));
            }
            performPositionUpdate(event, position, playQueueItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performDelayedPositionUpdate() {
        if (!this.mCurrentPlaybackPositionEvent.isPresent()) {
            Log.e("PlayPositionManager", "current playposition event disappeared");
            return;
        }
        Event event = this.mCurrentPlaybackPositionEvent.get();
        this.mCurrentPlaybackPositionEvent = Optional.absent();
        logd(String.format("performing delayed playposition (%s)", event));
        boolean performPositionUpdate = performPositionUpdate(event, null, null);
        Optional<Event> nextEvent = getNextEvent(event);
        if (performPositionUpdate && nextEvent.isPresent()) {
            updatePlayPosition(nextEvent.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cancelPendingPositionUpdates() {
        this.mDelayedEventHandler.cancelDelayedPlaybackPositionMessage();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void ignoreNextUpdate(Event typeToIgnore) {
        this.mNextEventToIgnore = Optional.of(typeToIgnore);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.playback2.PlayPositionManager$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$playback2$PlayPositionManager$Event;

        static {
            int[] iArr = new int[Event.values().length];
            $SwitchMap$com$google$android$music$playback2$PlayPositionManager$Event = iArr;
            try {
                iArr[Event.DELAYED_START_PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$playback2$PlayPositionManager$Event[Event.PERIODIC_SAVE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private Optional<Event> getNextEvent(Event event) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$playback2$PlayPositionManager$Event[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return Optional.of(Event.PERIODIC_SAVE);
            }
            return Optional.absent();
        }
        return Optional.of(Event.PERIODIC_SAVE);
    }

    private boolean performPositionUpdate(Event event, Long position, PlayQueueItem playQueueItem) {
        if (playQueueItem == null) {
            playQueueItem = this.mState.getQueueItem();
        }
        if (playQueueItem == null) {
            return false;
        }
        ContentIdentifier id = playQueueItem.getId();
        if (id == null) {
            Log.e("PlayPositionManager", "No content identifier in the queue item when logging playposition");
            return false;
        } else if (!id.isPodcastDomain()) {
            return false;
        } else {
            ContainerDescriptor containerDescriptor = playQueueItem.getContainerDescriptor();
            if (containerDescriptor == null) {
                Log.e("PlayPositionManager", "No container descriptor in the queue item when logging playposition");
                return false;
            }
            long longValue = position != null ? position.longValue() : this.mPlayerController.getCurrentPlayPositionMillis();
            if (position == null && this.mPlayerController.getState() == 0) {
                logd("Not resetting play position before player ready.");
            } else {
                logd(String.format("playposition (%d) millis for musicid (%s) in state (%d)", Long.valueOf(longValue), Long.valueOf(id.getId()), Integer.valueOf(this.mPlayerController.getState())));
                this.mOffloader.updatePlayPosition(longValue, id.getId(), containerDescriptor, event.isLocal());
            }
            return true;
        }
    }

    private void logd(String msg) {
        if (LOGV) {
            Log.d("PlayPositionManager", String.format("%s", msg));
        }
    }

    private void logw(String msg) {
        if (LOGV) {
            Log.w("PlayPositionManager", String.format("%s", msg));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class DelayedEventHandler extends Handler {
        public DelayedEventHandler() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 1) {
                PlayPositionManager.this.performDelayedPositionUpdate();
                return;
            }
            String valueOf = String.valueOf(msg);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
            sb.append("Got unsupported message type: ");
            sb.append(valueOf);
            Log.e("PlayPositionManager", sb.toString());
        }

        void sendDelayedPlaybackPositionMessage(long delayTime) {
            Message obtainMessage = obtainMessage(1);
            removeMessages(1);
            sendMessageDelayed(obtainMessage, delayTime);
        }

        void cancelDelayedPlaybackPositionMessage() {
            removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum Event {
        BEFORE_CLEAR_QUEUE,
        BEFORE_NEXT,
        BEFORE_PREV,
        PLAY_COMPLETED,
        PAUSE,
        PAUSED_SEEK,
        PAUSED_SEEK_DELAYED(false, PlayPositionManager.DELAYED_START_MILLIS),
        DELAYED_START_PLAY(false, PlayPositionManager.DELAYED_START_MILLIS),
        PERIODIC_SAVE(true, PlayPositionManager.PERIODIC_MILLIS);
        
        private final long mDelayDurationMillis;
        private final boolean mIsLocal;

        Event() {
            this.mDelayDurationMillis = -1L;
            this.mIsLocal = false;
        }

        Event(boolean isLocal, long delayDurationMillis) {
            this.mIsLocal = isLocal;
            this.mDelayDurationMillis = delayDurationMillis;
        }

        long getDelayDurationMillis() {
            return this.mDelayDurationMillis;
        }

        boolean isDelay() {
            return this.mDelayDurationMillis >= 0;
        }

        boolean isLocal() {
            return this.mIsLocal;
        }
    }
}
