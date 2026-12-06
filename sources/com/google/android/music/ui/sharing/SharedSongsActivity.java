package com.google.android.music.ui.sharing;

import android.accounts.Account;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.lifecycle.LifecycleLoggedActivity;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SharedAlbumSongList;
import com.google.android.music.medialist.SharedPlaylistUtil;
import com.google.android.music.medialist.SharedSingleSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SongData;
import com.google.android.music.medialist.SongDataList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sharedpreview.JsonResponse;
import com.google.android.music.sharedpreview.SharedAlbumResponse;
import com.google.android.music.sharedpreview.SharedPreviewClient;
import com.google.android.music.sharedpreview.SharedSongResponse;
import com.google.android.music.sharedpreview.Track;
import com.google.android.music.tutorial.SignupStatus;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import java.util.List;

/* loaded from: classes2.dex */
public class SharedSongsActivity extends LifecycleLoggedActivity implements View.OnClickListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private AsyncWorker mAsyncWorker;
    private Button mButton;
    private MusicPreferences mMusicPreferences;
    private ProgressBar mProgressBar;
    private Button mSecondaryButton;
    private TextView mTextView;
    private Uri mUri;
    private boolean mIsSharedPlaylist = false;
    private BroadcastReceiver mReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.sharing.SharedSongsActivity.1
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if ("com.google.android.music.VERIFIED_ACCOUNTS_CHANGED".equals(intent.getAction())) {
                SharedSongsActivity.this.mAsyncWorker.sendEmptyMessage(1);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mMusicPreferences = MusicPreferences.getMusicPreferences(this, this);
        setContentView(R.layout.waiting_for_item);
        this.mProgressBar = (ProgressBar) findViewById(R.id.progress);
        this.mTextView = (TextView) findViewById(R.id.text);
        Button button = (Button) findViewById(R.id.positive_button);
        this.mButton = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.secondary_action_button);
        this.mSecondaryButton = button2;
        button2.setOnClickListener(this);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        if (stringExtra != null) {
            this.mUri = Uri.parse(stringExtra);
        }
        if (this.mUri == null) {
            this.mUri = intent.getData();
            this.mIsSharedPlaylist = true;
        }
        Uri uri = this.mUri;
        if (uri == null) {
            Log.e("SharedSongsActivity", "SharedSongsActivity needs a uri to launch.");
            finish();
            return;
        }
        if (!TextUtils.isEmpty(uri.toString())) {
            Factory.getMusicEventLogger(this).logMusicAppLink(this.mUri.toString(), intent);
        }
        if (LOGV) {
            String valueOf = String.valueOf(this.mUri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 11);
            sb.append("Shared url=");
            sb.append(valueOf);
            Log.d("SharedSongsActivity", sb.toString());
        }
        this.mAsyncWorker = new AsyncWorker();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            this.mAsyncWorker.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        registerReceiver(this.mReceiver, new IntentFilter("com.google.android.music.VERIFIED_ACCOUNTS_CHANGED"));
        if (this.mIsSharedPlaylist) {
            this.mAsyncWorker.sendEmptyMessage(5);
        } else {
            this.mAsyncWorker.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        unregisterReceiver(this.mReceiver);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MusicPreferences.releaseMusicPreferences(this);
        AsyncWorker asyncWorker = this.mAsyncWorker;
        if (asyncWorker != null) {
            asyncWorker.quit();
        }
    }

    /* loaded from: classes2.dex */
    private class AsyncWorker extends LoggableHandler {
        public AsyncWorker() {
            super(AsyncWorker.class.getName());
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 1) {
                if (i == 2) {
                    SharedSongsActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.sharing.SharedSongsActivity.AsyncWorker.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AsyncWorker.this.checkAccountsMatch();
                        }
                    });
                } else if (i == 3) {
                    processGetShared();
                } else if (i == 4) {
                    SharedSongsActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.sharing.SharedSongsActivity.AsyncWorker.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(SharedSongsActivity.this, SharedSongsActivity.this.getString(R.string.shared_playlist_not_available), 0).show();
                            AppNavigation.goListenNow(SharedSongsActivity.this);
                            SharedSongsActivity.this.finish();
                        }
                    });
                } else if (i == 5) {
                    processGetSharedPlaylist();
                }
            } else if (SharedSongsActivity.this.mMusicPreferences.getStoreAvailableLastChecked() > 0) {
                if (!SharedSongsActivity.this.mMusicPreferences.isStoreAvailablilityVerified()) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(SharedSongsActivity.this.mUri);
                    intent.addFlags(268435456);
                    intent.addFlags(32768);
                    intent.addFlags(524288);
                    SharedSongsActivity.this.startActivity(intent);
                    SharedSongsActivity.this.finish();
                    return;
                }
                sendEmptyMessage(2);
            } else {
                SignupStatus.launchVerificationCheckWithFallbackTask(SharedSongsActivity.this);
            }
        }

        private void processGetSharedPlaylist() {
            List<String> pathSegments = SharedSongsActivity.this.mUri.getPathSegments();
            if (pathSegments.size() < 3) {
                String valueOf = String.valueOf(SharedSongsActivity.this.mUri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
                sb.append("Invalid url: ");
                sb.append(valueOf);
                Log.e("SharedSongsActivity", sb.toString());
                sendEmptyMessage(4);
                return;
            }
            String str = pathSegments.get(2);
            if (SharedSongsActivity.LOGV) {
                String valueOf2 = String.valueOf(str);
                Log.d("SharedSongsActivity", valueOf2.length() != 0 ? "shareToken=".concat(valueOf2) : new String("shareToken="));
            }
            if (str == null) {
                Log.e("SharedSongsActivity", "Failed to get share token");
                sendEmptyMessage(4);
                return;
            }
            if (ConfigUtils.shouldForceSignUp(MusicLinks.isForceSignUpEnabled(SharedSongsActivity.this.mUri), MusicLinks.isForceSignUpNonFamilyEnabled(SharedSongsActivity.this.mUri))) {
                if (TutorialUtils.launchTutorialToTryNautilusWithPlaylistDestination(SharedSongsActivity.this, SignupNavigationContext.FROM_LINK, str, MusicLinks.getCoupon(SharedSongsActivity.this.mUri), false, false)) {
                    return;
                }
            }
            boolean equals = TrackJson.MEDIA_TYPE_TRACK.equals(SharedSongsActivity.this.mUri.getQueryParameter("play"));
            SharedWithMeSongList sharedPlaylist = SharedPlaylistUtil.getSharedPlaylist(SharedSongsActivity.this, str);
            if (sharedPlaylist == null) {
                Log.e("SharedSongsActivity", "Failed to get shared playlist");
                sendEmptyMessage(4);
                return;
            }
            showSongList(sharedPlaylist, equals);
        }

        private void processGetShared() {
            SongList sharedSingleSongList;
            JsonResponse metaDataResponse = new SharedPreviewClient(SharedSongsActivity.this.getApplicationContext()).getMetaDataResponse(SharedSongsActivity.this.mUri.toString());
            if (metaDataResponse == null) {
                Log.w("SharedSongsActivity", "Failed to retrieve shared content.");
                sendEmptyMessage(4);
                return;
            }
            if (metaDataResponse instanceof SharedAlbumResponse) {
                SharedAlbumResponse sharedAlbumResponse = (SharedAlbumResponse) metaDataResponse;
                SongDataList songDataList = new SongDataList();
                for (Track track : sharedAlbumResponse.mTracks) {
                    SongData songData = new SongData();
                    songData.mAlbumArtist = sharedAlbumResponse.mAlbumArtist;
                    songData.mArtist = sharedAlbumResponse.mAlbumArtist;
                    songData.mAlbum = sharedAlbumResponse.mAlbumTitle;
                    songData.mTitle = track.mTitle;
                    songData.mDuration = track.mDurationMsecs;
                    songData.mAlbumId = 0L;
                    songData.mAlbumArtistId = 0L;
                    songData.mArtistSort = "";
                    songData.mHasRemote = 0;
                    songData.mHasLocal = 0;
                    songData.mRating = 0;
                    songData.mSourceId = "";
                    songData.mDomainParam = SharedSongsActivity.this.mUri.toString() + "&mode=streaming&tid=" + track.mId;
                    songDataList.mList.add(songData);
                }
                sharedSingleSongList = new SharedAlbumSongList(sharedAlbumResponse.mAlbumArtUrl, sharedAlbumResponse.mStoreUrl, songDataList);
            } else if (metaDataResponse instanceof SharedSongResponse) {
                SharedSongResponse sharedSongResponse = (SharedSongResponse) metaDataResponse;
                SongData songData2 = new SongData();
                songData2.mArtist = sharedSongResponse.mTrackArtist;
                songData2.mAlbum = sharedSongResponse.mAlbumTitle;
                songData2.mTitle = sharedSongResponse.mTrackTitle;
                songData2.mDuration = sharedSongResponse.mDurationMsecs;
                songData2.mAlbumArtist = songData2.mArtist;
                songData2.mAlbumId = 0L;
                songData2.mAlbumArtistId = 0L;
                songData2.mArtistSort = "";
                songData2.mHasRemote = 0;
                songData2.mHasLocal = 0;
                songData2.mRating = 0;
                songData2.mSourceId = "";
                songData2.mDomainParam = SharedSongsActivity.this.mUri.toString() + "&mode=streaming";
                sharedSingleSongList = new SharedSingleSongList(sharedSongResponse.mAlbumArtUrl, sharedSongResponse.mStoreUrl, songData2);
            } else {
                String valueOf = String.valueOf(metaDataResponse);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
                sb.append("Unknown song list: ");
                sb.append(valueOf);
                Log.e("SharedSongsActivity", sb.toString());
                sendEmptyMessage(4);
                return;
            }
            showSongList(sharedSingleSongList, false);
        }

        private void showSongList(final SongList songList, final boolean autoPlay) {
            SharedSongsActivity.this.runOnUiThread(new Runnable() { // from class: com.google.android.music.ui.sharing.SharedSongsActivity.AsyncWorker.3
                @Override // java.lang.Runnable
                public void run() {
                    Intent showSonglistIntent = AppNavigation.getShowSonglistIntent(SharedSongsActivity.this, songList);
                    showSonglistIntent.addFlags(335544320);
                    showSonglistIntent.putExtra("autoplay", autoPlay);
                    SharedSongsActivity.this.startActivity(showSonglistIntent);
                    SharedSongsActivity.this.finish();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void checkAccountsMatch() {
            Account syncAccount = SharedSongsActivity.this.mMusicPreferences.getSyncAccount();
            if (syncAccount == null) {
                if (!TutorialUtils.launchTutorialOnDemand(SharedSongsActivity.this, SignupNavigationContext.UNKNOWN_SIGNUP_NAVIGATION_CONTEXT, true)) {
                    SharedSongsActivity.this.finish();
                    return;
                }
                return;
            }
            String stringExtra = SharedSongsActivity.this.getIntent().getStringExtra("authAccount");
            if (stringExtra == null) {
                Log.e("SharedSongsActivity", "G+ did not provide account extra");
                SharedSongsActivity.this.finish();
            } else if (!stringExtra.equalsIgnoreCase(syncAccount.name)) {
                SharedSongsActivity.this.mTextView.setText(SharedSongsActivity.this.getString(R.string.gplus_wrong_account, new Object[]{stringExtra, syncAccount.name}));
                SharedSongsActivity.this.mSecondaryButton.setText(R.string.switch_account_button);
                SharedSongsActivity.this.mSecondaryButton.setVisibility(0);
                SharedSongsActivity.this.mTextView.setGravity(8388627);
                SharedSongsActivity.this.mProgressBar.setVisibility(8);
            } else {
                SharedSongsActivity.this.mTextView.setText(SharedSongsActivity.this.getResources().getString(R.string.wait_for_item));
                SharedSongsActivity.this.mProgressBar.setVisibility(0);
                SharedSongsActivity.this.mSecondaryButton.setVisibility(8);
                SharedSongsActivity.this.mTextView.setGravity(17);
                SharedSongsActivity.this.mAsyncWorker.sendEmptyMessage(3);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == this.mButton) {
            finish();
        } else if (v == this.mSecondaryButton) {
            TutorialUtils.launchTutorialToChooseAccountForResult(this, true, 1);
        }
    }
}
