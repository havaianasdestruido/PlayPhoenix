package com.google.android.play.layout;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class PlayCardViewMedium extends PlayCardViewBase {
    public PlayCardViewMedium(Context context) {
        this(context, null);
    }

    public PlayCardViewMedium(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        measureThumbnailSpanningHeight(heightMeasureSpec);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // com.google.android.play.layout.PlayCardViewBase
    public int getCardType() {
        return 2;
    }
}
