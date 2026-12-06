package com.google.android.music.ui.tutorial;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.log.Log;

/* loaded from: classes2.dex */
public class TutorialWarmWelcomeFragment extends Fragment {
    public static TutorialWarmWelcomeFragment newInstance(int titleId, int summaryId, int backgroundId) {
        TutorialWarmWelcomeFragment tutorialWarmWelcomeFragment = new TutorialWarmWelcomeFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("titleId", titleId);
        bundle.putInt("summaryId", summaryId);
        bundle.putInt("backgroundId", backgroundId);
        tutorialWarmWelcomeFragment.setArguments(bundle);
        return tutorialWarmWelcomeFragment;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ViewGroup viewGroup = (ViewGroup) inflater.inflate(R.layout.tutorial_warm_welcome_item, container, false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.summary);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.background);
        Bundle arguments = getArguments();
        ((TextView) viewGroup.findViewById(R.id.title)).setText(arguments.getInt("titleId"));
        textView.setText(arguments.getInt("summaryId"));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sign_up_try_nautilus_margin_bottom);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.sign_up_try_nautilus_banner_margin_top);
        layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, dimensionPixelSize);
        textView.setLayoutParams(layoutParams);
        layoutParams2.setMargins(layoutParams2.leftMargin, dimensionPixelSize2, layoutParams2.rightMargin, layoutParams2.bottomMargin);
        imageView.setLayoutParams(layoutParams2);
        setupBackgroundBannerImage(getActivity(), viewGroup, imageView, arguments.getInt("backgroundId"));
        return viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setupBackgroundBannerImage(Context context, View containerView, ImageView backgroundImageView, int backgroundDrawableId) {
        int color;
        backgroundImageView.setImageDrawable(context.getResources().getDrawable(backgroundDrawableId));
        if (Build.VERSION.SDK_INT >= 19) {
            TutorialUtils.addFullscreenMarginToView(context, backgroundImageView);
        }
        if (backgroundDrawableId == R.drawable.tutorial_bg_play_fab) {
            color = context.getResources().getColor(R.color.tutorial_bg_play_fab);
        } else if (backgroundDrawableId == R.drawable.tutorial_bg_music_note) {
            color = context.getResources().getColor(R.color.tutorial_bg_music_note);
        } else if (backgroundDrawableId == R.drawable.tutorial_bg_offline) {
            color = context.getResources().getColor(R.color.tutorial_bg_offline_record);
        } else {
            StringBuilder sb = new StringBuilder(43);
            sb.append("Invalid background drawable id: ");
            sb.append(backgroundDrawableId);
            Log.e("MusicTutorial", sb.toString());
            return;
        }
        containerView.setBackgroundColor(color);
    }
}
