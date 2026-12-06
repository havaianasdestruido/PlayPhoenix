package com.google.android.music.ui.cardlib.utils;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.ui.cardlib.layout.PlayCardView;

/* loaded from: classes2.dex */
public class Utils {
    public static void clearPlayCardThumbnails(ViewGroup vg) {
        if (vg == null) {
            return;
        }
        for (int i = 0; i < vg.getChildCount(); i++) {
            View childAt = vg.getChildAt(i);
            if (childAt instanceof PlayCardView) {
                ((PlayCardView) childAt).clearThumbnail();
            } else if (childAt instanceof ViewGroup) {
                clearPlayCardThumbnails((ViewGroup) childAt);
            }
        }
    }
}
