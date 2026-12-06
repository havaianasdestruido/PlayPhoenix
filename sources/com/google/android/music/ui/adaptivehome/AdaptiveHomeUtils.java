package com.google.android.music.ui.adaptivehome;

import android.content.res.Resources;
import com.google.android.music.R;
import com.google.android.music.innerjam.models.InnerjamCluster;
import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.log.Log;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.TextButtonDescriptor;

/* loaded from: classes2.dex */
public class AdaptiveHomeUtils {
    public static boolean shouldUseStaggeredGridLayout(InnerjamCluster cluster) {
        int clusterDisplayType = cluster.getClusterDisplayType();
        if (clusterDisplayType == 3 || clusterDisplayType == 4) {
            return true;
        }
        return false;
    }

    public static String getButtonTokenFromInnerjamPage(InnerjamPage innerjamPage) {
        TextButtonDescriptor textButtonDescriptor = innerjamPage.getTextButtons().get(0);
        if (textButtonDescriptor != null && !textButtonDescriptor.getClickActions().isEmpty()) {
            Action action = textButtonDescriptor.getClickActions().get(0);
            if (action.getShowModule() != null) {
                return action.getShowModule().getModuleToken();
            }
        }
        return "";
    }

    public static int getAdaptiveHomeScreenColumnCount(int clusterDisplayType, Resources res) {
        if (clusterDisplayType == 0) {
            Log.w("BlacklistItem", "Got UNKNOWN cluster display type");
            return res.getInteger(R.integer.adaptive_home_square_card_columns);
        } else if (clusterDisplayType != 1) {
            if (clusterDisplayType != 2) {
                if (clusterDisplayType == 3 || clusterDisplayType == 4) {
                    return res.getInteger(R.integer.adaptive_home_wide_card_columns);
                }
                StringBuilder sb = new StringBuilder(49);
                sb.append("Got unsupported cluster display type: ");
                sb.append(clusterDisplayType);
                Log.wtf("BlacklistItem", sb.toString(), new Throwable());
                return res.getInteger(R.integer.adaptive_home_square_card_columns);
            }
            return res.getInteger(R.integer.adaptive_home_list_card_columns);
        } else {
            return res.getInteger(R.integer.adaptive_home_square_card_columns);
        }
    }
}
