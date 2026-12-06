package com.google.android.music.ui;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.utils.TypefaceUtil;

/* loaded from: classes2.dex */
public class SoundSearchCardFragment extends Fragment {
    private TextView mContent;
    private TextView mTitle;
    private View mTryButton;

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View inflate = inflater.inflate(R.layout.sound_search_card, container, false);
        this.mTitle = (TextView) inflate.findViewById(R.id.card_title);
        this.mContent = (TextView) inflate.findViewById(R.id.card_content);
        TypefaceUtil.setTypeface(this.mTitle, 2);
        TypefaceUtil.setTypeface(this.mContent, 2);
        View findViewById = inflate.findViewById(R.id.try_btn_wrapper);
        this.mTryButton = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.SoundSearchCardFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SoundSearchCardFragment.this.getActivity().startActivity(new Intent("com.google.android.googlequicksearchbox.MUSIC_SEARCH"));
            }
        });
        return inflate;
    }
}
