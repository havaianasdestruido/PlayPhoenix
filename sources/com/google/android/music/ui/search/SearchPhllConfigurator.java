package com.google.android.music.ui.search;

import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.common.FullWidthSearchPhllConfigurator;

/* loaded from: classes2.dex */
public class SearchPhllConfigurator extends FullWidthSearchPhllConfigurator {
    public SearchPhllConfigurator(BaseActivity activity) {
        super(activity);
    }

    @Override // com.google.android.music.ui.common.FullWidthSearchPhllConfigurator, com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator
    protected boolean isSearchToolbarMode() {
        return true;
    }

    @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator
    protected int getDefaultSearchMode() {
        return 2;
    }
}
