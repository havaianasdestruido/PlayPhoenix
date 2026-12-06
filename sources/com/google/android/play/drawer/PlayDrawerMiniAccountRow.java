package com.google.android.play.drawer;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.play.R$id;

/* loaded from: classes.dex */
class PlayDrawerMiniAccountRow extends FrameLayout {
    private TextView mAccountName;

    public PlayDrawerMiniAccountRow(Context context) {
        super(context);
    }

    public PlayDrawerMiniAccountRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mAccountName = (TextView) findViewById(R$id.mini_account_name);
    }
}
