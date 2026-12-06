package com.google.android.music.wear.rpc;

import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import com.google.android.music.wear.util.Logging;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class RpcHandlerController {
    private static final String TAG = RpcHandlerController.class.getSimpleName();
    private final ImmutableMap<String, RpcResponder> mRpcResponders;
    private final Sender mSender;

    /* loaded from: classes2.dex */
    public interface Sender {
        void sendMessage(String nodeId, String path, DataMap payload);
    }

    public RpcHandlerController(Map<String, RpcResponder> rpcResponders, Sender sender) {
        this.mRpcResponders = ImmutableMap.copyOf((Map) rpcResponders);
        this.mSender = (Sender) Preconditions.checkNotNull(sender);
    }

    public void handleRpcMessage(String remoteNodeId, String messagePath, DataMap payload) {
        String[] split = messagePath.split("/");
        if (split.length != 3) {
            String str = TAG;
            String valueOf = String.valueOf(messagePath);
            Log.e(str, valueOf.length() != 0 ? "Invalid path: ".concat(valueOf) : new String("Invalid path: "));
            return;
        }
        if (Logging.isLoggable(3)) {
            String str2 = TAG;
            String valueOf2 = String.valueOf(messagePath);
            Log.d(str2, valueOf2.length() != 0 ? "Processing path ".concat(valueOf2) : new String("Processing path "));
        }
        String format = String.format("%s/%s/%s", "rpc_answer", split[1], split[2]);
        RpcResponder rpcResponder = this.mRpcResponders.get(split[1]);
        if (rpcResponder == null) {
            String str3 = TAG;
            String valueOf3 = String.valueOf(messagePath);
            Log.w(str3, valueOf3.length() != 0 ? "Received unknown RPC: ".concat(valueOf3) : new String("Received unknown RPC: "));
            return;
        }
        this.mSender.sendMessage(remoteNodeId, format, rpcResponder.replyToRpc(remoteNodeId, payload));
    }
}
