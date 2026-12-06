package com.google.android.music.download.cache;

import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadProgress;
import com.google.android.music.download.DownloadRequest;

/* loaded from: classes.dex */
public interface InternalCacheManager<RequestType extends DownloadRequest, ProgressType extends DownloadProgress> {
    FileLocation getExistingFileLocation(ContentIdentifier id, int ownerInt, int cacheType);

    boolean isInCache(RequestType request);
}
