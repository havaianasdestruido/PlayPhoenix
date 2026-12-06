package com.google.android.wearable.datatransfer.internal;

import android.content.Intent;
import android.util.Log;
import com.google.android.wearable.datatransfer.WearableDataApiClient;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
final class ServiceDataSyncListener implements DataSyncListener {
    private final WearableDataApiClient mClient;

    public ServiceDataSyncListener(WearableDataApiClient client) {
        this.mClient = (WearableDataApiClient) Preconditions.checkNotNull(client, "client");
    }

    @Override // com.google.android.wearable.datatransfer.internal.DataSyncListener
    public void onDataSyncCompleted(String nodeId, String path, File localTargetFile) {
        BlockingServiceConnection<DataSyncListener> listenerServiceConnection = getListenerServiceConnection();
        if (listenerServiceConnection != null) {
            try {
                DataSyncListener listenerService = getListenerService(listenerServiceConnection);
                if (listenerService != null) {
                    listenerService.onDataSyncCompleted(nodeId, path, localTargetFile);
                }
            } finally {
                this.mClient.getContext().unbindService(listenerServiceConnection);
            }
        }
        startDataSyncService();
    }

    @Override // com.google.android.wearable.datatransfer.internal.DataSyncListener
    public void onDataSyncFailed(String nodeId, String path, File localTargetFile, int commonStatusCode, int appStatusCode) {
        BlockingServiceConnection<DataSyncListener> listenerServiceConnection = getListenerServiceConnection();
        if (listenerServiceConnection != null) {
            try {
                DataSyncListener listenerService = getListenerService(listenerServiceConnection);
                if (listenerService != null) {
                    listenerService.onDataSyncFailed(nodeId, path, localTargetFile, commonStatusCode, appStatusCode);
                }
            } finally {
                this.mClient.getContext().unbindService(listenerServiceConnection);
            }
        }
        startDataSyncService();
    }

    @Override // com.google.android.wearable.datatransfer.internal.DataSyncListener
    public void onSyncingStarted() {
        BlockingServiceConnection<DataSyncListener> listenerServiceConnection = getListenerServiceConnection();
        if (listenerServiceConnection != null) {
            try {
                DataSyncListener listenerService = getListenerService(listenerServiceConnection);
                if (listenerService != null) {
                    listenerService.onSyncingStarted();
                }
            } finally {
                this.mClient.getContext().unbindService(listenerServiceConnection);
            }
        }
    }

    @Override // com.google.android.wearable.datatransfer.internal.DataSyncListener
    public void onSyncingStopped(int syncStateFlags) {
        BlockingServiceConnection<DataSyncListener> listenerServiceConnection = getListenerServiceConnection();
        if (listenerServiceConnection != null) {
            try {
                DataSyncListener listenerService = getListenerService(listenerServiceConnection);
                if (listenerService != null) {
                    listenerService.onSyncingStopped(syncStateFlags);
                }
            } finally {
                this.mClient.getContext().unbindService(listenerServiceConnection);
            }
        }
    }

    private void startDataSyncService() {
        DataSyncServiceHelper.startService(this.mClient.getContext());
    }

    private BlockingServiceConnection<DataSyncListener> getListenerServiceConnection() {
        Intent dataSyncListenerIntent = getDataSyncListenerIntent();
        if (dataSyncListenerIntent == null) {
            return null;
        }
        BlockingServiceConnection<DataSyncListener> blockingServiceConnection = new BlockingServiceConnection<>();
        if (this.mClient.getContext().bindService(dataSyncListenerIntent, blockingServiceConnection, 1)) {
            return blockingServiceConnection;
        }
        Log.w("ServiceDataSyncListener", "cannot connect to service");
        return null;
    }

    private DataSyncListener getListenerService(BlockingServiceConnection<DataSyncListener> serviceConnection) {
        try {
            return serviceConnection.getBinder(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Log.w("ServiceDataSyncListener", "interrupted while waiting for service");
            return null;
        } catch (TimeoutException e2) {
            Log.w("ServiceDataSyncListener", "timeout while waiting for service");
            return null;
        }
    }

    private Intent getDataSyncListenerIntent() {
        Intent intent = new Intent("com.google.android.wearable.datatransfer.DATASYNC_LISTENER");
        try {
            Utils.setServiceComponentName(this.mClient.getContext(), intent);
            return intent;
        } catch (AmbiguousComponentException e) {
            return null;
        } catch (ComponentNotFoundException e2) {
            return null;
        }
    }
}
