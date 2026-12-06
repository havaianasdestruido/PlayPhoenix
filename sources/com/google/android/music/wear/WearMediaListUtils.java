package com.google.android.music.wear;

/* loaded from: classes2.dex */
public final class WearMediaListUtils {
    public static boolean isSyncToNodeEnabled(WearUiDataProvider dataProvider, WearMediaList mediaList, String watchNodeId) {
        if (mediaList.isSideloaded()) {
            return dataProvider.getOptInNodesForSideloadedMediaList(mediaList).contains(watchNodeId);
        }
        return !dataProvider.getOptOutNodesForMediaList(mediaList).contains(watchNodeId);
    }
}
