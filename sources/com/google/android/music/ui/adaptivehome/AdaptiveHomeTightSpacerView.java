package com.google.android.music.ui.adaptivehome;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class AdaptiveHomeTightSpacerView extends RelativeLayout {
    private View mPageDivider;
    private TextView mPageSubtitle;
    private TextView mPageTitle;
    private TextView mShuffleButton;

    public AdaptiveHomeTightSpacerView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mPageTitle = (TextView) findViewById(R.id.page_title);
        this.mPageDivider = findViewById(R.id.page_divider);
        this.mPageSubtitle = (TextView) findViewById(R.id.page_subtitle);
        this.mShuffleButton = (TextView) findViewById(R.id.shuffle_button);
    }

    public void bind(AdaptiveHomeSpacerViewModel viewModel) {
        this.mPageTitle.setText(viewModel.getPageTitle());
        this.mPageTitle.setTextColor(viewModel.getPageTitleColor());
        this.mPageDivider.setBackgroundColor(viewModel.getUnderlineColor());
        this.mPageSubtitle.setText(viewModel.getPageSubtitle());
        this.mPageSubtitle.setTextColor(viewModel.getPageSubtitleColor());
        this.mShuffleButton.setVisibility(viewModel.getShuffleButtonVisible() ? 0 : 8);
    }

    public void setShuffleClickHandler(final ShuffleClickHandler handler) {
        this.mShuffleButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.music.ui.adaptivehome.AdaptiveHomeTightSpacerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                handler.onClick(v);
            }
        });
    }
}
