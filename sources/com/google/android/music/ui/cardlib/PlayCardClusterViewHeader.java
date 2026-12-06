package com.google.android.music.ui.cardlib;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.ui.common.ForegroundLinearLayout;

/* loaded from: classes2.dex */
public class PlayCardClusterViewHeader extends ForegroundLinearLayout {
    private Button mMoreView;
    private TextView mTitleMain;
    private TextView mTitleSecondary;

    public PlayCardClusterViewHeader(Context context) {
        this(context, null);
    }

    public PlayCardClusterViewHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mTitleMain = (TextView) findViewById(R.id.header_title_main);
        this.mTitleSecondary = (TextView) findViewById(R.id.header_title_secondary);
        this.mMoreView = (Button) findViewById(R.id.header_more);
    }

    public void setContent(String titleMain, String titleSecondary, String more) {
        this.mTitleMain.setText(titleMain);
        if (TextUtils.isEmpty(titleSecondary)) {
            this.mTitleSecondary.setVisibility(8);
        } else {
            this.mTitleSecondary.setText(Html.fromHtml(titleSecondary));
            this.mTitleSecondary.setVisibility(0);
        }
        if (TextUtils.isEmpty(more)) {
            this.mMoreView.setVisibility(8);
        } else {
            this.mMoreView.setText(more.toUpperCase());
            this.mMoreView.setVisibility(0);
        }
        Button button = this.mMoreView;
        button.setClickable(button.getVisibility() == 0);
    }

    public void setMoreButtonClickHandler(View.OnClickListener listener) {
        this.mMoreView.setOnClickListener(listener);
        this.mMoreView.setFocusable(listener != null);
        setOnClickListener(listener);
        setFocusable(listener != null);
    }
}
