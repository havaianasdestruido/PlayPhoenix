package com.google.android.play.drawer;

import android.accounts.Account;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.support.v4.view.ViewCompat;
import android.support.v7.content.res.AppCompatResources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.finsky.protos.nano.DocV2;
import com.google.android.music.R;
import com.google.android.play.drawer.PlayDrawerLayout;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.image.FifeImageView;
import com.google.android.play.utils.DocV2Utils;
import com.google.wireless.android.finsky.proto2api.Common;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class PlayDrawerProfileInfoView extends FrameLayout implements View.OnClickListener, FifeImageView.OnLoadedListener {
    private View mAccountInfoContainer;
    private boolean mAccountListEnabled;
    private boolean mAccountListExpanded;
    private TextView mAccountName;
    private TextView mDisplayName;
    private OnAvatarClickedListener mOnAvatarClickedListener;
    private Account mProfileAccount;
    private FifeImageView mProfileAvatarImage;
    private FifeImageView mProfileCoverImage;
    private Account mSecondaryAccountLeft;
    private Account mSecondaryAccountRight;
    private View mSecondaryAvatarImageFrameLeft;
    private View mSecondaryAvatarImageFrameRight;
    private FifeImageView mSecondaryAvatarImageLeft;
    private FifeImageView mSecondaryAvatarImageRight;
    private ImageView mToggleAccountListButton;

    /* loaded from: classes2.dex */
    public interface OnAvatarClickedListener {
        void onAvatarClicked(Account account);
    }

    public PlayDrawerProfileInfoView(Context context) {
        this(context, null);
    }

    public PlayDrawerProfileInfoView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mProfileCoverImage = (FifeImageView) findViewById(R.id.cover_photo);
        this.mProfileAvatarImage = (FifeImageView) findViewById(R.id.avatar);
        this.mSecondaryAvatarImageFrameLeft = findViewById(R.id.secondary_avatar_frame_left);
        this.mSecondaryAvatarImageLeft = (FifeImageView) findViewById(R.id.secondary_avatar_left);
        this.mSecondaryAvatarImageFrameRight = findViewById(R.id.secondary_avatar_frame_right);
        this.mSecondaryAvatarImageRight = (FifeImageView) findViewById(R.id.secondary_avatar_right);
        this.mDisplayName = (TextView) findViewById(R.id.display_name);
        this.mAccountName = (TextView) findViewById(R.id.account_name);
        this.mToggleAccountListButton = (ImageView) findViewById(R.id.toggle_account_list_button);
        this.mAccountInfoContainer = findViewById(R.id.account_info_container);
        this.mProfileAvatarImage.setOnClickListener(this);
        this.mSecondaryAvatarImageFrameLeft.setOnClickListener(this);
        this.mSecondaryAvatarImageLeft.setDuplicateParentStateEnabled(true);
        this.mSecondaryAvatarImageFrameRight.setOnClickListener(this);
        this.mSecondaryAvatarImageRight.setDuplicateParentStateEnabled(true);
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

    public void configure(Account currentAccount, Account[] nonCurrentAccounts, Map<String, DocV2> accountDocV2s, BitmapLoader bitmapLoader, PlayDrawerLayout.AccountNameSanitizer accountNameSanitizer) {
        this.mProfileAccount = currentAccount;
        this.mSecondaryAccountRight = nonCurrentAccounts.length > 0 ? nonCurrentAccounts[0] : null;
        this.mSecondaryAccountLeft = nonCurrentAccounts.length > 1 ? nonCurrentAccounts[1] : null;
        DocV2 docV2 = accountDocV2s.get(this.mProfileAccount.name);
        Account account = this.mSecondaryAccountRight;
        DocV2 docV22 = account != null ? accountDocV2s.get(account.name) : null;
        Account account2 = this.mSecondaryAccountLeft;
        DocV2 docV23 = account2 != null ? accountDocV2s.get(account2.name) : null;
        setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.play_main_background)));
        if (docV2 == null) {
            this.mProfileCoverImage.setImageDrawable(AppCompatResources.getDrawable(getContext(), R.drawable.bg_default_profile_art));
            this.mDisplayName.setText(accountNameSanitizer.sanitize(currentAccount));
            this.mAccountName.setVisibility(8);
        } else {
            this.mProfileCoverImage.clearCachedState();
            Common.Image firstImageOfType = DocV2Utils.getFirstImageOfType(docV2, Common.Image.ImageType.PROFILE_COVER_ART);
            String title = docV2.getTitle();
            this.mProfileCoverImage.setOnLoadedListener(this);
            this.mProfileCoverImage.setImage(firstImageOfType.getImageUrl(), firstImageOfType.getSupportsFifeUrlOptions(), bitmapLoader);
            if (!TextUtils.isEmpty(title)) {
                this.mDisplayName.setText(title);
            }
            this.mAccountName.setText(accountNameSanitizer.sanitize(currentAccount));
            this.mAccountName.setVisibility(0);
        }
        CharSequence text = this.mDisplayName.getText();
        configureAvatar(this.mProfileAvatarImage, true, TextUtils.isEmpty(text) ? currentAccount.name : text, docV2, bitmapLoader);
        if (this.mSecondaryAccountLeft == null) {
            this.mSecondaryAvatarImageFrameLeft.setVisibility(8);
        } else {
            this.mSecondaryAvatarImageFrameLeft.setVisibility(0);
            configureAvatar(this.mSecondaryAvatarImageLeft, false, this.mSecondaryAccountLeft.name, docV23, bitmapLoader);
        }
        if (this.mSecondaryAccountRight == null) {
            this.mSecondaryAvatarImageFrameRight.setVisibility(8);
            return;
        }
        this.mSecondaryAvatarImageFrameRight.setVisibility(0);
        configureAvatar(this.mSecondaryAvatarImageRight, false, this.mSecondaryAccountRight.name, docV22, bitmapLoader);
    }

    private void configureAvatar(FifeImageView avatarImage, boolean isPrimaryAvatar, CharSequence accountName, DocV2 accountDocV2, BitmapLoader bitmapLoader) {
        String string;
        if (isPrimaryAvatar) {
            string = accountName.toString();
        } else {
            string = getResources().getString(R.string.play_drawer_content_description_switch_account, accountName.toString());
        }
        avatarImage.setContentDescription(string);
        if (accountDocV2 != null) {
            Common.Image firstImageOfType = DocV2Utils.getFirstImageOfType(accountDocV2, Common.Image.ImageType.HIRES_PREVIEW);
            avatarImage.clearCachedState();
            avatarImage.setImage(firstImageOfType.getImageUrl(), firstImageOfType.getSupportsFifeUrlOptions(), bitmapLoader);
            return;
        }
        avatarImage.setLocalImageBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.ic_profile_none));
    }

    public void setCurrentAvatarClickable(boolean clickable) {
        this.mProfileAvatarImage.setEnabled(clickable);
        ViewCompat.setImportantForAccessibility(this.mProfileAvatarImage, clickable ? 1 : 2);
    }

    public void setOnAvatarClickListener(OnAvatarClickedListener onAvatarClickedListener) {
        this.mOnAvatarClickedListener = onAvatarClickedListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OnAvatarClickedListener onAvatarClickedListener = this.mOnAvatarClickedListener;
        if (onAvatarClickedListener == null) {
            return;
        }
        if (view == this.mProfileAvatarImage) {
            onAvatarClickedListener.onAvatarClicked(this.mProfileAccount);
        } else if (view == this.mSecondaryAvatarImageFrameLeft) {
            onAvatarClickedListener.onAvatarClicked(this.mSecondaryAccountLeft);
        } else if (view == this.mSecondaryAvatarImageFrameRight) {
            onAvatarClickedListener.onAvatarClicked(this.mSecondaryAccountRight);
        }
    }

    private void bindAccountToggler() {
        Resources resources = getResources();
        if (this.mAccountListExpanded) {
            this.mToggleAccountListButton.setVisibility(0);
            this.mToggleAccountListButton.setImageResource(R.drawable.ic_up_white_16);
            this.mToggleAccountListButton.setContentDescription(resources.getString(R.string.play_drawer_content_description_hide_account_list_button));
        } else if (this.mAccountListEnabled) {
            this.mToggleAccountListButton.setVisibility(0);
            this.mToggleAccountListButton.setImageResource(R.drawable.ic_down_white_16);
            this.mToggleAccountListButton.setContentDescription(resources.getString(R.string.play_drawer_content_description_show_account_list_button));
        } else {
            this.mToggleAccountListButton.setVisibility(8);
        }
    }

    public void setAccountTogglerListener(View.OnClickListener accountTogglerListener) {
        int paddingStart = ViewCompat.getPaddingStart(this.mAccountInfoContainer);
        int paddingEnd = ViewCompat.getPaddingEnd(this.mAccountInfoContainer);
        int paddingTop = this.mAccountInfoContainer.getPaddingTop();
        int paddingBottom = this.mAccountInfoContainer.getPaddingBottom();
        if (accountTogglerListener == null) {
            this.mAccountInfoContainer.setBackgroundResource(0);
        } else {
            this.mAccountInfoContainer.setBackgroundResource(R.drawable.play_highlight_overlay_dark);
        }
        ViewCompat.setPaddingRelative(this.mAccountInfoContainer, paddingStart, paddingTop, paddingEnd, paddingBottom);
        this.mAccountInfoContainer.setOnClickListener(accountTogglerListener);
        this.mAccountInfoContainer.setClickable(accountTogglerListener != null);
        this.mAccountInfoContainer.setFocusable(accountTogglerListener != null);
    }

    public void clickAccountInfoContainer() {
        this.mAccountInfoContainer.performClick();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // com.google.android.play.image.FifeImageView.OnLoadedListener
    public void onLoaded(FifeImageView coverImageView, Bitmap bitmap) {
    }

    @Override // com.google.android.play.image.FifeImageView.OnLoadedListener
    public void onLoadedAndFadedIn(FifeImageView coverImageView) {
        setBackgroundDrawable(null);
    }

    private void adjustHeightMarshmallow() {
        WindowInsets rootWindowInsets = getRootWindowInsets();
        Resources resources = getResources();
        getLayoutParams().height = resources.getDimensionPixelSize(R.dimen.play_drawer_profile_info_base_height) + rootWindowInsets.getStableInsetTop();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 23) {
            adjustHeightMarshmallow();
        }
    }
}
