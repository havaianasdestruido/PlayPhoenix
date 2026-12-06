package com.google.android.music.download.stream2;

import android.content.Context;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.TrackDownloadRequest;
import com.google.android.music.download.cache.TrackCacheManager;
import com.google.android.music.log.Log;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class StreamingClientState {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private final Context mContext;
    private StreamingContent mCurrentStreamingContent;
    private StreamingContent mNextStreamingContent;
    private final Object mRequestsLock = new Object();
    private final List<StreamingContent> mPrefetchStreamingContent = new ArrayList();

    public StreamingClientState(Context context) {
        this.mContext = context;
    }

    public boolean shouldFilterFromDeletion(String fullFilePath) {
        ArrayList<StreamingContent> arrayList = new ArrayList();
        synchronized (this.mRequestsLock) {
            if (LOGV) {
                Log.d("StreamingClientState", String.format("shouldFilterFromDeletion, fullFilePath = %s, current = %s, next = %s %s", fullFilePath, this.mCurrentStreamingContent, this.mNextStreamingContent, StreamingContent.contentListToString("prefetch", this.mPrefetchStreamingContent)));
            }
            if (this.mCurrentStreamingContent != null) {
                arrayList.add(this.mCurrentStreamingContent);
            }
            if (this.mNextStreamingContent != null) {
                arrayList.add(this.mNextStreamingContent);
            }
            arrayList.addAll(this.mPrefetchStreamingContent);
        }
        for (StreamingContent streamingContent : arrayList) {
            if (streamingContent.shouldFilter(fullFilePath)) {
                if (LOGV) {
                    String valueOf = String.valueOf(streamingContent);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 59);
                    sb.append("shouldFilterFromDeletion, matched with streaming content = ");
                    sb.append(valueOf);
                    Log.i("StreamingClientState", sb.toString());
                }
                return true;
            }
        }
        return false;
    }

    public Set<ContentIdentifier> getFilteredIdsFromDeletion() {
        synchronized (this.mRequestsLock) {
            if (LOGV) {
                Log.d("StreamingClientState", String.format("getFilteredIdsFromDeletion current=%s next=%s %s", this.mCurrentStreamingContent, this.mNextStreamingContent, StreamingContent.contentListToString("prefetch", this.mPrefetchStreamingContent)));
            }
            HashSet hashSet = new HashSet();
            if (this.mCurrentStreamingContent != null) {
                hashSet.add(this.mCurrentStreamingContent.getId());
            }
            if (this.mNextStreamingContent != null) {
                hashSet.add(this.mNextStreamingContent.getId());
            }
            for (StreamingContent streamingContent : this.mPrefetchStreamingContent) {
                hashSet.add(streamingContent.getId());
            }
            if (hashSet.size() == 0) {
                return null;
            }
            return hashSet;
        }
    }

    public StreamingContent findStreamByRequest(TrackDownloadRequest request) {
        synchronized (this.mRequestsLock) {
            if (this.mCurrentStreamingContent != null && this.mCurrentStreamingContent.hasRequest(request)) {
                if (LOGV) {
                    String valueOf = String.valueOf(this.mCurrentStreamingContent);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
                    sb.append("findStreamByRequest: found ");
                    sb.append(valueOf);
                    Log.d("StreamingClientState", sb.toString());
                }
                return this.mCurrentStreamingContent;
            } else if (this.mNextStreamingContent != null && this.mNextStreamingContent.hasRequest(request)) {
                if (LOGV) {
                    String valueOf2 = String.valueOf(this.mNextStreamingContent);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 27);
                    sb2.append("findStreamByRequest: found ");
                    sb2.append(valueOf2);
                    Log.d("StreamingClientState", sb2.toString());
                }
                return this.mNextStreamingContent;
            } else if (LOGV) {
                String valueOf3 = String.valueOf(request);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 45);
                sb3.append("findStreamByRequest: didn't find for request ");
                sb3.append(valueOf3);
                Log.d("StreamingClientState", sb3.toString());
                return null;
            } else {
                return null;
            }
        }
    }

    public StreamingContent findStreamBySecureId(long secureId) {
        synchronized (this.mRequestsLock) {
            if (this.mCurrentStreamingContent != null && this.mCurrentStreamingContent.getSecureId() == secureId) {
                if (LOGV) {
                    String valueOf = String.valueOf(this.mCurrentStreamingContent);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                    sb.append("findStreamById: found ");
                    sb.append(valueOf);
                    Log.d("StreamingClientState", sb.toString());
                }
                return this.mCurrentStreamingContent;
            } else if (this.mNextStreamingContent != null && this.mNextStreamingContent.getSecureId() == secureId) {
                if (LOGV) {
                    String valueOf2 = String.valueOf(this.mNextStreamingContent);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 22);
                    sb2.append("findStreamById: found ");
                    sb2.append(valueOf2);
                    Log.d("StreamingClientState", sb2.toString());
                }
                return this.mNextStreamingContent;
            } else if (LOGV) {
                Log.d("StreamingClientState", "findStreamById: didn't find streaming content");
                return null;
            } else {
                return null;
            }
        }
    }

    public void handleDownloadProgress(TrackDownloadProgress progress, TrackCacheManager cacheManager) {
        ArrayList<StreamingContent> arrayList = new ArrayList();
        synchronized (this.mRequestsLock) {
            if (this.mCurrentStreamingContent != null) {
                arrayList.add(this.mCurrentStreamingContent);
            }
            if (this.mNextStreamingContent != null) {
                arrayList.add(this.mNextStreamingContent);
            }
            arrayList.addAll(this.mPrefetchStreamingContent);
        }
        for (StreamingContent streamingContent : arrayList) {
            if (streamingContent.isMyProgress(progress)) {
                streamingContent.notifyDownloadProgress(progress, cacheManager);
            }
        }
    }

    public boolean isCurrentStreamingFullyBuffered() {
        StreamingContent streamingContent = this.mCurrentStreamingContent;
        return streamingContent != null && streamingContent.isCompleted();
    }

    public void currentStreamingPlayEnded(TrackCacheManager cacheManager) {
        StreamingContent streamingContent;
        if (LOGV) {
            Log.d("StreamingClientState", String.format("currentStreamingPlayEnded: current=%s next=%s", this.mCurrentStreamingContent, this.mNextStreamingContent));
        }
        synchronized (this.mRequestsLock) {
            if (this.mCurrentStreamingContent == null) {
                streamingContent = null;
            } else {
                streamingContent = this.mCurrentStreamingContent;
                this.mCurrentStreamingContent = null;
                Iterator<StreamingContent> it = this.mPrefetchStreamingContent.iterator();
                while (it.hasNext()) {
                    if (streamingContent.hasRequest(it.next().getDownloadRequest())) {
                        it.remove();
                    }
                }
            }
            this.mCurrentStreamingContent = this.mNextStreamingContent;
            this.mNextStreamingContent = null;
        }
        if (streamingContent != null) {
            streamingContent.clearFileIfNotSavable(cacheManager);
        }
    }

    public StreamingContent createCurrentStreamingContent(TrackDownloadRequest streamingRequest, TrackCacheManager cacheManager) {
        StreamingContent streamingContent;
        Context context = this.mContext;
        StreamingContent streamingContent2 = new StreamingContent(context, streamingRequest, Store.getInstance(context), Store.getInstance(this.mContext).getMusicFileDatabaseRepository());
        synchronized (this.mRequestsLock) {
            streamingContent = this.mCurrentStreamingContent;
            this.mCurrentStreamingContent = streamingContent2;
        }
        streamingContent2.setWaitingForContentAllowed(true);
        clearContent(streamingContent, cacheManager);
        return streamingContent2;
    }

    public StreamingContent enqueueNextStreamingContent(TrackDownloadRequest streamingRequest, TrackCacheManager cacheManager) {
        StreamingContent streamingContent;
        Context context = this.mContext;
        StreamingContent streamingContent2 = new StreamingContent(context, streamingRequest, Store.getInstance(context), Store.getInstance(this.mContext).getMusicFileDatabaseRepository());
        synchronized (this.mRequestsLock) {
            if (this.mNextStreamingContent == null) {
                streamingContent = null;
            } else {
                streamingContent = this.mCurrentStreamingContent;
                this.mCurrentStreamingContent = this.mNextStreamingContent;
            }
            this.mNextStreamingContent = streamingContent2;
            streamingContent2.setWaitingForContentAllowed(true);
        }
        clearContent(streamingContent, cacheManager);
        return streamingContent2;
    }

    public StreamingContent replaceNextStreamingContent(TrackDownloadRequest streamingRequest, TrackCacheManager cacheManager) {
        StreamingContent streamingContent = this.mNextStreamingContent;
        if (streamingContent != null && streamingRequest.equals(streamingContent.getDownloadRequest())) {
            return streamingContent;
        }
        Context context = this.mContext;
        StreamingContent streamingContent2 = new StreamingContent(context, streamingRequest, Store.getInstance(context), Store.getInstance(this.mContext).getMusicFileDatabaseRepository());
        StreamingContent streamingContent3 = null;
        synchronized (this.mRequestsLock) {
            if (this.mNextStreamingContent != null) {
                streamingContent3 = this.mNextStreamingContent;
            }
            this.mNextStreamingContent = streamingContent2;
        }
        streamingContent2.setWaitingForContentAllowed(true);
        clearContent(streamingContent3, cacheManager);
        return streamingContent2;
    }

    public List<StreamingContent> createPrefetchStreamingContents(List<DownloadRequest> prefetchList, TrackCacheManager cacheManager) {
        ArrayList arrayList = new ArrayList();
        for (DownloadRequest downloadRequest : prefetchList) {
            Preconditions.checkState(downloadRequest instanceof TrackDownloadRequest);
            Context context = this.mContext;
            arrayList.add(new StreamingContent(context, (TrackDownloadRequest) downloadRequest, Store.getInstance(context), Store.getInstance(this.mContext).getMusicFileDatabaseRepository()));
        }
        ArrayList arrayList2 = new ArrayList();
        synchronized (this.mRequestsLock) {
            arrayList2.addAll(this.mPrefetchStreamingContent);
            this.mPrefetchStreamingContent.clear();
            this.mPrefetchStreamingContent.addAll(arrayList);
        }
        clearContents(arrayList2, cacheManager);
        return arrayList;
    }

    private void clearContent(StreamingContent content, TrackCacheManager cacheManager) {
        if (content == null) {
            return;
        }
        if (LOGV) {
            String valueOf = String.valueOf(content.getId());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
            sb.append("clearContent: ");
            sb.append(valueOf);
            Log.d("StreamingClientState", sb.toString());
        }
        content.setWaitingForContentAllowed(false);
        content.clearFileIfNotSavable(cacheManager);
    }

    private void clearContents(List<StreamingContent> contents, TrackCacheManager cacheManager) {
        for (StreamingContent streamingContent : contents) {
            if (LOGV) {
                String valueOf = String.valueOf(streamingContent.getId());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                sb.append("clearContents: ");
                sb.append(valueOf);
                Log.d("StreamingClientState", sb.toString());
            }
            streamingContent.clearFileIfNotSavable(cacheManager);
        }
    }

    public String toString() {
        return "Current: " + this.mCurrentStreamingContent + "Next: " + this.mNextStreamingContent;
    }
}
