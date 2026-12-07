package com.google.android.play.layout;

import android.content.Context;
import android.support.v4.view.ViewCompat;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.music.R;
import com.google.android.play.utils.PlayUtils;

/* loaded from: classes2.dex */
public class PlayRatingBadgeContainer extends FrameLayout {
    private View mBadge;
    private View mRatingBar;

    public PlayRatingBadgeContainer(Context context) {
        this(context, null);
    }

    public PlayRatingBadgeContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mRatingBar = findViewById(R.id.li_rating);
        this.mBadge = findViewById(R.id.li_badge);
    }

    @Override // android.view.View
    public int getBaseline() {
        if (this.mBadge.getVisibility() != 8) {
            return this.mBadge.getBaseline();
        }
        if (this.mRatingBar.getVisibility() != 8) {
            return this.mRatingBar.getBaseline();
        }
        return getMeasuredHeight();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int i2;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (this.mRatingBar.getVisibility() == 8) {
            i = 0;
            i2 = 0;
        } else {
            this.mRatingBar.measure(0, 0);
            if (this.mRatingBar.getMeasuredWidth() > size) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
                this.mRatingBar.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i = this.mRatingBar.getMeasuredWidth();
            i2 = this.mRatingBar.getMeasuredHeight();
        }
        if (this.mBadge.getVisibility() != 8) {
            this.mBadge.measure(View.MeasureSpec.makeMeasureSpec(size, RecyclerView.UNDEFINED_DURATION), 0);
            i = Math.max(i, this.mBadge.getMeasuredWidth());
            i2 = Math.max(i2, this.mBadge.getMeasuredHeight());
        }
        setMeasuredDimension(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        boolean z = ViewCompat.getLayoutDirection(this) == 0;
        int width = getWidth();
        if (this.mRatingBar.getVisibility() != 8) {
            int measuredWidth = this.mRatingBar.getMeasuredWidth();
            int viewLeftFromParentStart = PlayUtils.getViewLeftFromParentStart(width, measuredWidth, z, 0);
            View view = this.mRatingBar;
            view.layout(viewLeftFromParentStart, 0, measuredWidth + viewLeftFromParentStart, view.getMeasuredHeight());
        }
        if (this.mBadge.getVisibility() != 8) {
            int measuredWidth2 = this.mBadge.getMeasuredWidth();
            int viewLeftFromParentStart2 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth2, z, 0);
            View view2 = this.mBadge;
            view2.layout(viewLeftFromParentStart2, 0, measuredWidth2 + viewLeftFromParentStart2, view2.getMeasuredHeight());
        }
    }
}
