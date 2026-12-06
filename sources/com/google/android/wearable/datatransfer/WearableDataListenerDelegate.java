package com.google.android.wearable.datatransfer;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataEventBuffer;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Node;
import com.google.android.wearable.datatransfer.internal.DebugLog;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class WearableDataListenerDelegate implements Releasable {
    private final WearableDataApiClient mClient;

    public WearableDataListenerDelegate(Context context) {
        WearableDataApiClient wearableDataApiClient = new WearableDataApiClient(context);
        this.mClient = wearableDataApiClient;
        wearableDataApiClient.connect();
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
        this.mClient.disconnect();
    }

    public void onDataChanged(DataEventBuffer dataEvents) {
        if (DebugLog.isLoggable("WDListenerDelegate")) {
            StringBuilder sb = new StringBuilder();
            sb.append("onDataChanged(");
            appendDataEventBufferString(sb, dataEvents);
            sb.append(")");
            Log.d("WDListenerDelegate", sb.toString());
        }
        this.mClient.onDataChanged(dataEvents);
    }

    public void onMessageReceived(MessageEvent messageEvent) {
        if (DebugLog.isLoggable("WDListenerDelegate")) {
            String valueOf = String.valueOf(messageEvent);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
            sb.append("onMessageReceived(");
            sb.append(valueOf);
            sb.append(")");
            Log.d("WDListenerDelegate", sb.toString());
        }
        this.mClient.onMessageReceived(messageEvent);
    }

    public void onChannelOpened(Channel channel) {
        if (DebugLog.isLoggable("WDListenerDelegate")) {
            String valueOf = String.valueOf(channel);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
            sb.append("onChannelOpened(");
            sb.append(valueOf);
            sb.append(")");
            Log.d("WDListenerDelegate", sb.toString());
        }
        this.mClient.onChannelOpened(channel);
    }

    public void onChannelClosed(Channel channel, int closeReason, int appSpecificErrorCode) {
        if (DebugLog.isLoggable("WDListenerDelegate")) {
            Log.d("WDListenerDelegate", String.format("onChannelClosed(%s, %s, %s)", channel, Integer.valueOf(closeReason), Integer.valueOf(appSpecificErrorCode)));
        }
        this.mClient.onChannelClosed(channel, closeReason, appSpecificErrorCode);
    }

    public void onPeerConnected(Node peer) {
        if (DebugLog.isLoggable("WDListenerDelegate")) {
            String valueOf = String.valueOf(peer);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
            sb.append("onPeerConnected(");
            sb.append(valueOf);
            sb.append(")");
            Log.d("WDListenerDelegate", sb.toString());
        }
        this.mClient.startDataSyncServiceIfPresent();
    }

    public void onPeerDisconnected(Node peer) {
        if (DebugLog.isLoggable("WDListenerDelegate")) {
            String valueOf = String.valueOf(peer);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb.append("onPeerDisconnected(");
            sb.append(valueOf);
            sb.append(")");
            Log.d("WDListenerDelegate", sb.toString());
        }
    }

    private static void appendDataEventBufferString(StringBuilder messageBuilder, DataEventBuffer dataEvents) {
        Iterator<DataEvent> it = dataEvents.iterator();
        while (it.hasNext()) {
            appendDataEventString(messageBuilder, it.next());
            messageBuilder.append(", ");
        }
    }

    private static void appendDataEventString(StringBuilder builder, DataEvent event) {
        builder.append("DataEvent[");
        builder.append("URI: ");
        builder.append(event.getDataItem().getUri());
        builder.append(", type: ");
        builder.append(event.getType());
        builder.append("]");
    }
}
