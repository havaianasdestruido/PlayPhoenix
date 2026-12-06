package com.google.android.music.ui.common;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.google.common.base.Predicate;

/* loaded from: classes2.dex */
public class PortraitAndNotTabletFullWidthItemDecoration extends FullWidthItemDecoration {
    public PortraitAndNotTabletFullWidthItemDecoration(final Resources res, Iterable<Integer> viewTypes) {
        super(res, viewTypes, new Predicate<Void>() { // from class: com.google.android.music.ui.common.PortraitAndNotTabletFullWidthItemDecoration.1
            @Override // com.google.common.base.Predicate
            public boolean apply(Void input) {
                Configuration configuration = res.getConfiguration();
                return (configuration.orientation == 1) && ((configuration.screenLayout & 15) < 3);
            }
        });
    }
}
