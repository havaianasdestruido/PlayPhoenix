package com.google.android.play.drawer;

import android.accounts.Account;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.play.R$dimen;
import com.google.android.play.R$id;
import com.google.android.play.image.FifeImageView;

/* loaded from: classes.dex */
class PlayDrawerProfileInfoView extends FrameLayout implements FifeImageView.OnLoadedListener, View.OnClickListener {
    private View mAccountInfoContainer;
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

    /* loaded from: classes.dex */
    public interface OnAvatarClickedListener {
        void onAvatarClicked(Account account);
    }

    public PlayDrawerProfileInfoView(Context context) {
        this(context, null);
    }

    public PlayDrawerProfileInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void adjustHeightMarshmallow() {
        WindowInsets rootWindowInsets = getRootWindowInsets();
        Resources resources = getResources();
        getLayoutParams().height = resources.getDimensionPixelSize(R$dimen.play_drawer_profile_info_base_height) + rootWindowInsets.getStableInsetTop();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 23) {
            adjustHeightMarshmallow();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Account account;
        OnAvatarClickedListener onAvatarClickedListener = this.mOnAvatarClickedListener;
        if (onAvatarClickedListener == null) {
            return;
        }
        if (view == this.mProfileAvatarImage) {
            account = this.mProfileAccount;
        } else if (view == this.mSecondaryAvatarImageFrameLeft) {
            account = this.mSecondaryAccountLeft;
        } else if (view != this.mSecondaryAvatarImageFrameRight) {
            return;
        } else {
            account = this.mSecondaryAccountRight;
        }
        onAvatarClickedListener.onAvatarClicked(account);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mProfileCoverImage = (FifeImageView) findViewById(R$id.cover_photo);
        this.mProfileAvatarImage = (FifeImageView) findViewById(R$id.avatar);
        this.mSecondaryAvatarImageFrameLeft = findViewById(R$id.secondary_avatar_frame_left);
        this.mSecondaryAvatarImageLeft = (FifeImageView) findViewById(R$id.secondary_avatar_left);
        this.mSecondaryAvatarImageFrameRight = findViewById(R$id.secondary_avatar_frame_right);
        this.mSecondaryAvatarImageRight = (FifeImageView) findViewById(R$id.secondary_avatar_right);
        this.mDisplayName = (TextView) findViewById(R$id.display_name);
        this.mAccountName = (TextView) findViewById(R$id.account_name);
        this.mToggleAccountListButton = (ImageView) findViewById(R$id.toggle_account_list_button);
        this.mAccountInfoContainer = findViewById(R$id.account_info_container);
        this.mProfileAvatarImage.setOnClickListener(this);
        this.mSecondaryAvatarImageFrameLeft.setOnClickListener(this);
        this.mSecondaryAvatarImageLeft.setDuplicateParentStateEnabled(true);
        this.mSecondaryAvatarImageFrameRight.setOnClickListener(this);
        this.mSecondaryAvatarImageRight.setDuplicateParentStateEnabled(true);
    }

    @Override // com.google.android.play.image.FifeImageView.OnLoadedListener
    public void onLoaded(FifeImageView fifeImageView, Bitmap bitmap) {
    }
}
