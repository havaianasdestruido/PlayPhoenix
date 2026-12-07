package com.google.android.music.wear;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.wearable.DataEventBuffer;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Wearable;
import com.google.android.music.lifecycle.LifecycleLoggedWearableDataListenerService;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.android.music.wear.WearSyncSchema;
import com.google.android.music.wear.rpc.DefaultRpcResponseSender;
import com.google.android.music.wear.rpc.DefaultSyncEnabler;
import com.google.android.music.wear.rpc.EnableSyncResponder;
import com.google.android.music.wear.rpc.ModifyListSyncStatusResponder;
import com.google.android.music.wear.rpc.RpcHandlerController;
import com.google.android.music.wear.sync.BasicSupportedFileTypesProvider;
import com.google.android.music.wear.util.DefaultClock;
import com.google.android.music.wear.util.DefaultDataApiWrapper;
import com.google.android.wear.intentstarter.IntentReceiver;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class MusicWearableListenerService extends LifecycleLoggedWearableDataListenerService {
    private GoogleApiClient mGoogleApiClient;
    private IntentReceiver mIntentReceiver;
    private final MyGoogleApiClientCallbacks mMyGoogleApiClientCallbacks = new MyGoogleApiClientCallbacks();
    private PlaybackLogsConsumer mPlaybackLogsConsumer;
    private RatingEventsConsumer mRatingsConsumer;
    private RpcHandlerController mRpcHandlerController;

    @Override // com.google.android.music.lifecycle.LifecycleLoggedWearableDataListenerService, com.google.android.wearable.datatransfer.WearableDataListenerService, com.google.android.gms.wearable.WearableListenerService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mIntentReceiver = new IntentReceiver(this);
        GoogleApiClient build = GmsUtils.newClientBuilderWithErrorNotification(this).addConnectionCallbacks(this.mMyGoogleApiClientCallbacks).addApi(Wearable.API).build();
        this.mGoogleApiClient = build;
        build.connect();
        DefaultDataApiWrapper defaultDataApiWrapper = new DefaultDataApiWrapper(this.mGoogleApiClient);
        DefaultWearMusicDataProvider defaultWearMusicDataProvider = new DefaultWearMusicDataProvider(getApplicationContext());
        ExecutorService newSingleThreadExecutorService = MusicExecutors.newSingleThreadExecutorService();
        BasicSupportedFileTypesProvider basicSupportedFileTypesProvider = new BasicSupportedFileTypesProvider();
        this.mPlaybackLogsConsumer = new PlaybackLogsConsumer(defaultDataApiWrapper, defaultWearMusicDataProvider, newSingleThreadExecutorService, new DefaultClock());
        this.mRatingsConsumer = new RatingEventsConsumer(defaultDataApiWrapper, defaultWearMusicDataProvider, newSingleThreadExecutorService);
        this.mRpcHandlerController = new RpcHandlerController(ImmutableMap.<String, com.google.android.music.wear.rpc.RpcResponder>builder().put(WearSyncSchema.RpcIdentifier.EnableSync.path, new EnableSyncResponder(new DefaultSyncEnabler(this), defaultWearMusicDataProvider, basicSupportedFileTypesProvider.getSupportedFileTypes())).put(WearSyncSchema.RpcIdentifier.SetListSync.path, new ModifyListSyncStatusResponder(defaultWearMusicDataProvider)).build(), new DefaultRpcResponseSender(this));
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedWearableDataListenerService, com.google.android.wearable.datatransfer.WearableDataListenerService, com.google.android.gms.wearable.WearableListenerService, android.app.Service
    public void onDestroy() {
        this.mGoogleApiClient.disconnect();
        super.onDestroy();
    }

    @Override // com.google.android.wearable.datatransfer.WearableDataListenerService, com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.MessageApi.MessageListener
    public void onMessageReceived(MessageEvent messageEvent) {
        if (this.mIntentReceiver.handleIncomingIntentRequest(messageEvent)) {
            return;
        }
        String path = messageEvent.getPath();
        if (path.startsWith("rpc_question/")) {
            DataMap dataMap = null;
            if (messageEvent.getData() != null) {
                dataMap = DataMap.fromByteArray(messageEvent.getData());
            }
            this.mRpcHandlerController.handleRpcMessage(messageEvent.getSourceNodeId(), path, dataMap);
            return;
        }
        super.onMessageReceived(messageEvent);
    }

    @Override // com.google.android.wearable.datatransfer.WearableDataListenerService, com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.DataApi.DataListener
    public void onDataChanged(DataEventBuffer dataEvents) {
        super.onDataChanged(dataEvents);
        this.mPlaybackLogsConsumer.consumePlaybackLogs();
        this.mRatingsConsumer.consumeRatingEvents();
    }

    /* loaded from: classes2.dex */
    private final class MyGoogleApiClientCallbacks implements GoogleApiClient.ConnectionCallbacks {
        private MyGoogleApiClientCallbacks(final MusicWearableListenerService this$0) {
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle connectionHint) {
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int cause) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("GoogleApiClient suspended: ");
            sb.append(cause);
            Log.e("MusicWearableListener", sb.toString());
        }
    }
}
