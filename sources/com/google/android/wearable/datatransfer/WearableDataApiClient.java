package com.google.android.wearable.datatransfer;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataEventBuffer;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.wearable.datatransfer.ConnectionService;
import com.google.android.wearable.datatransfer.DataTransferApi;
import com.google.android.wearable.datatransfer.internal.AmbiguousComponentException;
import com.google.android.wearable.datatransfer.internal.ChannelCloser;
import com.google.android.wearable.datatransfer.internal.ComponentNotFoundException;
import com.google.android.wearable.datatransfer.internal.DataSyncDatabase;
import com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper;
import com.google.android.wearable.datatransfer.internal.OpenConnectionResultImpl;
import com.google.android.wearable.datatransfer.internal.Utils;
import com.google.android.wearable.datatransfer.internal.WearableDataCompatImpl;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes2.dex */
public final class WearableDataApiClient {
    private volatile boolean mConnecting;
    private final Context mContext;
    private DataSyncDatabase mDatabase;
    private ConnectionService.ConnectionServiceBinder mService;
    private final Queue<Event> mPendingEvents = new LinkedList();
    private final ServiceConnection mConnection = new MyServiceConnection();

    public WearableDataApiClient(Context context) {
        this.mContext = context;
    }

    public void connect() {
        Intent intent = new Intent("com.google.android.wearable.datatransfer.CONNECTION");
        try {
            Utils.setServiceComponentName(this.mContext, intent);
            this.mContext.startService(intent);
            if (this.mContext.bindService(intent, this.mConnection, 1)) {
                this.mConnecting = true;
            } else {
                Log.e("WearableDataApiClient", "Unable to bind to ConnectionService.");
            }
        } catch (AmbiguousComponentException e) {
            throw new IllegalStateException("multiple services for action: com.google.android.wearable.datatransfer.CONNECTION");
        } catch (ComponentNotFoundException e2) {
            throw new IllegalStateException("no services for action: com.google.android.wearable.datatransfer.CONNECTION");
        }
    }

    public void disconnect() {
        DataSyncDatabase dataSyncDatabase = this.mDatabase;
        if (dataSyncDatabase != null) {
            dataSyncDatabase.close();
            this.mDatabase = null;
        }
        this.mConnecting = false;
        if (!this.mPendingEvents.isEmpty()) {
            Log.w("TAG", "Disconnecting WearableDataApiClient before all calls were processed");
            ChannelCloser channelCloser = new ChannelCloser(this.mContext);
            while (true) {
                Event poll = this.mPendingEvents.poll();
                if (poll == null) {
                    break;
                }
                poll.cancel(channelCloser);
            }
            channelCloser.closeAll();
        }
        this.mContext.unbindService(this.mConnection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean onMessageReceived(MessageEvent messageEvent) {
        if (!this.mConnecting) {
            Log.w("WearableDataApiClient", "onMessageReceived called on unbound WearableDataApiClient");
            return false;
        } else if (DataSyncServiceHelper.isHandledMessagePath(messageEvent.getPath())) {
            startDataSyncServiceWithMessage(messageEvent);
            return true;
        } else {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onChannelOpened(Channel channel) {
        if (!this.mConnecting) {
            Log.w("WearableDataApiClient", "onChannelOpened called on unbound WearableDataApiClient");
            return;
        }
        ConnectionService.ConnectionServiceBinder connectionServiceBinder = this.mService;
        if (connectionServiceBinder != null) {
            connectionServiceBinder.onChannelOpened(channel);
        } else {
            this.mPendingEvents.offer(Event.forOnChannelOpened(channel));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onChannelClosed(Channel channel, int closedReason, int appErrCode) {
        if (!this.mConnecting) {
            Log.w("WearableDataApiClient", "onChannelClosed called on unbound WearableDataApiClient");
            return;
        }
        ConnectionService.ConnectionServiceBinder connectionServiceBinder = this.mService;
        if (connectionServiceBinder != null) {
            connectionServiceBinder.onChannelClosed(channel, closedReason, appErrCode);
        } else {
            this.mPendingEvents.offer(Event.forOnChannelClosed(channel, closedReason, appErrCode));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onDataChanged(DataEventBuffer dataEvents) {
        Iterator<DataEvent> it = dataEvents.iterator();
        while (it.hasNext()) {
            if (DataSyncServiceHelper.isHandledDataItemPath(it.next().getDataItem().getUri().getPath())) {
                startDataSyncServiceIfPresent();
                return;
            }
        }
    }

    public void openConnection(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> pendingResult, String nodeId, String path, long offset) {
        if (!this.mConnecting) {
            Log.w("WearableDataApiClient", "openConnection called on unbound WearableDataApiClient");
            pendingResult.setResult(new OpenConnectionResultImpl(null, 10, 0, 0));
            return;
        }
        ConnectionService.ConnectionServiceBinder connectionServiceBinder = this.mService;
        if (connectionServiceBinder != null) {
            connectionServiceBinder.openConnection(pendingResult, nodeId, path, offset);
        } else {
            this.mPendingEvents.offer(Event.forOpenConnection(pendingResult, nodeId, path, offset));
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean isDataSyncServiceRegistered() {
        return DataSyncServiceHelper.isServiceRegistered(this.mContext);
    }

    public void startDataSyncServiceIfPresent() {
        if (isDataSyncServiceRegistered()) {
            DataSyncServiceHelper.startService(this.mContext);
        }
    }

    public DataSyncDatabase getDataSyncDatabase() {
        if (this.mDatabase == null) {
            this.mDatabase = new DataSyncDatabase(this.mContext);
        }
        return this.mDatabase;
    }

    private void startDataSyncServiceWithMessage(MessageEvent message) {
        if (isDataSyncServiceRegistered()) {
            DataSyncServiceHelper.startWithMessage(this.mContext, message);
        }
    }

    /* loaded from: classes2.dex */
    private final class MyServiceConnection implements ServiceConnection {
        private MyServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder binder) {
            WearableDataApiClient.this.mService = (ConnectionService.ConnectionServiceBinder) binder;
            while (true) {
                Event event = (Event) WearableDataApiClient.this.mPendingEvents.poll();
                if (event != null) {
                    WearableDataApiClient.this.mService.processEvent(event);
                } else {
                    return;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            WearableDataApiClient.this.mService = null;
        }
    }
}
