package com.google.android.music.playback;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import com.google.android.music.utils.DistilledContextTokenProvider;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.MoreObjects;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class PlaybackJustification {
    private final PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason mPlaybackReason;
    private final boolean mUserExplicit;

    public static PlaybackJustification unknown(int initiator) {
        return new PlaybackJustification(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.UNKNOWN, initiator);
    }

    public static PlaybackJustification autoNext(int initiator) {
        return new PlaybackJustification(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.AUTO_NEXT, initiator);
    }

    public static PlaybackJustification userExplicit() {
        return new PlaybackJustification(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.USER_EXPLICIT, 1);
    }

    public static PlaybackJustification userNext() {
        return new PlaybackJustification(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.USER_NEXT, 1);
    }

    public static PlaybackJustification firstInContainer() {
        return new PlaybackJustification(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.FIRST_IN_CONTAINER, 1);
    }

    private PlaybackJustification(PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason playbackReason, int initiator) {
        this.mPlaybackReason = playbackReason;
        this.mUserExplicit = initiator == 1;
    }

    public PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason getPlaybackReason() {
        return this.mPlaybackReason;
    }

    public boolean isUserExplicit() {
        return this.mUserExplicit;
    }

    public Optional<String> getDistilledContextToken(Context context) {
        MusicUtils.assertNotMainThread();
        if (this.mPlaybackReason != PlayMusicLogClient.PlaylogMusicClientExtension.PlayerEventInfo.PlayInfo.PlaybackReason.FIRST_IN_CONTAINER) {
            return Optional.absent();
        }
        return Optional.fromNullable(new DistilledContextTokenProvider(context).getDistilledContext());
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("playbackReason", this.mPlaybackReason.getNumber()).add("userExplicit", this.mUserExplicit).toString();
    }
}
