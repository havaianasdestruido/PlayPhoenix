package com.google.android.gms.wearable;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;

/* loaded from: classes.dex */
public interface ChannelApi {

    /* loaded from: classes.dex */
    public interface ChannelListener {
        void onChannelClosed(Channel channel, int i, int i2);

        void onChannelOpened(Channel channel);

        void onInputClosed(Channel channel, int i, int i2);

        void onOutputClosed(Channel channel, int i, int i2);
    }

    /* loaded from: classes.dex */
    public interface OpenChannelResult extends Result {
        Channel getChannel();
    }

    PendingResult<OpenChannelResult> openChannel(GoogleApiClient googleApiClient, String str, String str2);
}
