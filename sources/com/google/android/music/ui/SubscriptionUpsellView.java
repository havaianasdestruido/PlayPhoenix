package com.google.android.music.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class SubscriptionUpsellView extends LinearLayout {
    private Button mNoThanksButton;
    private Button mSubscribeButton;
    private TextView mUpsellTextView;

    public SubscriptionUpsellView(Context context) {
        this(context, null);
    }

    public SubscriptionUpsellView(Context context, AttributeSet attributes) {
        super(context, attributes);
        initializeView(context, attributes, 0);
    }

    public SubscriptionUpsellView(Context context, AttributeSet attributes, int defStyleAttr) {
        super(context, attributes, defStyleAttr);
        initializeView(context, attributes, defStyleAttr);
    }

    private void initializeView(Context context, AttributeSet attrs, int defStyleAttr) {
        LayoutInflater.from(getContext()).inflate(R.layout.subscription_upsell_contents, this);
        this.mUpsellTextView = (TextView) findViewById(R.id.upsell_text);
        this.mNoThanksButton = (Button) findViewById(R.id.upsell_no_thanks_button);
        this.mSubscribeButton = (Button) findViewById(R.id.subscribe_button);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SubscriptionUpsellView, defStyleAttr, 0);
        try {
            this.mUpsellTextView.setText(obtainStyledAttributes.getString(R.styleable.SubscriptionUpsellView_subscriptionUpsellText));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public void setSubscribeButtonListener(View.OnClickListener listener) {
        this.mSubscribeButton.setOnClickListener(listener);
    }

    public void setNoThanksButtonListener(View.OnClickListener listener) {
        this.mNoThanksButton.setOnClickListener(listener);
    }

    public void setSubscriptionUpsellText(int upsellTextId) {
        this.mUpsellTextView.setText(getResources().getString(upsellTextId));
    }

    public void setSubscriptionUpsellText(String upsellText) {
        this.mUpsellTextView.setText(upsellText);
    }

    public void setVisibilityOfNoThanksButton(boolean visible) {
        if (visible) {
            this.mNoThanksButton.setVisibility(0);
        } else {
            this.mNoThanksButton.setVisibility(8);
        }
    }

    public static SubscriptionUpsellView create(ViewGroup viewGroup, int upsellTextId, boolean noThanksButtonVisible) {
        SubscriptionUpsellView subscriptionUpsellView = (SubscriptionUpsellView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.subscription_upsell_view, viewGroup, false);
        subscriptionUpsellView.setSubscriptionUpsellText(upsellTextId);
        subscriptionUpsellView.setVisibilityOfNoThanksButton(noThanksButtonVisible);
        return subscriptionUpsellView;
    }
}
