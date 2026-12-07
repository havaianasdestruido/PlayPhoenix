package com.google.android.play.drawer;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.finsky.protos.nano.DocV2;
import com.google.android.music.R;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.image.FifeImageView;
import com.google.android.play.utils.DocV2Utils;
import com.google.wireless.android.finsky.proto2api.Common;

/* loaded from: classes2.dex */
class PlayDrawerAccountRow extends RelativeLayout {
    private TextView mAccountName;
    private FifeImageView mAvatar;

    public PlayDrawerAccountRow(Context context) {
        super(context);
    }

    public PlayDrawerAccountRow(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mAvatar = (FifeImageView) findViewById(R.id.avatar);
        this.mAccountName = (TextView) findViewById(R.id.account_name);
    }

    public void bind(DocV2 accountDoc, String accountName, BitmapLoader bitmapLoader) {
        this.mAccountName.setText(accountName);
        setContentDescription(getResources().getString(R.string.play_drawer_content_description_switch_account, accountName));
        if (accountDoc == null) {
            this.mAvatar.setLocalImageBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.ic_profile_none));
            return;
        }
        Common.Image firstImageOfType = DocV2Utils.getFirstImageOfType(accountDoc, Common.Image.ImageType.HIRES_PREVIEW);
        this.mAvatar.setImage(firstImageOfType.getImageUrl(), firstImageOfType.getSupportsFifeUrlOptions(), bitmapLoader);
    }
}
