package com.google.android.music.playback2.client;

import android.support.v4.media.session.MediaSessionCompat;
import com.google.android.music.ads.AdInfo;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.cast.CastNotificationLifecycle;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.store.ContainerDescriptor;

/* loaded from: classes2.dex */
public class PlaybackState {
    public final AdInfo adInfo;
    public final int audioSessionId;
    public final ContainerDescriptor containerDescriptor;
    public final ContentIdentifier.Domain domain;
    public final long durationMillis;
    public final long elapsedTrackTimeMillis;
    public final boolean isAudioAd;
    public final boolean isQueueEnabled;
    public final boolean isRadio;
    public final boolean isSkipLimitReached;
    public final boolean isWoodstockMode;
    public final long localId;
    public final CastNotificationLifecycle.NotificationState mCastNotificationState;
    private final ContainerStartContext mStartContext;
    public final String metajamId;
    public final int playerState;
    public final int queuePosition;
    public final int repeatMode;
    public final int routeType;
    public final int shuffleMode;
    public final MediaSessionCompat.Token token;

    public PlaybackState(ContainerDescriptor container, long id, String metajam, ContentIdentifier.Domain domain, int state, int queuePos, long elapsedTimeMillis, long duration, int shuffle, int repeat, boolean isRadioMode, boolean isSkipLimit, int audioSession, int route, CastNotificationLifecycle.NotificationState castNotificationState, boolean isQueueEnabled, boolean isAudioAd, AdInfo adInfo, MediaSessionCompat.Token token, ContainerStartContext startContext, boolean woodstockMode) {
        this.containerDescriptor = container;
        this.localId = id;
        this.metajamId = metajam;
        this.domain = domain;
        this.playerState = state;
        this.queuePosition = queuePos;
        this.elapsedTrackTimeMillis = elapsedTimeMillis;
        this.durationMillis = duration;
        this.shuffleMode = shuffle;
        this.repeatMode = repeat;
        this.isRadio = isRadioMode;
        this.isSkipLimitReached = isSkipLimit;
        this.audioSessionId = audioSession;
        this.routeType = route;
        this.mCastNotificationState = castNotificationState;
        this.isQueueEnabled = isQueueEnabled;
        this.isAudioAd = isAudioAd;
        this.adInfo = adInfo;
        this.token = token;
        this.mStartContext = startContext;
        this.isWoodstockMode = woodstockMode;
    }

    public boolean isInCloudQueue() {
        int i = this.routeType;
        return i == 1 || i == 2;
    }

    public ContainerDescriptor getContainerDescriptor() {
        return this.containerDescriptor;
    }

    public ContainerStartContext getStartContext() {
        return this.mStartContext;
    }

    public String toString() {
        String valueOf = String.valueOf(this.containerDescriptor);
        long j = this.localId;
        String str = this.metajamId;
        String valueOf2 = String.valueOf(this.domain);
        int i = this.playerState;
        int i2 = this.queuePosition;
        long j2 = this.elapsedTrackTimeMillis;
        long j3 = this.durationMillis;
        int i3 = this.shuffleMode;
        int i4 = this.repeatMode;
        boolean z = this.isRadio;
        boolean z2 = this.isSkipLimitReached;
        int i5 = this.audioSessionId;
        int i6 = this.routeType;
        String valueOf3 = String.valueOf(this.mCastNotificationState);
        boolean z3 = this.isQueueEnabled;
        boolean z4 = this.isAudioAd;
        String valueOf4 = String.valueOf(this.adInfo);
        String valueOf5 = String.valueOf(this.mStartContext);
        boolean z5 = this.isWoodstockMode;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 483 + String.valueOf(str).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length());
        sb.append("PlaybackState [containerDescriptor=");
        sb.append(valueOf);
        sb.append(", localId=");
        sb.append(j);
        sb.append(", metajamId=");
        sb.append(str);
        sb.append(", domain=");
        sb.append(valueOf2);
        sb.append(", playerState=");
        sb.append(i);
        sb.append(", QueuePosition=");
        sb.append(i2);
        sb.append(", elapsedTrackTimeMillis=");
        sb.append(j2);
        sb.append(", durationMillis=");
        sb.append(j3);
        sb.append(", shuffleMode=");
        sb.append(i3);
        sb.append(", repeatMode=");
        sb.append(i4);
        sb.append(", isRadioMode=");
        sb.append(z);
        sb.append(", isSkipLimitReached=");
        sb.append(z2);
        sb.append(", audioSessionId=");
        sb.append(i5);
        sb.append(", routeType=");
        sb.append(i6);
        sb.append(", castNotificationState=");
        sb.append(valueOf3);
        sb.append(", isQueueEnabled=");
        sb.append(z3);
        sb.append(", isAudioAd=");
        sb.append(z4);
        sb.append(", adInfo=");
        sb.append(valueOf4);
        sb.append(", containerStartContext=");
        sb.append(valueOf5);
        sb.append(", woodstockMode=");
        sb.append(z5);
        sb.append("]");
        return sb.toString();
    }
}
