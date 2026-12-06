package com.google.android.music.cast;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.widget.Toast;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gsf.Gservices;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.R;
import com.google.android.music.cast.CastNotificationLifecycle;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.download.RequestSigningUtil;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class CastUtils {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST_REMOTE);
    public static final ComponentName CAST_V2_COMPONENT_NAME = new ComponentName("com.google.android.gms", "com.google.android.gms.cast.media.CastMediaRouteProviderService");
    public static final ComponentName DIAL_MRP_COMPONENT_NAME = new ComponentName("com.google.android.music", "com.google.android.music.dial.DialMediaRouteProviderService");
    public static final ComponentName SONOS_MRP_PROVIDER_COMPONENT_NAME = new ComponentName("com.sonos.acr", "com.sonos.acr.media.SonosRouteProviderService");

    public static String getRouteInfoDebugString(MediaRouter.RouteInfo routeInfo) {
        if (routeInfo == null) {
            return "null";
        }
        MediaRouter.ProviderInfo provider = routeInfo.getProvider();
        Object[] objArr = new Object[3];
        objArr[0] = routeInfo.getName();
        objArr[1] = routeInfo.getId();
        objArr[2] = provider != null ? provider.getPackageName() : "null";
        return String.format("name=%s, id=%s, provider=%s", objArr);
    }

    public static void showInvalidRouteSelectedToast(Context context, MediaRouter.RouteInfo route) {
        String valueOf = String.valueOf(getRouteInfoDebugString(route));
        Log.e("CastUtils", valueOf.length() != 0 ? "Rejecting unacceptable route: ".concat(valueOf) : new String("Rejecting unacceptable route: "));
        Toast.makeText(context, String.format(context.getString(R.string.route_not_allowed_message), route.getName()), 0).show();
    }

    public static String getCastNotificationString(Context context, CastNotificationLifecycle.NotificationState notificationState) {
        if (notificationState == null || !notificationState.shouldShowNotification()) {
            return "";
        }
        if (notificationState.getState() == CastNotificationLifecycle.State.RECONNECTING) {
            return context.getString(R.string.cast_reconnecting_to, notificationState.getRouteName().get());
        }
        if (notificationState.getState() != CastNotificationLifecycle.State.DISCONNECTED) {
            return "";
        }
        return context.getString(R.string.cast_disconnected_from, notificationState.getRouteName().get());
    }

    public static boolean isRemoteControlIntentRoute(Context context, MediaRouter.RouteInfo route) {
        boolean z;
        if (ConfigUtils.enableGmsOrlaCastWorkaround() && isAtLeastGmsOrla(context)) {
            z = route.supportsControlCategory("com.google.android.gms.cast.CATEGORY_CAST");
        } else {
            z = false;
        }
        return route.supportsControlCategory("android.media.intent.category.REMOTE_PLAYBACK") || route.supportsControlCategory(getCastV2Selector(context)) || z;
    }

    public static boolean isCasting(Context context) {
        MusicUtils.assertMainThread();
        if (context == null) {
            return false;
        }
        return isRemoteControlIntentRoute(context, MediaRouter.getInstance(context).getSelectedRoute());
    }

    public static boolean isCastV2Route(MediaRouter.RouteInfo route) {
        return doesRouteHaveComponentName(route, CAST_V2_COMPONENT_NAME);
    }

    public static String getCastV2AppId(Context context) {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(context, obj).getCastAppId();
        } catch (Exception e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
            sb.append("Failed to retrieve castAppId from preferences: ");
            sb.append(valueOf);
            Log.w("CastUtils", sb.toString());
            return getDefaultCastV2AppId(context);
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static String getDefaultCastV2AppId(Context context) {
        return Gservices.getString(context.getContentResolver(), "music_cast_v2_app_id", "F05C50C9");
    }

    public static String getCastV2Selector(Context context) {
        String valueOf = String.valueOf("com.google.android.gms.cast.CATEGORY_CAST_REMOTE_PLAYBACK/");
        String valueOf2 = String.valueOf(getCastV2AppId(context));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static MediaRouteSelector getMediaRouteSelector(Context context) {
        return new MediaRouteSelector.Builder().addControlCategory("android.media.intent.category.LIVE_AUDIO").addControlCategory("android.media.intent.category.REMOTE_PLAYBACK").addControlCategory(getCastV2Selector(context)).build();
    }

    public static boolean isChromecastCloudQueueEnabled(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = true;
        boolean z2 = Gservices.getBoolean(contentResolver, "music_enable_chromecast_cloud_queue_4", true);
        boolean z3 = Gservices.getBoolean(contentResolver, "music_enable_woodstock_chromecast_cloud_queue_4", true);
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            boolean isNautilusEnabled = musicPreferences.isNautilusEnabled();
            boolean isWoodstockEnabled = musicPreferences.isWoodstockEnabled();
            if ((!z2 || (!isNautilusEnabled && isWoodstockEnabled)) && (!z3 || !isWoodstockEnabled)) {
                z = false;
            }
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static boolean isDialCloudQueueEnabled(Context context) {
        boolean z = true;
        boolean z2 = Gservices.getBoolean(context.getContentResolver(), "music_enable_dial_cloud_queue_4", true);
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            boolean isNautilusEnabled = musicPreferences.isNautilusEnabled();
            boolean isWoodstockEnabled = musicPreferences.isWoodstockEnabled();
            if (!z2 || (!isNautilusEnabled && isWoodstockEnabled)) {
                z = false;
            }
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static String getCloudQueueUrlForReceiver(Context context) {
        String uri = new Uri.Builder().scheme("https").authority(Gservices.getString(context.getContentResolver(), "music_cloud_queue_url_authority", "www.googleapis.com")).appendPath("musicqueue").appendPath("v1.0").build().toString();
        return uri.endsWith("/") ? uri : String.valueOf(uri).concat("/");
    }

    private static String getCwplayBaseUrlForReceiver(Context context) {
        String valueOf = String.valueOf(getCloudQueueUrlForReceiver(context));
        String valueOf2 = String.valueOf("cwplay");
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static String generateMplayUrl(Context context, boolean fromUserAction, String sourceId, int sourceType, int deviceVersion) {
        String valueOf = String.valueOf(MusicUrl.forMplay(context));
        String valueOf2 = String.valueOf(generatePlayQueryString(context, fromUserAction, sourceId, sourceType, deviceVersion));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static String generateFplayUrl(Context context, boolean fromUserAction, String sourceId, int sourceType, int deviceVersion) {
        String valueOf = String.valueOf(MusicUrl.forFplay(context));
        String valueOf2 = String.valueOf(generatePlayQueryString(context, fromUserAction, sourceId, sourceType, deviceVersion));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static String generateWplayUrl(Context context, boolean fromUserAction, String sourceId, int sourceType, int deviceVersion, String wentryId, String sessionToken) {
        String valueOf = String.valueOf(MusicUrl.forWplay(context));
        String valueOf2 = String.valueOf(generatePlayQueryString(context, fromUserAction, sourceId, sourceType, deviceVersion) + "&wentryid=" + wentryId + "&sesstok=" + URLEncoder.encode(sessionToken));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static String generateCwplayUrl(Context context, boolean fromUserAction, String sourceId, int sourceType, int deviceVersion, String itemId, String wentryId, String sessionToken) {
        Preconditions.checkNotNull(sourceId);
        Preconditions.checkNotNull(itemId);
        Preconditions.checkNotNull(wentryId);
        Preconditions.checkNotNull(sessionToken);
        try {
            String str = new String(Base64.encode((generatePlayQueryString(context, fromUserAction, sourceId, sourceType, deviceVersion) + "&wentryid=" + wentryId + "&sesstok=" + URLEncoder.encode(sessionToken)).getBytes("UTF-8"), 10));
            return getCwplayBaseUrlForReceiver(context) + "?itemId=" + itemId + "&wpqs=" + str;
        } catch (UnsupportedEncodingException e) {
            Log.e("CastUtils", "UnsupportedEncodingException for UTF-8");
            throw new RuntimeException(e);
        }
    }

    private static String generatePlayQueryString(Context context, boolean fromUserAction, String sourceId, int sourceType, int deviceVersion) {
        StringBuilder sb = new StringBuilder();
        if (sourceType == 2) {
            sb.append("?songid=");
        } else if (sourceType == 3) {
            sb.append("?mjck=");
        } else {
            StringBuilder sb2 = new StringBuilder(70);
            sb2.append("Unknown source type when generating play URL query string: ");
            sb2.append(sourceType);
            Log.e("CastUtils", sb2.toString());
            return null;
        }
        sb.append(sourceId);
        sb.append("&dv=");
        sb.append(deviceVersion);
        sb.append("&pt=");
        sb.append(fromUserAction ? "e" : "a");
        return signAndRewriteGeneratedPlayUrl(context, sb, sourceId);
    }

    private static String signAndRewriteGeneratedPlayUrl(Context context, StringBuilder urlBuilder, String sourceId) {
        Uri addLanguageAndTierParams = MusicUrl.addLanguageAndTierParams(context, Uri.parse(urlBuilder.toString()));
        StringBuilder sb = new StringBuilder();
        sb.append(addLanguageAndTierParams.toString());
        RequestSigningUtil.appendMplayUrlSignatureParams(sourceId, sb);
        String rewriteURI = MusicHttpClient.rewriteURI(context, sb.toString());
        if (rewriteURI == null) {
            return null;
        }
        return rewriteURI;
    }

    public static boolean isDialRoute(MediaRouter.RouteInfo route) {
        return doesRouteHaveComponentName(route, DIAL_MRP_COMPONENT_NAME);
    }

    public static boolean isSonosMrpRoute(MediaRouter.RouteInfo route) {
        return doesRouteHaveComponentName(route, SONOS_MRP_PROVIDER_COMPONENT_NAME);
    }

    private static boolean doesRouteHaveComponentName(MediaRouter.RouteInfo route, ComponentName componentName) {
        Preconditions.checkNotNull(componentName);
        if (route == null || route.getProvider() == null) {
            return false;
        }
        return componentName.equals(route.getProvider().getComponentName());
    }

    public static boolean showMrpVolumeDialog(Context context) {
        return Build.VERSION.SDK_INT >= 17 && Gservices.getBoolean(context.getContentResolver(), "music_show_mrp_volume_dialog", true);
    }

    public static boolean isDefaultRouteSelected(Context context) {
        return MediaRouter.getInstance(context).getSelectedRoute().isDefault();
    }

    public static boolean isSystemRoute(MediaRouter router, MediaRouter.RouteInfo route) {
        if (route == null || route.getProvider() == null || router == null || router.getDefaultRoute() == null || router.getDefaultRoute().getProvider() == null) {
            return true;
        }
        return route.getProvider().equals(router.getDefaultRoute().getProvider());
    }

    public static String getAppContext(Context context, String accountName, String deviceId) {
        boolean z = Gservices.getBoolean(context.getContentResolver(), "music_cast_app_context_use_hash", true);
        boolean z2 = Gservices.getBoolean(context.getContentResolver(), "music_cast_app_context_include_account_name", true);
        boolean z3 = Gservices.getBoolean(context.getContentResolver(), "music_cast_app_context_include_device_id", true);
        if (z2 && z3) {
            accountName = String.format("%s:%s", accountName, deviceId);
        } else if (!z2) {
            if (!z3) {
                Log.w("CastUtils", "Using empty app context.");
                accountName = "";
            } else {
                accountName = deviceId;
            }
        }
        if (z) {
            try {
                byte[] digest = MessageDigest.getInstance("MD5").digest(accountName.getBytes("UTF-8"));
                StringBuilder sb = new StringBuilder();
                int length = digest.length;
                for (int i = 0; i < length; i++) {
                    sb.append(String.format("%02x", Integer.valueOf(digest[i] & 255)));
                }
                return sb.toString();
            } catch (UnsupportedEncodingException | NoSuchAlgorithmException e) {
                Log.e("CastUtils", "Unable to compute MD5", e);
                return null;
            }
        }
        return accountName;
    }

    public static boolean isAtLeastGmsOrla(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            return (packageInfo == null ? 0 : packageInfo.versionCode) >= 7000000;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("CastUtils", "Couldn't get package info for com.google.android.gms");
            return false;
        }
    }

    public static boolean shouldShowMultisenderPrompt(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_enable_cloud_queue_multisender_prompt", false);
    }

    public static boolean shouldShowDifferentAccountPrompt(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_enable_cloud_queue_different_account_prompt", false);
    }

    public static long getWoodstockReceiverLockTimeOutMs(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_woodstock_receiver_lock_time_out_ms", 15000L);
    }

    public static int getCastCreateSessionTimeoutMillis(Context context) {
        return Gservices.getInt(context.getContentResolver(), "music_cast_create_session_timeout_millis", 20000);
    }

    public static int getCastActionSyncStatusTimeoutMillis(Context context) {
        return Gservices.getInt(context.getContentResolver(), "music_cast_action_sync_status_timeout_millis", 10000);
    }

    public static int getCastWplayWakeLockTimeoutMillis(Context context) {
        return Gservices.getInt(context.getContentResolver(), "music_cast_wplay_wake_lock_timeout_millis", 30000);
    }

    public static int getCastMaxNumberOfRetries(Context context) {
        return Gservices.getInt(context.getContentResolver(), "music_cast_max_number_of_retries", 5);
    }

    public static boolean isDialMrpDualRouteFilteringEnabled(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_enable_dial_mrp_dual_route_filtering", true);
    }

    public static boolean doesReceiverUnderstandWplay(MediaRouter.RouteInfo routeInfo) {
        MediaRouter.ProviderInfo provider;
        if (routeInfo == null || (provider = routeInfo.getProvider()) == null) {
            return false;
        }
        String packageName = provider.getPackageName();
        if ("com.sonos.acr".equals(packageName) || !"com.google.android.gms".equals(packageName)) {
            return false;
        }
        return true;
    }

    public static long getCloudQueueLoadAfterPausedForMillis(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_cloud_queue_load_after_paused_for_millis", 600000L);
    }

    public static String getCloudQueueChromecastDeviceId(Context context) {
        long j = Gservices.getLong(context.getContentResolver(), "android_id", 0L);
        String valueOf = String.valueOf("rcvr_chromecast:");
        String valueOf2 = String.valueOf(String.valueOf(Long.toString(j)).concat("CCAST").replaceAll(":", "_"));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static long getRouteConnectTimeoutMillis(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_route_connect_expiration_millis", MusicGservicesKeys.DEFAULT_MUSIC_ROUTE_CONNECT_EXPIRATION_MILLIS);
    }

    public static long getRouteReconnectTimeoutMillis(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_reconnect_expiration_millis", 3600000L);
    }

    public static long getDisconnectTimeoutMillis(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_cast_notification_disconnected_timeout_millis", 14400000L);
    }

    public static long getReconnectNotificationDelayMillis(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_cast_notification_reconnect_delay_millis", 5000L);
    }

    public static long getNotificationAckTimeoutMillis(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_cast_notification_ack_timeout_millis", 1800000L);
    }

    public static long getDialWebsocketWakeLockTimeoutMillis(Context context) {
        return Gservices.getLong(context.getContentResolver(), "music_dial_websocket_wake_lock_timeout_millis", 1000L);
    }
}
