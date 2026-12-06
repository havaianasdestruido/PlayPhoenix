package com.google.android.music.ui.common;

import android.app.Activity;
import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.support.v7.content.res.AppCompatResources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.common.AutoValue_EmptyScreen;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.common.base.Preconditions;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class EmptyScreen {
    public static String TAG = "EmptyScreen";
    private boolean mShowingEmpty;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract EmptyScreen build();

        abstract Builder setButton(Button button);

        abstract Builder setContent(ViewGroup content);

        abstract Builder setImage(ImageView image);

        abstract Builder setLearnMore(Button learnMore);

        abstract Builder setRoot(ViewGroup root);

        abstract Builder setSpinner(ProgressBar spinner);

        abstract Builder setSubText(TextView subText);

        abstract Builder setText(TextView text);
    }

    public abstract Button button();

    public abstract ViewGroup content();

    public abstract ImageView image();

    public abstract Button learnMore();

    public abstract ViewGroup root();

    public abstract ProgressBar spinner();

    public abstract TextView subText();

    public abstract TextView text();

    static Builder newBuilder() {
        return new AutoValue_EmptyScreen.Builder();
    }

    public void showSpinner(boolean show) {
        if (this.mShowingEmpty == show) {
            return;
        }
        this.mShowingEmpty = show;
        content().setVisibility(show ? 8 : 0);
        spinner().setVisibility(show ? 0 : 8);
    }

    public void configureImageView(int resourceId) {
        image().setVisibility(0);
        image().setImageDrawable(AppCompatResources.getDrawable(root().getContext(), resourceId));
    }

    public void configureButtonView(int resId, View.OnClickListener listener) {
        button().setVisibility(0);
        button().setText(resId);
        button().setOnClickListener(listener);
    }

    public void configureLearnMoreButton(int resId, View.OnClickListener listener) {
        learnMore().setVisibility(0);
        learnMore().setText(resId);
        learnMore().setOnClickListener(listener);
    }

    public void configureTextView(int resId) {
        text().setVisibility(0);
        text().setText(resId);
    }

    public void configureSubTextView(int resId) {
        subText().setVisibility(0);
        subText().setText(resId);
    }

    public void configureDownloadOnlyModeScreen() {
        configureImageView(R.drawable.ic_grey_download_48px);
        configureTextView(R.string.empty_screen_offline_text);
        configureSubTextView(R.string.empty_screen_offline_subtext);
        configureButtonView(R.string.empty_screen_offline_button, new View.OnClickListener(this) { // from class: com.google.android.music.ui.common.EmptyScreen.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UIStateManager.getInstance().getPrefs().setDownloadOnlyMode(false);
            }
        });
    }

    public void configureSubscribeScreen(int subTextResId) {
        configureImageView(R.drawable.splash_play_music_144);
        configureTextView(R.string.empty_screen_subscribe_text);
        configureSubTextView(subTextResId);
        configureButtonView(R.string.empty_screen_subscribe_button, new View.OnClickListener() { // from class: com.google.android.music.ui.common.EmptyScreen.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TutorialUtils.launchUpsell((Activity) EmptyScreen.this.root().getContext(), SignupNavigationContext.UPSELL_EMPTY_STATE, false);
            }
        });
        button().setBackground(ContextCompat.getDrawable(root().getContext(), R.drawable.music_rounded_blue_button_bg));
        button().setTextColor(-1);
        configureLearnMoreButton(R.string.empty_screen_learn_more_button, new View.OnClickListener(this) { // from class: com.google.android.music.ui.common.EmptyScreen.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Context context = view.getContext();
                AppNavigation.openHelpLink(context, context.getString(R.string.listen_offline_music_help_link, Locale.getDefault().getLanguage().toLowerCase()));
            }
        });
        learnMore().setBackground(ContextCompat.getDrawable(root().getContext(), R.drawable.tutorial_transparent_button_bg));
        learnMore().setTextColor(ContextCompat.getColor(root().getContext(), R.color.play_secondary_text));
    }

    public void setTopPadding(int height) {
        if (root() != null) {
            root().setPadding(0, height, 0, 0);
        }
    }

    public static EmptyScreen createDefaultEmptyScreen(ViewGroup root) {
        boolean z = root.getId() == R.id.empty_screen;
        int id = root.getId();
        StringBuilder sb = new StringBuilder(76);
        sb.append("Unexpected root view passed. Its id was ");
        sb.append(id);
        sb.append(" instead of empty_screen.");
        Preconditions.checkArgument(z, sb.toString());
        EmptyScreen build = newBuilder().setRoot(root).setText((TextView) root.findViewById(R.id.empty_text)).setSubText((TextView) root.findViewById(R.id.empty_sub_text)).setImage((ImageView) root.findViewById(R.id.empty_icon)).setSpinner((ProgressBar) root.findViewById(R.id.empty_spinner)).setButton((Button) root.findViewById(R.id.empty_button)).setLearnMore((Button) root.findViewById(R.id.empty_learn_more)).setContent((ViewGroup) root.findViewById(R.id.empty_state_content)).build();
        build.showSpinner(true);
        return build;
    }
}
