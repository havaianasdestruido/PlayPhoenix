package com.google.android.music.awareness;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.awareness.Awareness;
import com.google.android.gms.awareness.AwarenessOptions;
import com.google.android.gms.awareness.FenceApi;
import com.google.android.gms.awareness.fence.AwarenessFence;
import com.google.android.gms.awareness.fence.FenceQueryRequest;
import com.google.android.gms.awareness.fence.FenceQueryResult;
import com.google.android.gms.awareness.fence.FenceState;
import com.google.android.gms.awareness.fence.FenceUpdateRequest;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.music.Provider;
import com.google.android.music.awareness.FenceId;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.Store;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class AwarenessRouter {
    private final Clock mClock;
    private final Config mConfig;
    private final Context mContext;
    private final Executor mExecutor;
    private final FenceApi mFenceApi;
    private final Provider<FenceUpdateRequest.Builder> mFenceUpdateRequestBuilderProvider;
    private final Provider<GoogleApiClient> mGoogleApiClientProvider;
    private final MusicPreferences mMusicPreferences;
    private boolean mStarted;
    private ConfigUtils.ChangeListener mConfigUtilsChangeListener = new ConfigUtils.ChangeListener() { // from class: com.google.android.music.awareness.AwarenessRouter.1
        @Override // com.google.android.music.utils.ConfigUtils.ChangeListener
        public void onReset() {
            AwarenessRouter.this.syncFencesAsync();
        }
    };
    private final BroadcastReceiver mAccountReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.awareness.AwarenessRouter.2
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            AwarenessRouter.this.syncFencesAsync();
        }
    };
    private final List<AwarenessModule> mAwarenessModuleList = Collections.synchronizedList(new ArrayList());

    /* loaded from: classes.dex */
    public static class GoogleApiClientProvider implements Provider<GoogleApiClient> {
        private final Context mContext;
        private final MusicPreferences mMusicPreferences;

        public GoogleApiClientProvider(Context context, MusicPreferences musicPreferences) {
            this.mContext = context;
            this.mMusicPreferences = musicPreferences;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.music.Provider
        public GoogleApiClient get() {
            return new GoogleApiClient.Builder(this.mContext).addApi(Awareness.API, AwarenessOptions.create1p("com.google.android.music")).setAccount(this.mMusicPreferences.getSyncAccount()).build();
        }
    }

    /* loaded from: classes.dex */
    public static class FenceUpdateRequestBuilderProvider implements Provider<FenceUpdateRequest.Builder> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.music.Provider
        public FenceUpdateRequest.Builder get() {
            return new FenceUpdateRequest.Builder();
        }
    }

    /* loaded from: classes.dex */
    public static class Config {
        private static long TIMEOUT_MS = TimeUnit.SECONDS.toMillis(5);

        public long getTimeOutMs() {
            return TIMEOUT_MS;
        }
    }

    public AwarenessRouter(Context context, Executor executor, FenceApi fenceApi, Provider<GoogleApiClient> googleApiClientProvider, Provider<FenceUpdateRequest.Builder> fenceUpdateRequestBuilderProvider, MusicPreferences musicPreferences, Clock clock, Config config) {
        this.mContext = context.getApplicationContext();
        this.mFenceApi = fenceApi;
        this.mGoogleApiClientProvider = googleApiClientProvider;
        this.mFenceUpdateRequestBuilderProvider = fenceUpdateRequestBuilderProvider;
        this.mMusicPreferences = musicPreferences;
        this.mExecutor = executor;
        this.mClock = clock;
        this.mConfig = config;
    }

    public synchronized void start() {
        Preconditions.checkState(!this.mStarted);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.accountchanged");
        intentFilter.addAction("android.accounts.LOGIN_ACCOUNTS_CHANGED");
        this.mContext.registerReceiver(this.mAccountReceiver, intentFilter);
        ConfigUtils.registerChangeListener(this.mConfigUtilsChangeListener);
        this.mStarted = true;
    }

    public void addModule(AwarenessModule awarenessModule) {
        this.mAwarenessModuleList.add(awarenessModule);
        syncFencesAsync();
    }

    public boolean route(FenceState fenceState) {
        int computeAccountHash = Store.computeAccountHash(this.mMusicPreferences.getSyncAccount());
        try {
            FenceId parseFromString = FenceId.parseFromString(fenceState.getFenceKey());
            if (parseFromString.accountId() != computeAccountHash) {
                return false;
            }
            AwarenessModule awarenessModule = null;
            synchronized (this.mAwarenessModuleList) {
                Iterator<AwarenessModule> it = this.mAwarenessModuleList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AwarenessModule next = it.next();
                    if (next.getName().equals(parseFromString.moduleName())) {
                        awarenessModule = next;
                        break;
                    }
                }
            }
            if (awarenessModule == null) {
                return false;
            }
            awarenessModule.handle(fenceState);
            return true;
        } catch (FenceId.ParsingException e) {
            String valueOf = String.valueOf(fenceState.getFenceKey());
            Log.wtf("AwarenessRouter", valueOf.length() != 0 ? "Unable to parse fence id: ".concat(valueOf) : new String("Unable to parse fence id: "), e);
            return false;
        }
    }

    public void syncFencesAsync() {
        this.mExecutor.execute(new Runnable() { // from class: com.google.android.music.awareness.AwarenessRouter.3
            @Override // java.lang.Runnable
            public void run() {
                AwarenessRouter.this.syncFences();
            }
        });
    }

    public synchronized void syncFences() {
        GoogleApiClient googleApiClient = this.mGoogleApiClientProvider.get();
        googleApiClient.blockingConnect();
        Map<String, AwarenessFence> newFences = getNewFences();
        int size = newFences.size();
        StringBuilder sb = new StringBuilder(22);
        sb.append(size);
        sb.append(" new fences");
        Log.d("AwarenessRouter", sb.toString());
        FenceQueryResult await = this.mFenceApi.queryFences(googleApiClient, FenceQueryRequest.all()).await(this.mConfig.getTimeOutMs(), TimeUnit.MILLISECONDS);
        if (!await.getStatus().isSuccess()) {
            googleApiClient.disconnect();
            String valueOf = String.valueOf(await.getStatus());
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 41);
            sb2.append("Unable to query previous context fences: ");
            sb2.append(valueOf);
            Log.e("AwarenessRouter", sb2.toString());
            return;
        }
        Set<String> fenceKeys = await.getFenceStateMap().getFenceKeys();
        int size2 = fenceKeys.size();
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append(size2);
        sb3.append(" fences already registered");
        Log.d("AwarenessRouter", sb3.toString());
        if (!pruneUnneededAwarenessFences(googleApiClient, newFences, fenceKeys)) {
            googleApiClient.disconnect();
            return;
        }
        addAwarenessFences(googleApiClient, newFences, fenceKeys);
        googleApiClient.disconnect();
    }

    private Map<String, AwarenessFence> getNewFences() {
        int computeAccountHash = Store.computeAccountHash(this.mMusicPreferences.getSyncAccount());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this.mAwarenessModuleList) {
            for (AwarenessModule awarenessModule : this.mAwarenessModuleList) {
                for (AwarenessModuleFenceSpecification awarenessModuleFenceSpecification : awarenessModule.getFenceSpecifications()) {
                    linkedHashMap.put(FenceId.newBuilder().setAccountId(computeAccountHash).setModuleName(awarenessModule.getName()).setFenceName(awarenessModuleFenceSpecification.name()).build().serializeToString(), awarenessModuleFenceSpecification.fence());
                }
            }
        }
        return linkedHashMap;
    }

    private boolean pruneUnneededAwarenessFences(GoogleApiClient googleApiClient, Map<String, AwarenessFence> newFences, Set<String> registeredFences) {
        FenceUpdateRequest.Builder builder = this.mFenceUpdateRequestBuilderProvider.get();
        int i = 0;
        for (String str : registeredFences) {
            if (!newFences.containsKey(str)) {
                builder.removeFence(str);
                i++;
            }
        }
        Status await = this.mFenceApi.updateFences(googleApiClient, builder.build()).await(this.mConfig.getTimeOutMs(), TimeUnit.MILLISECONDS);
        if (await.isSuccess()) {
            StringBuilder sb = new StringBuilder(47);
            sb.append("Successfully removed ");
            sb.append(i);
            sb.append(" context fences");
            Log.d("AwarenessRouter", sb.toString());
            return true;
        }
        String valueOf = String.valueOf(await);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 42);
        sb2.append("Unable to remove previous context fences: ");
        sb2.append(valueOf);
        Log.e("AwarenessRouter", sb2.toString());
        return false;
    }

    private void addAwarenessFences(GoogleApiClient googleApiClient, Map<String, AwarenessFence> newFences, Set<String> registeredFences) {
        PendingIntent pendingIntent = AwarenessRouterBroadcastReceiver.getPendingIntent(this.mContext);
        ArrayList<PendingResult> arrayList = new ArrayList();
        for (String str : newFences.keySet()) {
            if (!registeredFences.contains(str)) {
                arrayList.add(this.mFenceApi.updateFences(googleApiClient, this.mFenceUpdateRequestBuilderProvider.get().addFence(str, newFences.get(str), pendingIntent).build()));
            }
        }
        long time = this.mClock.nowAsDate().getTime() + this.mConfig.getTimeOutMs();
        for (PendingResult pendingResult : arrayList) {
            Status status = (Status) pendingResult.await(Math.max(time - this.mClock.nowAsDate().getTime(), 0L), TimeUnit.MILLISECONDS);
            if (status.isSuccess()) {
                Log.d("AwarenessRouter", "Successfully sync context fence");
            } else {
                String valueOf = String.valueOf(status);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                sb.append("Unable to sync context fence: ");
                sb.append(valueOf);
                Log.e("AwarenessRouter", sb.toString());
            }
        }
    }
}
