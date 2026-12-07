package com.google.android.wearable.datatransfer;

import com.google.android.gms.wearable.Channel;
import com.google.android.wearable.datatransfer.DataTransferApi;
import com.google.android.wearable.datatransfer.internal.ChannelCloser;
import com.google.android.wearable.datatransfer.internal.OpenConnectionResultImpl;
import com.google.android.wearable.datatransfer.internal.WearableDataCompatImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class Event {
    private final OnChannelClosedRequest mOnChannelClosedRequest;
    private final OnChannelOpenedRequest mOnChannelOpenedRequest;
    private final OpenConnectionRequest mOpenConnectionRequest;
    private final StopAllServerConnectionsRequest mStopAllServerConnectionsRequest;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class StopAllServerConnectionsRequest {
        WearableDataCompatImpl.AbstractPendingResult<Integer> pendingResult = null;
    }

    public static Event forOpenConnection(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> pendingResult, String nodeId, String path, long offset) {
        return new Event(new OpenConnectionRequest(pendingResult, nodeId, path, offset), null, null, null);
    }

    public static Event forOnChannelOpened(Channel channel) {
        return new Event(null, new OnChannelOpenedRequest(channel), null, null);
    }

    public static Event forOnChannelClosed(Channel channel, int closeReason, int appErrCode) {
        return new Event(null, null, new OnChannelClosedRequest(channel, closeReason, appErrCode), null);
    }

    private Event(OpenConnectionRequest openConnectionRequest, OnChannelOpenedRequest onChannelOpenedRequest, OnChannelClosedRequest onChannelClosedRequest, StopAllServerConnectionsRequest stopAllServerConnectionsEvent) {
        this.mOpenConnectionRequest = openConnectionRequest;
        this.mOnChannelOpenedRequest = onChannelOpenedRequest;
        this.mOnChannelClosedRequest = onChannelClosedRequest;
        this.mStopAllServerConnectionsRequest = stopAllServerConnectionsEvent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void process(ConnectionService service) {
        OnChannelOpenedRequest onChannelOpenedRequest = this.mOnChannelOpenedRequest;
        if (onChannelOpenedRequest != null) {
            service.onChannelOpened(onChannelOpenedRequest.channel);
        }
        OnChannelClosedRequest onChannelClosedRequest = this.mOnChannelClosedRequest;
        if (onChannelClosedRequest != null) {
            service.onChannelClosed(onChannelClosedRequest.channel, this.mOnChannelClosedRequest.closeReason, this.mOnChannelClosedRequest.appErrCode);
        }
        OpenConnectionRequest openConnectionRequest = this.mOpenConnectionRequest;
        if (openConnectionRequest != null) {
            service.openConnection(openConnectionRequest.pendingResult, this.mOpenConnectionRequest.nodeId, this.mOpenConnectionRequest.path, this.mOpenConnectionRequest.offset);
        }
        StopAllServerConnectionsRequest stopAllServerConnectionsRequest = this.mStopAllServerConnectionsRequest;
        if (stopAllServerConnectionsRequest != null) {
            service.stopAllServerConnections(stopAllServerConnectionsRequest.pendingResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cancel(ChannelCloser channelCloser) {
        OpenConnectionRequest openConnectionRequest = this.mOpenConnectionRequest;
        if (openConnectionRequest != null) {
            openConnectionRequest.pendingResult.setResult(new OpenConnectionResultImpl(null, 13, 0, 0));
        }
        OnChannelOpenedRequest onChannelOpenedRequest = this.mOnChannelOpenedRequest;
        if (onChannelOpenedRequest != null) {
            channelCloser.add(onChannelOpenedRequest.channel);
        }
        StopAllServerConnectionsRequest stopAllServerConnectionsRequest = this.mStopAllServerConnectionsRequest;
        if (stopAllServerConnectionsRequest != null) {
            stopAllServerConnectionsRequest.pendingResult.setResult(13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class OpenConnectionRequest {
        final String nodeId;
        final long offset;
        final String path;
        final WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> pendingResult;

        OpenConnectionRequest(WearableDataCompatImpl.AbstractPendingResult<DataTransferApi.OpenConnectionResult> pendingResult, String nodeId, String path, long offset) {
            this.pendingResult = pendingResult;
            this.nodeId = nodeId;
            this.path = path;
            this.offset = offset;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class OnChannelOpenedRequest {
        final Channel channel;

        OnChannelOpenedRequest(Channel channel) {
            this.channel = channel;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class OnChannelClosedRequest {
        final int appErrCode;
        final Channel channel;
        final int closeReason;

        OnChannelClosedRequest(Channel channel, int closeReason, int appErrCode) {
            this.channel = channel;
            this.closeReason = closeReason;
            this.appErrCode = appErrCode;
        }
    }
}
