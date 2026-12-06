package com.google.android.music.cloudclient.adaptivehome;

import com.google.android.music.cloudclient.adaptivehome.common.ClientContextFactory;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;

/* loaded from: classes.dex */
public class GetHomeRequestFactory {
    private final ClientContextFactory mClientContextFactory;

    public GetHomeRequestFactory(ClientContextFactory clientContextFactory) {
        this.mClientContextFactory = clientContextFactory;
    }

    public InnerJamApiV1Proto.GetHomeRequest create(ClientContextV1Proto.ClientType clientType, String previousDistilledContextToken) {
        InnerJamApiV1Proto.GetHomeRequest.Builder clientContext = InnerJamApiV1Proto.GetHomeRequest.newBuilder().setClientContext(this.mClientContextFactory.create(clientType));
        if (previousDistilledContextToken != null) {
            clientContext.setPreviousDistilledContextToken(previousDistilledContextToken);
        }
        return clientContext.build();
    }
}
