package com.google.android.music.wear.util;

import com.google.android.gms.wearable.DataMap;
import java.io.IOException;

/* loaded from: classes2.dex */
public interface WearRpcSender {
    DataMap makeRpc(String remoteNodeId, String rpcPath) throws IOException, InterruptedException;
}
