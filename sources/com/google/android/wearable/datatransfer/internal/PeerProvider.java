package com.google.android.wearable.datatransfer.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import java.util.Set;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
interface PeerProvider {
    Set<String> getConnectedPeers(GoogleApiClient client) throws InterruptedException, TimeoutException;

    boolean isPeerConnected(GoogleApiClient client, String nodeId) throws InterruptedException, TimeoutException;
}
