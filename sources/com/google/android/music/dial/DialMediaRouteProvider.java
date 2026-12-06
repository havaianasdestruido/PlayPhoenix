package com.google.android.music.dial;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.mediarouter.media.MediaRouteDescriptor;
import androidx.mediarouter.media.MediaRouteDiscoveryRequest;
import androidx.mediarouter.media.MediaRouteProvider;
import androidx.mediarouter.media.MediaRouteProviderDescriptor;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.dial.RemoteDeviceManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class DialMediaRouteProvider extends MediaRouteProvider implements NetworkConnectivityMonitor.NetworkChangedListener {
    private static final ArrayList<IntentFilter> CONTROL_FILTERS_DIAL;
    private static final IntentFilter INTENT_FILTER;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DIAL_MRP);
    private String mActiveRouteId;
    private int mActiveRouteVolume;
    private volatile String mDeviceIdToScanFor;
    private final Handler mHandler;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private boolean mProvideActiveRoute;
    private final Receiver mReceiver;
    private RemoteDeviceManager mRemoteDeviceManager;
    private final String mSearchTarget;
    private final Runnable mStopReconnectScanRunnable;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        ArrayList<IntentFilter> arrayList = new ArrayList<>();
        CONTROL_FILTERS_DIAL = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        INTENT_FILTER = intentFilter2;
        intentFilter2.addAction("com.google.android.music.dial.DialMediaRouteProvider.Intents.startReconnectScan");
        INTENT_FILTER.addAction("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsOffline");
        INTENT_FILTER.addAction("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsConnecting");
        INTENT_FILTER.addAction("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsConnected");
    }

    /* loaded from: classes.dex */
    public static class Intents {
        public static Intent createStartReconnectScan(String routeId) {
            return new Intent("com.google.android.music.dial.DialMediaRouteProvider.Intents.startReconnectScan").putExtra("routeId", routeId);
        }

        public static Intent createMarkRouteAsOfflineIntent(String routeId) {
            return new Intent("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsOffline").putExtra("routeId", routeId);
        }

        public static Intent createMarkRouteAsConnectingIntent(String routeId) {
            return new Intent("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsConnecting").putExtra("routeId", routeId);
        }

        public static Intent createMarkRouteAsConnectedIntent(String routeId) {
            return new Intent("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsConnected").putExtra("routeId", routeId);
        }
    }

    /* loaded from: classes.dex */
    private class Receiver extends BroadcastReceiver {
        private Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Bundle extras = intent.getExtras();
            if (DialMediaRouteProvider.LOGV) {
                String valueOf = String.valueOf(extras);
                StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 26 + String.valueOf(valueOf).length());
                sb.append("Received intent: ");
                sb.append(action);
                sb.append(" extras: ");
                sb.append(valueOf);
                Log.v("DIAL:MRP", sb.toString());
            }
            DialMediaRouteProvider.this.createRemoteDeviceManager();
            char c = 65535;
            switch (action.hashCode()) {
                case -1902385835:
                    if (action.equals("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsConnecting")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1862482740:
                    if (action.equals("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsConnected")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1211978653:
                    if (action.equals("com.google.android.music.dial.DialMediaRouteProvider.Intents.startReconnectScan")) {
                        c = 0;
                        break;
                    }
                    break;
                case -298552218:
                    if (action.equals("com.google.android.music.dial.DialMediaRouteProvider.Intents.markRouteAsOffline")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                DialMediaRouteProvider.this.handleStartReconnectScan(intent);
            } else if (c == 1) {
                DialMediaRouteProvider.this.handleMarkRouteAsOffline(intent);
            } else if (c == 2) {
                DialMediaRouteProvider.this.handleMarkRouteAsConnecting(intent);
            } else if (c == 3) {
                DialMediaRouteProvider.this.handleMarkRouteAsConnected(intent);
            } else {
                String valueOf2 = String.valueOf(action);
                Log.e("DIAL:MRP", valueOf2.length() != 0 ? "Unsupported intent received: ".concat(valueOf2) : new String("Unsupported intent received: "));
            }
        }
    }

    public DialMediaRouteProvider(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, String searchTarget) {
        super(context);
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mHandler = getHandler();
        this.mSearchTarget = searchTarget;
        this.mReceiver = new Receiver();
        LocalBroadcastManager.getInstance(context).registerReceiver(this.mReceiver, INTENT_FILTER);
        this.mStopReconnectScanRunnable = new Runnable() { // from class: com.google.android.music.dial.DialMediaRouteProvider.1
            @Override // java.lang.Runnable
            public void run() {
                DialMediaRouteProvider.this.handleStopReconnectScan();
            }
        };
        this.mDeviceIdToScanFor = null;
    }

    public void onDestroy() {
        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.mReceiver);
        this.mHandler.removeCallbacksAndMessages(null);
        RemoteDeviceManager remoteDeviceManager = this.mRemoteDeviceManager;
        if (remoteDeviceManager != null) {
            remoteDeviceManager.shutdown();
            this.mRemoteDeviceManager = null;
        }
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider
    public MediaRouteProvider.RouteController onCreateRouteController(final String routeId) {
        final Context context = getContext();
        return new MediaRouteProvider.RouteController() { // from class: com.google.android.music.dial.DialMediaRouteProvider.2
            @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
            public void onSetVolume(final int volume) {
                if (DialMediaRouteProvider.LOGV) {
                    StringBuilder sb = new StringBuilder(24);
                    sb.append("onSetVolume: ");
                    sb.append(volume);
                    Log.v("DIAL:MRP", sb.toString());
                }
                if (Utils.isDebugToastEnabled(context)) {
                    Context context2 = context;
                    StringBuilder sb2 = new StringBuilder(22);
                    sb2.append("Set Volume ");
                    sb2.append(volume);
                    Utils.showToast(context2, sb2.toString());
                }
                MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.dial.DialMediaRouteProvider.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DialMediaRouteProvider.this.updateDescriptorWithVolumeChange(routeId, volume, false);
                    }
                }, DialMediaRouteProvider.this.getContext());
            }

            @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
            public void onUpdateVolume(final int direction) {
                if (DialMediaRouteProvider.LOGV) {
                    StringBuilder sb = new StringBuilder(27);
                    sb.append("onUpdateVolume: ");
                    sb.append(direction);
                    Log.v("DIAL:MRP", sb.toString());
                }
                if (Utils.isDebugToastEnabled(context)) {
                    Context context2 = context;
                    StringBuilder sb2 = new StringBuilder(25);
                    sb2.append("Update Volume ");
                    sb2.append(direction);
                    Utils.showToast(context2, sb2.toString());
                }
                MusicUtils.runOnUiThread(new Runnable() { // from class: com.google.android.music.dial.DialMediaRouteProvider.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DialMediaRouteProvider.this.updateDescriptorWithVolumeChange(routeId, direction, true);
                    }
                }, DialMediaRouteProvider.this.getContext());
            }

            @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
            public void onSelect() {
                if (DialMediaRouteProvider.LOGV) {
                    Log.v("DIAL:MRP", "onSelect");
                }
                DialMediaRouteProvider.this.mProvideActiveRoute = true;
                DialMediaRouteProvider.this.mActiveRouteId = routeId;
            }

            @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
            public void onUnselect() {
                if (DialMediaRouteProvider.LOGV) {
                    Log.v("DIAL:MRP", "onUnselect");
                }
                DialMediaRouteProvider.this.mProvideActiveRoute = false;
                DialMediaRouteProvider.this.mActiveRouteId = null;
                DialMediaRouteProvider.this.mActiveRouteVolume = 0;
                DialMediaRouteProvider.this.publishRoutes();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMarkRouteAsConnecting(Intent intent) {
        String string = intent.getExtras().getString("routeId");
        if (TextUtils.isEmpty(string)) {
            String valueOf = String.valueOf(string);
            Log.e("DIAL:MRP", valueOf.length() != 0 ? "Cannot mark empty route as connecting: ".concat(valueOf) : new String("Cannot mark empty route as connecting: "));
            return;
        }
        updateDescriptorWithConnectivityChange(string, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMarkRouteAsConnected(Intent intent) {
        String string = intent.getExtras().getString("routeId");
        if (TextUtils.isEmpty(string)) {
            String valueOf = String.valueOf(string);
            Log.e("DIAL:MRP", valueOf.length() != 0 ? "Cannot mark empty route as connected: ".concat(valueOf) : new String("Cannot mark empty route as connected: "));
            return;
        }
        updateDescriptorWithConnectivityChange(string, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStartReconnectScan(Intent intent) {
        handleStopReconnectScan();
        String string = intent.getExtras().getString("routeId");
        if (TextUtils.isEmpty(string)) {
            String valueOf = String.valueOf(string);
            Log.e("DIAL:MRP", valueOf.length() != 0 ? "Cannot scan for null route: ".concat(valueOf) : new String("Cannot scan for null route: "));
            return;
        }
        String valueOf2 = String.valueOf(string);
        Log.d("DIAL:MRP", valueOf2.length() != 0 ? "Starting reconnect scan, looking for route: ".concat(valueOf2) : new String("Starting reconnect scan, looking for route: "));
        this.mDeviceIdToScanFor = string;
        this.mHandler.postDelayed(this.mStopReconnectScanRunnable, Utils.getDialReconnectScanTimeoutMillis(getContext()));
        this.mRemoteDeviceManager.startScan(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStopReconnectScan() {
        String valueOf = String.valueOf(this.mDeviceIdToScanFor);
        Log.d("DIAL:MRP", valueOf.length() != 0 ? "Stopping reconnect scan for route: ".concat(valueOf) : new String("Stopping reconnect scan for route: "));
        this.mDeviceIdToScanFor = null;
        this.mRemoteDeviceManager.stopScan();
        this.mHandler.removeCallbacks(this.mStopReconnectScanRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMarkRouteAsOffline(Intent intent) {
        String stringExtra = intent.getStringExtra("routeId");
        if (TextUtils.isEmpty(stringExtra)) {
            String valueOf = String.valueOf(stringExtra);
            Log.e("DIAL:MRP", valueOf.length() != 0 ? "Cannot mark null route as offline: ".concat(valueOf) : new String("Cannot mark null route as offline: "));
            return;
        }
        String localNamespaceRouteId = getLocalNamespaceRouteId(stringExtra);
        if (localNamespaceRouteId.equals(this.mActiveRouteId)) {
            this.mProvideActiveRoute = false;
            this.mActiveRouteId = null;
            this.mActiveRouteVolume = 0;
        }
        this.mRemoteDeviceManager.markDeviceAsOffline(localNamespaceRouteId);
        unpublishRoute(localNamespaceRouteId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDescriptorWithVolumeChange(String routeId, final int volume, final boolean adjust) {
        updateDescriptor(routeId, new Function<MediaRouteDescriptor, MediaRouteDescriptor>() { // from class: com.google.android.music.dial.DialMediaRouteProvider.3
            @Override // com.google.common.base.Function
            public MediaRouteDescriptor apply(MediaRouteDescriptor route) {
                int i = volume;
                if (adjust) {
                    i += route.getVolume();
                }
                int min = Math.min(Math.max(0, i), route.getVolumeMax());
                DialMediaRouteProvider.this.mActiveRouteVolume = min;
                return new MediaRouteDescriptor.Builder(route).setVolume(min).build();
            }
        });
    }

    private void updateDescriptorWithConnectivityChange(String routeId, final boolean isConnecting) {
        updateDescriptor(routeId, new Function<MediaRouteDescriptor, MediaRouteDescriptor>(this) { // from class: com.google.android.music.dial.DialMediaRouteProvider.4
            @Override // com.google.common.base.Function
            public MediaRouteDescriptor apply(MediaRouteDescriptor route) {
                return new MediaRouteDescriptor.Builder(route).setConnecting(isConnecting).build();
            }
        });
    }

    private void updateDescriptor(String routeId, Function<MediaRouteDescriptor, MediaRouteDescriptor> modification) {
        MediaRouteProviderDescriptor descriptor = getDescriptor();
        if (descriptor == null) {
            Log.e("DIAL:MRP", "getDescriptor() returned null in updateDescriptor");
            return;
        }
        String localNamespaceRouteId = getLocalNamespaceRouteId(routeId);
        List<MediaRouteDescriptor> routes = descriptor.getRoutes();
        MediaRouteDescriptor mediaRouteDescriptor = null;
        Iterator<MediaRouteDescriptor> it = routes.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MediaRouteDescriptor next = it.next();
            if (next.getId().equals(localNamespaceRouteId)) {
                mediaRouteDescriptor = next;
                break;
            }
        }
        if (mediaRouteDescriptor == null) {
            String valueOf = String.valueOf(localNamespaceRouteId);
            Log.e("DIAL:MRP", valueOf.length() != 0 ? "Could not find route in updateDescriptor: ".concat(valueOf) : new String("Could not find route in updateDescriptor: "));
            return;
        }
        MediaRouteDescriptor apply = modification.apply(mediaRouteDescriptor);
        if (apply == null) {
            String valueOf2 = String.valueOf(localNamespaceRouteId);
            Log.e("DIAL:MRP", valueOf2.length() != 0 ? "Descriptor update aborted by a null descriptor: ".concat(valueOf2) : new String("Descriptor update aborted by a null descriptor: "));
            return;
        }
        routes.remove(mediaRouteDescriptor);
        routes.add(apply);
        setDescriptor(new MediaRouteProviderDescriptor.Builder(descriptor).build());
    }

    private String getLocalNamespaceRouteId(String routeId) {
        if (!routeId.startsWith(getMetadata().getComponentName().flattenToShortString())) {
            return routeId;
        }
        String[] split = routeId.split(":", 2);
        if (split.length != 2) {
            return routeId;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            return routeId;
        }
        if (LOGV) {
            Log.v("DIAL:MRP", String.format("Interpreting globally namespaced route %s as locally namespaced route %s.", routeId, str));
        }
        return str;
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider
    public void onDiscoveryRequestChanged(MediaRouteDiscoveryRequest request) {
        boolean z = true;
        if (LOGV) {
            Log.v("DIAL:MRP", String.format("onDiscoveryRequestChanged: request=%s", request));
        }
        createRemoteDeviceManager();
        if (request != null && this.mNetworkConnectivityMonitor.isConnected()) {
            for (String str : request.getSelector().getControlCategories()) {
                if (str.equals("android.media.intent.category.REMOTE_PLAYBACK")) {
                    break;
                }
            }
        }
        z = false;
        if (z) {
            if (LOGV) {
                Log.v("DIAL:MRP", "onDiscoveryRequestChanged: startScan.");
            }
            this.mRemoteDeviceManager.startScan(request.isActiveScan());
            return;
        }
        if (LOGV) {
            Log.v("DIAL:MRP", "onDiscoveryRequestChanged: stopScan.");
        }
        this.mRemoteDeviceManager.stopScan();
        if (!this.mNetworkConnectivityMonitor.isConnected()) {
            if (LOGV) {
                Log.v("DIAL:MRP", "onDiscoveryRequestChanged: Not connected to the network.  Clearing routes.");
            }
            this.mRemoteDeviceManager.clearRemoteDevices();
        }
    }

    @Override // com.google.android.music.net.NetworkConnectivityMonitor.NetworkChangedListener
    public void onNetworkChange() {
        boolean isConnected = this.mNetworkConnectivityMonitor.isConnected();
        int connectivityType = this.mNetworkConnectivityMonitor.getConnectivityType();
        if (isConnected && connectivityType != 1 && connectivityType != 9) {
            return;
        }
        createRemoteDeviceManager();
        if (LOGV) {
            Log.v("DIAL:MRP", String.format("Connectivity changed. isConnected: %b", Boolean.valueOf(this.mNetworkConnectivityMonitor.isConnected())));
        }
        if (this.mRemoteDeviceManager != null) {
            if (this.mNetworkConnectivityMonitor.isConnected()) {
                if (LOGV) {
                    Log.v("DIAL:MRP", "Connected to the network.  startScan.");
                }
                this.mRemoteDeviceManager.startScan(false);
                return;
            }
            this.mRemoteDeviceManager.stopScan();
            if (LOGV) {
                Log.v("DIAL:MRP", "Not connected to the network.  Clearing routes.");
            }
            this.mRemoteDeviceManager.clearRemoteDevices();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createRemoteDeviceManager() {
        if (this.mRemoteDeviceManager != null) {
            return;
        }
        this.mRemoteDeviceManager = new RemoteDeviceManager(getContext(), this.mSearchTarget, new RemoteDeviceManager.Listener() { // from class: com.google.android.music.dial.DialMediaRouteProvider.5
            @Override // com.google.android.music.dial.RemoteDeviceManager.Listener
            public void onScanError(RemoteDeviceManager.Listener.ScanError error) {
                if (DialMediaRouteProvider.LOGV) {
                    Log.v("DIAL:MRP", String.format("onScanError error: %s", error.name()));
                }
            }

            @Override // com.google.android.music.dial.RemoteDeviceManager.Listener
            public void onDeviceOnline(RemoteDeviceInfo deviceInfo) {
                if (DialMediaRouteProvider.LOGV) {
                    Log.v("DIAL:MRP", String.format("onDeviceOnline %s", deviceInfo));
                }
                Log.i("DIAL:MRP", String.format("Device %s is online", deviceInfo));
                String str = DialMediaRouteProvider.this.mDeviceIdToScanFor;
                if (!TextUtils.isEmpty(str) && str.equals(deviceInfo.getDeviceId())) {
                    String valueOf = String.valueOf(str);
                    Log.d("DIAL:MRP", valueOf.length() != 0 ? "Found target route when reconnect scanning: ".concat(valueOf) : new String("Found target route when reconnect scanning: "));
                    DialMediaRouteProvider.this.handleStopReconnectScan();
                }
                DialMediaRouteProvider.this.publishRoutes();
            }

            @Override // com.google.android.music.dial.RemoteDeviceManager.Listener
            public void onDeviceOffline(RemoteDeviceInfo deviceInfo) {
                if (DialMediaRouteProvider.LOGV) {
                    Log.v("DIAL:MRP", String.format("onDeviceOffline %s", deviceInfo));
                }
                Log.i("DIAL:MRP", String.format("Device %s is offline", deviceInfo));
                DialMediaRouteProvider.this.publishRoutes();
            }

            @Override // com.google.android.music.dial.RemoteDeviceManager.Listener
            public void onAllDevicesOffline() {
                if (DialMediaRouteProvider.LOGV) {
                    Log.v("DIAL:MRP", "onAllDevicesOffline");
                }
                Log.i("DIAL:MRP", "All devices are offline");
                DialMediaRouteProvider.this.clearRoutes();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRoutes() {
        publishRoutes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void publishRoutes() {
        this.mHandler.post(new Runnable() { // from class: com.google.android.music.dial.DialMediaRouteProvider.6
            @Override // java.lang.Runnable
            public void run() {
                if (DialMediaRouteProvider.this.mRemoteDeviceManager == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                List<RemoteDeviceInfo> remoteDeviceInfos = DialMediaRouteProvider.this.mRemoteDeviceManager.getRemoteDeviceInfos();
                boolean z = true;
                if (DialMediaRouteProvider.LOGV) {
                    Log.v("DIAL:MRP", String.format("Publishing %d routes:", Integer.valueOf(remoteDeviceInfos.size())));
                }
                int i = 0;
                for (RemoteDeviceInfo remoteDeviceInfo : remoteDeviceInfos) {
                    if (DialMediaRouteProvider.LOGV) {
                        i++;
                        Log.v("DIAL:MRP", String.format("  [%d]: %s", Integer.valueOf(i), remoteDeviceInfo));
                    }
                    arrayList.add(DialMediaRouteProvider.this.getRouteDescriptorForDevice(remoteDeviceInfo));
                }
                if (DialMediaRouteProvider.this.mProvideActiveRoute) {
                    MediaRouter.RouteInfo selectedRoute = MediaRouter.getInstance(DialMediaRouteProvider.this.getContext()).getSelectedRoute();
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        MediaRouteDescriptor mediaRouteDescriptor = (MediaRouteDescriptor) it.next();
                        if (!TextUtils.isEmpty(DialMediaRouteProvider.this.mActiveRouteId) && DialMediaRouteProvider.this.mActiveRouteId.equals(mediaRouteDescriptor.getId())) {
                            if (DialMediaRouteProvider.LOGV) {
                                String valueOf = String.valueOf(DialMediaRouteProvider.this.mActiveRouteId);
                                Log.v("DIAL:MRP", valueOf.length() != 0 ? "Current route already present: ".concat(valueOf) : new String("Current route already present: "));
                            }
                            z = false;
                        }
                    }
                    if (z) {
                        if (DialMediaRouteProvider.LOGV) {
                            String valueOf2 = String.valueOf(DialMediaRouteProvider.this.mActiveRouteId);
                            Log.v("DIAL:MRP", valueOf2.length() != 0 ? "Creating dummy route: ".concat(valueOf2) : new String("Creating dummy route: "));
                        }
                        MediaRouteDescriptor dummyRouteDescriptorForCurrentRoute = DialMediaRouteProvider.this.getDummyRouteDescriptorForCurrentRoute(selectedRoute);
                        if (dummyRouteDescriptorForCurrentRoute == null) {
                            if (DialMediaRouteProvider.LOGV) {
                                String valueOf3 = String.valueOf(DialMediaRouteProvider.this.mActiveRouteId);
                                Log.v("DIAL:MRP", valueOf3.length() != 0 ? "Error creating dummy route descriptor: ".concat(valueOf3) : new String("Error creating dummy route descriptor: "));
                            }
                        } else {
                            arrayList.add(dummyRouteDescriptorForCurrentRoute);
                        }
                    }
                }
                DialMediaRouteProvider.this.setDescriptor(new MediaRouteProviderDescriptor.Builder().addRoutes(arrayList).build());
            }
        });
    }

    private void unpublishRoute(final String routeId) {
        MediaRouteProviderDescriptor descriptor = getDescriptor();
        if (descriptor == null) {
            String valueOf = String.valueOf(routeId);
            Log.e("DIAL:MRP", valueOf.length() != 0 ? "Not unpublishing route because there are no routes: ".concat(valueOf) : new String("Not unpublishing route because there are no routes: "));
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<MediaRouteDescriptor> routes = descriptor.getRoutes();
        for (MediaRouteDescriptor mediaRouteDescriptor : routes) {
            if (!mediaRouteDescriptor.getId().equals(routeId)) {
                arrayList.add(mediaRouteDescriptor);
            }
        }
        if (routes.size() == arrayList.size()) {
            String valueOf2 = String.valueOf(routeId);
            Log.e("DIAL:MRP", valueOf2.length() != 0 ? "Not unpublishing route because it doesn't exist: ".concat(valueOf2) : new String("Not unpublishing route because it doesn't exist: "));
            return;
        }
        String valueOf3 = String.valueOf(routeId);
        Log.i("DIAL:MRP", valueOf3.length() != 0 ? "Unpublishing route: ".concat(valueOf3) : new String("Unpublishing route: "));
        setDescriptor(new MediaRouteProviderDescriptor.Builder().addRoutes(arrayList).build());
    }

    private String getRouteDescription(RemoteDeviceInfo deviceInfo) {
        if (!TextUtils.isEmpty(deviceInfo.getModelName())) {
            return deviceInfo.getModelName();
        }
        if (!TextUtils.isEmpty(deviceInfo.getModelDescription())) {
            return deviceInfo.getModelDescription();
        }
        if (!TextUtils.isEmpty(deviceInfo.getManufacturer())) {
            return deviceInfo.getManufacturer();
        }
        return "";
    }

    private String getRouteName(RemoteDeviceInfo deviceInfo) {
        String name = deviceInfo.getName();
        if (Utils.isCloudQueueRouteNameSuffixEnabled(getContext())) {
            String cloudQueueRouteNameSuffix = Utils.getCloudQueueRouteNameSuffix(getContext());
            if (!TextUtils.isEmpty(cloudQueueRouteNameSuffix)) {
                String valueOf = String.valueOf(name);
                String valueOf2 = String.valueOf(cloudQueueRouteNameSuffix);
                return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            }
        }
        return name;
    }

    private String getRouteId(RemoteDeviceInfo deviceInfo) {
        if (!TextUtils.isEmpty(deviceInfo.getGroupId())) {
            return deviceInfo.getGroupId();
        }
        return deviceInfo.getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaRouteDescriptor getRouteDescriptorForDevice(final RemoteDeviceInfo deviceInfo) {
        boolean z;
        String routeId = getRouteId(deviceInfo);
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.music.dial.RemoteDevice", deviceInfo);
        MediaRouteProviderDescriptor descriptor = getDescriptor();
        int i = 0;
        if (descriptor != null) {
            for (MediaRouteDescriptor mediaRouteDescriptor : descriptor.getRoutes()) {
                if (mediaRouteDescriptor.getId().equals(routeId)) {
                    i = mediaRouteDescriptor.getVolume();
                    z = mediaRouteDescriptor.isConnecting();
                    break;
                }
            }
        }
        z = false;
        return getRouteDescriptorBuilderBase(routeId, getRouteName(deviceInfo)).setDescription(getRouteDescription(deviceInfo)).setVolume(i).setConnecting(z).setExtras(bundle).setDeviceType(2).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaRouteDescriptor getDummyRouteDescriptorForCurrentRoute(MediaRouter.RouteInfo route) {
        if (TextUtils.isEmpty(this.mActiveRouteId) || !this.mProvideActiveRoute) {
            return null;
        }
        return getRouteDescriptorBuilderBase(this.mActiveRouteId, route.getName()).setDescription(route.getDescription()).setVolume(this.mActiveRouteVolume).setExtras(route.getExtras()).build();
    }

    private MediaRouteDescriptor.Builder getRouteDescriptorBuilderBase(String id, String name) {
        return new MediaRouteDescriptor.Builder(id, name).setConnecting(false).setVolumeHandling(1).setVolume(0).setVolumeMax(100).setPlaybackType(1).setPlaybackStream(3).addControlFilters(CONTROL_FILTERS_DIAL).setEnabled(true);
    }
}
