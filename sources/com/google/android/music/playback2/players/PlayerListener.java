package com.google.android.music.playback2.players;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;


/* loaded from: classes2.dex */
public interface PlayerListener {
    void onAudioSessionIdChanged(int sessionId);

    void onPlayCompleted(PlayContext context, long elapsedPlayPosition, int reason, PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer playerType);

    void onPlayerStateChanged(int playerState, PlayContext context);
}
