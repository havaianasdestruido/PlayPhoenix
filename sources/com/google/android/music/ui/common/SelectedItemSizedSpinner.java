package com.google.android.music.ui.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

/* loaded from: classes2.dex */
public class SelectedItemSizedSpinner extends Spinner {
    private View mMeasurementItemView;
    private Rect mPaddingRect;

    public SelectedItemSizedSpinner(Context context) {
        super(context);
        this.mMeasurementItemView = null;
        this.mPaddingRect = new Rect();
    }

    public SelectedItemSizedSpinner(Context context, int mode) {
        super(context, mode);
        this.mMeasurementItemView = null;
        this.mPaddingRect = new Rect();
    }

    public SelectedItemSizedSpinner(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mMeasurementItemView = null;
        this.mPaddingRect = new Rect();
    }

    public SelectedItemSizedSpinner(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mMeasurementItemView = null;
        this.mPaddingRect = new Rect();
    }

    public SelectedItemSizedSpinner(Context context, AttributeSet attrs, int defStyleAttr, int mode) {
        super(context, attrs, defStyleAttr, mode);
        this.mMeasurementItemView = null;
        this.mPaddingRect = new Rect();
    }

    public SelectedItemSizedSpinner(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes, int mode) {
        super(context, attrs, defStyleAttr, defStyleRes, mode);
        this.mMeasurementItemView = null;
        this.mPaddingRect = new Rect();
    }

    public SelectedItemSizedSpinner(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes, int mode, Resources.Theme popupTheme) {
        super(context, attrs, defStyleAttr, defStyleRes, mode, popupTheme);
        this.mMeasurementItemView = null;
        this.mPaddingRect = new Rect();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(Math.min(measureContentWidth(getAdapter(), getBackground()), View.MeasureSpec.getSize(widthMeasureSpec)), getMeasuredHeight());
    }

    int measureContentWidth(SpinnerAdapter adapter, Drawable background) {
        if (adapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        View view = adapter.getView(getSelectedItemPosition(), this.mMeasurementItemView, this);
        this.mMeasurementItemView = view;
        if (view.getLayoutParams() == null) {
            this.mMeasurementItemView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        this.mMeasurementItemView.measure(makeMeasureSpec, makeMeasureSpec2);
        int measuredWidth = this.mMeasurementItemView.getMeasuredWidth();
        if (background != null) {
            background.getPadding(this.mPaddingRect);
            return measuredWidth + this.mPaddingRect.left + this.mPaddingRect.right;
        }
        return measuredWidth;
    }
}
