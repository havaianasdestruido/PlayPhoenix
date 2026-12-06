package com.google.android.music.dial;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.dial.RemoteDeviceInfo;
import com.google.android.music.dial.RemoteService;
import com.google.android.music.dial.SsdpListener;
import com.google.android.music.dial.SsdpMessage;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.IOException;
import java.io.StringReader;
import java.net.Inet4Address;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URI;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public class RemoteDeviceManager implements Handler.Callback, SsdpListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DIAL_MRP_MANAGEMENT);
    private final Context mContext;
    private final ExecutorService mExecutorService;
    private final Handler mHandler;
    private final HandlerThread mHandlerThread;
    private final Listener mListener;
    private final String mSearchTarget;
    private final Map<String, SsdpClient> mSsdpClients = new HashMap();
    private final Set<String> mDiscoveredRoutes = new HashSet();
    private final Map<String, RemoteDeviceInfo> mPartialResponses = new HashMap();
    private final Map<String, RemoteDeviceInfo> mRouteDeviceInfoMap = Maps.newHashMap();

    /* loaded from: classes.dex */
    public interface Listener {

        /* loaded from: classes.dex */
        public enum ScanError {
            NO_NETWORK_INTERFACES_FOUND,
            SSDP_CLIENT_START_SCAN_ERROR,
            SSDP_CLIENT_SCAN_ERROR
        }

        void onAllDevicesOffline();

        void onDeviceOffline(RemoteDeviceInfo deviceInfo);

        void onDeviceOnline(RemoteDeviceInfo deviceInfo);

        void onScanError(ScanError error);
    }

    public RemoteDeviceManager(Context context, String searchTarget, Listener listener) {
        this.mContext = context;
        this.mSearchTarget = searchTarget;
        this.mListener = listener;
        HandlerThread handlerThread = new HandlerThread("RemoteDeviceManager");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper(), this);
        this.mExecutorService = MusicExecutors.newThreadPoolExecutorService(Utils.getRemoteDeviceManagerThreadpoolSize(context), new ThreadFactoryBuilder().setNameFormat("RemoteDeviceManager worker thread: %d").build());
    }

    public void startScan(boolean isActiveScan) {
        if (LOGV) {
            String valueOf = String.valueOf(this.mSearchTarget);
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "startScan ".concat(valueOf) : new String("startScan "));
        }
        stopDiscoveryScans();
        this.mHandler.sendEmptyMessage(isActiveScan ? 1 : 3);
    }

    public void stopScan() {
        if (LOGV) {
            String valueOf = String.valueOf(this.mSearchTarget);
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "stopScan ".concat(valueOf) : new String("stopScan "));
        }
        this.mHandler.removeMessages(4);
        this.mHandler.sendEmptyMessage(4);
    }

    public void clearRemoteDevices() {
        this.mHandler.sendEmptyMessage(11);
    }

    public void shutdown() {
        if (LOGV) {
            String valueOf = String.valueOf(this.mSearchTarget);
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "shutdown ".concat(valueOf) : new String("shutdown "));
        }
        this.mHandler.sendEmptyMessage(5);
        Utils.quitHandlerThread(this.mHandlerThread);
    }

    public List<RemoteDeviceInfo> getRemoteDeviceInfos() {
        ArrayList newArrayList;
        synchronized (this.mRouteDeviceInfoMap) {
            newArrayList = Lists.newArrayList(this.mRouteDeviceInfoMap.values());
        }
        return newArrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void markDeviceAsOffline(String deviceId) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(12, deviceId));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        switch (msg.what) {
            case 1:
                handleStartActiveScan();
                return true;
            case 2:
                handleRepeatActiveScan();
                return true;
            case 3:
                handleStartPassiveScan();
                return true;
            case 4:
                handleStopScan();
                return true;
            case 5:
                handleShutdown();
                return true;
            case 6:
                handleSsdpMessage((SsdpMessage) msg.obj);
                return true;
            case 7:
                handleScanError((SsdpListener.ScanError) msg.obj);
                return true;
            case 8:
                handleActiveRemoteDevice((RemoteDeviceInfo) msg.obj);
                return true;
            case 9:
                handleInactiveRemoteDevice((RemoteDeviceInfo) msg.obj);
                return true;
            case 10:
                handleOfflineDevices();
                return true;
            case 11:
                handleClearRemoteDevices();
                return true;
            case 12:
                handleMarkDeviceAsOffline((String) msg.obj);
                return true;
            default:
                String valueOf = String.valueOf(msg);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                sb.append("Unsupported message ");
                sb.append(valueOf);
                Log.e("DIAL:RemoteDeviceMgr", sb.toString());
                return false;
        }
    }

    private void handleStartActiveScan() {
        if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", String.format("handleStartActiveScan %s", this.mSearchTarget));
        }
        startScanInternal();
        this.mHandler.sendEmptyMessageDelayed(2, Utils.getScanIntervalMillis(this.mContext));
    }

    private void handleRepeatActiveScan() {
        if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", String.format("handleRepeatActiveScan %s", this.mSearchTarget));
        }
        handleOfflineDevices();
        startScanInternal();
        this.mHandler.sendEmptyMessageDelayed(2, Utils.getScanIntervalMillis(this.mContext));
    }

    private void handleStartPassiveScan() {
        if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", String.format("handleStartPassiveScan %s", this.mSearchTarget));
        }
        startScanInternal();
        this.mHandler.sendEmptyMessageDelayed(10, Utils.getScanIntervalMillis(this.mContext));
    }

    private void handleStopScan() {
        if (LOGV) {
            String valueOf = String.valueOf(this.mSearchTarget);
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "handleStopScan ".concat(valueOf) : new String("handleStopScan "));
        }
        stopDiscoveryScans();
    }

    private void stopDiscoveryScans() {
        this.mHandler.removeMessages(1);
        this.mHandler.removeMessages(2);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(10);
    }

    private void handleShutdown() {
        if (LOGV) {
            String valueOf = String.valueOf(this.mSearchTarget);
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "handleShutdown ".concat(valueOf) : new String("handleShutdown "));
        }
        stopDiscoveryScans();
        for (Map.Entry<String, SsdpClient> entry : this.mSsdpClients.entrySet()) {
            String key = entry.getKey();
            try {
                entry.getValue().shutdown();
            } catch (IOException e) {
                String valueOf2 = String.valueOf(key);
                Log.e("DIAL:RemoteDeviceMgr", valueOf2.length() != 0 ? "Error while stopping SsdpClient scan for interface ".concat(valueOf2) : new String("Error while stopping SsdpClient scan for interface "), e);
            }
        }
        this.mSsdpClients.clear();
        this.mExecutorService.shutdown();
    }

    private void startScanInternal() {
        SsdpClient remove;
        if (LOGV) {
            String valueOf = String.valueOf(this.mSearchTarget);
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "startScanInternal ".concat(valueOf) : new String("startScanInternal "));
        }
        this.mDiscoveredRoutes.clear();
        this.mPartialResponses.clear();
        Map<String, NetworkInterface> networkInterfaces = getNetworkInterfaces();
        if (Utils.getMsearchBroadcastEnabled(this.mContext)) {
            networkInterfaces.put("com.google.android.music.dial.limited_broadcast", null);
        }
        if (networkInterfaces.isEmpty()) {
            Log.e("DIAL:RemoteDeviceMgr", "No network interfaces found.");
            Listener listener = this.mListener;
            if (listener != null) {
                listener.onScanError(Listener.ScanError.NO_NETWORK_INTERFACES_FOUND);
                return;
            }
            return;
        }
        for (Map.Entry<String, NetworkInterface> entry : networkInterfaces.entrySet()) {
            String key = entry.getKey();
            if (!this.mSsdpClients.containsKey(key)) {
                SsdpClient ssdpClient = new SsdpClient(this.mContext, entry.getValue(), this.mSearchTarget, this);
                if (!ssdpClient.initialize()) {
                    String valueOf2 = String.valueOf(key);
                    Log.e("DIAL:RemoteDeviceMgr", valueOf2.length() != 0 ? "Error initializing SsdpClient for ".concat(valueOf2) : new String("Error initializing SsdpClient for "));
                } else {
                    this.mSsdpClients.put(key, ssdpClient);
                }
            }
        }
        for (String str : networkInterfaces.keySet()) {
            if (!this.mSsdpClients.containsKey(str) && (remove = this.mSsdpClients.remove(str)) != null) {
                try {
                    remove.shutdown();
                } catch (IOException e) {
                    String valueOf3 = String.valueOf(str);
                    Log.e("DIAL:RemoteDeviceMgr", valueOf3.length() != 0 ? "Error shutting down SsdpClient for ".concat(valueOf3) : new String("Error shutting down SsdpClient for "));
                }
            }
        }
        for (Map.Entry<String, SsdpClient> entry2 : this.mSsdpClients.entrySet()) {
            if (LOGV) {
                String valueOf4 = String.valueOf(entry2.getKey());
                Log.v("DIAL:RemoteDeviceMgr", valueOf4.length() != 0 ? "Starting scan on interface ".concat(valueOf4) : new String("Starting scan on interface "));
            }
            entry2.getValue().startScan();
        }
    }

    @Override // com.google.android.music.dial.SsdpListener
    public void onSsdpMessage(final SsdpMessage message) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(6, message));
    }

    @Override // com.google.android.music.dial.SsdpListener
    public void onScanError(SsdpListener.ScanError error) {
        if (LOGV) {
            String valueOf = String.valueOf(error.name());
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "onScanError ".concat(valueOf) : new String("onScanError "));
        }
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(7, error));
    }

    private void handleSsdpMessage(final SsdpMessage message) {
        int i = AnonymousClass2.$SwitchMap$com$google$android$music$dial$SsdpMessage$MessageType[message.getMessageType().ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                String firstHeaderValue = message.getFirstHeaderValue("NTS");
                if ("ssdp:byebye".equals(firstHeaderValue)) {
                    z = false;
                } else if (!"ssdp:alive".equals(firstHeaderValue)) {
                    if (LOGV) {
                        String valueOf = String.valueOf(firstHeaderValue);
                        Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "handleSsdpMessage: Ignoring notification with unexpected NTS ".concat(valueOf) : new String("handleSsdpMessage: Ignoring notification with unexpected NTS "));
                        return;
                    }
                    return;
                }
                if (!message.matchesNotificationType(this.mSearchTarget)) {
                    if (LOGV) {
                        String notificationType = message.getNotificationType();
                        StringBuilder sb = new StringBuilder(String.valueOf(notificationType).length() + 60);
                        sb.append("handleSsdpMessage: Ignoring unsupported notification type [");
                        sb.append(notificationType);
                        sb.append("]");
                        Log.v("DIAL:RemoteDeviceMgr", sb.toString());
                        return;
                    }
                    return;
                }
            } else if (i == 3) {
                if (LOGV) {
                    Log.v("DIAL:RemoteDeviceMgr", "handleSsdpMessage: Ignoring M-SEARCH request.");
                    return;
                }
                return;
            }
        } else if (!message.matchesSearchTarget(this.mSearchTarget)) {
            if (LOGV) {
                String searchTarget = message.getSearchTarget();
                StringBuilder sb2 = new StringBuilder(String.valueOf(searchTarget).length() + 56);
                sb2.append("handleSsdpMessage: Ignoring unsupported search target [");
                sb2.append(searchTarget);
                sb2.append("]");
                Log.v("DIAL:RemoteDeviceMgr", sb2.toString());
                return;
            }
            return;
        }
        if (LOGV) {
            String valueOf2 = String.valueOf(message.toString());
            Log.v("DIAL:RemoteDeviceMgr", valueOf2.length() != 0 ? "handleSsdpMessage: ".concat(valueOf2) : new String("handleSsdpMessage: "));
        }
        final String firstHeaderValue2 = message.getFirstHeaderValue("USN");
        if (TextUtils.isEmpty(firstHeaderValue2)) {
            Log.d("DIAL:RemoteDeviceMgr", "handleSsdpMessage: Ignoring message without USN.");
        } else if (z) {
            if (LOGV) {
                String valueOf3 = String.valueOf(firstHeaderValue2);
                Log.v("DIAL:RemoteDeviceMgr", valueOf3.length() != 0 ? "handleSsdpMessage: device is active.  usn: ".concat(valueOf3) : new String("handleSsdpMessage: device is active.  usn: "));
            }
            final RemoteDeviceInfo.Builder builder = new RemoteDeviceInfo.Builder();
            builder.setDeviceId(firstHeaderValue2);
            setSonosInfo(message, builder);
            RemoteDeviceInfo build = builder.build();
            final boolean isGroupCoordinator = build.getIsGroupCoordinator();
            if (isGroupCoordinator) {
                RemoteDeviceInfo remoteDeviceInfo = this.mPartialResponses.get(firstHeaderValue2);
                if (remoteDeviceInfo == null) {
                    if (LOGV) {
                        String valueOf4 = String.valueOf(firstHeaderValue2);
                        Log.v("DIAL:RemoteDeviceMgr", valueOf4.length() != 0 ? "handleSsdpMessage: Device description fetch not yet started for usn: ".concat(valueOf4) : new String("handleSsdpMessage: Device description fetch not yet started for usn: "));
                    }
                    this.mPartialResponses.put(firstHeaderValue2, build);
                } else if (remoteDeviceInfo.equals(build)) {
                    if (LOGV) {
                        String valueOf5 = String.valueOf(firstHeaderValue2);
                        Log.v("DIAL:RemoteDeviceMgr", valueOf5.length() != 0 ? "handleSsdpMessage: Device description fetch already started for usn: ".concat(valueOf5) : new String("handleSsdpMessage: Device description fetch already started for usn: "));
                        return;
                    }
                    return;
                } else if (LOGV) {
                    String valueOf6 = String.valueOf(firstHeaderValue2);
                    Log.v("DIAL:RemoteDeviceMgr", valueOf6.length() != 0 ? "handleSsdpMessage: Partial device info not same for usn: ".concat(valueOf6) : new String("handleSsdpMessage: Partial device info not same for usn: "));
                }
                this.mExecutorService.execute(new Runnable() { // from class: com.google.android.music.dial.RemoteDeviceManager.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (isGroupCoordinator) {
                            if (!RemoteDeviceManager.getDescriptionFromDevice(RemoteDeviceManager.this.mContext, firstHeaderValue2, message, builder)) {
                                String valueOf7 = String.valueOf(firstHeaderValue2);
                                Log.w("DIAL:RemoteDeviceMgr", valueOf7.length() != 0 ? "Error getting description for usn: ".concat(valueOf7) : new String("Error getting description for usn: "));
                            }
                            RemoteDeviceInfo build2 = builder.build();
                            if (!RemoteDeviceManager.this.validRemoteDeviceInfo(build2)) {
                                String valueOf8 = String.valueOf(build2);
                                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf8).length() + 35);
                                sb3.append("Ignoring invalid RemoteDeviceInfo: ");
                                sb3.append(valueOf8);
                                Log.w("DIAL:RemoteDeviceMgr", sb3.toString());
                                return;
                            }
                            RemoteDeviceManager.this.mHandler.sendMessage(RemoteDeviceManager.this.mHandler.obtainMessage(8, build2));
                        }
                    }
                });
            } else if (!validRemoteDeviceInfo(build)) {
                String valueOf7 = String.valueOf(build);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf7).length() + 43);
                sb3.append("Ignoring invalid partial RemoteDeviceInfo: ");
                sb3.append(valueOf7);
                Log.w("DIAL:RemoteDeviceMgr", sb3.toString());
            } else {
                Handler handler = this.mHandler;
                handler.sendMessage(handler.obtainMessage(9, build));
            }
        } else {
            if (LOGV) {
                String valueOf8 = String.valueOf(firstHeaderValue2);
                Log.v("DIAL:RemoteDeviceMgr", valueOf8.length() != 0 ? "handleSsdpMessage: device is not active.  usn: ".concat(valueOf8) : new String("handleSsdpMessage: device is not active.  usn: "));
            }
            RemoteDeviceInfo removeRemoteDeviceInfo = removeRemoteDeviceInfo(firstHeaderValue2);
            if (removeRemoteDeviceInfo != null) {
                Handler handler2 = this.mHandler;
                handler2.sendMessage(handler2.obtainMessage(9, removeRemoteDeviceInfo));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.dial.RemoteDeviceManager$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$dial$SsdpMessage$MessageType;

        static {
            int[] iArr = new int[SsdpMessage.MessageType.values().length];
            $SwitchMap$com$google$android$music$dial$SsdpMessage$MessageType = iArr;
            try {
                iArr[SsdpMessage.MessageType.REPLY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$SsdpMessage$MessageType[SsdpMessage.MessageType.NOTIFY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$dial$SsdpMessage$MessageType[SsdpMessage.MessageType.MSEARCH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validRemoteDeviceInfo(RemoteDeviceInfo device) {
        return (TextUtils.isEmpty(device.getDeviceId()) || device.getApplicationUrl() == null || TextUtils.isEmpty(device.getGroupId()) || TextUtils.isEmpty(device.getHouseholdId())) ? false : true;
    }

    private void handleScanError(SsdpListener.ScanError error) {
        if (LOGV) {
            String valueOf = String.valueOf(error.name());
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "handleScanError: ".concat(valueOf) : new String("handleScanError: "));
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onScanError(Listener.ScanError.SSDP_CLIENT_SCAN_ERROR);
        }
    }

    private void handleActiveRemoteDevice(RemoteDeviceInfo device) {
        String deviceId = device.getDeviceId();
        if (LOGV) {
            String valueOf = String.valueOf(device);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("handleActiveRemoteDevice ");
            sb.append(valueOf);
            Log.v("DIAL:RemoteDeviceMgr", sb.toString());
        }
        addRemoteDeviceInfo(deviceId, device);
        this.mDiscoveredRoutes.add(deviceId);
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onDeviceOnline(device);
        }
    }

    private void handleInactiveRemoteDevice(RemoteDeviceInfo device) {
        Listener listener;
        String deviceId = device.getDeviceId();
        if (LOGV) {
            String valueOf = String.valueOf(device);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("handleInactiveRemoteDevice ");
            sb.append(valueOf);
            Log.v("DIAL:RemoteDeviceMgr", sb.toString());
        }
        RemoteDeviceInfo removeRemoteDeviceInfo = removeRemoteDeviceInfo(deviceId);
        if (removeRemoteDeviceInfo != null && (listener = this.mListener) != null) {
            listener.onDeviceOffline(removeRemoteDeviceInfo);
        }
    }

    private void handleMarkDeviceAsOffline(String id) {
        if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "handleMarkDeviceAsOffline");
        }
        String str = null;
        if (this.mDiscoveredRoutes.contains(id)) {
            str = id;
        } else {
            Iterator<RemoteDeviceInfo> it = getRemoteDeviceInfos().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RemoteDeviceInfo next = it.next();
                String groupId = next.getGroupId();
                if (!TextUtils.isEmpty(groupId) && groupId.equals(id)) {
                    str = next.getDeviceId();
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            String valueOf = String.valueOf(id);
            Log.e("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "Could not mark device as offline, device doesn't exist: ".concat(valueOf) : new String("Could not mark device as offline, device doesn't exist: "));
            return;
        }
        this.mDiscoveredRoutes.remove(str);
        handleOfflineDevices();
    }

    private void handleOfflineDevices() {
        if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "handleOfflineDevices");
        }
        HashSet<String> newHashSet = Sets.newHashSet();
        for (String str : getRemoteDeviceNames()) {
            if (!this.mDiscoveredRoutes.contains(str)) {
                if (LOGV) {
                    String valueOf = String.valueOf(str);
                    Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "Marking offline ".concat(valueOf) : new String("Marking offline "));
                }
                newHashSet.add(str);
            }
        }
        if (this.mListener != null) {
            for (String str2 : newHashSet) {
                RemoteDeviceInfo removeRemoteDeviceInfo = removeRemoteDeviceInfo(str2);
                if (removeRemoteDeviceInfo != null) {
                    this.mListener.onDeviceOffline(removeRemoteDeviceInfo);
                }
            }
        }
        if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "handleOfflineDevices - done.");
        }
    }

    private void handleClearRemoteDevices() {
        if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "handleClearRemoteDevices");
        }
        synchronized (this.mRouteDeviceInfoMap) {
            this.mRouteDeviceInfoMap.clear();
            this.mListener.onAllDevicesOffline();
        }
    }

    private Set<String> getRemoteDeviceNames() {
        Set<String> keySet;
        synchronized (this.mRouteDeviceInfoMap) {
            keySet = this.mRouteDeviceInfoMap.keySet();
        }
        return keySet;
    }

    private void addRemoteDeviceInfo(String key, RemoteDeviceInfo device) {
        synchronized (this.mRouteDeviceInfoMap) {
            this.mRouteDeviceInfoMap.put(key, device);
        }
    }

    private RemoteDeviceInfo removeRemoteDeviceInfo(String key) {
        RemoteDeviceInfo remove;
        synchronized (this.mRouteDeviceInfoMap) {
            remove = this.mRouteDeviceInfoMap.remove(key);
        }
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getDescriptionFromDevice(Context context, String usn, SsdpMessage message, RemoteDeviceInfo.Builder deviceBuilder) {
        HttpResponse httpResponse;
        HttpResponse httpResponse2;
        if (!Utils.getSsdpDeviceDescriptionFetchEnabled(context)) {
            if (LOGV) {
                Log.v("DIAL:RemoteDeviceMgr", "Device description fetching form remote device is disabled.");
            }
            return true;
        }
        String firstHeaderValue = message.getFirstHeaderValue("LOCATION");
        if (TextUtils.isEmpty(firstHeaderValue)) {
            Log.w("DIAL:RemoteDeviceMgr", "Invalid location.  Will not fetch device description");
            return false;
        }
        if (LOGV) {
            String valueOf = String.valueOf(firstHeaderValue);
            Log.v("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "Getting device description from ".concat(valueOf) : new String("Getting device description from "));
        }
        HttpClient newHttpClient = newHttpClient(context);
        HttpResponse httpResponse3 = null;
        try {
            httpResponse = new HttpGet(new URI(firstHeaderValue));
            try {
                HttpResponse execute = newHttpClient.execute(httpResponse);
                if (execute == null) {
                    String valueOf2 = String.valueOf(firstHeaderValue);
                    Log.e("DIAL:RemoteDeviceMgr", valueOf2.length() != 0 ? "Error getting device description from ".concat(valueOf2) : new String("Error getting device description from "));
                    releaseResponse(httpResponse, execute);
                    return false;
                }
                if (LOGV) {
                    String valueOf3 = String.valueOf(firstHeaderValue);
                    Log.v("DIAL:RemoteDeviceMgr", valueOf3.length() != 0 ? "Got device description response from ".concat(valueOf3) : new String("Got device description response from "));
                }
                StatusLine statusLine = execute.getStatusLine();
                if (statusLine == null) {
                    String valueOf4 = String.valueOf(firstHeaderValue);
                    Log.e("DIAL:RemoteDeviceMgr", valueOf4.length() != 0 ? "Invalid status line in device description HTTP response from ".concat(valueOf4) : new String("Invalid status line in device description HTTP response from "));
                    releaseResponse(httpResponse, execute);
                    return false;
                }
                int statusCode = statusLine.getStatusCode();
                if (statusCode == 200) {
                    setRemoteDeviceInfoFromHttpResponse(usn, message, execute, deviceBuilder);
                    releaseResponse(httpResponse, execute);
                    return true;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(firstHeaderValue).length() + 63);
                sb.append("Device description HTTP request failed for ");
                sb.append(firstHeaderValue);
                sb.append(" Status: ");
                sb.append(statusCode);
                Log.e("DIAL:RemoteDeviceMgr", sb.toString());
                releaseResponse(httpResponse, execute);
                return false;
            } catch (Exception e) {
                e = e;
                httpResponse2 = null;
                httpResponse3 = httpResponse;
                try {
                    String valueOf5 = String.valueOf(firstHeaderValue);
                    Log.e("DIAL:RemoteDeviceMgr", valueOf5.length() != 0 ? "Fatal error while getting device description from ".concat(valueOf5) : new String("Fatal error while getting device description from "), e);
                    releaseResponse(httpResponse3, httpResponse2);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    httpResponse = httpResponse3;
                    httpResponse3 = httpResponse2;
                    releaseResponse(httpResponse, httpResponse3);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                releaseResponse(httpResponse, httpResponse3);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpResponse2 = null;
        } catch (Throwable th3) {
            th = th3;
            httpResponse = null;
        }
    }

    private static void setRemoteDeviceInfoFromHttpResponse(String usn, SsdpMessage message, HttpResponse response, RemoteDeviceInfo.Builder deviceBuilder) throws XmlPullParserException, IOException {
        Header firstHeader = response.getFirstHeader("application-url");
        if (firstHeader != null) {
            String trim = firstHeader.getValue().trim();
            if (trim.endsWith("/")) {
                trim = trim.substring(0, trim.length() - 1);
            }
            if (!TextUtils.isEmpty(trim)) {
                deviceBuilder.setApplicationUrl(Uri.parse(trim));
            } else if (LOGV) {
                Log.v("DIAL:RemoteDeviceMgr", "Invalid application URL found in device description response.");
            }
        } else if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "Application URL header not found in device description response.");
        }
        HttpEntity entity = response.getEntity();
        if (entity != null) {
            String entityUtils = EntityUtils.toString(entity);
            if (!TextUtils.isEmpty(entityUtils)) {
                setRemoteDeviceInfoFromDescription(entityUtils, deviceBuilder.getApplicationUrl().toString(), deviceBuilder);
            } else if (LOGV) {
                Log.v("DIAL:RemoteDeviceMgr", "Ignoring null or empty device description response.");
            }
        } else if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "Device description in response is null.");
        }
    }

    private static void setRemoteDeviceInfoFromDescription(String description, String appUrl, RemoteDeviceInfo.Builder deviceBuilder) throws XmlPullParserException, IOException {
        XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
        newInstance.setNamespaceAware(true);
        XmlPullParser newPullParser = newInstance.newPullParser();
        newPullParser.setInput(new StringReader(description));
        String str = "";
        RemoteService.Builder builder = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType != 0) {
                if (eventType == 2) {
                    if (!newPullParser.getName().equals(NotificationCompat.CATEGORY_SERVICE)) {
                        str = "";
                    } else {
                        builder = new RemoteService.Builder();
                        str = "";
                    }
                } else if (eventType == 3) {
                    String name = newPullParser.getName();
                    if (name.equalsIgnoreCase("deviceType")) {
                        deviceBuilder.setDeviceType(str);
                    } else if (name.equalsIgnoreCase("friendlyName")) {
                        deviceBuilder.setFriendlyName(str);
                    } else if (name.equalsIgnoreCase("manufacturer")) {
                        deviceBuilder.setManufacturer(str);
                    } else if (name.equalsIgnoreCase("manufacturerUrl")) {
                        deviceBuilder.setManufacturerUrl(Uri.parse(str));
                    } else if (name.equalsIgnoreCase("modelDescription")) {
                        deviceBuilder.setModelDescription(str);
                    } else if (name.equalsIgnoreCase("modelName")) {
                        deviceBuilder.setModelName(str);
                    } else if (name.equalsIgnoreCase("modelNumber")) {
                        deviceBuilder.setModelNumber(str);
                    } else if (name.equalsIgnoreCase("serialNumber")) {
                        deviceBuilder.setSerialNumber(str);
                    } else if (name.equalsIgnoreCase("udn")) {
                        if (str.toLowerCase().startsWith("uuid:")) {
                            deviceBuilder.setUniqueDeviceName(str.substring("uuid:".length()));
                        }
                    } else if (name.equalsIgnoreCase(NotificationCompat.CATEGORY_SERVICE) && builder != null) {
                        deviceBuilder.addRemoteService(builder.build());
                        builder = null;
                    } else if (name.equalsIgnoreCase("serviceType") && builder != null) {
                        builder.setServiceType(str);
                    } else if (name.equalsIgnoreCase("serviceId") && builder != null) {
                        builder.setServiceId(str);
                    } else if (name.equalsIgnoreCase("SCPDUrl") && builder != null) {
                        String valueOf = String.valueOf(appUrl);
                        String valueOf2 = String.valueOf(str);
                        builder.setScpdUrl(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
                    } else if (name.equalsIgnoreCase("controlURL") && builder != null) {
                        String valueOf3 = String.valueOf(appUrl);
                        String valueOf4 = String.valueOf(str);
                        builder.setControlUrl(valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3));
                    } else if (name.equalsIgnoreCase("eventSubURL") && builder != null) {
                        String valueOf5 = String.valueOf(appUrl);
                        String valueOf6 = String.valueOf(str);
                        builder.setEventSubUrl(valueOf6.length() != 0 ? valueOf5.concat(valueOf6) : new String(valueOf5));
                    }
                } else if (eventType == 4) {
                    String valueOf7 = String.valueOf(str);
                    String valueOf8 = String.valueOf(newPullParser.getText());
                    str = valueOf8.length() != 0 ? valueOf7.concat(valueOf8) : new String(valueOf7);
                }
            }
        }
    }

    private static void setSonosInfo(SsdpMessage message, RemoteDeviceInfo.Builder deviceBuilder) {
        String firstHeaderValue = message.getFirstHeaderValue("groupinfo.smartspeaker.audio");
        if (!TextUtils.isEmpty(firstHeaderValue)) {
            SonosGroupInfo fromString = SonosGroupInfo.fromString(firstHeaderValue);
            if (fromString != null) {
                deviceBuilder.setGroupId(fromString.getGroupId());
                deviceBuilder.setGroupName(fromString.getGroupName());
                deviceBuilder.setIsGroupCoordinator(fromString.getIsGroupCoordinator());
            } else {
                String valueOf = String.valueOf(firstHeaderValue);
                Log.w("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "Invalid Sonos group info.  Ignoring ".concat(valueOf) : new String("Invalid Sonos group info.  Ignoring "));
            }
        } else if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "Group info header not found or is empty.");
        }
        String firstHeaderValue2 = message.getFirstHeaderValue("household.smartspeaker.audio");
        if (!TextUtils.isEmpty(firstHeaderValue2)) {
            deviceBuilder.setHouseholdId(firstHeaderValue2);
        } else if (LOGV) {
            Log.v("DIAL:RemoteDeviceMgr", "Household header not found or is empty.");
        }
        String appUrl = getAppUrl(message);
        if (!TextUtils.isEmpty(appUrl)) {
            deviceBuilder.setApplicationUrl(Uri.parse(appUrl));
        }
    }

    private static String getAppUrl(SsdpMessage message) {
        String firstHeaderValue = message.getFirstHeaderValue("websock.smartspeaker.audio");
        if (TextUtils.isEmpty(firstHeaderValue)) {
            Log.w("DIAL:RemoteDeviceMgr", "Application URL not found or is empty in custom header.");
            return null;
        } else if (firstHeaderValue.endsWith("/")) {
            return firstHeaderValue.substring(0, firstHeaderValue.length() - 1);
        } else {
            return firstHeaderValue;
        }
    }

    private static HttpClient newHttpClient(Context context) {
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
        HttpParams params = defaultHttpClient.getParams();
        HttpConnectionParams.setConnectionTimeout(params, Utils.getSsdpDeviceDescriptionHttpConnectionTimeoutMillis(context));
        HttpConnectionParams.setSoTimeout(params, Utils.getSsdpDeviceDescriptionHttpSocketTimeoutMillis(context));
        defaultHttpClient.setHttpRequestRetryHandler(new DefaultHttpRequestRetryHandler(Utils.getSsdpDeviceDescriptionFetchNumAttempts(context), true));
        return defaultHttpClient;
    }

    private static void releaseResponse(HttpUriRequest request, HttpResponse response) {
        if (response != null) {
            HttpEntity entity = response.getEntity();
            if (entity != null) {
                try {
                    entity.consumeContent();
                } catch (IOException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("DIAL:RemoteDeviceMgr", valueOf.length() != 0 ? "Error consuming entity. ".concat(valueOf) : new String("Error consuming entity. "));
                }
            }
        } else if (request != null) {
            request.abort();
        }
    }

    private static Map<String, NetworkInterface> getNetworkInterfaces() {
        HashMap newHashMap = Maps.newHashMap();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface nextElement = networkInterfaces.nextElement();
                    if (nextElement.isUp() && !nextElement.isLoopback() && !nextElement.isPointToPoint() && nextElement.supportsMulticast()) {
                        for (InterfaceAddress interfaceAddress : nextElement.getInterfaceAddresses()) {
                            if (interfaceAddress.getAddress() instanceof Inet4Address) {
                                newHashMap.put(nextElement.getName(), nextElement);
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            Log.e("DIAL:RemoteDeviceMgr", "Exception while getting network interfaces", e);
            newHashMap.clear();
        }
        return newHashMap;
    }
}
