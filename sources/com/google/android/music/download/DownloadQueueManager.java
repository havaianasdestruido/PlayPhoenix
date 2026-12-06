package com.google.android.music.download;

import com.google.android.music.download.DownloadRequest;
import java.util.List;

/* loaded from: classes.dex */
public interface DownloadQueueManager<RequestType extends DownloadRequest> {
    void cancelAndPurge(int ownerOrdinal, int purgePolicy);

    void download(List<DownloadRequest> requests, IDownloadProgressListener progressListener, int purgePolicy);

    void removeRequest(RequestType request);
}
