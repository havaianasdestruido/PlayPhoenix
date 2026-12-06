package com.google.android.music.playback2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.music.ads.AdInfo;
import com.google.android.music.cast.CastNotificationLifecycle;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.log.Log;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.playback2.players.RouteInfoTypeParser;
import com.google.android.music.store.PlayQueue;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class PlaybackServiceState {
    private int mQueuePosition = 0;
    private int mQueueLength = 0;
    private PlayQueueItem mQueueItem = null;
    private int mPlayerState = 0;
    private long mElapsedPlayPosition = 0;
    private MixDescriptor mMix = null;
    private int mRepeatMode = 0;
    private int mShuffleMode = -1;
    private int mAdReason = 0;
    private AdInfo mAdInfo = null;
    private boolean mIsSkipDisabled = false;
    private int mAudioSessionId = -1;
    private int mRouteType = 0;
    private boolean mIsCurrentTrackFullyBuffered = false;
    private boolean mIsCurrentTrackPodcast = false;
    private CastNotificationLifecycle.NotificationState mCastNotificationState = new CastNotificationLifecycle.NotificationState(CastNotificationLifecycle.State.INACTIVE, Optional.absent(), false);
    private TrackDownloadProgress mTrackDownloadProgress = null;
    private boolean mIsSystemGaplessEnabled = false;

    public void updateQueueState(PlayQueue.PlayQueueState queueState) {
        if (queueState == null) {
            queueState = PlayQueue.PlayQueueState.EMPTY;
        }
        setQueuePosition(queueState.currentPosition);
        setQueueLength(queueState.length);
        setQueueItem(queueState.currentItem);
        setShuffleMode(queueState.shuffleMode);
    }

    public void copy(PlaybackServiceState other) {
        setQueuePosition(other.getQueuePosition());
        setQueueLength(other.getQueueLength());
        setQueueItem(other.getQueueItem());
        setPlayerState(other.getPlayerState());
        setElapsedPlayPositionInMillis(other.getElapsedPlayPositionInMillis());
        setMixDescriptor(other.getMixDescriptor());
        setRepeatMode(other.getRepeatMode());
        setShuffleMode(other.getShuffleMode());
        setAdPlaybackReason(other.getAdReason());
        setSkipDisabled(other.isSkipDisabled());
        setAudioSessionId(other.getAudioSessionId());
        setRouteType(other.getRouteType());
        setIsCurrentTrackFullyBuffered(other.isCurrentTrackFullyBuffered());
        setCastNotificationState(other.getCastNotificationState());
        setTrackDownloadProgress(other.getTrackDownloadProgress());
    }

    public int getPlayerState() {
        return this.mPlayerState;
    }

    public void setPlayerState(int newState) {
        this.mPlayerState = newState;
    }

    public void setCastNotificationState(CastNotificationLifecycle.NotificationState state) {
        this.mCastNotificationState = state;
    }

    public CastNotificationLifecycle.NotificationState getCastNotificationState() {
        return this.mCastNotificationState;
    }

    public int getQueuePosition() {
        return this.mQueuePosition;
    }

    public void setQueuePosition(int queuePosition) {
        this.mQueuePosition = queuePosition;
    }

    public int getQueueLength() {
        return this.mQueueLength;
    }

    public void setQueueLength(int queueLength) {
        this.mQueueLength = queueLength;
    }

    public PlayQueueItem getQueueItem() {
        return this.mQueueItem;
    }

    public void setQueueItem(PlayQueueItem queueItem) {
        this.mQueueItem = queueItem;
        this.mIsCurrentTrackPodcast = (queueItem == null || queueItem.getId() == null || !queueItem.getId().isPodcastDomain()) ? false : true;
    }

    public long getElapsedPlayPositionInMillis() {
        return this.mElapsedPlayPosition;
    }

    public void setElapsedPlayPositionInMillis(long elapsedPlayPosition) {
        this.mElapsedPlayPosition = elapsedPlayPosition;
    }

    public void setRouteType(int routeType) {
        this.mRouteType = routeType;
    }

    public int getRouteType() {
        return this.mRouteType;
    }

    public boolean isInCloudQueue() {
        int i = this.mRouteType;
        return i == 1 || i == 2;
    }

    public boolean isPlayingRemotely() {
        return RouteInfoTypeParser.isRemoteRoute(this.mRouteType);
    }

    public MixDescriptor getMixDescriptor() {
        return this.mMix;
    }

    public void setMixDescriptor(MixDescriptor mix) {
        this.mMix = mix;
    }

    public boolean isPlayingRadio() {
        return this.mMix != null;
    }

    public boolean isWoodstockMode() {
        return isPlayingRadio() && ConfigUtils.isWoodstockUser() && !isMixDescriptorLockerOnly();
    }

    private boolean isMixDescriptorLockerOnly() {
        MixDescriptor mixDescriptor = getMixDescriptor();
        return mixDescriptor != null && mixDescriptor.isLockerOnly();
    }

    public int getRepeatMode() {
        return this.mRepeatMode;
    }

    public void setRepeatMode(int repeatMode) {
        this.mRepeatMode = repeatMode;
    }

    public int getShuffleMode() {
        return this.mShuffleMode;
    }

    public void setShuffleMode(int shuffleMode) {
        this.mShuffleMode = shuffleMode;
    }

    public boolean isPlayingAudioAd() {
        return this.mAdReason != 0;
    }

    public int getAdReason() {
        return this.mAdReason;
    }

    public void setAdPlaybackReason(int adReason) {
        this.mAdReason = adReason;
    }

    public AdInfo getAdInfo() {
        return this.mAdInfo;
    }

    public void setAdInfo(AdInfo info) {
        this.mAdInfo = info;
    }

    public boolean isSkipDisabled() {
        return isWoodstockMode() && this.mIsSkipDisabled;
    }

    public void setSkipDisabled(boolean skipDisabled) {
        this.mIsSkipDisabled = skipDisabled;
    }

    public int getAudioSessionId() {
        return this.mAudioSessionId;
    }

    public void setAudioSessionId(int sessionId) {
        this.mAudioSessionId = sessionId;
    }

    public void setIsCurrentTrackFullyBuffered(boolean buffered) {
        this.mIsCurrentTrackFullyBuffered = buffered;
    }

    public boolean isCurrentTrackFullyBuffered() {
        return this.mIsCurrentTrackFullyBuffered;
    }

    public boolean isCurrentTrackPodcast() {
        return this.mIsCurrentTrackPodcast;
    }

    public void setTrackDownloadProgress(TrackDownloadProgress progress) {
        this.mTrackDownloadProgress = progress;
    }

    public TrackDownloadProgress getTrackDownloadProgress() {
        return this.mTrackDownloadProgress;
    }

    public void setSystemGaplessEnabled(boolean isEnabled) {
        this.mIsSystemGaplessEnabled = isEnabled;
    }

    public boolean isSystemGaplessEnabled() {
        return this.mIsSystemGaplessEnabled;
    }

    public void reload(Context context, PlayQueue playQueue, SharedPreferences prefs) {
        updateQueueState(playQueue.getPlayQueueState());
        setElapsedPlayPositionInMillis(prefs.getLong("playerPos", 0L));
        setRepeatMode(prefs.getInt("repeatMode", 0));
        long j = prefs.getLong("radioId", -1L);
        long j2 = prefs.getLong("localSeedId", -1L);
        String string = prefs.getString("remoteSeedId", "");
        MixDescriptor mixDescriptor = null;
        String string2 = prefs.getString("mixArtLocation", null);
        String string3 = prefs.getString("mixName", "");
        int i = prefs.getInt("mixTypeOrdinal", -1);
        boolean z = prefs.getBoolean("isMixLockerOnly", false);
        if (i == MixDescriptor.Type.LUCKY_RADIO.ordinal()) {
            mixDescriptor = MixDescriptor.forImFeelingLuckyRadio(context);
        } else if ((j > 0 || j2 >= 0 || !TextUtils.isEmpty(string)) && i != -1) {
            mixDescriptor = MixDescriptor.builder().setLocalRadioId(j).setLocalSeedId(j2).setRemoteSeedId(string).setArtLocation(string2).setName(string3).setType(MixDescriptor.Type.values()[i]).setLockerOnly(z).build();
        } else {
            Log.w("PlaybackServiceState", "reload: Can't reload mix descriptor. No valid ID found.");
        }
        if (mixDescriptor == null) {
            Log.d("PlaybackServiceState", "reload: no mix descriptor found");
        }
        setMixDescriptor(mixDescriptor);
    }

    public void save(Context context, SharedPreferences preferences) {
        String str;
        int i;
        boolean z;
        String str2;
        long j;
        SharedPreferences.Editor edit = preferences.edit();
        edit.putLong("playerPos", this.mElapsedPlayPosition);
        edit.putInt("playerState", this.mPlayerState);
        edit.putInt("repeatMode", this.mRepeatMode);
        MixDescriptor mixDescriptor = this.mMix;
        String str3 = "";
        long j2 = -1;
        if (mixDescriptor != null) {
            j2 = mixDescriptor.getLocalRadioId();
            j = this.mMix.getLocalSeedId();
            str3 = this.mMix.getRemoteSeedId();
            str2 = this.mMix.getName();
            str = this.mMix.getArtLocation();
            i = this.mMix.getType().ordinal();
            z = this.mMix.isLockerOnly();
        } else {
            str = null;
            i = -1;
            z = false;
            str2 = "";
            j = -1;
        }
        edit.putLong("radioId", j2);
        edit.putLong("localSeedId", j);
        edit.putString("remoteSeedId", str3);
        edit.putString("mixArtLocation", str);
        edit.putString("mixName", str2);
        edit.putInt("mixTypeOrdinal", i);
        edit.putBoolean("isMixLockerOnly", z);
        edit.apply();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PlaybackServiceState {");
        int i = this.mQueuePosition;
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("mQueuePosition=");
        sb2.append(i);
        sb.append(sb2.toString());
        int i2 = this.mQueueLength;
        StringBuilder sb3 = new StringBuilder(26);
        sb3.append(", mQueueLength=");
        sb3.append(i2);
        sb.append(sb3.toString());
        String valueOf = String.valueOf(this.mQueueItem);
        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf).length() + 13);
        sb4.append(", mQueueItem=");
        sb4.append(valueOf);
        sb.append(sb4.toString());
        int i3 = this.mPlayerState;
        StringBuilder sb5 = new StringBuilder(26);
        sb5.append(", mPlayerState=");
        sb5.append(i3);
        sb.append(sb5.toString());
        long j = this.mElapsedPlayPosition;
        StringBuilder sb6 = new StringBuilder(43);
        sb6.append(", mElapsedPlayPosition=");
        sb6.append(j);
        sb.append(sb6.toString());
        String valueOf2 = String.valueOf(this.mMix);
        StringBuilder sb7 = new StringBuilder(String.valueOf(valueOf2).length() + 7);
        sb7.append(", mMix=");
        sb7.append(valueOf2);
        sb.append(sb7.toString());
        int i4 = this.mRepeatMode;
        StringBuilder sb8 = new StringBuilder(25);
        sb8.append(", mRepeatMode=");
        sb8.append(i4);
        sb.append(sb8.toString());
        int i5 = this.mShuffleMode;
        StringBuilder sb9 = new StringBuilder(26);
        sb9.append(", mShuffleMode=");
        sb9.append(i5);
        sb.append(sb9.toString());
        int i6 = this.mAdReason;
        StringBuilder sb10 = new StringBuilder(23);
        sb10.append(", mAdReason=");
        sb10.append(i6);
        sb.append(sb10.toString());
        int i7 = this.mAudioSessionId;
        StringBuilder sb11 = new StringBuilder(29);
        sb11.append(", mAudioSessionId=");
        sb11.append(i7);
        sb.append(sb11.toString());
        int i8 = this.mRouteType;
        StringBuilder sb12 = new StringBuilder(24);
        sb12.append(", mRouteType=");
        sb12.append(i8);
        sb.append(sb12.toString());
        boolean z = this.mIsCurrentTrackFullyBuffered;
        StringBuilder sb13 = new StringBuilder(36);
        sb13.append(", mIsCurrentTrackFullyBuffered=");
        sb13.append(z);
        sb.append(sb13.toString());
        String valueOf3 = String.valueOf(this.mCastNotificationState);
        StringBuilder sb14 = new StringBuilder(String.valueOf(valueOf3).length() + 25);
        sb14.append(", mCastNotificationState=");
        sb14.append(valueOf3);
        sb.append(sb14.toString());
        String valueOf4 = String.valueOf(this.mTrackDownloadProgress);
        StringBuilder sb15 = new StringBuilder(String.valueOf(valueOf4).length() + 25);
        sb15.append(", mTrackDownloadProgress=");
        sb15.append(valueOf4);
        sb.append(sb15.toString());
        boolean z2 = this.mIsSystemGaplessEnabled;
        StringBuilder sb16 = new StringBuilder(31);
        sb16.append(", mIsSystemGaplessEnabled=");
        sb16.append(z2);
        sb.append(sb16.toString());
        sb.append('}');
        return sb.toString();
    }
}
