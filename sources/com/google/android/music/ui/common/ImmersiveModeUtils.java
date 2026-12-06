package com.google.android.music.ui.common;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.google.android.music.R;
import com.google.android.music.ui.BaseActivity;
import com.google.android.play.headerlist.PlayHeaderListLayout;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class ImmersiveModeUtils {

    /* loaded from: classes2.dex */
    public interface ImmersiveGradientFragment {
        Activity getActivity();

        PlayHeaderListLayout getMusicPhll();
    }

    public static void setupTransparentGradientDelegate(ImmersiveGradientFragment fragment) {
        if (Build.VERSION.SDK_INT >= 21) {
            TransparentGradientDelegate.createForImmersiveModeActivities(fragment);
        }
    }

    public static void setupWindowInsetsListener(BaseActivity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.findViewById(R.id.drawer_container).setOnApplyWindowInsetsListener(new ImmersiveModeInsetListener(activity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Fragment getActivityContent(BaseActivity activity) {
        return activity.getSupportFragmentManager().findFragmentById(R.id.content);
    }

    /* loaded from: classes2.dex */
    private static class ImmersiveModeInsetListener implements View.OnApplyWindowInsetsListener {
        public final BaseActivity activity;
        private int mOriginalTopMargin;

        private ImmersiveModeInsetListener(BaseActivity activity) {
            this.mOriginalTopMargin = -1;
            this.activity = activity;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
            Fragment activityContent = ImmersiveModeUtils.getActivityContent(this.activity);
            if (activityContent != null && (activityContent instanceof WindowInsetsListeningFragment)) {
                int systemWindowInsetTop = insets.getSystemWindowInsetTop();
                WindowInsets onApplyWindowInsets = ((WindowInsetsListeningFragment) activityContent).onApplyWindowInsets(v, insets);
                int systemWindowInsetTop2 = systemWindowInsetTop - onApplyWindowInsets.getSystemWindowInsetTop();
                if (systemWindowInsetTop2 > 0) {
                    ViewGroup viewGroup = (ViewGroup) this.activity.findViewById(R.id.bottom_drawer);
                    Preconditions.checkNotNull(viewGroup, "The now playing screen should not be null here...");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
                    if (this.mOriginalTopMargin == -1) {
                        this.mOriginalTopMargin = marginLayoutParams.topMargin;
                    }
                    marginLayoutParams.topMargin = this.mOriginalTopMargin + systemWindowInsetTop2;
                    viewGroup.setLayoutParams(marginLayoutParams);
                }
                return onApplyWindowInsets;
            }
            return insets;
        }
    }

    /* loaded from: classes2.dex */
    private static final class TransparentGradientDelegate {
        private static final ColorDrawable TRANSPARENT_DRAWABLE = new ColorDrawable(0);
        private Drawable mContentProtectionDrawable;
        private final ImmersiveGradientFragment mFragment;

        public TransparentGradientDelegate(ImmersiveGradientFragment fragment, int color) {
            this.mFragment = fragment;
            createContentProtectionDrawable(color);
            attachPhllLayoutListener();
            updateToolbarBackground();
        }

        public static TransparentGradientDelegate createForImmersiveModeActivities(ImmersiveGradientFragment fragment) {
            return createWithColorResId(fragment, R.color.overlay_status_bar_color);
        }

        public static TransparentGradientDelegate createWithColorResId(ImmersiveGradientFragment fragment, int colorId) {
            return new TransparentGradientDelegate(fragment, fragment.getActivity().getResources().getColor(colorId));
        }

        private void createContentProtectionDrawable(int color) {
            int[] iArr = {color, 0};
            final int actionBarHeight = this.mFragment.getMusicPhll().getActionBarHeight();
            this.mContentProtectionDrawable = new GradientDrawable(this, GradientDrawable.Orientation.TOP_BOTTOM, iArr) { // from class: com.google.android.music.ui.common.ImmersiveModeUtils.TransparentGradientDelegate.1
                @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
                protected void onBoundsChange(Rect r) {
                    if (r.bottom - r.top > actionBarHeight) {
                        r.bottom = r.top + actionBarHeight;
                    }
                    super.onBoundsChange(r);
                }
            };
        }

        private void attachPhllLayoutListener() {
            this.mFragment.getMusicPhll().setOnLayoutChangedListener(new PlayHeaderListLayout.LayoutListener() { // from class: com.google.android.music.ui.common.ImmersiveModeUtils.TransparentGradientDelegate.2
                @Override // com.google.android.play.headerlist.PlayHeaderListLayout.LayoutListener
                public void onPlayHeaderListLayoutChanged() {
                    TransparentGradientDelegate.this.updateToolbarBackground();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateToolbarBackground() {
            this.mFragment.getMusicPhll().getToolbar().setBackgroundDrawable(this.mFragment.getMusicPhll().isHeaderFloating() ? TRANSPARENT_DRAWABLE : this.mContentProtectionDrawable);
        }
    }
}
