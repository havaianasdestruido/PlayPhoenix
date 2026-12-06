package com.google.android.music.sync.google;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.util.Log;
import com.google.android.music.cloudclient.ActivityEventJson;
import com.google.android.music.cloudclient.ActivityEventResultJson;
import com.google.android.music.cloudclient.RecordUserActivityResponseJson;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ActivityEventsUtils;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.BadRequestException;
import com.google.android.music.sync.api.ConflictException;
import com.google.android.music.sync.api.ForbiddenException;
import com.google.android.music.sync.api.MusicApiClient;
import com.google.android.music.sync.api.NotModifiedException;
import com.google.android.music.sync.api.ResourceNotFoundException;
import com.google.android.music.sync.api.ServiceUnavailableException;
import com.google.android.music.sync.common.HardSyncException;
import com.google.android.music.sync.common.SoftSyncException;
import com.google.android.music.sync.common.SyncHttpException;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.PrivacyUtil;
import com.google.common.base.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ActivityEventsSyncManager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
    private final MusicApiClient mClient;
    private final Config mConfig;
    private RealTimeSyncRunnable mLastRealTimeSyncRunnable;
    private final MusicPreferences mMusicPreferences;
    private final NetworkConnectivityManager mNetworkConnectivityManager;
    private final Set<String> mQueuedEventIdsToSync = new HashSet();
    private final ScheduledExecutorService mScheduledExecutorService;
    private final Store mStore;

    /* loaded from: classes2.dex */
    public static class Config {
        public long getRealtimeSyncFrequencyInMilliseconds() {
            return TimeUnit.SECONDS.toMillis(5L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class RealTimeSyncRunnable implements Runnable {
        private volatile boolean mStarted;

        private RealTimeSyncRunnable() {
            this.mStarted = false;
        }

        public boolean hasStarted() {
            return this.mStarted;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashSet hashSet = new HashSet();
            synchronized (ActivityEventsSyncManager.this.mQueuedEventIdsToSync) {
                this.mStarted = true;
                hashSet.addAll(ActivityEventsSyncManager.this.mQueuedEventIdsToSync);
                ActivityEventsSyncManager.this.mQueuedEventIdsToSync.clear();
            }
            try {
                ActivityEventsSyncManager.this.sync(ActivityEventsSyncManager.this.mMusicPreferences.getSyncAccount(), Optional.of(hashSet));
            } catch (AuthenticatorException | ServiceUnavailableException | HardSyncException | SoftSyncException e) {
                Log.e("MusicSyncAdapter", "Real time sync failed", e);
            }
        }
    }

    public ActivityEventsSyncManager(Config config, MusicApiClient musicApiClient, MusicPreferences musicPreferences, ScheduledExecutorService scheduledExecutorService, Store store, NetworkConnectivityManager networkConnectivityManager) {
        this.mClient = musicApiClient;
        this.mScheduledExecutorService = scheduledExecutorService;
        this.mStore = store;
        this.mConfig = config;
        this.mMusicPreferences = musicPreferences;
        this.mNetworkConnectivityManager = networkConnectivityManager;
    }

    public synchronized void sync(Account account, Optional<Set<String>> eventIds) throws AuthenticatorException, HardSyncException, SoftSyncException, ServiceUnavailableException {
        boolean z = false;
        if (LOGV) {
            Log.d("MusicSyncAdapter", String.format("syncRequest for account: %s, eventIds: %s", PrivacyUtil.accountToString(account), eventIds));
        }
        List<ActivityEventJson> activityEvents = getActivityEvents(account, eventIds);
        if (LOGV) {
            int size = activityEvents.size();
            StringBuilder sb = new StringBuilder(39);
            sb.append("uploadEvents: activityEvent=");
            sb.append(size);
            Log.d("MusicSyncAdapter", sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        this.mNetworkConnectivityManager.requestNetworkBlocking();
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                RecordUserActivityResponseJson sendActivityEvents = this.mClient.sendActivityEvents(account, activityEvents);
                                if (LOGV) {
                                    int size2 = activityEvents.size();
                                    StringBuilder sb2 = new StringBuilder(36);
                                    sb2.append("Reported ");
                                    sb2.append(size2);
                                    sb2.append(" Activity events");
                                    Log.v("MusicSyncAdapter", sb2.toString());
                                }
                                if (sendActivityEvents != null) {
                                    for (ActivityEventResultJson activityEventResultJson : sendActivityEvents.mActivityEventResultList) {
                                        if (ActivityEventResultJson.OK.equals(activityEventResultJson.mCode)) {
                                            arrayList.add(activityEventResultJson.mEventId);
                                        } else if (ActivityEventResultJson.INVALID.equals(activityEventResultJson.mCode)) {
                                            String valueOf = String.valueOf(activityEventResultJson.mEventId);
                                            Log.w("MusicSyncAdapter", valueOf.length() != 0 ? "Activity event INVALID: ".concat(valueOf) : new String("Activity event INVALID: "));
                                            arrayList.add(activityEventResultJson.mEventId);
                                        } else {
                                            Log.w("MusicSyncAdapter", String.format("Activity event code=%s event=%s: ", activityEventResultJson.mCode, activityEventResultJson.mEventId));
                                        }
                                    }
                                    z = !arrayList.isEmpty();
                                }
                                this.mNetworkConnectivityManager.releaseNetwork();
                                StringBuilder sb3 = new StringBuilder(14);
                                sb3.append("Cleanup: ");
                                sb3.append(z);
                                Log.i("MusicSyncAdapter", sb3.toString());
                                if (z) {
                                    clearEvents(arrayList);
                                }
                            } catch (BadRequestException e) {
                                Log.e("MusicSyncAdapter", "Bad request returned while reporting activity events.", e);
                                this.mNetworkConnectivityManager.releaseNetwork();
                                StringBuilder sb4 = new StringBuilder(14);
                                sb4.append("Cleanup: ");
                                sb4.append(false);
                                Log.i("MusicSyncAdapter", sb4.toString());
                            } catch (SyncHttpException e2) {
                                int statusCode = e2.getStatusCode();
                                StringBuilder sb5 = new StringBuilder(51);
                                sb5.append("Http code ");
                                sb5.append(statusCode);
                                sb5.append(" on reporting activity events.");
                                throw new HardSyncException(sb5.toString(), e2);
                            }
                        } catch (NotModifiedException e3) {
                            Log.e("MusicSyncAdapter", "Not-modified returned while reporting activity events.", e3);
                            this.mNetworkConnectivityManager.releaseNetwork();
                            StringBuilder sb6 = new StringBuilder(14);
                            sb6.append("Cleanup: ");
                            sb6.append(false);
                            Log.i("MusicSyncAdapter", sb6.toString());
                        } catch (IOException e4) {
                            throw new SoftSyncException("IO error on reporting activity events.", e4);
                        }
                    } catch (ForbiddenException e5) {
                        Log.e("MusicSyncAdapter", "Forbidden returned while reporting activity events.", e5);
                        this.mNetworkConnectivityManager.releaseNetwork();
                        StringBuilder sb7 = new StringBuilder(14);
                        sb7.append("Cleanup: ");
                        sb7.append(false);
                        Log.i("MusicSyncAdapter", sb7.toString());
                    }
                } catch (ServiceUnavailableException e6) {
                    throw e6;
                }
            } catch (ResourceNotFoundException e7) {
                Log.e("MusicSyncAdapter", "Not-found returned while reporting activity events.", e7);
                this.mNetworkConnectivityManager.releaseNetwork();
                StringBuilder sb8 = new StringBuilder(14);
                sb8.append("Cleanup: ");
                sb8.append(false);
                Log.i("MusicSyncAdapter", sb8.toString());
            }
        } catch (ConflictException e8) {
            Log.e("MusicSyncAdapter", "Conflicts returned while reporting activity events.", e8);
            this.mNetworkConnectivityManager.releaseNetwork();
            StringBuilder sb9 = new StringBuilder(14);
            sb9.append("Cleanup: ");
            sb9.append(false);
            Log.i("MusicSyncAdapter", sb9.toString());
        }
    }

    public void queueSyncForEvent(String eventId) {
        synchronized (this.mQueuedEventIdsToSync) {
            this.mQueuedEventIdsToSync.add(eventId);
            if (this.mLastRealTimeSyncRunnable == null || this.mLastRealTimeSyncRunnable.hasStarted()) {
                RealTimeSyncRunnable realTimeSyncRunnable = new RealTimeSyncRunnable();
                this.mLastRealTimeSyncRunnable = realTimeSyncRunnable;
                this.mScheduledExecutorService.schedule(realTimeSyncRunnable, this.mConfig.getRealtimeSyncFrequencyInMilliseconds(), TimeUnit.MILLISECONDS);
            }
        }
    }

    private List<ActivityEventJson> getActivityEvents(Account account, Optional<Set<String>> eventIds) {
        int computeAccountHash = Store.computeAccountHash(account);
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            if (eventIds.isPresent()) {
                return ActivityEventsUtils.getActivityEventsByEventId(beginRead, computeAccountHash, eventIds.get());
            }
            return ActivityEventsUtils.getActivityEvents(beginRead, computeAccountHash);
        } finally {
            this.mStore.endRead(beginRead);
        }
    }

    private void clearEvents(List<String> clientIds) {
        if (LOGV) {
            Log.d("MusicSyncAdapter", "clearEvents");
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            this.mStore.endWriteTxn(beginWriteTxn, ActivityEventsUtils.removeActivityEvents(beginWriteTxn, clientIds));
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }
}
