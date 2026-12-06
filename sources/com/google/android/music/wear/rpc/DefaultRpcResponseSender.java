package com.google.android.music.wear.rpc;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.Wearable;
import com.google.android.music.wear.rpc.RpcHandlerController;
import com.google.android.music.wear.util.Logging;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class DefaultRpcResponseSender implements RpcHandlerController.Sender {
    private static final String TAG = DefaultRpcResponseSender.class.getSimpleName();
    private final Context mContext;

    public DefaultRpcResponseSender(Context context) {
        this.mContext = (Context) Preconditions.checkNotNull(context);
    }

    @Override // com.google.android.music.wear.rpc.RpcHandlerController.Sender
    public void sendMessage(String nodeId, String path, DataMap payload) {
        GoogleApiClient build = new GoogleApiClient.Builder(this.mContext).addApi(Wearable.API).build();
        ConnectionResult blockingConnect = build.blockingConnect(5000L, TimeUnit.MILLISECONDS);
        if (!blockingConnect.isSuccess()) {
            String str = TAG;
            int errorCode = blockingConnect.getErrorCode();
            StringBuilder sb = new StringBuilder(55);
            sb.append("GoogleApiClient connect failed. Error code: ");
            sb.append(errorCode);
            Log.e(str, sb.toString());
            return;
        }
        try {
            if (Logging.isLoggable(3)) {
                String str2 = TAG;
                String valueOf = String.valueOf(payload);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 27 + String.valueOf(nodeId).length() + String.valueOf(path).length());
                sb2.append("Sending reply ");
                sb2.append(valueOf);
                sb2.append(" to ");
                sb2.append(nodeId);
                sb2.append(" on path ");
                sb2.append(path);
                Log.d(str2, sb2.toString());
            }
            MessageApi.SendMessageResult await = Wearable.MessageApi.sendMessage(build, nodeId, path, payload.toByteArray()).await(5000L, TimeUnit.MILLISECONDS);
            if (!await.getStatus().isSuccess()) {
                String str3 = TAG;
                String valueOf2 = String.valueOf(await.getStatus());
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 29);
                sb3.append("Sending RPC response failed: ");
                sb3.append(valueOf2);
                Log.w(str3, sb3.toString());
            }
        } finally {
            build.disconnect();
        }
    }
}
