package com.google.android.music.ui;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.ui.common.EmptyScreen;

/* loaded from: classes2.dex */
public class EmptyContentFragment extends Fragment {
    private Toolbar mToolbar;

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ViewGroup viewGroup = (ViewGroup) inflater.inflate(R.layout.no_content_frame, container, false);
        this.mToolbar = (Toolbar) viewGroup.findViewById(R.id.toolbar);
        EmptyScreen createDefaultEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) viewGroup.findViewById(R.id.empty_screen));
        createDefaultEmptyScreen.showSpinner(false);
        if (Factory.getMusicPreferences(getContext()).isEligibleForSubscription()) {
            createDefaultEmptyScreen.configureSubscribeScreen(R.string.empty_screen_listen_now_sub_text);
        } else {
            createDefaultEmptyScreen.configureImageView(R.drawable.ic_grey_song_48px);
            createDefaultEmptyScreen.configureTextView(R.string.empty_screen_no_music_available_text);
        }
        return viewGroup;
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getView() == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (this.mToolbar != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
    }
}
