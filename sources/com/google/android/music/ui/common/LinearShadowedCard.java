package com.google.android.music.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.play.cardview.CardViewGroupDelegate;
import com.google.android.play.cardview.CardViewGroupDelegates;

/* loaded from: classes2.dex */
public class LinearShadowedCard extends ForegroundLinearLayout {
    public LinearShadowedCard(Context context) {
        this(context, null);
    }

    public LinearShadowedCard(Context context, AttributeSet attrs) {
        super(context, attrs);
        getCardViewGroupDelegate().initialize(this, context, attrs, 0);
    }

    public LinearShadowedCard(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        getCardViewGroupDelegate().initialize(this, context, attrs, defStyle);
    }

    public CardViewGroupDelegate getCardViewGroupDelegate() {
        return CardViewGroupDelegates.IMPL;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        getCardViewGroupDelegate().setBackgroundColor(this, color);
    }
}
