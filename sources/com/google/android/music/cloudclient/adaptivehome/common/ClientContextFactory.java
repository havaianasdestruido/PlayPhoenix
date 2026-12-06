package com.google.android.music.cloudclient.adaptivehome.common;

import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import java.util.List;

/* loaded from: classes.dex */
public class ClientContextFactory {
    private final List<ClientContextDecorator> mClientContextDecorators;

    public ClientContextFactory(List<ClientContextDecorator> clientContextDecorators) {
        this.mClientContextDecorators = clientContextDecorators;
    }

    public ClientContextV1Proto.ClientContext create(ClientContextV1Proto.ClientType clientType) {
        ClientContextV1Proto.ClientContext.Builder type = ClientContextV1Proto.ClientContext.newBuilder().setType(clientType);
        for (ClientContextDecorator clientContextDecorator : this.mClientContextDecorators) {
            clientContextDecorator.decorate(type);
        }
        return type.build();
    }
}
