package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.GoogleApi;

/* loaded from: classes.dex */
public class GoogleApiWrapper<O extends Api.ApiOptions> extends DummyGoogleApiClient {
    private final GoogleApi<O> mConnectionlessApi;

    public GoogleApiWrapper(GoogleApi<O> googleApi) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.mConnectionlessApi = googleApi;
    }
}
