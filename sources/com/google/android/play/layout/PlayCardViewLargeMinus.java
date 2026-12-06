package com.google.android.play.layout;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class PlayCardViewLargeMinus extends PlayCardViewMedium {
    public PlayCardViewLargeMinus(Context context) {
        this(context, null);
    }

    public PlayCardViewLargeMinus(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.google.android.play.layout.PlayCardViewMedium, com.google.android.play.layout.PlayCardViewBase
    public int getCardType() {
        return 3;
    }
}
