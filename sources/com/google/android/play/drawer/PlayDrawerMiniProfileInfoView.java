package com.google.android.play.drawer;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.play.R$id;

/* loaded from: classes.dex */
class PlayDrawerMiniProfileInfoView extends RelativeLayout {
    private TextView mDisplayName;
    private ImageView mToggleAccountListButton;

    public PlayDrawerMiniProfileInfoView(Context context) {
        this(context, null);
    }

    public PlayDrawerMiniProfileInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mDisplayName = (TextView) findViewById(R$id.mini_display_name);
        this.mToggleAccountListButton = (ImageView) findViewById(R$id.mini_toggle_account_list_button);
    }
}
