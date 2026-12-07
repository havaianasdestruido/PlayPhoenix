package com.google.android.play.headerlist;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.play.R;

/* loaded from: classes2.dex */
public class PlayHeaderListTabContainer extends LinearLayout {
    private int mIndexForSelection;
    private boolean mPaddingValidForTabs;
    private Path mRoundedTopRectPath;
    private int mSelectedIndicator;
    private int mSelectedTriangleBase;
    private int mSelectedTriangleHeight;
    private Paint mSelectedTrianglePaint;
    private int mSelectedUnderlineCornerRadius;
    private int mSelectedUnderlineInset;
    private final Paint mSelectedUnderlinePaint;
    private int mSelectedUnderlineThickness;
    private float mSelectionOffset;
    private int mStripWidth;
    private Path mTrianglePath;
    private boolean mUseFloatingTabPadding;
    private static int[] sSelectedLeftRight = new int[2];
    private static int[] sNextLeftRight = new int[2];

    public PlayHeaderListTabContainer(Context context) {
        this(context, null);
    }

    public PlayHeaderListTabContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
        setWillNotDraw(false);
        Resources resources = context.getResources();
        this.mSelectedUnderlineThickness = resources.getDimensionPixelSize(R.dimen.play_header_list_tab_strip_selected_long_rectangular_underline_height);
        this.mSelectedUnderlineCornerRadius = resources.getDimensionPixelSize(R.dimen.play_header_list_tab_strip_selected_underline_corner_radius);
        this.mSelectedUnderlineInset = resources.getDimensionPixelSize(R.dimen.play_header_list_tab_strip_selected_underline_inset);
        this.mSelectedUnderlinePaint = new Paint();
        this.mSelectedIndicator = 0;
    }

    public void setSelectedIndicator(int selectedIndicator) {
        if (selectedIndicator == this.mSelectedIndicator) {
            return;
        }
        this.mSelectedIndicator = selectedIndicator;
        if (selectedIndicator == 2) {
            this.mSelectedUnderlineThickness = getContext().getResources().getDimensionPixelSize(R.dimen.play_header_list_tab_strip_selected_short_rounded_underline_height);
            Path path = new Path();
            this.mRoundedTopRectPath = path;
            path.setFillType(Path.FillType.EVEN_ODD);
        } else if (selectedIndicator == 1) {
            this.mSelectedTriangleBase = getContext().getResources().getDimensionPixelSize(R.dimen.play_header_list_tab_strip_selected_triangle_base);
            this.mSelectedTriangleHeight = getContext().getResources().getDimensionPixelSize(R.dimen.play_header_list_tab_strip_selected_triangle_height);
            Paint paint = new Paint();
            this.mSelectedTrianglePaint = paint;
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            this.mSelectedTrianglePaint.setAntiAlias(true);
            Path path2 = new Path();
            this.mTrianglePath = path2;
            path2.setFillType(Path.FillType.EVEN_ODD);
        }
        invalidate();
    }

    public void setSelectedIndicatorColor(int color) {
        int i = this.mSelectedIndicator;
        if (i == 0 || i == 2) {
            this.mSelectedUnderlinePaint.setColor(color);
        } else if (i == 1) {
            this.mSelectedTrianglePaint.setColor(color);
        }
        invalidate();
    }

    public void setSelectedUnderlineThickness(int thickness) {
        this.mSelectedUnderlineThickness = thickness;
        invalidate();
    }

    public void setSelectedTriangleBaseWidth(int width) {
        this.mSelectedTriangleBase = width;
        invalidate();
    }

    public void setSelectedTriangleHeight(int height) {
        this.mSelectedTriangleHeight = height;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPageScrolled(int position, float positionOffset) {
        this.mIndexForSelection = position;
        this.mSelectionOffset = positionOffset;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPageSelected(int position) {
        this.mIndexForSelection = position;
        this.mSelectionOffset = 0.0f;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setStripWidth(int width) {
        if (this.mStripWidth != width || !this.mPaddingValidForTabs) {
            this.mStripWidth = width;
            updatePadding();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void invalidateTabPadding() {
        this.mPaddingValidForTabs = false;
    }

    private void updatePadding() {
        int i;
        int i2;
        if (this.mUseFloatingTabPadding) {
            i2 = getResources().getDimensionPixelSize(R.dimen.play_header_list_tab_floating_padding);
            i = i2;
        } else {
            int i3 = this.mStripWidth / 2;
            View childAt = getChildAt(0);
            if (childAt == null) {
                i = 0;
            } else {
                childAt.measure(-2, -2);
                i = i3 - (childAt.getMeasuredWidth() / 2);
            }
            View childAt2 = getChildAt(getChildCount() - 1);
            if (childAt2 == null) {
                i2 = 0;
            } else {
                childAt2.measure(-2, -2);
                i2 = i3 - (childAt2.getMeasuredWidth() / 2);
            }
            if (ViewCompat.getLayoutDirection(this) == 0) {
                int i4 = i;
                i = i2;
                i2 = i4;
            }
        }
        ViewCompat.setPaddingRelative(this, i2, 0, i, 0);
        this.mPaddingValidForTabs = true;
    }

    public void setUseFloatingTabPadding(boolean useFloatingTabPadding) {
        if (this.mUseFloatingTabPadding != useFloatingTabPadding) {
            this.mUseFloatingTabPadding = useFloatingTabPadding;
            updatePadding();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        View childAt = null;
        if (getChildCount() > 0 && this.mIndexForSelection < getChildCount()) {
            getUnderlineEdges(getChildAt(this.mIndexForSelection), sSelectedLeftRight);
            if (this.mSelectionOffset > 0.0f && this.mIndexForSelection < getChildCount() - 1) {
                getUnderlineEdges(getChildAt(this.mIndexForSelection + 1), sNextLeftRight);
                int[] iArr = sSelectedLeftRight;
                float f = this.mSelectionOffset;
                int[] iArr2 = sNextLeftRight;
                iArr[0] = (int) ((iArr2[0] * f) + ((1.0f - f) * iArr[0]));
                iArr[1] = (int) ((iArr2[1] * f) + ((1.0f - f) * iArr[1]));
            }
            int height = getHeight();
            int i = this.mSelectedIndicator;
            if (i == 0) {
                int[] iArr3 = sSelectedLeftRight;
                canvas.drawRect(iArr3[0], height - this.mSelectedUnderlineThickness, iArr3[1], height, this.mSelectedUnderlinePaint);
            } else if (i == 2) {
                updateCachedRoundedTopRectPath(sSelectedLeftRight[0] + childAt.getPaddingLeft() + this.mSelectedUnderlineInset, height - this.mSelectedUnderlineThickness, (sSelectedLeftRight[1] - childAt.getPaddingRight()) - this.mSelectedUnderlineInset, height, this.mSelectedUnderlineCornerRadius);
                canvas.drawPath(this.mRoundedTopRectPath, this.mSelectedUnderlinePaint);
            } else if (i == 1) {
                int[] iArr4 = sSelectedLeftRight;
                int i2 = (iArr4[0] + iArr4[1]) / 2;
                this.mTrianglePath.reset();
                float f2 = height;
                this.mTrianglePath.moveTo(i2 - (this.mSelectedTriangleBase / 2), f2);
                this.mTrianglePath.lineTo(i2, height - this.mSelectedTriangleHeight);
                this.mTrianglePath.lineTo(i2 + (this.mSelectedTriangleBase / 2), f2);
                this.mTrianglePath.close();
                canvas.drawPath(this.mTrianglePath, this.mSelectedTrianglePaint);
            }
        }
    }

    private static void getUnderlineEdges(View view, int[] outLeftRight) {
        if (!(view instanceof TextView)) {
            outLeftRight[0] = view.getLeft();
            outLeftRight[1] = view.getRight();
            return;
        }
        TextView textView = (TextView) view;
        CharSequence text = textView.getText();
        if (text == null || text.length() == 0) {
            outLeftRight[0] = (textView.getLeft() + textView.getRight()) / 2;
            outLeftRight[1] = outLeftRight[0];
            return;
        }
        outLeftRight[0] = textView.getLeft();
        outLeftRight[1] = textView.getRight();
    }

    private void updateCachedRoundedTopRectPath(float left, float top, float right, float bottom, float radius) {
        if (radius < 0.0f) {
            radius = 0.0f;
        }
        float f = right - left;
        this.mRoundedTopRectPath.reset();
        this.mRoundedTopRectPath.moveTo(right, top + radius);
        float f2 = -radius;
        this.mRoundedTopRectPath.rQuadTo(0.0f, f2, f2, f2);
        this.mRoundedTopRectPath.rLineTo(-(f - (2.0f * radius)), 0.0f);
        this.mRoundedTopRectPath.rQuadTo(f2, 0.0f, f2, radius);
        this.mRoundedTopRectPath.rLineTo(0.0f, (bottom - top) - radius);
        this.mRoundedTopRectPath.rLineTo(f, 0.0f);
        this.mRoundedTopRectPath.close();
    }
}
