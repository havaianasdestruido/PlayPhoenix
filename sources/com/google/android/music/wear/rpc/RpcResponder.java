package com.google.android.music.wear.rpc;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes2.dex */
public interface RpcResponder {
    DataMap replyToRpc(String remoteNodeId, DataMap payload);
}
