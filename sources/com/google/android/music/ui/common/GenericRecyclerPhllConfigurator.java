package com.google.android.music.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class GenericRecyclerPhllConfigurator extends MusicPlayHeaderListLayout.BaseConfigurator {
    public GenericRecyclerPhllConfigurator(BaseActivity activity) {
        super(activity);
    }

    @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
    protected void addContentView(LayoutInflater inflater, ViewGroup root) {
        inflater.inflate(R.layout.recycler_fragment_root, root);
    }

    @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
    protected int getStatusBarUnderlayColor() {
        return ViewUtils.underlayColor(this.mContext.getResources().getColor(R.color.music_banner_color), getStatusBarOverlayColor());
    }
}
