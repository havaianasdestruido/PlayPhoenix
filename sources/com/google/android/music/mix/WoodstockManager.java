package com.google.android.music.mix;

import android.accounts.Account;
import android.content.Context;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import com.google.android.music.cloudclient.ActivityEventJson;
import com.google.android.music.cloudclient.ActivityEventResultJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.RecordRealTimeUserActivityResponseJson;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ActivityEventsUtils;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public class WoodstockManager {
    private final MusicCloud mCloudClient;
    private final Context mContext;
    private volatile FeedCallback mFeedCallback;
    private boolean mIsIFL;
    private final MusicPreferences mMusicPreferences;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private volatile NotificationCallback mNotificationCallback;
    private int mNumberOfPrefetchesAllowed;
    private int mNumberOfSkipsAllowed;
    private String mRemoteRadioId;
    private long mSecondsAheadAllowedForNonPrefetch;
    private String mSessionToken;
    private long mSkipEnforcementPeriod;
    public static String TAG = "WoodstockManager";
    private static boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.WOODSTOCK);
    private List<Long> mSkipHistory = new ArrayList();
    private boolean mSkipLimitReached = false;
    private Set<String> mSoundAdsIds = new HashSet();
    private ArrayMap<String, Long> mSkipMap = new ArrayMap<>();
    private final ReentrantLock mWoodstockLock = new ReentrantLock();
    private Map<String, Long> mProfilerStartTimes = new HashMap();

    /* loaded from: classes2.dex */
    public interface FeedCallback {
        void requestNewFeed(boolean moveToNext, boolean isExpired);
    }

    /* loaded from: classes2.dex */
    public interface NotificationCallback {
        void notifySkipLimitReached();

        void notifySkipsAvailable();
    }

    /* loaded from: classes2.dex */
    public static class WoodstockManagerState {
        public final boolean isIFL;
        public final int numberOfPrefetchesAllowed;
        public final int numberOfSkipsAllowed;
        public final String remoteRadioId;
        public final long secondsAheadAllowedForNonPrefetch;
        public final String sessionToken;
        public final long skipEnforcementPeriod;
        public final ImmutableList<String> skipHistory;
        public final ImmutableSet<String> soundAds;

        public WoodstockManagerState(String remoteRadioId, boolean isIFL, String sessionToken, List<Long> skipHistory, int numberOfSkipsAllowed, long skipEnforcementPeriod, int numberOfPrefetchesAllowed, long secondsAheadAllowedForNonPrefetch, Set<String> soundAds) {
            this.remoteRadioId = remoteRadioId;
            this.isIFL = isIFL;
            this.sessionToken = sessionToken;
            ImmutableList.Builder builder = ImmutableList.builder();
            for (Long l : skipHistory) {
                builder.add((ImmutableList.Builder) l.toString());
            }
            this.skipHistory = builder.build();
            this.numberOfSkipsAllowed = numberOfSkipsAllowed;
            this.skipEnforcementPeriod = skipEnforcementPeriod;
            this.numberOfPrefetchesAllowed = numberOfPrefetchesAllowed;
            this.secondsAheadAllowedForNonPrefetch = secondsAheadAllowedForNonPrefetch;
            ImmutableSet.Builder builder2 = ImmutableSet.builder();
            for (String str : soundAds) {
                builder2.add((ImmutableSet.Builder) str);
            }
            this.soundAds = builder2.build();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("WoodstockManagerState:[");
            sb.append("sessionToken=");
            sb.append(this.sessionToken);
            sb.append(", ");
            sb.append("skipHistory=[");
            int i = 0;
            while (i < this.skipHistory.size()) {
                sb.append(this.skipHistory.get(i));
                i++;
                if (i < this.skipHistory.size()) {
                    sb.append(", ");
                }
            }
            sb.append("], ");
            sb.append("numberOfSkipsAllowed=");
            sb.append(this.numberOfSkipsAllowed);
            sb.append(", ");
            sb.append("skipEnforcementPeriod=");
            sb.append(this.skipEnforcementPeriod);
            sb.append(", ");
            sb.append("numberOfPrefetchesAllowed=");
            sb.append(this.numberOfPrefetchesAllowed);
            sb.append(", ");
            sb.append("secondsAheadAllowedForNonPrefetch=");
            sb.append(this.secondsAheadAllowedForNonPrefetch);
            sb.append(", ");
            sb.append("soundAds=[");
            UnmodifiableIterator<String> it = this.soundAds.iterator();
            while (it.hasNext()) {
                sb.append((Object) it.next());
                if (it.hasNext()) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            sb.append("]");
            return sb.toString();
        }
    }

    public WoodstockManager(Context context, MusicCloud musicCloud, NetworkConnectivityMonitor networkConnectivityMonitor, MusicPreferences musicPreferences) {
        if (LOGV) {
            Log.d(TAG, "WoodstockManager");
        }
        this.mContext = context;
        this.mCloudClient = musicCloud;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mMusicPreferences = musicPreferences;
    }

    public void acquireLock(String actionTag) {
        if (DebugUtils.isLoggable(DebugUtils.MusicTag.PROFILER)) {
            this.mProfilerStartTimes.put(actionTag, Long.valueOf(System.currentTimeMillis()));
        }
        if (LOGV) {
            String str = TAG;
            String valueOf = String.valueOf(actionTag);
            Log.d(str, valueOf.length() != 0 ? "acquireLock: ".concat(valueOf) : new String("acquireLock: "));
        }
        this.mWoodstockLock.lock();
        if (LOGV) {
            String str2 = TAG;
            String valueOf2 = String.valueOf(actionTag);
            Log.d(str2, valueOf2.length() != 0 ? "acquireLock: acquired ".concat(valueOf2) : new String("acquireLock: acquired "));
        }
    }

    public void releaseLock(String actionTag) {
        Long remove;
        if (DebugUtils.isLoggable(DebugUtils.MusicTag.PROFILER) && (remove = this.mProfilerStartTimes.remove(actionTag)) != null) {
            Log.d(DebugUtils.MusicTag.PROFILER.toString(), String.format("wsmn: duration=%04dms tag=%s", Long.valueOf(System.currentTimeMillis() - remove.longValue()), actionTag));
        }
        if (LOGV) {
            String str = TAG;
            String valueOf = String.valueOf(actionTag);
            Log.d(str, valueOf.length() != 0 ? "releaseLock: ".concat(valueOf) : new String("releaseLock: "));
        }
        this.mWoodstockLock.unlock();
        if (LOGV) {
            String str2 = TAG;
            String valueOf2 = String.valueOf(actionTag);
            Log.d(str2, valueOf2.length() != 0 ? "releaseLock: unlocked ".concat(valueOf2) : new String("releaseLock: unlocked "));
        }
    }

    public void setSessionToken(String sessionToken) {
        if (LOGV) {
            String str = TAG;
            String valueOf = String.valueOf(sessionToken);
            Log.d(str, valueOf.length() != 0 ? "setSessionToken: sessionToken=".concat(valueOf) : new String("setSessionToken: sessionToken="));
        }
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "setSessionToken: not locked");
        Preconditions.checkArgument(!TextUtils.isEmpty(sessionToken), "setSessionToken: empty token provided");
        this.mSessionToken = sessionToken;
    }

    public String getSessionToken() {
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "getSessionToken: not locked");
        String str = this.mSessionToken;
        if (LOGV) {
            String str2 = TAG;
            String valueOf = String.valueOf(str);
            Log.d(str2, valueOf.length() != 0 ? "getSessionToken: sessionToken=".concat(valueOf) : new String("getSessionToken: sessionToken="));
        }
        return str;
    }

    public void clear() {
        if (LOGV) {
            Log.d(TAG, "clear");
        }
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "clear: not locked");
        this.mRemoteRadioId = null;
        this.mIsIFL = false;
        clearInternal();
    }

    public void refresh(boolean moveToNext, boolean isExpired, String actionTag) {
        if (LOGV) {
            Log.d(TAG, String.format("refresh: moveToNext=%s \"%s\"", Boolean.valueOf(moveToNext), actionTag));
        }
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "refresh: not locked");
        clearAndRefreshInternal(moveToNext, isExpired);
    }

    public void flushSkipEvents(Account account) {
        if (LOGV) {
            Log.d(TAG, "flushSkipEvents");
        }
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "flushSkipEvents: not locked");
        Store store = Store.getInstance(this.mContext);
        if (!this.mIsIFL && TextUtils.isEmpty(this.mRemoteRadioId)) {
            Log.e(TAG, "flushSkipEvents: Missing remote radio id");
            return;
        }
        DatabaseWrapper beginRead = store.beginRead();
        RecordRealTimeUserActivityResponseJson recordRealTimeUserActivityResponseJson = null;
        try {
            List<ActivityEventJson> activitySkipEvents = ActivityEventsUtils.getActivitySkipEvents(beginRead, Store.computeAccountHash(account), this.mRemoteRadioId, this.mIsIFL);
            if (activitySkipEvents != null) {
                if (!activitySkipEvents.isEmpty()) {
                    store.endRead(beginRead);
                    if (LOGV) {
                        for (ActivityEventJson activityEventJson : activitySkipEvents) {
                            String str = TAG;
                            String valueOf = String.valueOf(activityEventJson);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                            sb.append("flushEvents: event: ");
                            sb.append(valueOf);
                            Log.d(str, sb.toString());
                        }
                    }
                    String str2 = this.mSessionToken;
                    if (TextUtils.isEmpty(str2)) {
                        Log.w(TAG, "Empty session token");
                        return;
                    }
                    try {
                        recordRealTimeUserActivityResponseJson = this.mCloudClient.recordRealTimeEvents(activitySkipEvents, str2);
                    } catch (IOException | InterruptedException e) {
                        Log.e(TAG, "Failed to report skips", e);
                    }
                    if (recordRealTimeUserActivityResponseJson == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (recordRealTimeUserActivityResponseJson.mEventResults != null) {
                        for (ActivityEventResultJson activityEventResultJson : recordRealTimeUserActivityResponseJson.mEventResults) {
                            if (ActivityEventResultJson.OK.equals(activityEventResultJson.mCode) || ActivityEventResultJson.INVALID.equals(activityEventResultJson.mCode)) {
                                arrayList.add(activityEventResultJson.mEventId);
                            }
                        }
                    }
                    DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
                    try {
                        store.endWriteTxn(beginWriteTxn, ActivityEventsUtils.removeActivityEvents(beginWriteTxn, arrayList));
                        if (recordRealTimeUserActivityResponseJson.mEnforcementResult == null || recordRealTimeUserActivityResponseJson.mEnforcementResult.mSessionInvalidated) {
                            Log.d(TAG, "Session token invalidated");
                            clearAndRefreshInternal(false, false);
                            return;
                        }
                        String str3 = recordRealTimeUserActivityResponseJson.mSessionToken;
                        this.mSessionToken = str3;
                        if (LOGV) {
                            String str4 = TAG;
                            String valueOf2 = String.valueOf(str3);
                            Log.d(str4, valueOf2.length() != 0 ? "flushSkipEvents: sessionToken=".concat(valueOf2) : new String("flushSkipEvents: sessionToken="));
                        }
                    } catch (Throwable th) {
                        store.endWriteTxn(beginWriteTxn, false);
                        throw th;
                    }
                }
            }
        } finally {
            store.endRead(beginRead);
        }
    }

    public int getNumberOfPrefetchesAllowed() {
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "getNumberOfPrefetchesAllowed: not locked");
        return this.mNumberOfPrefetchesAllowed;
    }

    public void update(String remoteRadioId, boolean isIFL, String sessionToken, List<Long> skipHistory, int numberOfSkipsAllowed, long skipEnforcementPeriod, int numberOfPrefetchesAllowed, long secondsAheadAllowedForNonPrefetch) {
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "update: not locked");
        if (LOGV) {
            Log.d(TAG, String.format("update: sessionToken=%s remoteRadioId=%s numberOfPrefetchesAllowed=%s", sessionToken, remoteRadioId, Integer.valueOf(numberOfPrefetchesAllowed)));
        }
        this.mRemoteRadioId = remoteRadioId;
        this.mIsIFL = isIFL;
        this.mSessionToken = sessionToken;
        this.mSkipHistory = skipHistory;
        this.mSkipMap.clear();
        this.mNumberOfSkipsAllowed = numberOfSkipsAllowed;
        this.mSkipEnforcementPeriod = skipEnforcementPeriod;
        this.mNumberOfPrefetchesAllowed = numberOfPrefetchesAllowed;
        this.mSecondsAheadAllowedForNonPrefetch = secondsAheadAllowedForNonPrefetch;
        pruneOldSkips();
        if (this.mSkipHistory.size() < this.mNumberOfSkipsAllowed) {
            notifySkipsAvailable();
        } else {
            notifySkipLimitReached();
        }
    }

    public int attemptSkip(PlayQueueItem item) {
        return attemptSkip(item.getSourceId(), item.getwEntryId(), item.getId().getId(), item.getContainerDescriptor(), item.isTrackPrefetched());
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe A[Catch: IOException | InterruptedException -> 0x012d, IOException -> 0x012f, TryCatch #2 {IOException | InterruptedException -> 0x012d, blocks: (B:34:0x00ad, B:36:0x00c4, B:38:0x00cc, B:40:0x00d4, B:42:0x00e6, B:45:0x00eb, B:51:0x00f6, B:53:0x00fe, B:55:0x010c, B:57:0x0116, B:56:0x0111, B:58:0x0119, B:62:0x0124, B:63:0x0128), top: B:70:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124 A[Catch: IOException | InterruptedException -> 0x012d, IOException -> 0x012f, TryCatch #2 {IOException | InterruptedException -> 0x012d, blocks: (B:34:0x00ad, B:36:0x00c4, B:38:0x00cc, B:40:0x00d4, B:42:0x00e6, B:45:0x00eb, B:51:0x00f6, B:53:0x00fe, B:55:0x010c, B:57:0x0116, B:56:0x0111, B:58:0x0119, B:62:0x0124, B:63:0x0128), top: B:70:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128 A[Catch: IOException | InterruptedException -> 0x012d, IOException -> 0x012f, TRY_LEAVE, TryCatch #2 {IOException | InterruptedException -> 0x012d, blocks: (B:34:0x00ad, B:36:0x00c4, B:38:0x00cc, B:40:0x00d4, B:42:0x00e6, B:45:0x00eb, B:51:0x00f6, B:53:0x00fe, B:55:0x010c, B:57:0x0116, B:56:0x0111, B:58:0x0119, B:62:0x0124, B:63:0x0128), top: B:70:0x00ad }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int attemptSkip(java.lang.String r18, java.lang.String r19, long r20, com.google.android.music.store.ContainerDescriptor r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.mix.WoodstockManager.attemptSkip(java.lang.String, java.lang.String, long, com.google.android.music.store.ContainerDescriptor, boolean):int");
    }

    private void pruneOldSkips() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Long l : this.mSkipHistory) {
            if (currentTimeMillis - l.longValue() > this.mSkipEnforcementPeriod) {
                arrayList.add(l);
            }
        }
        if (arrayList.size() > 0) {
            this.mSkipHistory.removeAll(arrayList);
        }
        int size = this.mSkipMap.size();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < size; i++) {
            if (currentTimeMillis - this.mSkipMap.valueAt(i).longValue() > this.mSkipEnforcementPeriod) {
                arrayList2.add(this.mSkipMap.keyAt(i));
            }
        }
        if (!arrayList2.isEmpty()) {
            this.mSkipMap.removeAll(arrayList2);
        }
    }

    private void storeSkipEvent(String remoteId) {
        long currentTimeMillis = System.currentTimeMillis();
        this.mSkipHistory.add(Long.valueOf(currentTimeMillis));
        this.mSkipMap.put(remoteId, Long.valueOf(currentTimeMillis));
        notifyIfSkipStateChanged();
    }

    public boolean hasBeenSkipped(String remoteId) {
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "hasBeenSkipped: not locked");
        boolean z = this.mSkipMap.get(remoteId) != null;
        if (LOGV) {
            Log.d(TAG, String.format("Track %s hasBeenSkipped %s", remoteId, Boolean.valueOf(z)));
        }
        return z;
    }

    public void setFeedCallback(FeedCallback callback) {
        if (LOGV) {
            Log.d(TAG, "setFeedCallback");
        }
        this.mFeedCallback = callback;
    }

    public void setNotificationCallback(NotificationCallback callback) {
        if (LOGV) {
            Log.d(TAG, "setNotificationCallback");
        }
        this.mNotificationCallback = callback;
    }

    private void notifySkipLimitReached() {
        NotificationCallback notificationCallback = this.mNotificationCallback;
        if (notificationCallback != null) {
            notificationCallback.notifySkipLimitReached();
        }
    }

    private void notifySkipsAvailable() {
        NotificationCallback notificationCallback = this.mNotificationCallback;
        if (notificationCallback != null) {
            notificationCallback.notifySkipsAvailable();
        }
    }

    private void notifyIfSkipStateChanged() {
        if (this.mSkipHistory.size() < this.mNumberOfSkipsAllowed) {
            if (this.mSkipLimitReached) {
                this.mSkipLimitReached = false;
                notifySkipsAvailable();
            }
        } else if (!this.mSkipLimitReached) {
            this.mSkipLimitReached = true;
            notifySkipLimitReached();
        }
    }

    private void clearAndRefreshInternal(boolean moveToNext, boolean isExpired) {
        clearInternal();
        refreshInternal(moveToNext, isExpired);
    }

    private void clearInternal() {
        if (LOGV) {
            Log.d(TAG, "clearInternal");
        }
        this.mSessionToken = null;
        this.mSkipHistory = new ArrayList();
        this.mSkipMap.clear();
        this.mSkipLimitReached = false;
        this.mNumberOfSkipsAllowed = 0;
        this.mSkipEnforcementPeriod = 0L;
        this.mNumberOfPrefetchesAllowed = 0;
        this.mSecondsAheadAllowedForNonPrefetch = 0L;
    }

    private void refreshInternal(boolean moveToNext, boolean isExpired) {
        if (LOGV) {
            String str = TAG;
            StringBuilder sb = new StringBuilder(33);
            sb.append("refreshInternal: moveToNext=");
            sb.append(moveToNext);
            Log.d(str, sb.toString());
        }
        FeedCallback feedCallback = this.mFeedCallback;
        if (feedCallback != null) {
            feedCallback.requestNewFeed(moveToNext, isExpired);
        }
        if (LOGV) {
            Log.d(TAG, "refreshInternal: done");
        }
    }

    public WoodstockManagerState getState() {
        Preconditions.checkState(this.mWoodstockLock.isLocked(), "getState: not locked");
        return new WoodstockManagerState(this.mRemoteRadioId, this.mIsIFL, this.mSessionToken, this.mSkipHistory, this.mNumberOfSkipsAllowed, this.mSkipEnforcementPeriod, this.mNumberOfPrefetchesAllowed, this.mSecondsAheadAllowedForNonPrefetch, this.mSoundAdsIds);
    }

    public void dump(FileDescriptor fd, PrintWriter fout, String[] args) {
        fout.println(String.valueOf(TAG).concat(":"));
        acquireLock("dump");
        try {
            fout.println(getState());
        } finally {
            releaseLock("dump");
        }
    }
}
