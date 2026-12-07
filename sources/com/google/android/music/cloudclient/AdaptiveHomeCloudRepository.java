package com.google.android.music.cloudclient;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import com.google.android.music.cache.ReadPolicy;
import com.google.android.music.cache.VersionedCache;
import com.google.android.music.cache.VersionedEntry;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.GetHomeResponses;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class AdaptiveHomeCloudRepository {
    private final Clock mClock;
    private final Object mGetHomeLock = new Object();
    private final List<Listener> mListenerList = Collections.synchronizedList(new ArrayList());
    private final MusicCloud mMusicCloud;
    private final VersionedCache mVersionedCache;
    private static final long CACHE_DEFAULT_TTL_MILLIS = TimeUnit.HOURS.toMillis(1);
    private static final ReadPolicy ALLOW_EXPIRED_READ_POLICY = ReadPolicy.newBuilder().allowExpired(true).build();

    /* loaded from: classes.dex */
    public interface Listener {
        void onCachedContentLoaded(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> getHomeResponse);

        void onError(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType);

        void onFreshContentLoaded(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> getHomeResponse, boolean contentUpdated);
    }

    public AdaptiveHomeCloudRepository(VersionedCache versionedCache, MusicCloud musicCloud, Clock clock) {
        this.mVersionedCache = versionedCache;
        this.mMusicCloud = musicCloud;
        this.mClock = clock;
    }

    public void addListener(Listener listener) {
        synchronized (this.mListenerList) {
            if (this.mListenerList.contains(listener)) {
                throw new IllegalStateException("Attempt to add a listener that was already added.");
            }
            this.mListenerList.add(listener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005c A[Catch: all -> 0x0076, TryCatch #0 {, blocks: (B:14:0x002d, B:16:0x0041, B:17:0x0044, B:19:0x0046, B:20:0x004e, B:27:0x005c, B:29:0x0065, B:28:0x0061, B:33:0x006b, B:34:0x0075), top: B:38:0x002d, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[Catch: all -> 0x0076, TryCatch #0 {, blocks: (B:14:0x002d, B:16:0x0041, B:17:0x0044, B:19:0x0046, B:20:0x004e, B:27:0x005c, B:29:0x0065, B:28:0x0061, B:33:0x006b, B:34:0x0075), top: B:38:0x002d, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.music.cloudclient.VersionedResponse<com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto.GetHomeResponse> getHome(com.google.internal.play.music.context.v1.ClientContextV1Proto.ClientType r6, boolean r7, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType r8) throws java.io.IOException {
        /*
            r5 = this;
            java.lang.String r0 = "home"
            java.lang.String r0 = r5.getCacheKey(r0, r6)
            com.google.android.music.cache.ReadPolicy r1 = com.google.android.music.cloudclient.AdaptiveHomeCloudRepository.ALLOW_EXPIRED_READ_POLICY
            java.lang.String r2 = "latest"
            com.google.android.music.cloudclient.VersionedResponse r1 = r5.getHomeByVersionWithReadPolicy(r6, r2, r1)
            if (r1 == 0) goto L1c
            boolean r2 = r1.isExpired()
            if (r2 == 0) goto L18
            if (r7 == 0) goto L1c
        L18:
            r5.notifyCachedContentLoaded(r6, r8, r1)
            return r1
        L1c:
            r2 = 0
            if (r1 == 0) goto L2a
        L20:
            java.lang.Object r2 = r1.response()
            com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto$GetHomeResponse r2 = (com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto.GetHomeResponse) r2
            java.lang.String r2 = r2.getDistilledContextToken()
        L2a:
            java.lang.Object r3 = r5.mGetHomeLock
            monitor-enter(r3)
            com.google.android.music.cache.ReadPolicy$Builder r4 = com.google.android.music.cache.ReadPolicy.newBuilder()     // Catch: java.lang.Throwable -> L76
            com.google.android.music.cache.ReadPolicy$Builder r7 = r4.allowExpired(r7)     // Catch: java.lang.Throwable -> L76
            com.google.android.music.cache.ReadPolicy r7 = r7.build()     // Catch: java.lang.Throwable -> L76
            java.lang.String r4 = "latest"
            com.google.android.music.cloudclient.VersionedResponse r7 = r5.getHomeByVersionWithReadPolicy(r6, r4, r7)     // Catch: java.lang.Throwable -> L76
            if (r7 == 0) goto L46
            r5.notifyCachedContentLoaded(r6, r8, r7)     // Catch: java.lang.Throwable -> L76
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L76
            return r7
        L46:
            com.google.android.music.cloudclient.MusicCloud r7 = r5.mMusicCloud     // Catch: java.lang.InterruptedException -> L6a java.lang.Throwable -> L76
            com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto$GetHomeResponse r7 = r7.getAdaptiveHome(r6, r2)     // Catch: java.lang.InterruptedException -> L6a java.lang.Throwable -> L76
            boolean r2 = com.google.android.music.utils.GetHomeResponses.previousResponseIsUpToDate(r7)     // Catch: java.lang.Throwable -> L76
            if (r2 == 0) goto L59
            if (r1 != 0) goto L57
            goto L59
        L57:
            r2 = 0
            goto L5a
        L59:
            r2 = 1
        L5a:
            if (r2 == 0) goto L61
            com.google.android.music.cloudclient.VersionedResponse r7 = r5.saveNewVersion(r0, r7)     // Catch: java.lang.Throwable -> L76
            goto L65
        L61:
            com.google.android.music.cloudclient.VersionedResponse r7 = r5.extendExpirationForPreviousResponse(r0, r1)     // Catch: java.lang.Throwable -> L76
        L65:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L76
            r5.notifyFreshContentLoaded(r6, r8, r7, r2)
            return r7
        L6a:
            r7 = move-exception
            r5.notifyError(r6, r8)     // Catch: java.lang.Throwable -> L76
            java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L76
            java.lang.String r8 = "Attempt to getHome was interrupted"
            r6.<init>(r8, r7)     // Catch: java.lang.Throwable -> L76
            throw r6     // Catch: java.lang.Throwable -> L76
        L76:
            r6 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L76
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.cloudclient.AdaptiveHomeCloudRepository.getHome(com.google.internal.play.music.context.v1.ClientContextV1Proto$ClientType, boolean, com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$PlaylogMusicClientExtension$InnerjamRequestTriggerInfo$TriggerType):com.google.android.music.cloudclient.VersionedResponse");
    }

    private void notifyFreshContentLoaded(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> versionedResponse, boolean contentUpdated) {
        synchronized (this.mListenerList) {
            for (Listener listener : this.mListenerList) {
                listener.onFreshContentLoaded(clientType, triggerType, versionedResponse, contentUpdated);
            }
        }
    }

    private void notifyError(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType) {
        synchronized (this.mListenerList) {
            for (Listener listener : this.mListenerList) {
                listener.onError(clientType, triggerType);
            }
        }
    }

    private void notifyCachedContentLoaded(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> versionedResponse) {
        synchronized (this.mListenerList) {
            for (Listener listener : this.mListenerList) {
                listener.onCachedContentLoaded(clientType, triggerType, versionedResponse);
            }
        }
    }

    public VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> getHomeByVersion(ClientContextV1Proto.ClientType clientType, String version) {
        return getHomeByVersionWithReadPolicy(clientType, version, ALLOW_EXPIRED_READ_POLICY);
    }

    private VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> getHomeByVersionWithReadPolicy(ClientContextV1Proto.ClientType clientType, String version, ReadPolicy readPolicy) {
        VersionedEntry protoLiteEntry = this.mVersionedCache.getProtoLiteEntry(getCacheKey("home", clientType), version, InnerJamApiV1Proto.GetHomeResponse.getDefaultInstance(), readPolicy);
        if (protoLiteEntry == null) {
            return null;
        }
        return VersionedResponse.newFromVersionedEntry(protoLiteEntry, this.mClock.nowAsDate().getTime());
    }

    public void invalidateHome(ClientContextV1Proto.ClientType clientType) {
        this.mVersionedCache.setExpirationForVersion(getCacheKey("home", clientType), "latest", 0L);
    }

    private VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> extendExpirationForPreviousResponse(String cacheKey, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> cachedVersionedResponse) {
        InnerJamApiV1Proto.GetHomeResponse response = cachedVersionedResponse.response();
        String version = cachedVersionedResponse.version();
        this.mVersionedCache.setExpirationForVersion(cacheKey, version, GetHomeResponses.getExpirationMillisec(response, CACHE_DEFAULT_TTL_MILLIS));
        return VersionedResponse.create(response, version, this.mClock.nowAsDate().getTime(), false);
    }

    private VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> saveNewVersion(String cacheKey, InnerJamApiV1Proto.GetHomeResponse response) {
        return VersionedResponse.create(response, this.mVersionedCache.putProtoLite(cacheKey, response, GetHomeResponses.getExpirationMillisec(response, CACHE_DEFAULT_TTL_MILLIS)), this.mClock.nowAsDate().getTime(), false);
    }

    private String getCacheKey(String cacheEntry, ClientContextV1Proto.ClientType clientType) {
        return String.format("%s-%s", cacheEntry, Integer.valueOf(clientType.getNumber()));
    }
}
