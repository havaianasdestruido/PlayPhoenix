package com.google.android.music.awareness;

import com.google.android.music.cloudclient.adaptivehome.common.ClientContextDecorator;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.protobuf.ByteString;

/* loaded from: classes.dex */
public class AwarenessClientContextDecorator implements ClientContextDecorator {
    private final AwarenessReader mAwarenessReader;

    public AwarenessClientContextDecorator(AwarenessReader awarenessReader) {
        this.mAwarenessReader = awarenessReader;
    }

    @Override // com.google.android.music.cloudclient.adaptivehome.common.ClientContextDecorator
    public void decorate(ClientContextV1Proto.ClientContext.Builder clientContext) {
        for (byte[] bArr : this.mAwarenessReader.read()) {
            clientContext.addDeviceClientContextBytes(ByteString.copyFrom(bArr));
        }
    }
}
