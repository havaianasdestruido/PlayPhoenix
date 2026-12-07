package com.google.android.music.ui.nowplaying2;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.res.Resources;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.playback2.client.PlaybackState;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.common.PlayPauseButton;
import com.google.android.music.ui.dialogs.WoodstockUpsellDialogFragment;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.PodcastUtils;

/* loaded from: classes2.dex */
public class PlaybackControls implements View.OnClickListener {
    private AccessibilityManager mAccessibilityManager;
    private final MusicEventLogger mEventLogger;
    private ImageButton mNextButton;
    private FragmentActivity mParentActivity;
    private PlayPauseButton mPauseButton;
    protected PlaybackClientInterface mPlaybackClient;
    private ImageButton mPrevButton;
    private ImageView mRepeatButton;
    private boolean mShowUpsells;
    private ImageView mShuffleButton;
    private ImageView mSkipBackwardButton;
    private ImageView mSkipForwardButton;
    private boolean mIsPrevDisabled = false;
    private boolean mIsNextDisabled = false;
    private boolean mShowUpsellDialogForCurrentTrack = true;
    private boolean mIsTabletExperience = UIStateManager.getInstance().getPrefs().isTabletMusicExperience();

    public PlaybackControls(FragmentActivity parentActivity, ImageButton prevButton, PlayPauseButton playPauseButton, ImageButton nextButton, ImageView repeatButton, ImageView shuffleButton, ImageView skipForwardButton, ImageView skipBackwardButton, boolean showUpsells, PlaybackClientInterface playbackClient) {
        this.mEventLogger = Factory.getMusicEventLogger(parentActivity);
        this.mParentActivity = parentActivity;
        this.mPrevButton = prevButton;
        this.mPauseButton = playPauseButton;
        this.mNextButton = nextButton;
        this.mShuffleButton = shuffleButton;
        this.mRepeatButton = repeatButton;
        this.mSkipForwardButton = skipForwardButton;
        this.mSkipBackwardButton = skipBackwardButton;
        this.mAccessibilityManager = (AccessibilityManager) parentActivity.getSystemService("accessibility");
        this.mShowUpsells = showUpsells;
        this.mPlaybackClient = playbackClient;
        initButtons();
    }

