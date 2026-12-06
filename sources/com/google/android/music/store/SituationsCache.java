package com.google.android.music.store;

import android.content.Context;
import android.database.ContentObserver;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.GetSituationTreeResponse;
import com.google.android.music.cloudclient.GetSituationsResponse;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.SituationJson;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.SituationContract;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class SituationsCache {
    private static final long EMPTY_RESULT_MAX_TTL_MS = TimeUnit.MINUTES.toMillis(1);
    private final Clock mClock;
    private final ContentCache mContentCache;
    private final Context mContext;
    private GetSituationsResponse mLastResponse;
    private long mLastResponseTime;
    private final MusicCloud mMusicCloud;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final Map<String, SituationMapValue> mSituationMap = Collections.synchronizedMap(Maps.newHashMap());

    public SituationsCache(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, MusicCloud musicCloud, Clock clock, ContentCache contentCache) {
        this.mContext = context;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mMusicCloud = musicCloud;
        this.mClock = clock;
        this.mContentCache = contentCache;
    }

    private boolean shouldUpdate(long now, boolean isAutoUpdate) {
        return shouldUpdate(this.mLastResponseTime, now, this.mLastResponse, isAutoUpdate);
    }

    private boolean shouldUpdate(long then, long now, Object lastResponseObject, boolean isAutoUpdate) {
        if (this.mNetworkConnectivityMonitor.isConnected()) {
            long j = now - then;
            if (j >= ConfigUtils.getSituationsResponseTTLMinutes() * 60 * 1000 || (!isAutoUpdate && lastResponseObject == null && j >= EMPTY_RESULT_MAX_TTL_MS)) {
                return true;
            }
        }
        return false;
    }

    public synchronized GetSituationsResponse getSituationsResponse(boolean isAutoUpdate) {
        if (shouldShowConciergeListenNow()) {
            long elapsedRealtimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds();
            if (shouldUpdate(elapsedRealtimeInMilliseconds, isAutoUpdate)) {
                GetSituationsResponse getSituationsResponse = this.mLastResponse;
                GetSituationsResponse situationsTree = getSituationsTree();
                if (situationsTree != null) {
                    this.mLastResponse = situationsTree;
                    this.mLastResponseTime = elapsedRealtimeInMilliseconds;
                    GetSituationsResponse.DistilledContextWrapper distilledContextWrapper = situationsTree.mDistilledContextWrapper;
                    if (distilledContextWrapper != null && !TextUtils.isEmpty(distilledContextWrapper.mDistilledContextToken)) {
                        this.mContentCache.setDistilledContextToken(distilledContextWrapper.mDistilledContextToken);
                    }
                }
                if (this.mLastResponse != getSituationsResponse) {
                    discardOldCachedSituations(getSituationsResponse);
                    unpackSituationsResponse(this.mLastResponse, elapsedRealtimeInMilliseconds);
                    this.mContext.getContentResolver().notifyChange(SituationContract.CONTENT_URI, (ContentObserver) null, false);
                }
            }
            return this.mLastResponse;
        }
        return null;
    }

    public synchronized GetSituationsResponse getDrivingSituationsResponse() {
        if (!shouldShowConciergeListenNow()) {
            return null;
        }
        return getDrivingSituationsTree();
    }

    public synchronized GetSituationsResponse getFitnessSituationsResponse() {
        if (!shouldShowConciergeListenNow()) {
            return null;
        }
        return getFitnessSituationsTree();
    }

    public synchronized SituationJson getSituationById(String situationId) {
        long elapsedRealtimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds();
        if (this.mSituationMap.containsKey(situationId)) {
            SituationMapValue situationMapValue = this.mSituationMap.get(situationId);
            if (!shouldUpdate(situationMapValue.modificationTime, elapsedRealtimeInMilliseconds, situationMapValue.situationJson, false)) {
                return situationMapValue.situationJson;
            }
        }
        GetSituationTreeResponse situationById = getSituationById(this.mContext, situationId);
        if (situationById != null && situationById.mSituation != null) {
            addSituationMapEntry(situationById.mSituation, elapsedRealtimeInMilliseconds);
            return situationById.mSituation;
        }
        return null;
    }

    private GetSituationsResponse getSituationsTree() {
        try {
            return this.mMusicCloud.getSituations();
        } catch (IOException e) {
            Log.w("SituationsCache", e.getMessage(), e);
            return null;
        } catch (InterruptedException e2) {
            Log.w("SituationsCache", e2.getMessage(), e2);
            return null;
        }
    }

    private GetSituationsResponse getDrivingSituationsTree() {
        try {
            return this.mMusicCloud.getDrivingSituations();
        } catch (IOException e) {
            Log.w("SituationsCache", e.getMessage(), e);
            return null;
        } catch (InterruptedException e2) {
            Log.w("SituationsCache", e2.getMessage(), e2);
            return null;
        }
    }

    private GetSituationsResponse getFitnessSituationsTree() {
        try {
            return this.mMusicCloud.getFitnessSituations();
        } catch (IOException e) {
            Log.w("SituationsCache", e.getMessage(), e);
            return null;
        } catch (InterruptedException e2) {
            Log.w("SituationsCache", e2.getMessage(), e2);
            return null;
        }
    }

    private GetSituationTreeResponse getSituationById(Context context, String situationId) {
        try {
            GetSituationTreeResponse situationById = this.mMusicCloud.getSituationById(situationId);
            if (situationById != null && situationById.mSituation == null) {
                String getSituationTreeResponse = situationById.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(situationId).length() + 29 + String.valueOf(getSituationTreeResponse).length());
                sb.append("Got empty response for ");
                sb.append(situationId);
                sb.append(", r = ");
                sb.append(getSituationTreeResponse);
                Log.e("SituationsCache", sb.toString());
            }
            return situationById;
        } catch (IOException e) {
            Log.w("SituationsCache", e.getMessage(), e);
            return null;
        } catch (InterruptedException e2) {
            Log.w("SituationsCache", e2.getMessage(), e2);
            return null;
        }
    }

    private void addSituationMapEntry(SituationJson situation, long mtime) {
        Preconditions.checkNotNull(situation, "situation must not be null");
        Preconditions.checkArgument(!TextUtils.isEmpty(situation.mId), "situation requires a valid ID");
        this.mSituationMap.put(situation.mId, new SituationMapValue(mtime, situation));
    }

    private void unpackSituationsResponse(GetSituationsResponse situations, long mtime) {
        if (situations == null || situations.mSituations == null) {
            return;
        }
        for (SituationJson situationJson : situations.mSituations) {
            addSituationMapEntry(situationJson, mtime);
            for (SituationJson situationJson2 : situationJson.mSituations) {
                addSituationMapEntry(situationJson2, mtime);
            }
        }
    }

    private void discardOldCachedSituations(GetSituationsResponse situations) {
        if (situations == null || situations.mSituations == null) {
            return;
        }
        LinkedHashSet<String> newLinkedHashSet = Sets.newLinkedHashSet();
        for (SituationJson situationJson : situations.mSituations) {
            findSituationIdsToRemove(newLinkedHashSet, situationJson);
        }
        for (String str : newLinkedHashSet) {
            this.mSituationMap.remove(str);
        }
    }

    private void findSituationIdsToRemove(Set<String> idsToRemove, SituationJson situation) {
        if (situation == null || TextUtils.isEmpty(situation.mId)) {
            return;
        }
        if (this.mSituationMap.containsKey(situation.mId)) {
            idsToRemove.add(situation.mId);
        }
        if (situation.mSituations == null || situation.mSituations.isEmpty()) {
            return;
        }
        for (SituationJson situationJson : situation.mSituations) {
            findSituationIdsToRemove(idsToRemove, situationJson);
        }
    }

    public synchronized void clear() {
        this.mLastResponse = null;
        this.mLastResponseTime = 0L;
        this.mSituationMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SituationMapValue {
        final long modificationTime;
        final SituationJson situationJson;

        private SituationMapValue(long modificationTime, SituationJson situationJson) {
            this.modificationTime = modificationTime;
            this.situationJson = situationJson;
        }
    }

    private boolean shouldShowConciergeListenNow() {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(this.mContext, obj).shouldShowConciergeListenNow();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }
}
