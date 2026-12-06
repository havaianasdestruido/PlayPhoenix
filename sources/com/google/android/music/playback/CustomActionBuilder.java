package com.google.android.music.playback;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.RatingsUtil;
import com.google.android.music.utils.StringUtils;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CustomActionBuilder {
    private final Context mContext;
    private final MusicPreferences mMusicPreferences;

    public CustomActionBuilder(Context context, MusicPreferences preferences) {
        this.mContext = context;
        this.mMusicPreferences = preferences;
    }

    public List<PlaybackStateCompat.CustomAction> getCurrentCustomActions(PlaybackServiceState state, boolean isDownloadedOnly, boolean canShuffle, boolean isPodcastMode) {
        PlayQueueItem queueItem = state.getQueueItem();
        if (queueItem == null) {
            return ImmutableList.of();
        }
        return getCurrentCustomActions(queueItem.getTitle(), queueItem.getId().getId(), queueItem.getTrackMetajamId(), queueItem.getRating(), isDownloadedOnly, canShuffle, state.getShuffleMode(), isPodcastMode, state.isPlayingAudioAd());
    }

    private List<PlaybackStateCompat.CustomAction> getCurrentCustomActions(String title, long localId, String metajamId, int rating, boolean isDownloadedOnly, boolean canShuffle, int shuffleMode, boolean isPodcastMode, boolean isAudioAdMode) {
        PlaybackStateCompat.CustomAction startRadioAction;
        if (Build.VERSION.SDK_INT < 21 || isAudioAdMode) {
            return ImmutableList.of();
        }
        if (isPodcastMode) {
            return ImmutableList.of(getPodcastSkipBackAction(), getPodcastSkipForwardAction());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(getThumbsUpAction(rating));
        arrayList.add(getThumbsDownAction(rating));
        if (!isDownloadedOnly && (startRadioAction = getStartRadioAction(title, localId, metajamId)) != null) {
            arrayList.add(startRadioAction);
        }
        if (canShuffle) {
            arrayList.add(getShuffleAction(shuffleMode));
        }
        return arrayList;
    }

    private PlaybackStateCompat.CustomAction getStartRadioAction(String title, long localId, String metajamId) {
        if (localId >= 0 || !TextUtils.isEmpty(metajamId)) {
            MixDescriptor build = MixDescriptor.builder().setLocalSeedId(localId).setRemoteSeedId(metajamId).setType(MixDescriptor.Type.TRACK_SEED).setName(title).build();
            Intent intent = new Intent();
            IntentUtils.setParcelable(intent, "mix_description", build);
            intent.putExtra("media_custom_action_status", this.mContext.getString(this.mMusicPreferences.displayRadioAsInstantMix() ? R.string.preparing_instant_mix_free : R.string.preparing_instant_mix_paid));
            return new PlaybackStateCompat.CustomAction.Builder("start_radio", StringUtils.getSafeAccessibilityString(this.mContext, R.string.menu_start_radio), R.drawable.ic_radiostation_normal_gh).setExtras(intent.getExtras()).build();
        }
        return null;
    }

    private PlaybackStateCompat.CustomAction getShuffleAction(int curShuffleMode) {
        return new PlaybackStateCompat.CustomAction.Builder("shuffle", StringUtils.getSafeAccessibilityString(this.mContext, R.string.shuffle), curShuffleMode == 0 ? R.drawable.ic_shuffle_normal_gh : R.drawable.ic_shuffle_activated_gh).build();
    }

    private PlaybackStateCompat.CustomAction getThumbsUpAction(int currentRating) {
        int i;
        int convertRatingToThumbs = RatingsUtil.convertRatingToThumbs(currentRating);
        Bundle bundle = new Bundle();
        if (convertRatingToThumbs == 5) {
            i = R.drawable.ic_thumbsup_activated_gh;
            bundle.putBoolean("thumbed_up", true);
        } else {
            i = R.drawable.ic_thumbsup_normal_gh;
            bundle.putBoolean("thumbed_up", false);
        }
        return new PlaybackStateCompat.CustomAction.Builder("thumbs_up", StringUtils.getSafeAccessibilityString(this.mContext, R.string.accessibility_thumbsUp), i).setExtras(bundle).build();
    }

    private PlaybackStateCompat.CustomAction getThumbsDownAction(int currentRating) {
        int i;
        int convertRatingToThumbs = RatingsUtil.convertRatingToThumbs(currentRating);
        Bundle bundle = new Bundle();
        if (convertRatingToThumbs == 1) {
            i = R.drawable.ic_thumbsdown_activated_gh;
            bundle.putBoolean("thumbed_down", true);
        } else {
            i = R.drawable.ic_thumbsdown_normal_gh;
            bundle.putBoolean("thumbed_down", false);
        }
        return new PlaybackStateCompat.CustomAction.Builder("thumbs_down", StringUtils.getSafeAccessibilityString(this.mContext, R.string.accessibility_thumbsDown), i).setExtras(bundle).build();
    }

    private PlaybackStateCompat.CustomAction getPodcastSkipBackAction() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("android.support.wearable.media.extra.CUSTOM_ACTION_SHOW_ON_WEAR", true);
        return new PlaybackStateCompat.CustomAction.Builder("podcast_back", StringUtils.getSafeAccessibilityString(this.mContext, R.string.accessibility_skip_time_back), R.drawable.ic_10_previous_wear).setExtras(bundle).build();
    }

    private PlaybackStateCompat.CustomAction getPodcastSkipForwardAction() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("android.support.wearable.media.extra.CUSTOM_ACTION_SHOW_ON_WEAR", true);
        return new PlaybackStateCompat.CustomAction.Builder("podcast_fwd", StringUtils.getSafeAccessibilityString(this.mContext, R.string.accessibility_skip_time_forward), R.drawable.ic_30_forward_wear).setExtras(bundle).build();
    }
}
