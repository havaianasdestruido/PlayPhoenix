package com.google.android.music.wear.util;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.DataMapItem;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.Wearable;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class DefaultDataApiWrapper implements DataApiWrapper {
    private static final String TAG = DefaultDataApiWrapper.class.getSimpleName();
    private final GoogleApiClient mClient;

    public DefaultDataApiWrapper(GoogleApiClient client) {
        this.mClient = (GoogleApiClient) Preconditions.checkNotNull(client);
    }

    @Override // com.google.android.music.wear.util.DataApiWrapper
    public Map<Uri, DataMap> getAllDataItems(long timeout, TimeUnit unit) throws InterruptedException, TimeoutException, GmsApiException {
        DataItemBuffer await = Wearable.DataApi.getDataItems(this.mClient).await(timeout, unit);
        Status status = await.getStatus();
        if (status.isInterrupted()) {
            throw new InterruptedException();
        }
        if (status.getStatusCode() == 15) {
            throw new TimeoutException();
        }
        if (!status.isSuccess()) {
            throw new GmsApiException(status);
        }
        ImmutableMap.Builder builder = ImmutableMap.builder();
        Iterator<DataItem> it = await.iterator();
        while (it.hasNext()) {
            DataItem next = it.next();
            try {
                builder.put(next.getUri(), DataMapItem.fromDataItem(next.freeze()).getDataMap());
            } catch (IllegalArgumentException e) {
                Log.e(TAG, "Duplicate data items detected", e);
            }
        }
        await.close();
        return builder.build();
    }

    @Override // com.google.android.music.wear.util.DataApiWrapper
    public void putDataItems(List<PutDataRequest> requests) throws IOException {
        ThreadUtils.checkNotMainThread();
        ArrayList<PendingResult> newArrayList = Lists.newArrayList();
        for (PutDataRequest putDataRequest : requests) {
            newArrayList.add(Wearable.DataApi.putDataItem(this.mClient, putDataRequest));
        }
        for (PendingResult pendingResult : newArrayList) {
            Status status = ((DataApi.DataItemResult) pendingResult.await(5L, TimeUnit.SECONDS)).getStatus();
            if (!status.isSuccess()) {
                int statusCode = status.getStatusCode();
                String statusMessage = status.getStatusMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(statusMessage).length() + 38);
                sb.append("Failed to put data items: ");
                sb.append(statusCode);
                sb.append(" ");
                sb.append(statusMessage);
                throw new IOException(sb.toString());
            }
        }
    }

    @Override // com.google.android.music.wear.util.DataApiWrapper
    public void deleteDataItems(List<Uri> uris) throws IOException {
        ThreadUtils.checkNotMainThread();
        ArrayList<PendingResult> newArrayList = Lists.newArrayList();
        for (Uri uri : uris) {
            newArrayList.add(Wearable.DataApi.deleteDataItems(this.mClient, uri));
        }
        for (PendingResult pendingResult : newArrayList) {
            Status status = ((DataApi.DeleteDataItemsResult) pendingResult.await(5L, TimeUnit.SECONDS)).getStatus();
            if (!status.isSuccess()) {
                int statusCode = status.getStatusCode();
                String statusMessage = status.getStatusMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(statusMessage).length() + 41);
                sb.append("Failed to delete data items: ");
                sb.append(statusCode);
                sb.append(" ");
                sb.append(statusMessage);
                throw new IOException(sb.toString());
            }
        }
    }
}
