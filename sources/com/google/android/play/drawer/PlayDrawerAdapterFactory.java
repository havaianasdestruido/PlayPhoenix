package com.google.android.play.drawer;

import android.view.View;
import android.widget.ListView;

/* loaded from: classes2.dex */
class PlayDrawerAdapterFactory {
    public static PlayDrawerAdapter createAdapter(View view) {
        if (view instanceof PlayDrawerRecyclerView) {
            return new PlayDrawerRecyclerViewAdapter((PlayDrawerRecyclerView) view);
        }
        if (view instanceof ListView) {
            return new PlayDrawerListViewAdapter((ListView) view);
        }
        String valueOf = String.valueOf(view.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
        sb.append("Unknown PlayDrawer view class: ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }
}
