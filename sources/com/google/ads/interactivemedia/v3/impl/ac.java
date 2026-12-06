package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class ac extends o implements StreamDisplayContainer {

    /* renamed from: a  reason: collision with root package name */
    private VideoStreamPlayer f135a;

    @Override // com.google.ads.interactivemedia.v3.api.StreamDisplayContainer
    public VideoStreamPlayer getVideoStreamPlayer() {
        return this.f135a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamDisplayContainer
    public void setVideoStreamPlayer(VideoStreamPlayer videoStreamPlayer) {
        this.f135a = videoStreamPlayer;
    }
}