    private void initButtons() {
        prepButton(this.mPrevButton);
        prepButton(this.mPauseButton);
        prepButton(this.mNextButton);
        prepButton(this.mShuffleButton);
        prepButton(this.mRepeatButton);
        prepButton(this.mSkipForwardButton);
        prepButton(this.mSkipBackwardButton);
        refreshButtonsState();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == this.mShuffleButton) {
            toggleShuffle();
        } else if (v == this.mRepeatButton) {
            cycleRepeat();
        } else if (v == this.mPauseButton) {
            doPauseResume();
        } else if (v == this.mPrevButton) {
            if (this.mIsPrevDisabled) {
                return;
            }
            PlaybackClient.getInstance(this.mParentActivity).previous();
        } else if (v == this.mSkipForwardButton) {
            PlaybackClient.getInstance(this.mParentActivity).relativeSeek(PodcastUtils.SKIP_FWD_MS);
        } else if (v == this.mSkipBackwardButton) {
            PlaybackClient.getInstance(this.mParentActivity).relativeSeek(PodcastUtils.SKIP_BACK_MS);
        } else if (v == this.mNextButton) {
            boolean z = this.mIsNextDisabled;
            if (z) {
                if (z && this.mShowUpsells && this.mShowUpsellDialogForCurrentTrack) {
                    WoodstockUpsellDialogFragment.newInstance(ConfigUtils.getUpsellSkipLimitMessage(this.mParentActivity), ConfigUtils.getUpsellSkipLimitCta(this.mParentActivity), R.string.upsell_got_it, SignupNavigationContext.UPSELL_SKIP_LIMIT).show(this.mParentActivity.getSupportFragmentManager(), WoodstockUpsellDialogFragment.TAG);
                    return;
                }
                return;
            }
            PlaybackClient.getInstance(this.mParentActivity).next();
        } else {
            String valueOf = String.valueOf(v);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("Unknown view clicked on: ");
            sb.append(valueOf);
            throw new RuntimeException(sb.toString());
        }
    }

    private void toggleShuffle() {
        PlaybackState playbackState = this.mPlaybackClient.getPlaybackState();
        if (playbackState == null) {
            return;
        }
        int i = playbackState.shuffleMode;
        int i2 = 0;
        if (i == 0) {
            i2 = 1;
        } else if (i != 1) {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid shuffle mode: ");
            sb.append(i);
            Log.e("MediaPlaybackActivity", sb.toString());
        }
        this.mPlaybackClient.setShuffleMode(i2);
        setShuffleButtonImage(i2);
        AccessibilityUtils.announceTextForAccessibility(this.mAccessibilityManager, this.mShuffleButton, getShuffleAccessibleText(i2), this.mShuffleButton.getClass().getName(), this.mParentActivity.getPackageName());
        setContentDescriptions(playbackState.repeatMode, i2);
    }

    private String getShuffleAccessibleText(int mode) {
        if (mode != 0) {
            if (mode == 1) {
                return this.mParentActivity.getString(R.string.accessibility_shuffle_on);
            }
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid shuffle mode: ");
            sb.append(mode);
            Log.e("PlaybackControls", sb.toString());
            return "";
        }
        return this.mParentActivity.getString(R.string.accessibility_shuffle_off);
    }

    private void cycleRepeat() {
        PlaybackState playbackState = this.mPlaybackClient.getPlaybackState();
        if (playbackState == null) {
            return;
        }
        int i = playbackState.repeatMode;
        int i2 = 0;
        if (playbackState.routeType == 2) {
            if (i == 0) {
                i2 = 2;
            }
        } else if (i == 0) {
            i2 = 2;
        } else if (i == 2) {
            i2 = 1;
        }
        this.mPlaybackClient.setRepeatMode(i2);
        setRepeatButtonImage(i2);
        AccessibilityUtils.announceTextForAccessibility(this.mAccessibilityManager, this.mRepeatButton, getRepeatAccessibleText(i2), this.mRepeatButton.getClass().getName(), this.mParentActivity.getPackageName());
        setContentDescriptions(i2, playbackState.shuffleMode);
    }

    private String getRepeatAccessibleText(int mode) {
        if (mode != 0) {
            if (mode != 1) {
                if (mode == 2) {
                    return this.mParentActivity.getString(R.string.accessibility_repeat_all);
                }
                StringBuilder sb = new StringBuilder(32);
                sb.append("Invalid repeat mode: ");
                sb.append(mode);
                Log.e("PlaybackControls", sb.toString());
                return "";
            }
            return this.mParentActivity.getString(R.string.accessibility_repeat_one);
        }
        return this.mParentActivity.getString(R.string.accessibility_repeat_off);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handlePlayPauseButtonClick() {
        int i = this.mPlaybackClient.getPlaybackState().playerState;
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
                this.mEventLogger.logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.UI_REQUEST_PLAYBACK, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
                this.mPlaybackClient.play();
                return;
            case 3:
                this.mPlaybackClient.pause();
                return;
            default:
                StringBuilder sb = new StringBuilder(56);
                sb.append("play pause button clicked in unhandled state ");
                sb.append(i);
                Log.w("PlaybackControls", sb.toString());
                this.mPlaybackClient.stop();
                return;
        }
    }

    protected void doPauseResume() {
        handlePlayPauseButtonClick();
        setPauseButtonImage(this.mPlaybackClient.getPlaybackState());
    }

    private void setPauseButtonImage(PlaybackState state) {
        if (state == null) {
            return;
        }
        int i = state.playerState;
        if (i == 1) {
            this.mPauseButton.setCurrentPlayState(1);
        } else if (i != 3) {
            this.mPauseButton.setCurrentPlayState(3);
        } else {
            this.mPauseButton.setCurrentPlayState(2);
        }
    }

    private void setRepeatButtonImage(PlaybackState state) {
        if (this.mRepeatButton == null || state == null) {
            return;
        }
        setRepeatButtonImage(state.repeatMode);
    }

    private void setRepeatButtonImage(int repeatMode) {
        if (repeatMode == 1) {
            this.mRepeatButton.setImageResource(R.drawable.ic_repeat_one_song_dark);
        } else if (repeatMode == 2) {
            this.mRepeatButton.setImageResource(R.drawable.ic_repeat_dark_selected);
        } else {
            this.mRepeatButton.setImageResource(getRepeatResId());
        }
    }

    private void setShuffleButtonImage(PlaybackState state) {
        if (this.mShuffleButton == null || state == null) {
            return;
        }
        setShuffleButtonImage(state.shuffleMode);
    }

    private void setShuffleButtonImage(int shuffleMode) {
        if (shuffleMode == 0) {
            this.mShuffleButton.setImageResource(getShuffleResId());
        } else {
            this.mShuffleButton.setImageResource(R.drawable.ic_play_shuffle_orange);
        }
    }

    private void prepButton(View button) {
        if (button == null) {
            return;
        }
        button.setOnClickListener(this);
    }

    public void refreshButtonsState() {
        PlaybackState playbackState = this.mPlaybackClient.getPlaybackState();
        setPauseButtonImage(playbackState);
        setRepeatButtonImage(playbackState);
        setShuffleButtonImage(playbackState);
        if (playbackState != null) {
            setContentDescriptions(playbackState.repeatMode, playbackState.shuffleMode);
        }
    }

    private void setContentDescriptions(int repeatMode, int shuffleMode) {
        if (this.mRepeatButton == null || this.mShuffleButton == null) {
            return;
        }
        StringBuilder sb = new StringBuilder(30);
        StringBuilder sb2 = new StringBuilder(30);
        sb.append(getRepeatAccessibleText(repeatMode));
        sb.append(' ');
        sb2.append(getShuffleAccessibleText(shuffleMode));
        sb2.append(' ');
        Resources resources = this.mParentActivity.getResources();
        sb.append(resources.getString(R.string.accessibility_repeat));
        sb2.append(resources.getString(R.string.accessibility_shuffle));
        this.mRepeatButton.setContentDescription(sb);
        this.mShuffleButton.setContentDescription(sb2);
    }

    private int getShuffleResId() {
        if (this.mIsTabletExperience) {
            return R.drawable.ic_shuffle_dark;
        }
        return R.drawable.ic_shuffle_white;
    }

    private int getRepeatResId() {
        if (this.mIsTabletExperience) {
            return R.drawable.ic_repeat_dark;
        }
        return R.drawable.ic_repeat_white;
    }

    public void setPreviousDisabled(boolean isDisabled) {
        this.mPrevButton.setEnabled(!isDisabled);
        this.mIsPrevDisabled = isDisabled;
        if (isDisabled) {
            this.mPrevButton.setAlpha(0.2f);
        } else {
            this.mPrevButton.setAlpha(1.0f);
        }
    }

    public void setNextDisabled(boolean isDisabled, boolean showDialog) {
        this.mIsNextDisabled = isDisabled;
        this.mShowUpsellDialogForCurrentTrack = showDialog;
        if (isDisabled) {
            this.mNextButton.setAlpha(0.2f);
        } else {
            this.mNextButton.setAlpha(1.0f);
        }
    }

    public void setShowUpsells(boolean showUpsells) {
        this.mShowUpsells = showUpsells;
    }
}
