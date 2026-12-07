package com.google.android.play.drawer;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.music.R;
/* loaded from: classes2.dex */
class PlayDrawerMiniAccountRow extends FrameLayout {
    private TextView mAccountName;

    public PlayDrawerMiniAccountRow(Context context) {
        super(context);
    }

    public PlayDrawerMiniAccountRow(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mAccountName = (TextView) findViewById(R.id.mini_account_name);
    }

    public void bind(String accountName) {
        this.mAccountName.setText(accountName);
        setContentDescription(getResources().getString(R.string.play_drawer_content_description_switch_account, accountName));
    }
}
