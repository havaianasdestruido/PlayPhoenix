package com.google.android.music.ui.common;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.ui.BaseActivity;

/* loaded from: classes2.dex */
public class FullWidthSearchPhllConfigurator extends GenericRecyclerPhllConfigurator {
    public FullWidthSearchPhllConfigurator(BaseActivity activity) {
        super(activity);
    }

    @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator
    protected boolean isSearchToolbarMode() {
        return Feature.get().isFullWidthSearchEnabled();
    }

    @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
    protected int getHeaderShadowMode() {
        if (Feature.get().isFullWidthSearchEnabled()) {
            return 2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator
    public Drawable getToolbarBackgroundDrawable() {
        if (isSearchToolbarMode()) {
            return new ColorDrawable(0);
        }
        return super.getToolbarBackgroundDrawable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator
    public int getToolbarThemeId() {
        if (isSearchToolbarMode()) {
            return R.style.SearchActivityTheme;
        }
        return super.getToolbarThemeId();
    }

    @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
    protected int getToolbarTitleMode() {
        return 0;
    }
}
