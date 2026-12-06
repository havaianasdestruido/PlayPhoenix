package com.google.android.play.utils;

import android.content.Context;
import android.net.NetworkInfo;
import com.google.android.play.utils.config.PlayG;

/* loaded from: classes2.dex */
public class NetworkInfoUtil {
    private static volatile NetworkInfoCache sNetworkInfoCacheInstance;

    /* loaded from: classes2.dex */
    public interface NetworkInfoCache {
        NetworkInfo getNetworkInfo(Context context);
    }

    public static void setNetworkInfoCacheInstance(NetworkInfoCache networkInfoCache) {
        sNetworkInfoCacheInstance = networkInfoCache;
    }

    public static NetworkInfo getNetworkInfo(Context context) {
        if (sNetworkInfoCacheInstance == null) {
            PlayCommonLog.wtf("NetworkInfoCache instance is not set in NetworkInfoUtil", new Object[0]);
            return null;
        }
        return sNetworkInfoCacheInstance.getNetworkInfo(context);
    }

    public static int getNetworkType(Context context) {
        if (PlayG.enableForceNetworkType.get().booleanValue()) {
            return getNetworkTypeOverriden();
        }
        return getNetworkTypeFromNetworkInfo(getNetworkInfo(context));
    }

    private static int getNetworkTypeOverriden() {
        return PlayG.overriddenNetworkType.get().intValue();
    }

    public static int getNetworkTypeFromNetworkInfo(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return 8;
        }
        switch (networkInfo.getType()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
                switch (networkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 1;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 2;
                    case 13:
                        return 3;
                    case 16:
                    default:
                        return 5;
                }
            case 1:
                return 4;
            case 6:
                return 3;
            case 7:
                return 7;
            case 8:
            default:
                return 0;
            case 9:
                return 6;
        }
    }
}
