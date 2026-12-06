package com.google.android.music.ui.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.music.R;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackState;
import com.google.android.music.playback2.client.PlaybackStateListener;

/* loaded from: classes2.dex */
public class PlayingIndicator extends LinearLayout {
    private AnimationDrawable mAnimation1;
    private AnimationDrawable mAnimation2;
    private AnimationDrawable mAnimation3;
    private boolean mAttachedToWindow;
    private Context mContext;
    private int mCurrentState;
    private ImageView mImage1;
    private ImageView mImage2;
    private ImageView mImage3;
    private PlaybackStateListener mPlaybackStateListener;
    private boolean mReceiverRegistered;

    public PlayingIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mCurrentState = 0;
        this.mReceiverRegistered = false;
        this.mPlaybackStateListener = new PlaybackStateListener() { // from class: com.google.android.music.ui.common.PlayingIndicator.1
            @Override // com.google.android.music.playback2.client.PlaybackStateListener
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                PlayingIndicator.this.updatePlayState(playbackState.playerState == 3, false, false);
            }
        };
        this.mContext = context;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = (int) TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        ImageView imageView = new ImageView(context);
        this.mImage1 = imageView;
        imageView.setLayoutParams(layoutParams);
        addView(this.mImage1);
        ImageView imageView2 = new ImageView(context);
        this.mImage2 = imageView2;
        imageView2.setLayoutParams(layoutParams);
        addView(this.mImage2);
        ImageView imageView3 = new ImageView(context);
        this.mImage3 = imageView3;
        imageView3.setLayoutParams(layoutParams);
        addView(this.mImage3);
        Resources resources = context.getResources();
        this.mAnimation1 = (AnimationDrawable) resources.getDrawable(R.drawable.peak_meter_1);
        this.mAnimation2 = (AnimationDrawable) resources.getDrawable(R.drawable.peak_meter_2);
        this.mAnimation3 = (AnimationDrawable) resources.getDrawable(R.drawable.peak_meter_3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        handleAttachedToWindow();
    }

    private void registerReceiver() {
        if (this.mAttachedToWindow && !this.mReceiverRegistered) {
            PlaybackClient.getInstance(this.mContext).registerListener(this.mPlaybackStateListener);
            this.mReceiverRegistered = true;
        }
    }

    private void unregisterReceiver() {
        if (this.mReceiverRegistered) {
            PlaybackClient.getInstance(this.mContext).unregisterListener(this.mPlaybackStateListener);
            this.mReceiverRegistered = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        handleDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        handleDetachedFromWindow();
        super.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        handleAttachedToWindow();
    }

    private void handleAttachedToWindow() {
        this.mAttachedToWindow = true;
        if (this.mCurrentState != 0) {
            registerReceiver();
            int i = this.mCurrentState;
            if (i == 1) {
                stopAnimation();
            } else if (i == 2) {
                startAnimation();
            }
        }
    }

    private void handleDetachedFromWindow() {
        unregisterReceiver();
        this.mAttachedToWindow = false;
        stopAnimation();
    }

    private void setPlayState(int state) {
        if (this.mCurrentState == state) {
            return;
        }
        this.mCurrentState = state;
        if (state == 0) {
            unregisterReceiver();
            stopAnimation();
        } else if (state == 1) {
            registerReceiver();
            stopAnimation();
        } else if (state == 2) {
            registerReceiver();
            startAnimation();
        } else {
            StringBuilder sb = new StringBuilder(42);
            sb.append("setPlayState: unexpected state ");
            sb.append(state);
            Log.wtf("PlayingIndicator", sb.toString());
        }
    }

    private void startAnimation() {
        this.mImage1.setImageDrawable(this.mAnimation1);
        this.mImage2.setImageDrawable(this.mAnimation2);
        this.mImage3.setImageDrawable(this.mAnimation3);
        this.mAnimation1.stop();
        this.mAnimation2.stop();
        this.mAnimation3.stop();
        this.mAnimation1.start();
        this.mAnimation2.start();
        this.mAnimation3.start();
    }

    private void stopAnimation() {
        this.mAnimation1.stop();
        this.mAnimation2.stop();
        this.mAnimation3.stop();
        this.mImage1.setImageResource(R.drawable.indicator_playing_peak_meter_1);
        this.mImage2.setImageResource(R.drawable.indicator_playing_peak_meter_1);
        this.mImage3.setImageResource(R.drawable.indicator_playing_peak_meter_1);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 0) {
            updatePlayState(PlaybackClient.getInstance(this.mContext).getPlaybackState().playerState == 3, false, false);
        } else if (visibility == 8) {
            setPlayState(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayState(boolean isPlaying, boolean isStreaming, boolean isPreparing) {
        if (isPreparing && isStreaming) {
            setPlayState(1);
        } else if (isPlaying) {
            setPlayState(2);
        } else {
            setPlayState(1);
        }
    }
}
