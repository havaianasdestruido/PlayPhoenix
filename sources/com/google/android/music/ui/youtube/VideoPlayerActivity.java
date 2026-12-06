package com.google.android.music.ui.youtube;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.lifecycle.LifecycleLoggedYouTubeBaseActivity;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.ui.UIStateManager;
import com.google.android.youtube.player.YouTubeInitializationResult;
import com.google.android.youtube.player.YouTubePlayer;
import com.google.android.youtube.player.YouTubePlayerView;

/* loaded from: classes2.dex */
public class VideoPlayerActivity extends LifecycleLoggedYouTubeBaseActivity implements YouTubePlayer.OnInitializedListener, YouTubePlayer.PlayerStateChangeListener {
    private String mVideoId;
    private YouTubePlayerView mYouTubePlayerView;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedYouTubeBaseActivity, com.google.android.youtube.player.YouTubeBaseActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.video_player);
        YouTubePlayerView youTubePlayerView = (YouTubePlayerView) findViewById(R.id.youtube_view);
        this.mYouTubePlayerView = youTubePlayerView;
        youTubePlayerView.initialize("AIzaSyCQ8d_gKWCBARS-s47D9rCG9QtnNxxSz-I", this);
        String stringExtra = getIntent().getStringExtra("videoId");
        this.mVideoId = stringExtra;
        if (stringExtra == null) {
            throw new RuntimeException("Invalid video ID in intent.");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedYouTubeBaseActivity, com.google.android.youtube.player.YouTubeBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        UIStateManager.getInstance().onResume();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedYouTubeBaseActivity, com.google.android.youtube.player.YouTubeBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        UIStateManager.getInstance().onPause();
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.OnInitializedListener
    public void onInitializationSuccess(YouTubePlayer.Provider provider, YouTubePlayer player, boolean wasRestored) {
        player.addFullscreenControlFlag(8);
        player.setShowFullscreenButton(false);
        player.setPlayerStateChangeListener(this);
        PlaybackClient.getInstance(this).pause();
        if (!wasRestored) {
            player.loadVideo(this.mVideoId);
        }
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.OnInitializedListener
    public void onInitializationFailure(YouTubePlayer.Provider provider, YouTubeInitializationResult errorReason) {
        if (errorReason.isUserRecoverableError()) {
            errorReason.getErrorDialog(this, 1).show();
        } else {
            Toast.makeText(this, String.format(getString(R.string.youtube_player_initialization_error), errorReason.toString()), 1).show();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            this.mYouTubePlayerView.initialize("AIzaSyCQ8d_gKWCBARS-s47D9rCG9QtnNxxSz-I", this);
        }
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.PlayerStateChangeListener
    public void onVideoEnded() {
        finish();
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.PlayerStateChangeListener
    public void onAdStarted() {
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.PlayerStateChangeListener
    public void onError(YouTubePlayer.ErrorReason arg0) {
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.PlayerStateChangeListener
    public void onLoaded(String arg0) {
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.PlayerStateChangeListener
    public void onLoading() {
    }

    @Override // com.google.android.youtube.player.YouTubePlayer.PlayerStateChangeListener
    public void onVideoStarted() {
    }
}
