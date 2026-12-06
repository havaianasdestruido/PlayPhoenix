package com.google.android.music.wear.util;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Wearable;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class DefaultWearRpcSender implements WearRpcSender {
    private final Context mContext;
    private final SecureRandom mSecureRandom;
    private final RpcTimeoutsProvider mTimeoutsProvider;

    /* loaded from: classes2.dex */
    public interface RpcTimeoutsProvider {
        int getConnectTimeoutMs();

        int getReplyWaitTimeoutMs();

        int getSendTimeoutMs();
    }

    public DefaultWearRpcSender(Context context, SecureRandom secureRandom, RpcTimeoutsProvider timeoutsProvider) {
        this.mContext = context.getApplicationContext();
        this.mSecureRandom = (SecureRandom) Preconditions.checkNotNull(secureRandom);
        this.mTimeoutsProvider = (RpcTimeoutsProvider) Preconditions.checkNotNull(timeoutsProvider);
    }

    @Override // com.google.android.music.wear.util.WearRpcSender
    public DataMap makeRpc(String remoteNodeId, String rpcPath) throws IOException, InterruptedException {
        return makeRpc(remoteNodeId, rpcPath, null);
    }

    public DataMap makeRpc(String remoteNodeId, String rpcPath, DataMap payload) throws IOException, InterruptedException {
        byte[] byteArray;
        GoogleApiClient build = new GoogleApiClient.Builder(this.mContext).addApi(Wearable.API).build();
        String hexString = Long.toHexString(this.mSecureRandom.nextLong());
        String format = String.format("%s/%s/%s", "rpc_question", rpcPath, hexString);
        final String format2 = String.format("%s/%s/%s", "rpc_answer", rpcPath, hexString);
        try {
            if (!build.blockingConnect(this.mTimeoutsProvider.getConnectTimeoutMs(), TimeUnit.MILLISECONDS).isSuccess()) {
                throw new IOException("GoogleApiClient connect failed");
            }
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            Wearable.MessageApi.addListener(build, new MessageApi.MessageListener(this) { // from class: com.google.android.music.wear.util.DefaultWearRpcSender.1
                @Override // com.google.android.gms.wearable.MessageApi.MessageListener
                public void onMessageReceived(MessageEvent messageEvent) {
                    if (format2.equals(messageEvent.getPath())) {
                        linkedBlockingQueue.offer(DataMap.fromByteArray(messageEvent.getData()));
                    }
                }
            });
            if (payload == null) {
                byteArray = new byte[0];
            } else {
                byteArray = payload.toByteArray();
            }
            MessageApi.SendMessageResult await = Wearable.MessageApi.sendMessage(build, remoteNodeId, format, byteArray).await(this.mTimeoutsProvider.getSendTimeoutMs(), TimeUnit.MILLISECONDS);
            if (!await.getStatus().isSuccess()) {
                String valueOf = String.valueOf(await.getStatus());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                sb.append("Message send failed: ");
                sb.append(valueOf);
                throw new IOException(sb.toString());
            }
            DataMap dataMap = (DataMap) linkedBlockingQueue.poll(this.mTimeoutsProvider.getReplyWaitTimeoutMs(), TimeUnit.MILLISECONDS);
            if (dataMap == null) {
                throw new IOException("RPC timed out");
            }
            return dataMap;
        } finally {
            build.disconnect();
        }
    }
}
