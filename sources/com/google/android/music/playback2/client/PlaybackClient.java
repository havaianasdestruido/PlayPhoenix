package com.google.android.music.playback2.client;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import com.google.android.music.Factory;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.eventlog.MessengerServiceHelper;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AllOnDeviceSongsList;
import com.google.android.music.medialist.AllSongsList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.playback.StopWatch;
import com.google.android.music.playback2.MusicPlaybackService;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.ApplicationVisibilityTracker;
import com.google.android.music.utils.DebugUtils;
import com.google.common.collect.Sets;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PlaybackClient implements PlaybackClientInterface {
    private static PlaybackClient sSingleton;
    private final Context mAppContext;
    private ApplicationVisibilityTracker mApplicationVisibilityTracker;
    private IntentFactory mIntentFactory;
    private PlaybackStateWrapper mInternalState;
    private PlaybackState mPlaybackState;
    private PlaybackMessengerServiceHelper mServiceHelper;
    private PowerManager.WakeLock mWakeLock;
    private static final long WAKELOCK_TIMEOUT = TimeUnit.SECONDS.toMillis(5);
    private static boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final Object mPlaybackStateLock = new Object();
    private final Set<PlaybackStateListener> mListeners = Sets.newConcurrentHashSet();
    private final Set<BufferProgressListener> mBufferProgressListeners = Sets.newConcurrentHashSet();
    private final StopWatch mStopWatch = new StopWatch();
    private long mPlayPositionInMillis = 0;
    private final LifecycleLoggedBroadcastReceiver mMixGenerationBroadcastReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.playback2.client.PlaybackClient.1
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if (intent.getAction().equals("com.google.android.music.mix.generationfinished")) {
                PlaybackClient.this.notifyListeners(intent);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PlaybackMessengerServiceHelper extends MessengerServiceHelper<Bundle> {
        public PlaybackMessengerServiceHelper(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.eventlog.MessengerServiceHelper
        public void populateMessage(Message message, Bundle bundle) {
            message.what = 1;
            message.setData(bundle);
        }

        @Override // com.google.android.music.eventlog.MessengerServiceHelper
        protected Class<? extends Service> getTargetService() {
            return MusicPlaybackService.class;
        }
    }

    public static synchronized PlaybackClientInterface getInstance(Context context) {
        PlaybackClient playbackClient;
        synchronized (PlaybackClient.class) {
            if (sSingleton == null) {
                sSingleton = new PlaybackClient(context);
            }
            playbackClient = sSingleton;
        }
        return playbackClient;
    }

    /* loaded from: classes2.dex */
    public static class IntentFactory {
        private Context mAppContext;

        public IntentFactory(Context context) {
            this.mAppContext = context;
        }

        public Intent getMoveItemIntent(int fromPos, int toPos) {
            Intent startIntent = getStartIntent("com.google.android.music.movequeueitem");
            startIntent.putExtra("moveItemFromPosition", fromPos);
            startIntent.putExtra("moveItemToPosition", toPos);
            return startIntent;
        }

        public Intent getPlayNextIntent(SongList list) {
            Intent startIntent = getStartIntent("com.google.android.music.playNext");
            IntentUtils.setParcelable(startIntent, "songlist", list);
            return startIntent;
        }

        public Intent getAddToQueueIntent(SongList list) {
            Intent startIntent = getStartIntent("com.google.android.music.addToQueue");
            IntentUtils.setParcelable(startIntent, "songlist", list);
            return startIntent;
        }

        public Intent getDeleteByQueueItemIdIntent(long queueItemId) {
            Intent startIntent = getStartIntent("com.google.android.music.deletequeueitem");
            startIntent.putExtra("deleteQueueItemId", queueItemId);
            return startIntent;
        }

        public Intent getClearQueueIntent() {
            return getStartIntent("com.google.android.music.clearqueue");
        }

        public Intent getSetRatingIntent(ContentIdentifier songId, int rating) {
            Intent startIntent = getStartIntent("com.android.music.musicservicecommand.rating");
            IntentUtils.setParcelable(startIntent, "contentId", songId);
            startIntent.putExtra("rating", rating);
            return startIntent;
        }

        public Intent getSetRatingIntent(int rating) {
            Intent startIntent = getStartIntent("com.google.android.music.musicservicecommand.ratingbutton");
            startIntent.putExtra("ratingButtonValue", rating);
            return startIntent;
        }

        public Intent getSetRepeatModeIntent(int repeatMode) {
            Intent startIntent = getStartIntent("com.google.android.music.musicservicecommand.setrepeatmode");
            startIntent.putExtra("repeat", repeatMode);
            return startIntent;
        }

        public Intent getSetShuffleModeIntent(int shuffleMode) {
            Intent startIntent = getStartIntent("com.google.android.music.musicservicecommand.setshufflemode");
            startIntent.putExtra("shuffle", shuffleMode);
            return startIntent;
        }

        public Intent getTogglePlayPauseIntent() {
            return getStartIntent("com.android.music.musicservicecommand.togglepause");
        }

        public Intent getPlayIntent(boolean performFadeUp) {
            Intent startIntent = getStartIntent("com.android.music.musicservicecommand.play");
            startIntent.putExtra("performFadeUp", performFadeUp);
            return startIntent;
        }

        public Intent getPauseIntent() {
            return getStartIntent("com.android.music.musicservicecommand.pause");
        }

        public Intent getStopIntent() {
            return getStartIntent("com.android.music.musicservicecommand.stop");
        }

        public Intent getPreviousIntent() {
            return getStartIntent("com.android.music.musicservicecommand.previous");
        }

        public Intent getNextIntent() {
            return getStartIntent("com.android.music.musicservicecommand.next");
        }

        public Intent getSeekIntent(long seekPosMillis) {
            Intent startIntent = getStartIntent("com.android.music.musicservicecommand.seek");
            startIntent.putExtra("seekMillis", seekPosMillis);
            return startIntent;
        }

        public Intent getRelativeSeekIntent(long offsetMillis) {
            Intent startIntent = getStartIntent("com.android.music.musicservicecommand.relativeseek");
            startIntent.putExtra("seekMillis", offsetMillis);
            return startIntent;
        }

        public Intent getLoadRadioIntent(MixDescriptor mixDescriptor, boolean playWhenReady) {
            Intent startIntent = getStartIntent("com.google.android.music.musicservicecommand.loadradio");
            IntentUtils.setParcelable(startIntent, "mixDescriptor", mixDescriptor);
            startIntent.putExtra("playWhenReady", playWhenReady);
            return startIntent;
        }

        public Intent getCancelRadioIntent() {
            return getStartIntent("com.google.android.music.musicservicecommand.cancelradio");
        }

        public Intent getRefreshRadioIntent() {
            return getStartIntent("com.google.android.music.musicservicecommand.refreshradio");
        }

        public Intent getPlaySongListIntent(SongList songList, int position, boolean shuffleList, boolean clearQueue) {
            Intent startIntent = getStartIntent("com.google.android.music.playSongList");
            IntentUtils.setParcelable(startIntent, "songlist", songList);
            startIntent.putExtra("position", position);
            startIntent.putExtra("shuffleListBeforeQueueing", shuffleList);
            startIntent.putExtra("clearQueueBeforeQueueing", clearQueue);
            return startIntent;
        }

        public Intent getNotificationVetoIntent() {
            return getStartIntent("com.android.music.musicservicecommand.veto");
        }

        private Intent getStartIntent(String action) {
            Intent intent = new Intent();
            intent.setAction(action);
            intent.setClass(this.mAppContext, MusicPlaybackService.class);
            return intent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Intent getServiceIntent(Context context) {
            Intent intent = new Intent(context, MusicPlaybackService.class);
            intent.setAction("com.google.android.music.requeststate");
            return intent;
        }
    }

    private PlaybackClient(Context context) {
        this.mAppContext = context.getApplicationContext();
        init();
    }

    private void init() {
        synchronized (this.mPlaybackStateLock) {
            Log.i("PlaybackClient", "init: Initializing");
            this.mApplicationVisibilityTracker = Factory.getActivityVisibilityTracker(this.mAppContext);
            this.mIntentFactory = new IntentFactory(this.mAppContext);
            PlaybackStateWrapper playbackStateWrapper = new PlaybackStateWrapper();
            this.mInternalState = playbackStateWrapper;
            this.mPlaybackState = playbackStateWrapper.getImmutablePlaybackState();
            this.mAppContext.registerReceiver(this.mMixGenerationBroadcastReceiver, new IntentFilter("com.google.android.music.mix.generationfinished"));
            this.mServiceHelper = new PlaybackMessengerServiceHelper(this.mAppContext);
            PowerManager.WakeLock newWakeLock = ((PowerManager) this.mAppContext.getSystemService("power")).newWakeLock(1, "wake: PlaybackClient");
            this.mWakeLock = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        }
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void moveItem(int fromPos, int toPos) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("moveItem: fromPos=%s toPos=%s", Integer.valueOf(fromPos), Integer.valueOf(toPos)));
        }
        sendIntent(this.mIntentFactory.getMoveItemIntent(fromPos, toPos));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void playNext(SongList list) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("playNext: songlist=%s", list));
        }
        sendIntent(this.mIntentFactory.getPlayNextIntent(list));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void addToQueue(SongList list) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("addToQueue: songlist=%s", list));
        }
        sendIntent(this.mIntentFactory.getAddToQueueIntent(list));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void deleteByQueueItemId(long queueItemId) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("deleteByQueueItemId: queueItemId=%s", Long.valueOf(queueItemId)));
        }
        sendIntent(this.mIntentFactory.getDeleteByQueueItemIdIntent(queueItemId));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void clearQueue() {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("clearQueue", new Object[0]));
        }
        sendIntent(this.mIntentFactory.getClearQueueIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void setRating(ContentIdentifier songId, int rating) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("setRating: songId=%s rating=%s", songId, Integer.valueOf(rating)));
        }
        sendIntent(this.mIntentFactory.getSetRatingIntent(songId, rating));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void setRating(int rating) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("setRating: rating=%s", Integer.valueOf(rating)));
        }
        sendIntent(this.mIntentFactory.getSetRatingIntent(rating));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void setRepeatMode(int repeatMode) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("setRepeatMode: repeatMode=%s", Integer.valueOf(repeatMode)));
        }
        sendIntent(this.mIntentFactory.getSetRepeatModeIntent(repeatMode));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void setShuffleMode(int shuffleMode) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("setShuffleMode: shuffleMode=%s", Integer.valueOf(shuffleMode)));
        }
        sendIntent(this.mIntentFactory.getSetShuffleModeIntent(shuffleMode));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void togglePlayPause() {
        if (LOGV) {
            Log.d("PlaybackClient", "togglePlayPause");
        }
        logTogglePlayPauseAction();
        sendIntent(this.mIntentFactory.getTogglePlayPauseIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void togglePlayPauseWakeful() {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("togglePlayPause", new Object[0]));
        }
        logTogglePlayPauseAction();
        startWakefulService(this.mIntentFactory.getTogglePlayPauseIntent());
    }

    private void logTogglePlayPauseAction() {
        if (this.mPlaybackState.playerState != 3) {
            Factory.getMusicEventLogger(this.mAppContext).logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.UI_REQUEST_PLAYBACK, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
        }
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void play() {
        if (LOGV) {
            Log.d("PlaybackClient", "play");
        }
        logPlayAction();
        sendIntent(this.mIntentFactory.getPlayIntent(false));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void playWakeful() {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("play", new Object[0]));
        }
        logPlayAction();
        startWakefulService(this.mIntentFactory.getPlayIntent(false));
    }

    private void logPlayAction() {
        Factory.getMusicEventLogger(this.mAppContext).logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.UI_REQUEST_PLAYBACK, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void pause() {
        if (LOGV) {
            Log.d("PlaybackClient", "pause");
        }
        sendIntent(this.mIntentFactory.getPauseIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void pauseWakeful() {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("pause", new Object[0]));
        }
        startWakefulService(this.mIntentFactory.getPauseIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void stop() {
        if (LOGV) {
            Log.d("PlaybackClient", "stop");
        }
        sendIntent(this.mIntentFactory.getStopIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void previous() {
        if (LOGV) {
            Log.d("PlaybackClient", "previous");
        }
        sendIntent(this.mIntentFactory.getPreviousIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void previousWakeful() {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("previousWakeful", new Object[0]));
        }
        startWakefulService(this.mIntentFactory.getPreviousIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void next() {
        if (LOGV) {
            Log.d("PlaybackClient", "next");
        }
        sendIntent(this.mIntentFactory.getNextIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void nextWakeful() {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("nextWakeful", new Object[0]));
        }
        startWakefulService(this.mIntentFactory.getNextIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void seek(long seekPosMillis) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("seek: seekPosMillis=%s", Long.valueOf(seekPosMillis)));
        }
        sendIntent(this.mIntentFactory.getSeekIntent(seekPosMillis));
        this.mStopWatch.pause();
        this.mStopWatch.reset();
        this.mPlayPositionInMillis = seekPosMillis;
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void relativeSeek(long offsetMillis) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("seek: relativeSeek=%s", Long.valueOf(offsetMillis)));
        }
        sendIntent(this.mIntentFactory.getRelativeSeekIntent(offsetMillis));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void loadRadio(MixDescriptor mixDescriptor, boolean playWhenReady) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("loadRadio: mixDescriptor=%s playWhenReady=%s", mixDescriptor, Boolean.valueOf(playWhenReady)));
        }
        sendIntent(this.mIntentFactory.getLoadRadioIntent(mixDescriptor, playWhenReady));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void cancelRadio() {
        if (LOGV) {
            Log.d("PlaybackClient", "cancelRadio");
        }
        sendIntent(this.mIntentFactory.getCancelRadioIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void refreshRadio() {
        if (LOGV) {
            Log.d("PlaybackClient", "refreshRadio");
        }
        sendIntent(this.mIntentFactory.getRefreshRadioIntent());
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void playSongList(SongList songList) {
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        playSongList(songList, 0);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void playSongList(SongList songList, int position) {
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        playSongList(songList, position, false, false);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void playSongList(SongList songList, int position, boolean shuffleList, boolean clearQueue) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("playSongList: songList=%s position=%s shuffleList=%s clearQueue=%s", songList, Integer.valueOf(position), Boolean.valueOf(shuffleList), Boolean.valueOf(clearQueue)));
        }
        sendIntent(this.mIntentFactory.getPlaySongListIntent(songList, position, shuffleList, clearQueue));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void shuffleAllSongs() {
        playSongList(new AllSongsList(0), 0, true, false);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void shuffleAllSongsOnDevice() {
        playSongList(new AllOnDeviceSongsList(0), 0, true, false);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public long getElapsedTrackTimeMillis() {
        long time = this.mPlayPositionInMillis + this.mStopWatch.getTime();
        long j = getPlaybackState().durationMillis;
        if (time > getPlaybackState().durationMillis) {
            this.mStopWatch.pause();
            return j;
        }
        return time;
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public PlaybackState getPlaybackState() {
        PlaybackState playbackState;
        synchronized (this.mPlaybackStateLock) {
            if (this.mPlaybackState == null) {
                throw new IllegalStateException("PlaybackClient should always have a valid playback state object to return!");
            }
            playbackState = this.mPlaybackState;
        }
        return playbackState;
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void startService() {
        sendIntent(this.mIntentFactory.getServiceIntent(this.mAppContext));
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void dismissNotification() {
        sendIntent(this.mIntentFactory.getNotificationVetoIntent());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public String updatePlaybackState(Intent intent) {
        char c;
        String str;
        synchronized (this.mPlaybackStateLock) {
            String action = intent.getAction();
            switch (action.hashCode()) {
                case -1661178856:
                    if (action.equals("com.android.music.queuechanged")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1371638277:
                    if (action.equals("com.google.android.music.fullstateupdate")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 119692108:
                    if (action.equals("com.android.music.playstatechanged")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 290283226:
                    if (action.equals("com.android.music.metachanged")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            str = null;
            if (c == 0 || c == 1) {
                int intExtra = intent.getIntExtra("playerState", -1);
                if (PlayerConstants.isError(intExtra)) {
                    if (this.mApplicationVisibilityTracker.isUserInterfaceVisible()) {
                        str = String.valueOf(true);
                    } else {
                        str = String.valueOf(false);
                    }
                }
                this.mStopWatch.reset();
                if (intExtra == 0) {
                    Log.i("PlaybackClient", "PlayerState IDLE - resetting and pausing stopwatch");
                    this.mStopWatch.reset();
                    this.mStopWatch.pause();
                } else if (intExtra == 3) {
                    Log.i("PlaybackClient", "PlayerState is PLAYING - starting stopwatch");
                    this.mStopWatch.start();
                } else {
                    Log.i("PlaybackClient", "pausing stopwatch");
                    this.mStopWatch.pause();
                }
            } else if (c == 2) {
                long elapsedTrackTimeMillis = getElapsedTrackTimeMillis();
                StringBuilder sb = new StringBuilder(83);
                sb.append("META_CHANGED resetting and pausing stopwatch. Elapsed time was ");
                sb.append(elapsedTrackTimeMillis);
                Log.i("PlaybackClient", sb.toString());
                this.mStopWatch.reset();
                this.mStopWatch.pause();
            } else if (c == 3) {
                long elapsedTrackTimeMillis2 = getElapsedTrackTimeMillis();
                StringBuilder sb2 = new StringBuilder(85);
                sb2.append("QUEUE_CHANGED resetting and starting stopwatch. Elapsed time was ");
                sb2.append(elapsedTrackTimeMillis2);
                Log.i("PlaybackClient", sb2.toString());
                this.mStopWatch.reset();
                this.mStopWatch.start();
            }
            PlaybackStateWrapper.updateStateFromIntent(this.mInternalState, intent);
            PlaybackState immutablePlaybackState = this.mInternalState.getImmutablePlaybackState();
            this.mPlaybackState = immutablePlaybackState;
            String valueOf = String.valueOf(immutablePlaybackState);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb3.append("updatePlaybackState ");
            sb3.append(valueOf);
            Log.i("PlaybackClient", sb3.toString());
            this.mPlayPositionInMillis = this.mPlaybackState.elapsedTrackTimeMillis;
        }
        notifyListeners(intent);
        return str;
    }

    private void sendIntent(Intent intent) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("Sending intent to service intent=%s extras=%s", intent, DebugUtils.bundleToString(intent.getExtras())));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", intent);
        this.mServiceHelper.sendToMessengerService(bundle);
    }

    private void startWakefulService(Intent intent) {
        if (LOGV) {
            Log.d("PlaybackClient", String.format("startWakefulService intent=%s extras=%s", intent, DebugUtils.bundleToString(intent.getExtras())));
        }
        intent.putExtra("isWakefulService", true);
        this.mWakeLock.acquire(WAKELOCK_TIMEOUT);
        sendIntent(intent);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void registerListener(PlaybackStateListener listener) {
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void unregisterListener(PlaybackStateListener listener) {
        this.mListeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void notifyListeners(final Intent intent) {
        char c;
        String action = intent.getAction();
        for (PlaybackStateListener playbackStateListener : this.mListeners) {
            switch (action.hashCode()) {
                case -1661178856:
                    if (action.equals("com.android.music.queuechanged")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1371638277:
                    if (action.equals("com.google.android.music.fullstateupdate")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -725314105:
                    if (action.equals("com.google.android.music.ratingchanged")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -566361656:
                    if (action.equals("com.google.android.music.shufflemodechanged")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -46493978:
                    if (action.equals("com.google.android.music.skiplimitreached")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 119692108:
                    if (action.equals("com.android.music.playstatechanged")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 290283226:
                    if (action.equals("com.android.music.metachanged")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 316134952:
                    if (action.equals("com.google.android.music.refreshfailed")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 469161609:
                    if (action.equals("com.google.android.music.audiosessionidchanged")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 831308044:
                    if (action.equals("com.google.android.music.mix.generationfinished")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 1488235491:
                    if (action.equals("com.google.android.music.skiplimitreset")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1883087972:
                    if (action.equals("com.google.android.music.refreshcomplete")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    playbackStateListener.onQueueChanged();
                    break;
                case 2:
                    playbackStateListener.onQueueChanged();
                    playbackStateListener.onPlaybackStateChanged(getPlaybackState());
                    playbackStateListener.onMediaSessionTokenChanged();
                    break;
                case 3:
                    playbackStateListener.onTrackChanged(getPlaybackState());
                    break;
                case 4:
                    playbackStateListener.onRatingChanged(intent.getIntExtra("rating", 0));
                    break;
                case 5:
                case 6:
                    playbackStateListener.onSkipLimitReached(getPlaybackState().isSkipLimitReached);
                    break;
                case 7:
                    playbackStateListener.onRefresh(true);
                    break;
                case '\b':
                    playbackStateListener.onRefresh(false);
                    break;
                case '\t':
                    playbackStateListener.onPlayStateChanged(getPlaybackState().playerState);
                    playbackStateListener.onPlaybackStateChanged(getPlaybackState());
                    break;
                case '\n':
                    break;
                case 11:
                    playbackStateListener.onMixGenerationFinished(intent.getBooleanExtra("com.google.android.music.mix.isMixSuccess", false));
                    break;
                default:
                    playbackStateListener.onPlaybackStateChanged(getPlaybackState());
                    break;
            }
        }
        if ("com.android.music.metachanged".equals(action)) {
            boolean booleanExtra = intent.getBooleanExtra("isCurrentTrackFullyBuffered", false);
            long j = getPlaybackState().durationMillis;
            if (LOGV) {
                StringBuilder sb = new StringBuilder(54);
                sb.append("Reset buffer progress listeners, isFullyBuffered=");
                sb.append(booleanExtra);
                Log.v("PlaybackClient", sb.toString());
            }
            for (BufferProgressListener bufferProgressListener : this.mBufferProgressListeners) {
                bufferProgressListener.reset(booleanExtra, j);
            }
        }
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void registerBufferProgressListener(BufferProgressListener listener) {
        this.mBufferProgressListeners.add(listener);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void unregisterBufferProgressListener(BufferProgressListener listener) {
        this.mBufferProgressListeners.remove(listener);
    }

    @Override // com.google.android.music.playback2.client.PlaybackClientInterface
    public void updateBufferProgress(Intent intent) {
        TrackDownloadProgress trackDownloadProgress = (TrackDownloadProgress) IntentUtils.getParcelable(intent, "trackdownloadprogress");
        if (LOGV) {
            String valueOf = String.valueOf(trackDownloadProgress);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
            sb.append("Notifying buffer progress listeners, progress=");
            sb.append(valueOf);
            Log.d("PlaybackClient", sb.toString());
        }
        if (trackDownloadProgress != null) {
            for (BufferProgressListener bufferProgressListener : this.mBufferProgressListeners) {
                bufferProgressListener.onBufferingProgress(trackDownloadProgress);
            }
        }
    }
}
