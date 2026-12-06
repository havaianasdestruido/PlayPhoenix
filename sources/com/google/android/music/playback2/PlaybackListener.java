package com.google.android.music.playback2;

import com.google.android.music.playback2.players.PlayContext;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;

/* loaded from: classes2.dex */
public interface PlaybackListener {
    void onAudioSessionIdChanged(int sessionId);

    void onPlayCompleted(PlayContext context, long elapsedPlayPosition, int reason, PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer playerType);

    void onPlayStateChanged(int playerState, PlayContext context);
}
