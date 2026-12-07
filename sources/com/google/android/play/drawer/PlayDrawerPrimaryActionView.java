package com.google.android.play.drawer;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.play.drawer.PlayDrawerLayout;

/* loaded from: classes2.dex */
public class PlayDrawerPrimaryActionView extends AppCompatTextView {
    private boolean mActive;
    private boolean mDisabled;
    private PlayDrawerDotNotificationCounterDrawable mDotNotificationCounterDrawable;
    private Resources mResources;

    public PlayDrawerPrimaryActionView(Context context) {
        super(context);
    }

    public PlayDrawerPrimaryActionView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void init(ViewGroup parent, boolean active, boolean disabled) {
        this.mResources = parent.getResources();
        this.mActive = active;
        this.mDisabled = disabled;
    }

    public void bindPrimaryAction(PlayDrawerLayout.PlayDrawerPrimaryAction primaryAction, boolean isLtr) {
        setText(primaryAction.actionText);
        Drawable drawable = primaryAction.getDrawable(this.mResources, this.mActive);
        Drawable secondaryDrawable = primaryAction.getSecondaryDrawable(this.mResources);
        if (drawable == null) {
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            if (this.mDisabled) {
                drawable.setAlpha(66);
            } else {
                drawable.setAlpha(255);
            }
            if (secondaryDrawable != null) {
                if (this.mDisabled) {
                    secondaryDrawable.setAlpha(66);
                } else {
                    secondaryDrawable.setAlpha(255);
                }
            } else {
                secondaryDrawable = primaryAction.dotNotificationCount > 0 ? getDotNotificationCounterDrawable(this.mResources, primaryAction.dotNotificationCount) : null;
            }
            PlayDrawerUtils.setDrawableStartAndEnd(this, drawable, secondaryDrawable, isLtr);
            setContentDescription(primaryAction.contentDescription);
        }
        if (this.mActive && primaryAction.activeTextColorResId > 0) {
            setTextColor(this.mResources.getColor(primaryAction.activeTextColorResId));
        } else if (this.mDisabled) {
            setTextColor(this.mResources.getColor(R.color.play_disabled_grey));
        } else if (primaryAction.defaultTextColorResId > 0) {
            setTextColor(this.mResources.getColor(primaryAction.defaultTextColorResId));
        } else {
            setTextColor(this.mResources.getColor(R.color.play_fg_primary));
        }
        PlayDrawerUtils.setTextAlignmentStart(this);
        if (primaryAction.isChild) {
            PlayDrawerUtils.setPaddingStart(this, this.mResources.getDimensionPixelSize(R.dimen.play_drawer_child_item_left_padding));
        } else {
            PlayDrawerUtils.setPaddingStart(this, this.mResources.getDimensionPixelSize(R.dimen.play_drawer_item_left_padding));
        }
        if (primaryAction.shouldViewEnabledMatchActionEnabled) {
            setEnabled(!this.mDisabled);
        }
    }

    private Drawable getDotNotificationCounterDrawable(Resources resources, int notificationCount) {
        PlayDrawerDotNotificationCounterDrawable playDrawerDotNotificationCounterDrawable = this.mDotNotificationCounterDrawable;
        if (playDrawerDotNotificationCounterDrawable == null) {
            this.mDotNotificationCounterDrawable = new PlayDrawerDotNotificationCounterDrawable(resources, notificationCount);
        } else {
            playDrawerDotNotificationCounterDrawable.setNotificationCount(notificationCount);
        }
        return this.mDotNotificationCounterDrawable;
    }

    public static int getLayoutId(boolean active, boolean disabled) {
        if (active) {
            return R.layout.play_drawer_primary_action_active;
        }
        if (disabled) {
            return R.layout.play_drawer_primary_action_disabled;
        }
        return R.layout.play_drawer_primary_action_regular;
    }
}
