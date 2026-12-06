package com.google.android.play.drawer;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.play.R$id;
import com.google.android.play.image.FifeImageView;

/* loaded from: classes.dex */
class PlayDrawerAccountRow extends RelativeLayout {
    private TextView mAccountName;
    private FifeImageView mAvatar;

    public PlayDrawerAccountRow(Context context) {
        super(context);
    }

    public PlayDrawerAccountRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mAvatar = (FifeImageView) findViewById(R$id.avatar);
        this.mAccountName = (TextView) findViewById(R$id.account_name);
    }
}
