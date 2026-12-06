package com.google.android.music.playback2.players;

import android.content.Context;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gms.cast.CastDevice;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class RouteInfoTypeParser {
    private final Context mContext;

    public RouteInfoTypeParser(Context context) {
        this.mContext = context;
    }

    public boolean isCastRoute(MediaRouter.RouteInfo routeInfo) {
        return CastUtils.isChromecastCloudQueueEnabled(this.mContext) && CastDevice.getFromBundle(routeInfo.getExtras()) != null;
    }

    public boolean isSmartSpeakerRoute(MediaRouter.RouteInfo routeInfo) {
        return MusicUtils.isDialMediaRouteSupportEnabled(this.mContext) && CastUtils.isDialRoute(routeInfo);
    }

    public boolean isLegacyMrpRoute(MediaRouter.RouteInfo routeInfo) {
        return CastUtils.isSonosMrpRoute(routeInfo);
    }

    public int getRouteType(MediaRouter.RouteInfo routeInfo) {
        if (isCastRoute(routeInfo)) {
            return 1;
        }
        if (isSmartSpeakerRoute(routeInfo)) {
            return 2;
        }
        if (isLegacyMrpRoute(routeInfo)) {
            return 3;
        }
        if (routeInfo.isDefault()) {
            return 0;
        }
        return 4;
    }

    public boolean isRemoteRoute(MediaRouter.RouteInfo routeInfo) {
        return isCastRoute(routeInfo) || isSmartSpeakerRoute(routeInfo) || isLegacyMrpRoute(routeInfo);
    }

    public static boolean isRemoteRoute(int routeType) {
        return routeType == 1 || routeType == 2 || routeType == 3;
    }
}
