package com.google.android.wearable.datatransfer.internal;

import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelApi;
import com.google.android.gms.wearable.Wearable;
import com.google.android.wearable.datatransfer.Connection;
import com.google.android.wearable.datatransfer.DataTransferApi;
import com.google.android.wearable.datatransfer.internal.WearableDataCompatImpl;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class DataTransferClient {
    private final Callback mCallback;
    private final GoogleApiClient mClient;
    private final Object mLock = new Object();
    private final List<WearableDataCompatImpl.ICancelToken> mCancelTokens = new ArrayList();

    /* loaded from: classes2.dex */
    public interface Callback {
        void onAllConnectionsTerminated();
    }

    public DataTransferClient(GoogleApiClient client, Callback callback) {
        this.mClient = (GoogleApiClient) Preconditions.checkNotNull(client, "client");
        this.mCallback = callback;
    }

    public void openConnection(final WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> pendingResult, String nodeId, String path, long offset) {
        StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 21);
        sb.append(path);
        sb.append("#");
        sb.append(offset);
        PendingResult<ChannelApi.OpenChannelResult> openChannel = Wearable.ChannelApi.openChannel(this.mClient, nodeId, sb.toString());
        ReceiverCancelToken receiverCancelToken = new ReceiverCancelToken(this.mClient, this, pendingResult);
        pendingResult.setCancelToken(receiverCancelToken);
        synchronized (this.mLock) {
            this.mCancelTokens.add(receiverCancelToken);
        }
        openChannel.setResultCallback(new OpenResultCallback(receiverCancelToken, pendingResult));
    }

    public boolean hasOpenConnections() {
        boolean z;
        synchronized (this.mLock) {
            z = !this.mCancelTokens.isEmpty();
        }
        return z;
    }

    public void shutdown() {
        cancelAllTokens();
        synchronized (this.mLock) {
            this.mCancelTokens.clear();
        }
    }

    private void cancelAllTokens() {
        WearableDataCompatImpl.ICancelToken remove;
        while (true) {
            synchronized (this.mLock) {
                if (this.mCancelTokens.isEmpty()) {
                    return;
                }
                remove = this.mCancelTokens.remove(0);
            }
            remove.cancel();
        }
    }

    void removeCancelToken(WearableDataCompatImpl.ICancelToken token) {
        boolean remove;
        boolean hasOpenConnections;
        Preconditions.checkNotNull(token);
        synchronized (this.mLock) {
            remove = this.mCancelTokens.remove(token);
            hasOpenConnections = hasOpenConnections();
        }
        if (remove && !hasOpenConnections) {
            this.mCallback.onAllConnectionsTerminated();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setOpenConnectionSuccessful(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> result, Connection connection) {
        Preconditions.checkNotNull(connection);
        result.setResult(new OpenConnectionResultImpl(connection, 0, 0, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setOpenConnectionFailed(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> result, Status status) {
        Preconditions.checkNotNull(status);
        Preconditions.checkArgument(!status.isSuccess(), "should not be successful");
        result.setResult(new OpenConnectionResultImpl(null, status.getStatusCode(), 0, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setOpenConnectionCanceled(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> result) {
        result.setResult(new OpenConnectionResultImpl(null, 16, 0, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class MyChannelListener implements ChannelApi.ChannelListener {
        private final ReceiverCancelToken mCancelToken;

        public MyChannelListener(ReceiverCancelToken cancelToken) {
            this.mCancelToken = (ReceiverCancelToken) Preconditions.checkNotNull(cancelToken);
        }

        @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
        public void onChannelClosed(Channel channel, int statusCode, int errorCode) {
            this.mCancelToken.onChannelClosed();
        }

        @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
        public void onChannelOpened(Channel channel) {
        }

        @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
        public void onInputClosed(Channel channel, int statusCode, int errorCode) {
        }

        @Override // com.google.android.gms.wearable.ChannelApi.ChannelListener
        public void onOutputClosed(Channel channel, int statusCode, int errorCode) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ChannelConnection implements Connection {
        private final Channel mChannel;
        private final GoogleApiClient mClient;
        private final InputStream mInputStream;

        public ChannelConnection(GoogleApiClient client, Channel channel, InputStream inputStream) {
            this.mClient = (GoogleApiClient) Preconditions.checkNotNull(client);
            this.mChannel = (Channel) Preconditions.checkNotNull(channel);
            this.mInputStream = (InputStream) Preconditions.checkNotNull(inputStream);
        }

        @Override // com.google.android.wearable.datatransfer.Connection
        public InputStream getInputStream() {
            return this.mInputStream;
        }

        @Override // com.google.android.wearable.datatransfer.Connection
        public long getSize() {
            return -1L;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.mChannel.close(this.mClient);
        }
    }

    /* loaded from: classes2.dex */
    private final class OpenResultCallback implements ResultCallback<ChannelApi.OpenChannelResult> {
        private final ReceiverCancelToken mCancelToken;
        private final WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> mOpenConnectionResult;

        private OpenResultCallback(ReceiverCancelToken cancelToken, WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> openConnectionResult) {
            this.mCancelToken = (ReceiverCancelToken) Preconditions.checkNotNull(cancelToken);
            this.mOpenConnectionResult = (WearableDataCompatImpl.AbstractPendingResult) Preconditions.checkNotNull(openConnectionResult);
        }

        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(ChannelApi.OpenChannelResult result) {
            Status status = result.getStatus();
            if (!status.isSuccess()) {
                if (!this.mCancelToken.onOpenFailed()) {
                    DataTransferClient.setOpenConnectionFailed(this.mOpenConnectionResult, status);
                    DataTransferClient.this.removeCancelToken(this.mCancelToken);
                    return;
                }
                return;
            }
            Channel channel = result.getChannel();
            if (this.mCancelToken.onChannelOpened(channel)) {
                channel.close(DataTransferClient.this.mClient, 4);
                DataTransferClient.this.removeCancelToken(this.mCancelToken);
                return;
            }
            channel.getInputStream(DataTransferClient.this.mClient).setResultCallback(new GetInputStreamResultCallback(this.mCancelToken, this.mOpenConnectionResult, channel));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class GetInputStreamResultCallback implements ResultCallback<Channel.GetInputStreamResult> {
        private final ReceiverCancelToken mCancelToken;
        private final Channel mChannel;
        private final WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> mOpenConnectionResult;

        private GetInputStreamResultCallback(ReceiverCancelToken cancelToken, WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> openConnectionResult, Channel channel) {
            this.mCancelToken = (ReceiverCancelToken) Preconditions.checkNotNull(cancelToken);
            this.mOpenConnectionResult = (WearableDataCompatImpl.AbstractPendingResult) Preconditions.checkNotNull(openConnectionResult);
            this.mChannel = (Channel) Preconditions.checkNotNull(channel);
        }

        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(final Channel.GetInputStreamResult result) {
            Status status = result.getStatus();
            InputStream inputStream = status.isSuccess() ? result.getInputStream() : null;
            if (!this.mCancelToken.onInputStreamOpened(inputStream)) {
                if (inputStream != null) {
                    DataTransferClient.setOpenConnectionSuccessful(this.mOpenConnectionResult, new ChannelConnection(DataTransferClient.this.mClient, this.mChannel, inputStream));
                    return;
                } else {
                    DataTransferClient.setOpenConnectionFailed(this.mOpenConnectionResult, status);
                    return;
                }
            }
            DataTransferClient.this.removeCancelToken(this.mCancelToken);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ReceiverCancelToken implements WearableDataCompatImpl.ICancelToken {
        private boolean mCancelled;
        private Channel mChannel;
        private GoogleApiClient mClient;
        private DataTransferClient mDataTransferClient;
        private final Object mLock = new Object();
        private WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> mOpenConnectionResult;

        ReceiverCancelToken(GoogleApiClient client, DataTransferClient dataTransferClient, WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> openConnectionResult) {
            this.mClient = (GoogleApiClient) Preconditions.checkNotNull(client);
            this.mDataTransferClient = (DataTransferClient) Preconditions.checkNotNull(dataTransferClient);
            this.mOpenConnectionResult = (WearableDataCompatImpl.AbstractPendingResult) Preconditions.checkNotNull(openConnectionResult);
        }

        boolean onOpenFailed() {
            boolean z;
            synchronized (this.mLock) {
                this.mClient = null;
                this.mDataTransferClient = null;
                this.mOpenConnectionResult = null;
                this.mChannel = null;
                z = this.mCancelled;
            }
            return z;
        }

        boolean onChannelOpened(Channel channel) {
            boolean z;
            synchronized (this.mLock) {
                this.mOpenConnectionResult = null;
                if (!this.mCancelled) {
                    this.mChannel = (Channel) Preconditions.checkNotNull(channel);
                    channel.addListener(this.mClient, new MyChannelListener(this));
                }
                z = this.mCancelled;
            }
            return z;
        }

        boolean onInputStreamOpened(InputStream inputStream) {
            boolean z;
            synchronized (this.mLock) {
                this.mOpenConnectionResult = null;
                z = this.mCancelled;
            }
            if (z && inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                }
            }
            return z;
        }

        boolean onChannelClosed() {
            DataTransferClient dataTransferClient;
            boolean z;
            synchronized (this.mLock) {
                dataTransferClient = this.mDataTransferClient;
                this.mClient = null;
                this.mDataTransferClient = null;
                Preconditions.checkState(this.mOpenConnectionResult == null);
                this.mChannel = null;
                z = this.mCancelled;
            }
            if (!z) {
                dataTransferClient.removeCancelToken(this);
            }
            return z;
        }

        @Override // com.google.android.wearable.datatransfer.internal.WearableDataCompatImpl.ICancelToken
        public void cancel() {
            GoogleApiClient googleApiClient;
            DataTransferClient dataTransferClient;
            Channel channel;
            WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> abstractPendingResult;
            if (DebugLog.isLoggable("DataTransferClient")) {
                Log.d("DataTransferClient", "Canceling connection");
            }
            synchronized (this.mLock) {
                googleApiClient = this.mClient;
                dataTransferClient = this.mDataTransferClient;
                channel = this.mChannel;
                abstractPendingResult = this.mOpenConnectionResult;
                this.mClient = null;
                this.mDataTransferClient = null;
                this.mOpenConnectionResult = null;
                this.mChannel = null;
                this.mCancelled = true;
            }
            if (abstractPendingResult != null) {
                DataTransferClient.setOpenConnectionCanceled(abstractPendingResult);
            }
            if (channel != null) {
                Preconditions.checkNotNull(googleApiClient);
                Preconditions.checkNotNull(dataTransferClient);
                channel.close(googleApiClient, 4);
                dataTransferClient.removeCancelToken(this);
            }
        }
    }

    public void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        writer.print("DataTransferClient\n");
        writer.format("    hasOpenConnections=%s\n", Boolean.valueOf(hasOpenConnections()));
        writer.format("............\n", new Object[0]);
    }
}
