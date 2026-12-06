package com.google.android.music.eventlog;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.tagmanager.ContainerHolder;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.android.gms.tagmanager.TagManager;
import com.google.android.music.R;
import com.google.android.music.lifecycle.LifecycleLoggedService;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class GoogleTagManagerService extends LifecycleLoggedService {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.EVENT_LOG);
    private LoggableHandler mBackgroundHandler;
    private volatile boolean mContainerInitialized = false;
    private Messenger mIncomingMessenger;

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onCreate() {
        if (DEBUG) {
            Log.d("MusicGTMService", "onCreate");
        }
        super.onCreate();
        this.mBackgroundHandler = new BackgroundHandler("MusicGTMServiceWorker");
        this.mIncomingMessenger = new Messenger(this.mBackgroundHandler);
        if (ContainerHolderSingleton.getContainerHolder() == null) {
            TagManager tagManager = TagManager.getInstance(this);
            if (DEBUG) {
                tagManager.setVerboseLoggingEnabled(true);
            }
            tagManager.loadContainerPreferNonDefault("GTM-MQDL9X", R.raw.gtm_default_container_v1).setResultCallback(new ResultCallback<ContainerHolder>() { // from class: com.google.android.music.eventlog.GoogleTagManagerService.1
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(ContainerHolder containerHolder) {
                    LoggableHandler loggableHandler = GoogleTagManagerService.this.mBackgroundHandler;
                    if (loggableHandler == null) {
                        return;
                    }
                    if (!containerHolder.getStatus().isSuccess()) {
                        Log.w("MusicGTMService", "Failed to initialize GTM Container. Shutting down the service.");
                        loggableHandler.obtainMessage(3).sendToTarget();
                        return;
                    }
                    containerHolder.getContainer();
                    ContainerHolderSingleton.setContainerHolder(containerHolder);
                    GoogleTagManagerService.this.mContainerInitialized = true;
                    loggableHandler.obtainMessage(2).sendToTarget();
                }
            }, 5L, TimeUnit.SECONDS);
        }
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onDestroy() {
        if (DEBUG) {
            Log.d("MusicGTMService", "onDestroy");
        }
        this.mBackgroundHandler.quitSafely();
        this.mBackgroundHandler = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mIncomingMessenger.getBinder();
    }

    /* loaded from: classes2.dex */
    class BackgroundHandler extends LoggableHandler {
        private DataLayer mDataLayer;
        private List<Bundle> mQueuedEvents;

        public BackgroundHandler(String name) {
            super(name);
            this.mQueuedEvents = new ArrayList();
            this.mDataLayer = TagManager.getInstance(GoogleTagManagerService.this).getDataLayer();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 1) {
                sendToGoogleTagManager(msg.getData());
            } else if (i == 2) {
                for (Bundle bundle : this.mQueuedEvents) {
                    sendToGoogleTagManager(bundle);
                }
                this.mQueuedEvents.clear();
            } else if (i == 3) {
                this.mQueuedEvents.clear();
            } else {
                int i2 = msg.what;
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unrecognized message type: ");
                sb.append(i2);
                Log.e("MusicGTMService", sb.toString());
            }
        }

        private void sendToGoogleTagManager(final Bundle data) {
            if (!GoogleTagManagerService.this.mContainerInitialized) {
                if (this.mQueuedEvents.size() < 20) {
                    this.mQueuedEvents.add(data);
                    return;
                } else {
                    Log.w("MusicGTMService", "Reached queue capacity 20 while waiting for GTM to initialize. Dropping events.");
                    return;
                }
            }
            String string = data.getString("com.google.android.music.eventlog.event_key");
            if (TextUtils.isEmpty(string)) {
                Log.w("MusicGTMService", "Missing eventKey, not pushing event to GTM.");
                return;
            }
            ArrayList<Object> keyValuePairsAsArrayList = getKeyValuePairsAsArrayList(data);
            if (GoogleTagManagerService.DEBUG) {
                String valueOf = String.valueOf(keyValuePairsAsArrayList);
                StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 14 + String.valueOf(valueOf).length());
                sb.append("Push event: ");
                sb.append(string);
                sb.append(": ");
                sb.append(valueOf);
                Log.d("MusicGTMService", sb.toString());
            }
            this.mDataLayer.pushEvent(string, DataLayer.mapOf(keyValuePairsAsArrayList.toArray()));
        }

        private ArrayList<Object> getKeyValuePairsAsArrayList(final Bundle data) {
            Set<String> keySet = data.keySet();
            ArrayList<Object> arrayList = new ArrayList<>();
            for (String str : keySet) {
                if (!"com.google.android.music.eventlog.event_key".equals(str)) {
                    arrayList.add(str);
                    Object obj = data.get(str);
                    if (obj == null) {
                        arrayList.add(DataLayer.OBJECT_NOT_PRESENT);
                    } else {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }
    }
}
