package com.google.android.music.ui.mrp;

import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import androidx.mediarouter.app.MediaRouteChooserDialog;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.R;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.RouteChecker;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicMediaRouteChooserDialog extends MediaRouteChooserDialog {
    private final RouteChecker mRouteChecker;

    public MusicMediaRouteChooserDialog(Context context) {
        super(context, R.style.MusicDialogTheme);
        this.mRouteChecker = new RouteChecker(context);
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.music.ui.mrp.MusicMediaRouteChooserDialog.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
                MusicMediaRouteChooserDialog.this.mRouteChecker.onDestroy();
                MusicMediaRouteChooserDialog.this.setOnDismissListener(null);
            }
        });
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog
    public boolean onFilterRoute(MediaRouter.RouteInfo route) {
        if (route != null) {
            return this.mRouteChecker.isAcceptableRoute(route) && super.onFilterRoute(route);
        }
        Log.w("MusicCast", "onFilterRoute passed null route");
        return false;
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog
    public void onFilterRoutes(List<MediaRouter.RouteInfo> routes) {
        super.onFilterRoutes(routes);
        if (CastUtils.isDialMrpDualRouteFilteringEnabled(getContext())) {
            filterDialMrpDualRoutes(routes, isSubscriber());
        }
    }

    private static void filterDialMrpDualRoutes(List<MediaRouter.RouteInfo> routes, boolean isSubscriber) {
        String sonosMrpGroupId;
        String dialMrpGroupId;
        if (routes.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (MediaRouter.RouteInfo routeInfo : routes) {
            MediaRouter.ProviderInfo provider = routeInfo.getProvider();
            if (provider != null && CastUtils.DIAL_MRP_COMPONENT_NAME.equals(provider.getComponentName()) && (dialMrpGroupId = getDialMrpGroupId(routeInfo)) != null) {
                hashSet.add(dialMrpGroupId);
            }
        }
        for (int size = routes.size() - 1; size >= 0; size--) {
            MediaRouter.RouteInfo routeInfo2 = routes.get(size);
            if (isSubscriber) {
                if (CastUtils.isSonosMrpRoute(routeInfo2) && (sonosMrpGroupId = getSonosMrpGroupId(routeInfo2)) != null && hashSet.contains(sonosMrpGroupId)) {
                    routes.remove(size);
                }
            } else if (CastUtils.isDialRoute(routeInfo2)) {
                routes.remove(size);
            }
        }
    }

    private static String getSonosMrpGroupId(MediaRouter.RouteInfo routeInfo) {
        String[] split = routeInfo.getId().split(":", 4);
        if (split.length == 4) {
            return split[3];
        }
        return null;
    }

    private static String getDialMrpGroupId(MediaRouter.RouteInfo routeInfo) {
        String[] split = routeInfo.getId().split(":", 2);
        if (split.length == 2) {
            return split[1];
        }
        return null;
    }

    private boolean isSubscriber() {
        try {
            return MusicPreferences.getMusicPreferences(getContext(), this).isNautilusEnabled();
        } finally {
            MusicPreferences.releaseMusicPreferences(this);
        }
    }
}
