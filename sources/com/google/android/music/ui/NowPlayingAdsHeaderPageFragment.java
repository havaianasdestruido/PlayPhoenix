package com.google.android.music.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class NowPlayingAdsHeaderPageFragment extends NowPlayingBaseHeaderPageFragment implements View.OnClickListener {
    private View mAdsHeaderView;
    private View mRootView;

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        this.mRootView = inflater.inflate(R.layout.nowplaying_ads_header_page, container, false);
        initializeView();
        return this.mRootView;
    }

    private void initializeView() {
        View findViewById = this.mRootView.findViewById(R.id.ads_header);
        this.mAdsHeaderView = findViewById;
        findViewById.setOnClickListener(this);
    }

    @Override // com.google.android.music.ui.NowPlayingBaseHeaderPageFragment
    public void setIsCurrentlySelected(boolean isCurrentlyPlaying) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intent intent = new Intent();
        intent.setAction("com.google.android.music.nowplaying.HEADER_CLICKED");
        LocalBroadcastManager.getInstance(getActivity()).sendBroadcast(intent);
    }
}
