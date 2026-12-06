package com.google.android.wearable.datatransfer;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.Wearable;
import com.google.android.wearable.datatransfer.DataTransferApi;
import com.google.android.wearable.datatransfer.internal.DataTransferClient;
import com.google.android.wearable.datatransfer.internal.DataTransferServer;
import com.google.android.wearable.datatransfer.internal.FileDescriptorOpener;
import com.google.android.wearable.datatransfer.internal.WearableDataCompatImpl;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes2.dex */
public abstract class ConnectionService extends Service implements FileDescriptorOpener {
    private GoogleApiClient mApiClient;
    private DataTransferClient mClient;
    private ConnectionTerminatedHandler mConnectionTerminatedHandler;
    private int mLatestStartId;
    private DataTransferServer mServer;
    private final IBinder mBinder = new ConnectionServiceBinder();
    private final DataTransferServer.Callback mServerCallback = new DataTransferServer.Callback() { // from class: com.google.android.wearable.datatransfer.ConnectionService.1
        @Override // com.google.android.wearable.datatransfer.internal.DataTransferServer.Callback
        public void onAllConnectionsTerminated() {
            ConnectionService.this.mConnectionTerminatedHandler.notifyConnectionTerminated();
        }
    };
    private final DataTransferClient.Callback mClientCallback = new DataTransferClient.Callback() { // from class: com.google.android.wearable.datatransfer.ConnectionService.2
        @Override // com.google.android.wearable.datatransfer.internal.DataTransferClient.Callback
        public void onAllConnectionsTerminated() {
            ConnectionService.this.mConnectionTerminatedHandler.notifyConnectionTerminated();
        }
    };
    private final BlockingQueue<Event> mPendingEvents = new LinkedBlockingQueue();
    private final Thread mEventThread = new EventThread();

    /* loaded from: classes2.dex */
    public static final class OpenFileDescriptorResult {
        public final int appStatusCode;
        public final ParcelFileDescriptor parcelFileDescriptor;
        public final int statusCode;

        private OpenFileDescriptorResult(int statusCode, int appStatusCode, ParcelFileDescriptor parcelFileDescriptor) {
            this.statusCode = statusCode;
            this.appStatusCode = appStatusCode;
            this.parcelFileDescriptor = parcelFileDescriptor;
        }

        public static OpenFileDescriptorResult forSuccess(ParcelFileDescriptor parcelFileDescriptor) {
            if (parcelFileDescriptor == null) {
                throw new NullPointerException("parcelFileDescriptor can't be null");
            }
            return new OpenFileDescriptorResult(0, 0, parcelFileDescriptor);
        }

        public static OpenFileDescriptorResult forFailure(int appErrorCode) {
            return new OpenFileDescriptorResult(-1, appErrorCode, null);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int flags, int startId) {
        this.mLatestStartId = startId;
        return 2;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        maybeStopSelf();
        return false;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        GoogleApiClient build = new GoogleApiClient.Builder(this).addApi(Wearable.API).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener(this) { // from class: com.google.android.wearable.datatransfer.ConnectionService.3
            @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
            public void onConnectionFailed(ConnectionResult connectionResult) {
                String valueOf = String.valueOf(connectionResult);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
                sb.append("Failed to connect to GoogleApiClient: ");
                sb.append(valueOf);
                Log.e("ConnectionService", sb.toString());
            }
        }).build();
        this.mApiClient = build;
        build.connect();
        this.mConnectionTerminatedHandler = new ConnectionTerminatedHandler(this);
        this.mServer = new DataTransferServer(this.mApiClient, this, this.mServerCallback);
        this.mClient = new DataTransferClient(this.mApiClient, this.mClientCallback);
        this.mEventThread.start();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.mEventThread.interrupt();
        this.mServer.shutdown();
        this.mClient.shutdown();
        this.mConnectionTerminatedHandler.onServiceDestroyed();
        this.mApiClient.disconnect();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        this.mServer.dump(fd, writer, args);
        this.mClient.dump(fd, writer, args);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void openConnection(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> pendingResult, String nodeId, String path, long offset) {
        this.mApiClient.blockingConnect();
        this.mClient.openConnection(pendingResult, nodeId, path, offset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void onChannelOpened(Channel channel) {
        this.mApiClient.blockingConnect();
        this.mServer.onChannelOpened(channel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void onChannelClosed(Channel channel, int closeReason, int appErrCode) {
        this.mApiClient.blockingConnect();
        this.mServer.onChannelClosed(channel, closeReason, appErrCode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void stopAllServerConnections(WearableDataCompatImpl.AbstractPendingResult<Integer> pendingResult) {
        this.mApiClient.blockingConnect();
        this.mServer.shutdown();
        this.mServer = new DataTransferServer(this.mApiClient, this, this.mServerCallback);
        this.mConnectionTerminatedHandler.notifyConnectionTerminated();
        pendingResult.setResult(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConnectionTerminated() {
        maybeStopSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEventProcessed() {
        maybeStopSelf();
    }

    private void maybeStopSelf() {
        if (!this.mServer.hasOpenConnections() && !this.mClient.hasOpenConnections() && this.mPendingEvents.isEmpty()) {
            stopSelfResult(this.mLatestStartId);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class ConnectionServiceBinder extends Binder {
        ConnectionServiceBinder() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void processEvent(Event event) {
            ConnectionService.this.mPendingEvents.offer(event);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void openConnection(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> pendingResult, String nodeId, String path, long offset) {
            ConnectionService.this.openConnection(pendingResult, nodeId, path, offset);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void onChannelOpened(Channel channel) {
            ConnectionService.this.onChannelOpened(channel);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void onChannelClosed(Channel channel, int closeReason, int appErrCode) {
            ConnectionService.this.onChannelClosed(channel, closeReason, appErrCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ConnectionTerminatedHandler extends Handler {
        private ConnectionService mService;

        public ConnectionTerminatedHandler(ConnectionService service) {
            super(Looper.getMainLooper());
            this.mService = service;
        }

        void onServiceDestroyed() {
            this.mService = null;
        }

        void notifyConnectionTerminated() {
            sendEmptyMessage(1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (this.mService != null && msg.what == 1) {
                this.mService.onConnectionTerminated();
            }
        }
    }

    /* loaded from: classes2.dex */
    private final class EventThread extends Thread {
        private EventThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ((Event) ConnectionService.this.mPendingEvents.take()).process(ConnectionService.this);
                    ConnectionService.this.onEventProcessed();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
}
