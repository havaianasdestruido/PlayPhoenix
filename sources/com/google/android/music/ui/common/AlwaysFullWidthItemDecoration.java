package com.google.android.music.ui.common;

import android.content.res.Resources;
import com.google.common.base.Predicate;

/* loaded from: classes2.dex */
public class AlwaysFullWidthItemDecoration extends FullWidthItemDecoration {
    public AlwaysFullWidthItemDecoration(final Resources res, Iterable<Integer> viewTypes) {
        super(res, viewTypes, new Predicate<Void>() { // from class: com.google.android.music.ui.common.AlwaysFullWidthItemDecoration.1
            @Override // com.google.common.base.Predicate
            public boolean apply(Void input) {
                return true;
            }
        });
    }
}
