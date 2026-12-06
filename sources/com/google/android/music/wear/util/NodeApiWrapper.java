package com.google.android.music.wear.util;

import com.google.android.gms.wearable.Node;
import java.util.Collection;

/* loaded from: classes2.dex */
public interface NodeApiWrapper {

    /* loaded from: classes2.dex */
    public interface GetConnectedNodesCallback {
        void onError(int statusCode, String statusMessage);

        void onResult(Collection<Node> connectedNodes);
    }

    void getConnectedNodesWithCapabilityAsync(String capability, GetConnectedNodesCallback callback);
}
