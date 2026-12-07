package com.google.android.music.cache;

import com.google.android.music.cloudclient.VersionedResponse;
import com.google.android.music.utils.Clock;
import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ProtoLiteVersionedCacheRepository<P, R extends MessageLite> {
    private final Clock mClock;
    private final DataSource<P, R> mDataSource;
    private final Object mGetLock = new Object();
    private final List<Listener<P, R>> mListenerList = Collections.synchronizedList(new ArrayList());
    private final VersionedCache mVersionedCache;

    /* loaded from: classes.dex */
    public interface DataSource<P, R> {
        boolean canReplaceExistingCachedResponse(R newResponse, R oldResponse);

        R getDefaultInstance();

        long getExpirationTimeInMilliseconds(R response);

        R load(P params, R cacheResponse) throws IOException;

        String makeCacheKey(P params);

        R merge(R newResponse, R oldResponse);
    }

    /* loaded from: classes.dex */
    public interface Listener<P, R> {
        void onCachedContentLoaded(P params, R response);

        void onError(P params);

        void onFreshContentLoaded(P params, R response);
    }

    public ProtoLiteVersionedCacheRepository(DataSource<P, R> dataSource, VersionedCache versionedCache, Clock clock) {
        this.mDataSource = dataSource;
        this.mVersionedCache = versionedCache;
        this.mClock = clock;
    }

    public VersionedResponse<R> get(P params, boolean allowStale) throws IOException {
        VersionedResponse<R> saveNewVersion;
        String makeCacheKey = this.mDataSource.makeCacheKey(params);
        VersionedResponse<R> byVersionWithReadPolicy = getByVersionWithReadPolicy(makeCacheKey, "latest", ReadPolicy.ALLOW_EXPIRED_READ_POLICY);
        if (byVersionWithReadPolicy != null && (!byVersionWithReadPolicy.isExpired() || allowStale)) {
            notifyCachedContentLoaded(params, byVersionWithReadPolicy);
            return byVersionWithReadPolicy;
        }
        synchronized (this.mGetLock) {
            VersionedResponse<R> byVersionWithReadPolicy2 = getByVersionWithReadPolicy(makeCacheKey, "latest", ReadPolicy.newBuilder().allowExpired(allowStale).build());
            if (byVersionWithReadPolicy2 != null) {
                notifyCachedContentLoaded(params, byVersionWithReadPolicy2);
                return byVersionWithReadPolicy2;
            }
            R response = byVersionWithReadPolicy == null ? null : byVersionWithReadPolicy.response();
            try {
                R load = this.mDataSource.load(params, response);
                if (response != null && this.mDataSource.canReplaceExistingCachedResponse(load, response)) {
                    saveNewVersion = extendExpirationForPreviousResponse(makeCacheKey, byVersionWithReadPolicy, load);
                } else {
                    saveNewVersion = saveNewVersion(makeCacheKey, load);
                }
                notifyFreshContentLoaded(params, saveNewVersion);
                return saveNewVersion;
            } catch (IOException e) {
                notifyError(params);
                throw new IOException("Attempt to load from data source was interrupted", e);
            }
        }
    }

    private void notifyFreshContentLoaded(P params, VersionedResponse<R> versionedResponse) {
        synchronized (this.mListenerList) {
            for (Listener<P, R> listener : this.mListenerList) {
                ((VersionedCacheRepository.Listener) listener).onFreshContentLoaded(params, versionedResponse);
            }
        }
    }

    private void notifyCachedContentLoaded(P params, VersionedResponse<R> versionedResponse) {
        synchronized (this.mListenerList) {
            for (Listener<P, R> listener : this.mListenerList) {
                ((VersionedCacheRepository.Listener) listener).onCachedContentLoaded(params, versionedResponse);
            }
        }
    }

    private void notifyError(P params) {
        synchronized (this.mListenerList) {
            for (Listener<P, R> listener : this.mListenerList) {
                listener.onError(params);
            }
        }
    }

    public VersionedResponse<R> getByVersion(P params, String version) {
        return getByVersionWithReadPolicy(this.mDataSource.makeCacheKey(params), version, ReadPolicy.ALLOW_EXPIRED_READ_POLICY);
    }

    private VersionedResponse<R> getByVersionWithReadPolicy(String cacheKey, String version, ReadPolicy readPolicy) {
        VersionedEntry protoLiteEntry = this.mVersionedCache.getProtoLiteEntry(cacheKey, version, this.mDataSource.getDefaultInstance(), readPolicy);
        if (protoLiteEntry == null) {
            return null;
        }
        return VersionedResponse.newFromVersionedEntry(protoLiteEntry, this.mClock.nowAsDate().getTime());
    }

    private VersionedResponse<R> extendExpirationForPreviousResponse(String cacheKey, VersionedResponse<R> cachedVersionedResponse, R result) {
        String version = cachedVersionedResponse.version();
        R merge = this.mDataSource.merge(result, cachedVersionedResponse.response());
        this.mVersionedCache.updateProtoLite(cacheKey, version, merge, this.mDataSource.getExpirationTimeInMilliseconds(merge));
        return VersionedResponse.create(merge, version, this.mClock.nowAsDate().getTime(), false);
    }

    private VersionedResponse<R> saveNewVersion(String cacheKey, R result) {
        return VersionedResponse.create(result, this.mVersionedCache.putProtoLite(cacheKey, result, this.mDataSource.getExpirationTimeInMilliseconds(result)), this.mClock.nowAsDate().getTime(), false);
    }
}
