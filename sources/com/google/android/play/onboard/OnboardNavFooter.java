package com.google.android.play.onboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.play.R$color;
import com.google.android.play.R$id;
import com.google.android.play.R$layout;
import com.google.android.play.widget.PageIndicator;

/* loaded from: classes.dex */
public class OnboardNavFooter extends FrameLayout {
    protected final TextView mEndButton;
    protected final PageIndicator mPageIndicator;
    protected final TextView mStartButton;

    public OnboardNavFooter(Context context) {
        this(context, null);
    }

    public OnboardNavFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OnboardNavFooter(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public OnboardNavFooter(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R$layout.play_onboard_nav_footer, this);
        setBackgroundColor(context.getResources().getColor(R$color.play_onboard_app_color_dark));
        this.mStartButton = (TextView) findViewById(R$id.start_button);
        this.mEndButton = (TextView) findViewById(R$id.end_button);
        this.mPageIndicator = (PageIndicator) findViewById(R$id.page_indicator);
    }
}
