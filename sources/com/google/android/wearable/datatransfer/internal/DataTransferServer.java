package com.google.android.wearable.datatransfer.internal;

import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.Channel;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class DataTransferServer {
    private final Callback mCallback;
    private final GoogleApiClient mClient;
    private FileDescriptorOpener mFileDescriptorOpener;
    private volatile boolean mShutdown;
    private final Object mLock = new Object();
    private final List<Channel> mOpenChannels = new ArrayList();
    private final ExecutorService mUploadsThreadPool = Executors.newFixedThreadPool(8, new CustomThreadFactory("DataTransferServer"));

    /* loaded from: classes2.dex */
    public interface Callback {
        void onAllConnectionsTerminated();
    }

    public DataTransferServer(GoogleApiClient client, FileDescriptorOpener fileDescriptorOpener, Callback callback) {
        this.mClient = (GoogleApiClient) Preconditions.checkNotNull(client, "client");
        this.mCallback = (Callback) Preconditions.checkNotNull(callback, "callback");
        this.mFileDescriptorOpener = (FileDescriptorOpener) Preconditions.checkNotNull(fileDescriptorOpener, "fileDescriptorOpener");
    }

    public void shutdown() {
        Channel remove;
        if (DebugLog.isLoggable("DataTransferServer")) {
            Log.d("DataTransferServer", "shutdown");
        }
        this.mShutdown = true;
        this.mUploadsThreadPool.shutdownNow();
        this.mFileDescriptorOpener = null;
        if (!this.mClient.isConnected()) {
            synchronized (this.mLock) {
                if (!this.mOpenChannels.isEmpty()) {
                    Log.w("DataTransferServer", "GoogleApiClient disconnected for shutdown, but channels are open");
                    this.mOpenChannels.clear();
                }
            }
            return;
        }
        while (true) {
            synchronized (this.mLock) {
                if (!this.mOpenChannels.isEmpty()) {
                    remove = this.mOpenChannels.remove(0);
                } else {
                    return;
                }
            }
            remove.close(this.mClient, 2);
        }
    }

    public boolean hasOpenConnections() {
        boolean z;
        synchronized (this.mLock) {
            z = !this.mOpenChannels.isEmpty();
        }
        return z;
    }

    public void onChannelOpened(Channel channel) {
        String str;
        int i;
        if (DebugLog.isLoggable("DataTransferServer")) {
            Log.d("DataTransferServer", "onChannelOpened");
        }
        if (this.mShutdown) {
            if (DebugLog.isLoggable("DataTransferServer")) {
                Log.d("DataTransferServer", "already shutdown");
            }
            channel.close(this.mClient, 2);
            return;
        }
        try {
            String path = channel.getPath();
            int lastIndexOf = path.lastIndexOf(35);
            if (lastIndexOf != -1) {
                String substring = path.substring(0, lastIndexOf);
                try {
                    str = substring;
                    i = Integer.parseInt(path.substring(lastIndexOf + 1));
                } catch (NumberFormatException e) {
                    String valueOf = String.valueOf(path);
                    Log.d("DataTransferServer", valueOf.length() != 0 ? "failed to parse offset: ".concat(valueOf) : new String("failed to parse offset: "));
                    str = substring;
                    i = 0;
                }
            } else {
                str = path;
                i = 0;
            }
            SendDataRunnable sendDataRunnable = new SendDataRunnable(this.mClient, this.mFileDescriptorOpener, channel, str, i);
            synchronized (this.mLock) {
                this.mOpenChannels.add(channel);
            }
            this.mUploadsThreadPool.execute(sendDataRunnable);
        } catch (Throwable th) {
            synchronized (this.mLock) {
                this.mOpenChannels.remove(channel);
                channel.close(this.mClient);
                throw th;
            }
        }
    }

    public void onChannelClosed(Channel channel, int closeReason, int appErrCode) {
        if (DebugLog.isLoggable("DataTransferServer")) {
            Log.d("DataTransferServer", String.format("onChannelClosed: %s, %s, %s", channel, Integer.valueOf(closeReason), Integer.valueOf(appErrCode)));
        }
        if (this.mShutdown) {
            if (DebugLog.isLoggable("DataTransferServer")) {
                Log.d("DataTransferServer", "already shutdown");
                return;
            }
            return;
        }
        synchronized (this.mLock) {
            if (this.mOpenChannels.remove(channel)) {
                boolean isEmpty = this.mOpenChannels.isEmpty();
                if (isEmpty) {
                    this.mCallback.onAllConnectionsTerminated();
                }
            }
        }
    }

    public void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        ArrayList arrayList;
        boolean hasOpenConnections;
        writer.print("DataTransferServer\n");
        writer.format("    shutdown=%s\n", Boolean.valueOf(this.mShutdown));
        synchronized (this.mLock) {
            arrayList = new ArrayList(this.mOpenChannels);
            hasOpenConnections = hasOpenConnections();
        }
        writer.format("    hasOpenConnections=%s\n", Boolean.valueOf(hasOpenConnections));
        if (!arrayList.isEmpty()) {
            writer.print("    open channels:\n");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                writer.format("        %s\n", (Channel) it.next());
            }
        }
        writer.format("............\n", new Object[0]);
    }
}
