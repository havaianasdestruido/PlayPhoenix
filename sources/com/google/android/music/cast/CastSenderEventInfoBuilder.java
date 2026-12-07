package com.google.android.music.cast;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

/* loaded from: classes.dex */
public class CastSenderEventInfoBuilder {
    private final PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo mEventInfo = new PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo();

    public CastSenderEventInfoBuilder setEventType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventType eventType) {
        this.mEventInfo.eventType = eventType;
        return this;
    }

    public CastSenderEventInfoBuilder setEventState(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.EventState eventState) {
        this.mEventInfo.eventState = eventState;
        return this;
    }

    public CastSenderEventInfoBuilder setReceiverType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.ReceiverType receiverType) {
        this.mEventInfo.receiverType = receiverType;
        return this;
    }

    public CastSenderEventInfoBuilder setLocalErrorType(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.LocalErrorType localErrorType) {
        this.mEventInfo.localErrorType = localErrorType;
        return this;
    }

    public CastSenderEventInfoBuilder setCastApiStatus(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status) {
        this.mEventInfo.castApiStatus = status;
        return this;
    }

    public CastSenderEventInfoBuilder setSmartSpeakerStatus(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.SmartSpeakerStatus status) {
        this.mEventInfo.smartSpeakerResponse = status;
        return this;
    }

    public CastSenderEventInfoBuilder setConnectionResult(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status) {
        this.mEventInfo.connectionResult = status;
        return this;
    }

    public CastSenderEventInfoBuilder setRouteInfo(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.RouteInfo routeInfo) {
        this.mEventInfo.routeInfo = routeInfo;
        return this;
    }

    public CastSenderEventInfoBuilder setTrackInfo(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.TrackInfo trackInfo) {
        this.mEventInfo.trackInfo = trackInfo;
        return this;
    }

    public CastSenderEventInfoBuilder setPlayerState(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.PlayerState playerState) {
        this.mEventInfo.playerState = playerState;
        return this;
    }

    public CastSenderEventInfoBuilder setNewPlayerStateValue(String value) {
        this.mEventInfo.newPlayerStateValue = value;
        return this;
    }

    public CastSenderEventInfoBuilder setUnrecognizedSmartSpeakerStatusCode(String value) {
        this.mEventInfo.unrecognizedSmartSpeakerStatusCode = value;
        return this;
    }

    public CastSenderEventInfoBuilder setPlaybackError(com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo.Status status) {
        this.mEventInfo.playbackError = status;
        return this;
    }

    public PlayMusicLogClient.PlaylogMusicClientExtension.CastSenderEventInfo build() {
        return this.mEventInfo;
    }
}
