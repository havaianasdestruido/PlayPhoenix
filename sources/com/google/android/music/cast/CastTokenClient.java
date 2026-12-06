package com.google.android.music.cast;

import java.util.concurrent.Future;

/* loaded from: classes.dex */
public interface CastTokenClient {
    void clearCachedCastToken(String remoteEndpointId);

    String getCachedCastToken(String remoteEndpointId);

    String getCastToken(String remoteEndpointType, String remoteEndpointId);

    String getCastToken(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId, boolean useOAuth2);

    String getFreshCastToken(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId);

    Future<String> getFreshCastTokenAsync(String remoteEndpointType, String remoteEndpointId, boolean useRemoteEndpointIdAsHostDeviceId);

    boolean hasCachedCastToken(String remoteEndpointId);

    void release();
}
