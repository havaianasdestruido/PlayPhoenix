package com.google.android.play.drawer;

import android.accounts.Account;
import android.content.Context;
import android.content.res.Resources;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.play.drawer.PlayDrawerLayout;

/* loaded from: classes2.dex */
class PlayDrawerMiniProfileInfoView extends RelativeLayout {
    private boolean mAccountListEnabled;
    private boolean mAccountListExpanded;
    private TextView mDisplayName;
    private ImageView mToggleAccountListButton;

    public PlayDrawerMiniProfileInfoView(Context context) {
        this(context, null);
    }

    public PlayDrawerMiniProfileInfoView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mDisplayName = (TextView) findViewById(R.id.mini_display_name);
        this.mToggleAccountListButton = (ImageView) findViewById(R.id.mini_toggle_account_list_button);
    }

    public void setAccountListEnabled(boolean accountListEnabled) {
        if (this.mAccountListEnabled != accountListEnabled) {
            this.mAccountListEnabled = accountListEnabled;
            bindAccountToggler();
            if (!accountListEnabled) {
                setAccountListExpanded(false);
            }
        }
    }

    public void setAccountListExpanded(boolean accountListExpanded) {
        if (this.mAccountListExpanded != accountListExpanded) {
            this.mAccountListExpanded = accountListExpanded;
            bindAccountToggler();
        }
    }

    public void configure(Account currentAccount, PlayDrawerLayout.AccountNameSanitizer accountNameSanitizer) {
        this.mDisplayName.setText(accountNameSanitizer.sanitize(currentAccount));
    }

    private void bindAccountToggler() {
        Resources resources = getResources();
        if (this.mAccountListExpanded) {
            this.mToggleAccountListButton.setVisibility(0);
            this.mToggleAccountListButton.setImageResource(R.drawable.ic_up_white_16);
            setContentDescription(resources.getString(R.string.play_drawer_content_description_hide_account_list_button));
        } else if (this.mAccountListEnabled) {
            this.mToggleAccountListButton.setVisibility(0);
            this.mToggleAccountListButton.setImageResource(R.drawable.ic_down_white_16);
            setContentDescription(resources.getString(R.string.play_drawer_content_description_show_account_list_button));
        } else {
            this.mToggleAccountListButton.setVisibility(8);
            setContentDescription(null);
        }
    }

    public void setAccountTogglerListener(View.OnClickListener accountTogglerListener) {
        int paddingStart = ViewCompat.getPaddingStart(this);
        int paddingEnd = ViewCompat.getPaddingEnd(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (accountTogglerListener == null) {
            setBackgroundResource(R.color.play_apps_primary_v2);
        } else {
            setBackgroundResource(R.drawable.drawer_mini_profile_background);
        }
        ViewCompat.setPaddingRelative(this, paddingStart, paddingTop, paddingEnd, paddingBottom);
        setOnClickListener(accountTogglerListener);
        setClickable(accountTogglerListener != null);
    }
}
