package com.google.android.music.ui.playback;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.SyncStatusObserver;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.lifecycle.LifecycleLoggedActivity;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.OpenMetajamItemInfo;
import com.google.android.music.utils.async.AsyncWorkers;

/* loaded from: classes2.dex */
public class PlaySongsActivity extends LifecycleLoggedActivity implements View.OnClickListener, OpenMetajamItemCallback {
    private AsyncCheckupWorker mAsyncWorker;
    private String mMarketAccount;
    private String mMusicAccount;
    private MusicPreferences mMusicPreferences;
    private Button mPositiveButton;
    private ProgressBar mProgressBar;
    private Button mSecondaryButton;
    private String mStoreId;
    private Object mSyncObserverHandle;
    private TextView mTextView;
    private CheckState mCurrentState = null;
    private SyncStatusObserver mSyncObserver = new SyncStatusObserver() { // from class: com.google.android.music.ui.playback.PlaySongsActivity.2
        @Override // android.content.SyncStatusObserver
        public void onStatusChanged(int which) {
            if (!PlaySongsActivity.this.isSyncActive()) {
                PlaySongsActivity.this.mAsyncWorker.sendEmptyMessage(3);
            }
        }
    };
    private ContentObserver mContentObserver = new ContentObserver(AsyncWorkers.getUIBackgroundWorker()) { // from class: com.google.android.music.ui.playback.PlaySongsActivity.3
        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            PlaySongsActivity.this.mAsyncWorker.sendEmptyMessage(2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum CheckState {
        WAITING_FOR_SYNC,
        ACCOUNT_MATCH_FAILURE,
        SYNC_FAILURE
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mMusicPreferences = MusicPreferences.getMusicPreferences(this, this);
        this.mAsyncWorker = new AsyncCheckupWorker();
        setContentView(R.layout.waiting_for_item);
        this.mProgressBar = (ProgressBar) findViewById(R.id.progress);
        this.mTextView = (TextView) findViewById(R.id.text);
        Button button = (Button) findViewById(R.id.positive_button);
        this.mPositiveButton = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.secondary_action_button);
        this.mSecondaryButton = button2;
        button2.setOnClickListener(this);
        this.mSyncObserverHandle = ContentResolver.addStatusChangeListener(4, this.mSyncObserver);
        getContentResolver().registerContentObserver(MusicContent.CONTENT_URI, true, this.mContentObserver);
        String stringExtra = getIntent().getStringExtra("storeId");
        this.mStoreId = stringExtra;
        if (stringExtra == null) {
            Log.e("PlaySongsAct", "storeId extra was not supplied");
            finish();
            return;
        }
        this.mMusicPreferences.runWithPreferenceService(new Runnable() { // from class: com.google.android.music.ui.playback.PlaySongsActivity.1
            @Override // java.lang.Runnable
            public void run() {
                PlaySongsActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.playback.PlaySongsActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PlaySongsActivity.this.mMusicPreferences.isNautilusEnabled()) {
                            PlaySongsActivity.this.mAsyncWorker.sendEmptyMessage(6);
                        } else if (PlaySongsActivity.this.doesMarketAccountMatchMusicAccount()) {
                            PlaySongsActivity.this.startState(CheckState.WAITING_FOR_SYNC);
                            PlaySongsActivity.this.mAsyncWorker.sendEmptyMessage(1);
                        } else if (!PlaySongsActivity.this.isFinishing()) {
                            PlaySongsActivity.this.startState(CheckState.ACCOUNT_MATCH_FAILURE);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doesMarketAccountMatchMusicAccount() {
        String stringExtra = getIntent().getStringExtra("authAccount");
        this.mMarketAccount = stringExtra;
        if (stringExtra != null) {
            Account syncAccount = this.mMusicPreferences.getSyncAccount();
            if (syncAccount == null) {
                if (!TutorialUtils.launchTutorialOnDemand(this, SignupNavigationContext.UNKNOWN_SIGNUP_NAVIGATION_CONTEXT, true)) {
                    finish();
                }
                return false;
            } else if (!syncAccount.name.equalsIgnoreCase(this.mMarketAccount)) {
                this.mMusicAccount = syncAccount.name;
                return false;
            }
        } else {
            Log.w("PlaySongsAct", "Market did not provide the account name");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void startState(CheckState state) {
        this.mCurrentState = state;
        int i = AnonymousClass4.$SwitchMap$com$google$android$music$ui$playback$PlaySongsActivity$CheckState[state.ordinal()];
        if (i == 1) {
            this.mProgressBar.setVisibility(0);
            this.mTextView.setGravity(48);
            this.mTextView.setText(getResources().getString(R.string.wait_for_item));
            this.mSecondaryButton.setVisibility(8);
            Bundle bundle = new Bundle();
            bundle.putBoolean("expedited", true);
            bundle.putBoolean("force", true);
            ContentResolver.requestSync(this.mMusicPreferences.getSyncAccount(), "com.google.android.music.MusicContent", bundle);
        } else if (i == 2) {
            this.mTextView.setText(getString(R.string.market_wrong_account, new Object[]{this.mMarketAccount, this.mMusicAccount}));
            this.mSecondaryButton.setText(R.string.switch_account_button);
            this.mSecondaryButton.setVisibility(0);
            this.mTextView.setGravity(8388627);
            this.mProgressBar.setVisibility(8);
        } else if (i == 3) {
            this.mSecondaryButton.setText(R.string.retry_button);
            this.mSecondaryButton.setVisibility(0);
            this.mTextView.setGravity(17);
            this.mTextView.setText(getResources().getString(R.string.wait_for_item_failure));
            this.mProgressBar.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.playback.PlaySongsActivity$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$playback$PlaySongsActivity$CheckState;

        static {
            int[] iArr = new int[CheckState.values().length];
            $SwitchMap$com$google$android$music$ui$playback$PlaySongsActivity$CheckState = iArr;
            try {
                iArr[CheckState.WAITING_FOR_SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$playback$PlaySongsActivity$CheckState[CheckState.ACCOUNT_MATCH_FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$playback$PlaySongsActivity$CheckState[CheckState.SYNC_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mAsyncWorker.quit();
        ContentResolver.removeStatusChangeListener(this.mSyncObserverHandle);
        getContentResolver().unregisterContentObserver(this.mContentObserver);
        MusicPreferences.releaseMusicPreferences(this);
    }

    /* loaded from: classes2.dex */
    private class AsyncCheckupWorker extends LoggableHandler {
        private boolean mFinished;
        private long mFoundLocalId;
        private boolean mFoundSingleSong;
        private String mTitle;

        public AsyncCheckupWorker() {
            super(AsyncCheckupWorker.class.getName());
            this.mFoundLocalId = -1L;
            this.mTitle = null;
            this.mFoundSingleSong = false;
            this.mFinished = false;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                case 2:
                case 3:
                    if (checkIfExists()) {
                        if (msg.what != 1) {
                            int i = msg.what;
                        }
                        postSuccess();
                        return;
                    } else if (msg.what == 3) {
                        postFailure();
                        return;
                    } else {
                        return;
                    }
                case 4:
                    processSuccess();
                    return;
                case 5:
                    PlaySongsActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.playback.PlaySongsActivity.AsyncCheckupWorker.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PlaySongsActivity.this.startState(CheckState.SYNC_FAILURE);
                        }
                    });
                    return;
                case 6:
                    processNautilusSuccess();
                    return;
                default:
                    return;
            }
        }

        private boolean checkIfExists() {
            ColumnIndexableCursor query = MusicUtils.query(PlaySongsActivity.this, MusicContent.AutoPlaylists.Members.getAutoPlaylistItemUri(-3L, PlaySongsActivity.this.mStoreId), new String[]{"_id", "title"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        this.mFoundLocalId = query.getLong(0);
                        this.mTitle = query.getString(1);
                        this.mFoundSingleSong = true;
                        return true;
                    }
                } finally {
                }
            }
            IOUtils.safeClose(query);
            query = MusicUtils.query(PlaySongsActivity.this, AlbumContract.getStoreAlbumUri(PlaySongsActivity.this.mStoreId), new String[]{"album_id"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        this.mFoundLocalId = query.getLong(0);
                        this.mFoundSingleSong = false;
                        return true;
                    }
                } finally {
                }
            }
            return false;
        }

        private void postSuccess() {
            Message obtainMessage = obtainMessage();
            obtainMessage.what = 4;
            sendMessage(obtainMessage);
        }

        private void postFailure() {
            sendEmptyMessage(5);
        }

        private void processSuccess() {
            SongList albumSongList;
            if (this.mFinished) {
                return;
            }
            this.mFinished = true;
            if (this.mFoundSingleSong) {
                albumSongList = new SingleSongList(ContainerDescriptor.newSingleSongDescriptor(this.mFoundLocalId, this.mTitle), this.mFoundLocalId, this.mTitle);
            } else {
                albumSongList = new AlbumSongList(this.mFoundLocalId, false);
            }
            playSonglistAsync(albumSongList);
        }

        private void processNautilusSuccess() {
            if (this.mFinished) {
                return;
            }
            this.mFinished = true;
            OpenMetajamItemInfo openMetajamItemInfo = new OpenMetajamItemInfo();
            openMetajamItemInfo.setItemId(PlaySongsActivity.this.mStoreId);
            openMetajamItemInfo.setAutoPlay(true);
            PlaySongsActivity playSongsActivity = PlaySongsActivity.this;
            AppNavigation.openMetajamItem(playSongsActivity, openMetajamItemInfo, playSongsActivity);
        }

        private void playSonglistAsync(final SongList songList) {
            PlaySongsActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.playback.PlaySongsActivity.AsyncCheckupWorker.2
                @Override // java.lang.Runnable
                public void run() {
                    PlaybackClient.getInstance(PlaySongsActivity.this.getApplicationContext()).playSongList(songList);
                    AppNavigation.goHome(PlaySongsActivity.this);
                    PlaySongsActivity.this.finish();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSyncActive() {
        Account streamingAccount = this.mMusicPreferences.getStreamingAccount();
        if (streamingAccount == null) {
            return false;
        }
        return ContentResolver.isSyncActive(streamingAccount, "com.google.android.music.MusicContent");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == this.mPositiveButton) {
            finish();
        } else if (v == this.mSecondaryButton) {
            int i = AnonymousClass4.$SwitchMap$com$google$android$music$ui$playback$PlaySongsActivity$CheckState[this.mCurrentState.ordinal()];
            if (i == 2) {
                TutorialUtils.launchTutorialToChooseAccountForResult(this, true, 1);
            } else if (i == 3) {
                startState(CheckState.WAITING_FOR_SYNC);
            }
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (doesMarketAccountMatchMusicAccount()) {
                startState(CheckState.WAITING_FOR_SYNC);
                this.mAsyncWorker.sendEmptyMessage(1);
            } else if (!isFinishing()) {
                startState(CheckState.ACCOUNT_MATCH_FAILURE);
            }
        }
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onSuccess() {
        finish();
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onTrackError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onAlbumError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onArtistError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onSeriesError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onEpisodeError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onSituationError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onStationError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onConnectionError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }

    @Override // com.google.android.music.navigation.OpenMetajamItemCallback
    public void onLookupError() {
        this.mAsyncWorker.sendEmptyMessage(5);
    }
}
