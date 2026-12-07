package com.google.android.play.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.util.Pools;
import android.support.v4.view.MarginLayoutParamsCompat;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import android.support.v4.view.accessibility.AccessibilityRecordCompat;
import android.support.v7.widget.LinearSmoothScroller;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.play.R;
import com.google.android.play.utils.Compound;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FlowLayoutManager extends RecyclerView.LayoutManager {
    public static final int HALF_VISIBLE_HEIGHT = Compound.floatLengthToCompound(0.5f);
    private static final Rect sDecorInsets = new Rect();
    private int mComputedScrollExtent;
    private int mComputedScrollOffset;
    private int mComputedScrollRange;
    private int mExtraRenderAreaBottomCompound;
    private int mExtraRenderAreaTopCompound;
    private FillState mFillState;
    private boolean mItemChangesAffectFlow;
    private SavedState mPendingSavedState;
    private int mPendingScrollPosition;
    private int mPendingScrollPositionOffset;
    private boolean mRespectChildLayoutRequests;
    private final List<ParagraphInfo> mSections;
    private boolean mTrueAnchorAtPositionZero;
    private OnViewRenderedListener mViewRenderedListener;
    private boolean mWasViewRenderedListenerAutoRegistered;

    /* loaded from: classes2.dex */
    public interface AutoRegisteredOnViewRenderedListener extends OnViewRenderedListener {
    }

    /* loaded from: classes2.dex */
    public interface OnViewRenderedListener {
        void onViewRendered(RecyclerView.ViewHolder viewHolder);
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        static Field sViewHolderField;
        public int bottomMarginCompound;
        public int endMarginCompound;
        public int firstLineTopMarginCompound;
        public int flow;
        public int flowHeightCompound;
        public int flowInsetBottomCompound;
        public int flowInsetEndCompound;
        public int flowInsetStartCompound;
        public int flowInsetTopCompound;
        public int flowWidthCompound;
        public float gridColumnCount;
        public int gridInsetEnd;
        public int gridInsetStart;
        public int gridMinCellSize;
        public int heightCompound;
        public int lastLineBottomMarginCompound;
        public int lineWrap;
        public int maxGridWidth;
        public int startMarginCompound;
        public int topMarginCompound;
        public int vAlign;
        public int widthCompound;

        public LayoutParams(Context context, AttributeSet attrs) {
            super(context, attrs);
            this.gridInsetStart = 0;
            this.gridInsetEnd = 0;
            this.maxGridWidth = 0;
            this.gridColumnCount = 0.0f;
            this.gridMinCellSize = 0;
            this.topMarginCompound = Integer.MAX_VALUE;
            this.startMarginCompound = Integer.MAX_VALUE;
            this.endMarginCompound = Integer.MAX_VALUE;
            this.bottomMarginCompound = Integer.MAX_VALUE;
            this.firstLineTopMarginCompound = Integer.MAX_VALUE;
            this.lastLineBottomMarginCompound = Integer.MAX_VALUE;
            this.vAlign = 0;
            this.flow = 0;
            this.flowInsetTopCompound = 0;
            this.flowInsetStartCompound = 0;
            this.flowInsetEndCompound = 0;
            this.flowInsetBottomCompound = 0;
            this.flowWidthCompound = -1;
            this.flowHeightCompound = -1;
            this.lineWrap = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.FlowLayoutManager_Layout_Style);
            int resourceId = obtainStyledAttributes.getResourceId(R.styleable.FlowLayoutManager_Layout_Style_layout_flmStyle, R.style.FlowLayoutManager_Layout_Default);
            obtainStyledAttributes.recycle();
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attrs, R.styleable.FlowLayoutManager_Layout, 0, resourceId);
            this.widthCompound = getCompoundLayoutDimension(obtainStyledAttributes2, "layout_flmWidth", R.styleable.FlowLayoutManager_Layout_layout_flmWidth, this.width);
            this.heightCompound = getCompoundLayoutDimension(obtainStyledAttributes2, "layout_flmHeight", R.styleable.FlowLayoutManager_Layout_layout_flmHeight, this.height);
            this.gridInsetStart = obtainStyledAttributes2.getDimensionPixelOffset(R.styleable.FlowLayoutManager_Layout_layout_flmGridInsetStart, 0);
            this.gridInsetEnd = obtainStyledAttributes2.getDimensionPixelOffset(R.styleable.FlowLayoutManager_Layout_layout_flmGridInsetEnd, 0);
            this.maxGridWidth = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.FlowLayoutManager_Layout_layout_flmMaxGridWidth, 0);
            this.gridColumnCount = obtainStyledAttributes2.getFloat(R.styleable.FlowLayoutManager_Layout_layout_flmGridColumnCount, 0.0f);
            this.gridMinCellSize = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.FlowLayoutManager_Layout_layout_flmGridMinCellSize, 0);
            int compound = Compound.getCompound(obtainStyledAttributes2, "layout_flmMargin", R.styleable.FlowLayoutManager_Layout_layout_flmMargin, false);
            this.topMarginCompound = getCompoundMargin(obtainStyledAttributes2, "layout_flmMarginTop", R.styleable.FlowLayoutManager_Layout_layout_flmMarginTop, compound);
            this.startMarginCompound = getCompoundMargin(obtainStyledAttributes2, "layout_flmMarginStart", R.styleable.FlowLayoutManager_Layout_layout_flmMarginStart, compound);
            this.endMarginCompound = getCompoundMargin(obtainStyledAttributes2, "layout_flmMarginEnd", R.styleable.FlowLayoutManager_Layout_layout_flmMarginEnd, compound);
            this.bottomMarginCompound = getCompoundMargin(obtainStyledAttributes2, "layout_flmMarginBottom", R.styleable.FlowLayoutManager_Layout_layout_flmMarginBottom, compound);
            this.firstLineTopMarginCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmMarginTopForFirstLine", R.styleable.FlowLayoutManager_Layout_layout_flmMarginTopForFirstLine, false);
            this.lastLineBottomMarginCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmMarginBottomForLastLine", R.styleable.FlowLayoutManager_Layout_layout_flmMarginBottomForLastLine, false);
            this.vAlign = obtainStyledAttributes2.getInteger(R.styleable.FlowLayoutManager_Layout_layout_flmVAlign, 0);
            this.flow = obtainStyledAttributes2.getInteger(R.styleable.FlowLayoutManager_Layout_layout_flmFlow, 0);
            this.flowInsetTopCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmFlowInsetTop", R.styleable.FlowLayoutManager_Layout_layout_flmFlowInsetTop, false);
            this.flowInsetStartCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmFlowInsetStart", R.styleable.FlowLayoutManager_Layout_layout_flmFlowInsetStart, false);
            this.flowInsetEndCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmFlowInsetEnd", R.styleable.FlowLayoutManager_Layout_layout_flmFlowInsetEnd, false);
            this.flowInsetBottomCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmFlowInsetBottom", R.styleable.FlowLayoutManager_Layout_layout_flmFlowInsetBottom, false);
            this.flowWidthCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmFlowWidth", R.styleable.FlowLayoutManager_Layout_layout_flmFlowWidth, true);
            this.flowHeightCompound = Compound.getCompound(obtainStyledAttributes2, "layout_flmFlowHeight", R.styleable.FlowLayoutManager_Layout_layout_flmFlowHeight, true);
            this.lineWrap = obtainStyledAttributes2.getInteger(R.styleable.FlowLayoutManager_Layout_layout_flmLineWrap, 0);
            obtainStyledAttributes2.recycle();
        }

        public LayoutParams(LayoutParams source) {
            super((ViewGroup.MarginLayoutParams) source);
            this.gridInsetStart = 0;
            this.gridInsetEnd = 0;
            this.maxGridWidth = 0;
            this.gridColumnCount = 0.0f;
            this.gridMinCellSize = 0;
            this.topMarginCompound = Integer.MAX_VALUE;
            this.startMarginCompound = Integer.MAX_VALUE;
            this.endMarginCompound = Integer.MAX_VALUE;
            this.bottomMarginCompound = Integer.MAX_VALUE;
            this.firstLineTopMarginCompound = Integer.MAX_VALUE;
            this.lastLineBottomMarginCompound = Integer.MAX_VALUE;
            this.vAlign = 0;
            this.flow = 0;
            this.flowInsetTopCompound = 0;
            this.flowInsetStartCompound = 0;
            this.flowInsetEndCompound = 0;
            this.flowInsetBottomCompound = 0;
            this.flowWidthCompound = -1;
            this.flowHeightCompound = -1;
            this.lineWrap = 0;
            this.widthCompound = source.widthCompound;
            this.heightCompound = source.heightCompound;
            this.maxGridWidth = source.maxGridWidth;
            this.gridInsetStart = source.gridInsetStart;
            this.gridInsetEnd = source.gridInsetEnd;
            this.gridColumnCount = source.gridColumnCount;
            this.gridMinCellSize = source.gridMinCellSize;
            this.topMarginCompound = source.topMarginCompound;
            this.startMarginCompound = source.startMarginCompound;
            this.endMarginCompound = source.endMarginCompound;
            this.bottomMarginCompound = source.bottomMarginCompound;
            this.firstLineTopMarginCompound = source.firstLineTopMarginCompound;
            this.lastLineBottomMarginCompound = source.lastLineBottomMarginCompound;
            this.vAlign = source.vAlign;
            this.flow = source.flow;
            this.flowInsetTopCompound = source.flowInsetTopCompound;
            this.flowInsetStartCompound = source.flowInsetStartCompound;
            this.flowInsetEndCompound = source.flowInsetEndCompound;
            this.flowInsetBottomCompound = source.flowInsetBottomCompound;
            this.flowWidthCompound = source.flowWidthCompound;
            this.flowHeightCompound = source.flowHeightCompound;
            this.lineWrap = source.lineWrap;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
            this.gridInsetStart = 0;
            this.gridInsetEnd = 0;
            this.maxGridWidth = 0;
            this.gridColumnCount = 0.0f;
            this.gridMinCellSize = 0;
            this.topMarginCompound = Integer.MAX_VALUE;
            this.startMarginCompound = Integer.MAX_VALUE;
            this.endMarginCompound = Integer.MAX_VALUE;
            this.bottomMarginCompound = Integer.MAX_VALUE;
            this.firstLineTopMarginCompound = Integer.MAX_VALUE;
            this.lastLineBottomMarginCompound = Integer.MAX_VALUE;
            this.vAlign = 0;
            this.flow = 0;
            this.flowInsetTopCompound = 0;
            this.flowInsetStartCompound = 0;
            this.flowInsetEndCompound = 0;
            this.flowInsetBottomCompound = 0;
            this.flowWidthCompound = -1;
            this.flowHeightCompound = -1;
            this.lineWrap = 0;
            this.widthCompound = this.width;
            this.heightCompound = this.height;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
            this.gridInsetStart = 0;
            this.gridInsetEnd = 0;
            this.maxGridWidth = 0;
            this.gridColumnCount = 0.0f;
            this.gridMinCellSize = 0;
            this.topMarginCompound = Integer.MAX_VALUE;
            this.startMarginCompound = Integer.MAX_VALUE;
            this.endMarginCompound = Integer.MAX_VALUE;
            this.bottomMarginCompound = Integer.MAX_VALUE;
            this.firstLineTopMarginCompound = Integer.MAX_VALUE;
            this.lastLineBottomMarginCompound = Integer.MAX_VALUE;
            this.vAlign = 0;
            this.flow = 0;
            this.flowInsetTopCompound = 0;
            this.flowInsetStartCompound = 0;
            this.flowInsetEndCompound = 0;
            this.flowInsetBottomCompound = 0;
            this.flowWidthCompound = -1;
            this.flowHeightCompound = -1;
            this.lineWrap = 0;
            this.widthCompound = this.width;
            this.heightCompound = this.height;
        }

        public LayoutParams(int width, int height) {
            super(width, height);
            this.gridInsetStart = 0;
            this.gridInsetEnd = 0;
            this.maxGridWidth = 0;
            this.gridColumnCount = 0.0f;
            this.gridMinCellSize = 0;
            this.topMarginCompound = Integer.MAX_VALUE;
            this.startMarginCompound = Integer.MAX_VALUE;
            this.endMarginCompound = Integer.MAX_VALUE;
            this.bottomMarginCompound = Integer.MAX_VALUE;
            this.firstLineTopMarginCompound = Integer.MAX_VALUE;
            this.lastLineBottomMarginCompound = Integer.MAX_VALUE;
            this.vAlign = 0;
            this.flow = 0;
            this.flowInsetTopCompound = 0;
            this.flowInsetStartCompound = 0;
            this.flowInsetEndCompound = 0;
            this.flowInsetBottomCompound = 0;
            this.flowWidthCompound = -1;
            this.flowHeightCompound = -1;
            this.lineWrap = 0;
            this.widthCompound = width;
            this.heightCompound = height;
        }

        @Override // android.view.ViewGroup.LayoutParams
        protected void setBaseAttributes(TypedArray typedArray, int widthAttr, int heightAttr) {
            this.width = typedArray.getLayoutDimension(widthAttr, Integer.MAX_VALUE);
            this.height = typedArray.getLayoutDimension(heightAttr, Integer.MAX_VALUE);
        }

        private static int getCompoundLayoutDimension(TypedArray typedArray, String attrName, int index, int androidNamespaceParam) {
            if (typedArray.hasValue(index) || androidNamespaceParam == Integer.MAX_VALUE) {
                return Compound.getCompound(typedArray, attrName, index, true);
            }
            if (-2 <= androidNamespaceParam && androidNamespaceParam <= 16777215) {
                return androidNamespaceParam;
            }
            String positionDescription = typedArray.getPositionDescription();
            StringBuilder sb = new StringBuilder(String.valueOf(positionDescription).length() + 36 + String.valueOf(attrName).length());
            sb.append(positionDescription);
            sb.append(": out-of-range dimension length for ");
            sb.append(attrName);
            throw new IllegalArgumentException(sb.toString());
        }

        private static int getCompoundMargin(TypedArray typedArray, String attrName, int index, int defaultMarginCompound) {
            if (typedArray.hasValue(index)) {
                return Compound.getCompound(typedArray, attrName, index, false);
            }
            return defaultMarginCompound;
        }

        int getEffectiveLineWrapAction() {
            if (this.widthCompound == -1 || this.flow != 0) {
                return 2;
            }
            return this.lineWrap & 3;
        }

        int getLineWrapFlow() {
            return this.lineWrap & 12;
        }

        boolean isAnchorCandidate() {
            return getEffectiveLineWrapAction() == 2 && getLineWrapFlow() == 8;
        }

        float getGridDefinition(int fullContextWidth, ItemInfo item) {
            float f;
            int i = this.gridInsetStart;
            int i2 = this.gridInsetEnd;
            int i3 = (fullContextWidth - i) - i2;
            int i4 = this.maxGridWidth;
            if (i4 > 0 && i3 > i4) {
                int i5 = i3 - i4;
                int i6 = i5 >> 1;
                i += i6;
                i2 += i6 + (i5 & 1);
                i3 = i4;
            }
            int i7 = this.gridMinCellSize;
            if (i7 <= 0) {
                f = this.gridColumnCount;
                if (f <= 0.0f) {
                    f = Float.NaN;
                }
            } else {
                float f2 = i3 / i7;
                f = this.gridColumnCount;
                if (0.0f >= f || f > f2) {
                    f = (float) Math.max(1.0d, Math.floor(f2));
                }
            }
            if (item != null) {
                item.mGridCellSize = Math.max(0, i3) / f;
                item.mGridInsetStart = i;
                item.mGridInsetEnd = i2;
            }
            return f;
        }

        int getTopMargin(float cellSize) {
            int i = this.topMarginCompound;
            if (i == Integer.MAX_VALUE) {
                return this.topMargin;
            }
            return getPixelSize("layout_flmMarginTop", i, cellSize, false);
        }

        int getTopMarginForFirstLine(float cellSize) {
            int i = this.firstLineTopMarginCompound;
            if (i == Integer.MAX_VALUE) {
                return getTopMargin(cellSize);
            }
            return getPixelSize("layout_flmMarginTopForFirstLine", i, cellSize, false);
        }

        int getStartMargin(float cellSize) {
            int i = this.startMarginCompound;
            if (i == Integer.MAX_VALUE) {
                return MarginLayoutParamsCompat.getMarginStart(this);
            }
            return getPixelSize("layout_flmMarginStart", i, cellSize, false);
        }

        int getEndMargin(float cellSize) {
            int i = this.endMarginCompound;
            if (i == Integer.MAX_VALUE) {
                return MarginLayoutParamsCompat.getMarginEnd(this);
            }
            return getPixelSize("layout_flmMarginEnd", i, cellSize, false);
        }

        int getBottomMargin(float cellSize) {
            int i = this.bottomMarginCompound;
            if (i == Integer.MAX_VALUE) {
                return this.bottomMargin;
            }
            return getPixelSize("layout_flmMarginBottom", i, cellSize, false);
        }

        int getBottomMarginForLastLine(float cellSize) {
            int i = this.lastLineBottomMarginCompound;
            if (i == Integer.MAX_VALUE) {
                return getBottomMargin(cellSize);
            }
            return getPixelSize("layout_flmMarginBottomForLastLine", i, cellSize, false);
        }

        int getFlowWidth(float cellSize) {
            return getPixelSize("layout_flmFlowWidth", this.flowWidthCompound, cellSize, true);
        }

        int getFlowHeight(float cellSize) {
            return getPixelSize("layout_flmFlowHeight", this.flowHeightCompound, cellSize, true);
        }

        int getFlowInsetTop(float cellSize) {
            return getPixelSize("layout_flmFlowInsetTop", this.flowInsetTopCompound, cellSize, false);
        }

        int getFlowInsetStart(float cellSize) {
            return getPixelSize("layout_flmFlowInsetStart", this.flowInsetStartCompound, cellSize, false);
        }

        int getFlowInsetEnd(float cellSize) {
            return getPixelSize("layout_flmFlowInsetEnd", this.flowInsetEndCompound, cellSize, false);
        }

        int getFlowInsetBottom(float cellSize) {
            return getPixelSize("layout_flmFlowInsetBottom", this.flowInsetBottomCompound, cellSize, false);
        }

        private int getPixelSize(String name, int compound, float unitSize, boolean isSize) {
            if (!Compound.isCompoundFloat(compound)) {
                return compound;
            }
            if (isSize && compound < 0) {
                return compound;
            }
            if (Float.isNaN(unitSize)) {
                throw new IllegalArgumentException(String.valueOf(name).concat(" uses grid-based measurement, which is disabled"));
            }
            return (int) (unitSize * Float.intBitsToFloat(compound));
        }

        int resolveWidthAndMakeMeasureSpec(float cellSize, int remainingLineWidth, int horizontalDecorationSize) {
            int pixelSize = getPixelSize("layout_flmWidth", this.widthCompound, cellSize, true);
            int i = 1073741824;
            if (pixelSize == -3) {
                this.width = remainingLineWidth;
            } else if (pixelSize == -2) {
                i = RecyclerView.UNDEFINED_DURATION;
                this.width = -2;
            } else if (pixelSize == -1) {
                this.width = -1;
            } else {
                if (Compound.isCompoundFloat(this.widthCompound)) {
                    remainingLineWidth = Math.max(0, pixelSize - horizontalDecorationSize);
                } else if (pixelSize < 0) {
                    StringBuilder sb = new StringBuilder(51);
                    sb.append("Unknown enum value for layout_flmWidth: ");
                    sb.append(pixelSize);
                    throw new IllegalArgumentException(sb.toString());
                } else {
                    remainingLineWidth = pixelSize;
                }
                this.width = remainingLineWidth;
            }
            return View.MeasureSpec.makeMeasureSpec(remainingLineWidth, i);
        }

        int resolveHeightAndMakeMeasureSpec(float cellSize, int verticalDecorationSize, FlowLayoutManager manager) {
            int pixelSize = getPixelSize("layout_flmHeight", this.heightCompound, cellSize, true);
            int i = 1073741824;
            int i2 = 0;
            if (pixelSize == -4) {
                if (this.flow != 0 && this.flowHeightCompound >= 0) {
                    i2 = Math.max(0, getFlowHeight(cellSize) + getFlowInsetTop(cellSize) + getFlowInsetBottom(cellSize));
                } else {
                    i = 0;
                }
                this.height = -1;
            } else if (pixelSize == -2) {
                this.height = -2;
                i = 0;
            } else if (pixelSize == -1) {
                i2 = ((((manager.getHeight() - manager.getPaddingTop()) - manager.getPaddingBottom()) - verticalDecorationSize) - getTopMargin(cellSize)) - getBottomMargin(cellSize);
                this.height = -1;
            } else {
                if (Compound.isCompoundFloat(this.heightCompound)) {
                    i2 = Math.max(0, pixelSize - verticalDecorationSize);
                } else if (pixelSize < 0) {
                    StringBuilder sb = new StringBuilder(47);
                    sb.append("Unknown value for layout_flmHeight: ");
                    sb.append(pixelSize);
                    throw new IllegalArgumentException(sb.toString());
                } else {
                    i2 = pixelSize;
                }
                this.height = i2;
            }
            return View.MeasureSpec.makeMeasureSpec(i2, i);
        }

        String debugGetViewHolderDump() {
            if (sViewHolderField == null) {
                try {
                    Field declaredField = RecyclerView.LayoutParams.class.getDeclaredField("mViewHolder");
                    declaredField.setAccessible(true);
                    sViewHolderField = declaredField;
                } catch (Exception e) {
                    String valueOf = String.valueOf(e.getMessage());
                    return valueOf.length() != 0 ? "failed: ".concat(valueOf) : new String("failed: ");
                }
            }
            try {
                return String.valueOf(sViewHolderField.get(this));
            } catch (Exception e2) {
                String valueOf2 = String.valueOf(e2.getMessage());
                return valueOf2.length() != 0 ? "failed: ".concat(valueOf2) : new String("failed: ");
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public LayoutParams generateLayoutParams(Context context, AttributeSet attrs) {
        return new LayoutParams(context, attrs);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View child, int widthUsed, int heightUsed) {
        if (child.getLayoutParams() instanceof LayoutParams) {
            throw new UnsupportedOperationException("Views using FlowLayoutManager.LayoutParams should not be measured with measureChildWithMargins()");
        }
        super.measureChildWithMargins(child, widthUsed, heightUsed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ItemInfo {
        private static final Pools.Pool<ItemInfo> sPool = new Pools.SimplePool(30);
        public int mBaseline;
        public int mDecoratedHeight;
        public int mDecoratedWidth;
        public float mGridCellSize;
        public int mGridInsetEnd;
        public int mGridInsetStart;
        public int mMarginBottom;
        public int mMarginBottomForLastLine;
        public int mMarginEnd;
        public int mMarginStart;
        public int mMarginTop;
        public int mMarginTopForFirstLine;
        public boolean mMeasuredInCurrentPass;
        public int mTopOffset;
        public int mVAlign;

        public static ItemInfo obtain() {
            ItemInfo acquire = sPool.acquire();
            return acquire != null ? acquire : new ItemInfo();
        }

        private ItemInfo() {
            reset();
        }

        public void loadParams(LayoutParams params, int fullContextWidth) {
            params.getGridDefinition(fullContextWidth, this);
            this.mMarginTop = params.getTopMargin(this.mGridCellSize);
            this.mMarginTopForFirstLine = params.getTopMarginForFirstLine(this.mGridCellSize);
            this.mMarginStart = params.getStartMargin(this.mGridCellSize);
            this.mMarginEnd = params.getEndMargin(this.mGridCellSize);
            this.mMarginBottom = params.getBottomMargin(this.mGridCellSize);
            this.mMarginBottomForLastLine = params.getBottomMarginForLastLine(this.mGridCellSize);
            this.mVAlign = params.vAlign;
        }

        public boolean hasSameGridAs(ItemInfo other) {
            return Float.compare(this.mGridCellSize, other.mGridCellSize) == 0 && this.mGridInsetStart == other.mGridInsetStart && this.mGridInsetEnd == other.mGridInsetEnd;
        }

        public void loadMeasurements(FlowLayoutManager layoutManager, View child, boolean expectSame) {
            int i;
            int decoratedMeasuredWidth = layoutManager.getDecoratedMeasuredWidth(child);
            int decoratedMeasuredHeight = layoutManager.getDecoratedMeasuredHeight(child);
            int baseline = child.getBaseline();
            if (baseline < 0 || baseline > child.getMeasuredHeight()) {
                i = decoratedMeasuredHeight;
            } else {
                i = layoutManager.getTopDecorationHeight(child) + baseline;
            }
            if (expectSame && (decoratedMeasuredWidth != this.mDecoratedWidth || decoratedMeasuredHeight != this.mDecoratedHeight || i != this.mBaseline)) {
                Log.w("FlowLayoutManager", "Child measurement changed without notifying from the adapter! Some layout may be incorrect.");
            }
            this.mDecoratedWidth = decoratedMeasuredWidth;
            this.mDecoratedHeight = decoratedMeasuredHeight;
            this.mBaseline = i;
            this.mMeasuredInCurrentPass = true;
        }

        public void recycle() {
            reset();
            sPool.release(this);
        }

        private void reset() {
            this.mDecoratedWidth = -1;
            this.mDecoratedHeight = -1;
            this.mMarginTop = 0;
            this.mMarginTopForFirstLine = 0;
            this.mMarginStart = 0;
            this.mMarginEnd = 0;
            this.mMarginBottom = 0;
            this.mMarginBottomForLastLine = 0;
            this.mBaseline = 0;
            this.mVAlign = 0;
            this.mGridInsetStart = 0;
            this.mGridInsetEnd = 0;
            this.mGridCellSize = Float.NaN;
            this.mTopOffset = 0;
            this.mMeasuredInCurrentPass = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class MultiItemInfo {
        public int mMeasureMode;
        public int mPositionStart;
        public int mTotalHeight;

        protected abstract boolean invalidateFromInternal(int position);

        protected abstract int onArrange(boolean fullArrangementRequired, int totalItemCount);

        public abstract int validPositionEnd();

        private MultiItemInfo() {
        }

        public final void invalidateHeight() {
            this.mTotalHeight = -1;
        }

        public final int arrangeIfNecessary(int totalItemCount) {
            int i = (this.mPositionStart == 0 ? 1 : 0) | (validPositionEnd() == totalItemCount ? 2 : 0);
            if (this.mTotalHeight == -1 || i != this.mMeasureMode) {
                this.mTotalHeight = Math.max(0, onArrange(this.mTotalHeight == -1, totalItemCount));
                this.mMeasureMode = i;
            }
            return this.mTotalHeight;
        }

        public final int invalidateFrom(int position) {
            if (position <= this.mPositionStart) {
                invalidateHeight();
                return 2;
            } else if (invalidateFromInternal(position)) {
                invalidateHeight();
                return 1;
            } else {
                return 0;
            }
        }

        public void offsetPositions(int delta) {
            this.mPositionStart += delta;
        }

        protected void reset() {
            invalidateHeight();
            this.mPositionStart = -1;
            this.mMeasureMode = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class LineInfo extends MultiItemInfo {
        public int mOffsetStart;

        public abstract void clearMeasuredInCurrentPass();

        abstract void debugPrint(int lineIndex, StringBuilder output);

        public abstract int getItemTopOffset(int position);

        public abstract void recycle();

        private LineInfo() {
            super();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class InlineFlowLineInfo extends LineInfo {
        private static final Pools.Pool<InlineFlowLineInfo> sPool = new Pools.SimplePool(10);
        public final List<ItemInfo> mItems;
        public int mLineWidth;
        public int mUsedWidth;

        public static InlineFlowLineInfo obtain(int positionStart, int lineWidth, int offsetStart, ItemInfo measuredFirstItem) {
            InlineFlowLineInfo acquire = sPool.acquire();
            if (acquire == null) {
                acquire = new InlineFlowLineInfo();
            }
            acquire.mPositionStart = positionStart;
            acquire.mOffsetStart = offsetStart;
            acquire.mLineWidth = lineWidth;
            acquire.addMeasuredItem(measuredFirstItem);
            return acquire;
        }

        private InlineFlowLineInfo() {
            super();
            this.mItems = new ArrayList();
            reset();
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        public void clearMeasuredInCurrentPass() {
            for (int size = this.mItems.size() - 1; size >= 0; size--) {
                this.mItems.get(size).mMeasuredInCurrentPass = false;
            }
        }

        public void addMeasuredItem(ItemInfo item) {
            if (!item.mMeasuredInCurrentPass) {
                throw new IllegalArgumentException("Item not measured");
            }
            this.mUsedWidth += item.mDecoratedWidth + item.mMarginStart + item.mMarginEnd;
            this.mItems.add(item);
            invalidateHeight();
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        public int validPositionEnd() {
            return this.mPositionStart + this.mItems.size();
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected int onArrange(boolean fullArrangementRequired, int totalItemCount) {
            if (fullArrangementRequired) {
                verticallyAlignItems();
            }
            return normalizeOffsetsAndAddMargins(this.mPositionStart == 0, this.mPositionStart + this.mItems.size() == totalItemCount);
        }

        private void verticallyAlignItems() {
            int size = this.mItems.size();
            int i = RecyclerView.UNDEFINED_DURATION;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                ItemInfo itemInfo = this.mItems.get(i4);
                if (itemInfo.mVAlign == 0) {
                    int i5 = -itemInfo.mBaseline;
                    itemInfo.mTopOffset = i5;
                    if (i5 < i3) {
                        i3 = i5;
                    }
                    int i6 = itemInfo.mDecoratedHeight + i5;
                    if (i6 > i2) {
                        i2 = i6;
                    }
                } else if (itemInfo.mDecoratedHeight > i) {
                    i = itemInfo.mDecoratedHeight;
                }
            }
            if (i == Integer.MIN_VALUE) {
                return;
            }
            int i7 = i2 - i3;
            if (i7 < i) {
                if (i7 == 0) {
                    i3 = 0;
                } else {
                    i3 = (int) (i * (i3 / i7));
                }
                i2 = i3 + i;
            }
            for (int i8 = 0; i8 < size; i8++) {
                ItemInfo itemInfo2 = this.mItems.get(i8);
                int i9 = itemInfo2.mVAlign;
                if (i9 == 1) {
                    itemInfo2.mTopOffset = i2 - itemInfo2.mDecoratedHeight;
                } else if (i9 == 2) {
                    itemInfo2.mTopOffset = i3;
                }
            }
        }

        private int normalizeOffsetsAndAddMargins(boolean isFirstLine, boolean isLastLine) {
            int size = this.mItems.size();
            if (size == 0) {
                return 0;
            }
            int i = Integer.MAX_VALUE;
            int i2 = RecyclerView.UNDEFINED_DURATION;
            for (int i3 = 0; i3 < size; i3++) {
                ItemInfo itemInfo = this.mItems.get(i3);
                int i4 = itemInfo.mTopOffset - (isFirstLine ? itemInfo.mMarginTopForFirstLine : itemInfo.mMarginTop);
                if (i4 < i) {
                    i = i4;
                }
                int i5 = itemInfo.mTopOffset + itemInfo.mDecoratedHeight + (isLastLine ? itemInfo.mMarginBottomForLastLine : itemInfo.mMarginBottom);
                if (i5 > i2) {
                    i2 = i5;
                }
            }
            if (i != 0) {
                for (int i6 = 0; i6 < size; i6++) {
                    this.mItems.get(i6).mTopOffset -= i;
                }
                i2 -= i;
            }
            return Math.max(0, i2);
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        public int getItemTopOffset(int position) {
            return this.mItems.get(position - this.mPositionStart).mTopOffset;
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected boolean invalidateFromInternal(int position) {
            int size = this.mItems.size();
            if (this.mPositionStart + size <= position) {
                return false;
            }
            int i = position - this.mPositionStart;
            for (int i2 = size - 1; i2 >= i; i2--) {
                ItemInfo remove = this.mItems.remove(i2);
                this.mUsedWidth -= (remove.mDecoratedWidth + remove.mMarginStart) + remove.mMarginEnd;
                remove.recycle();
            }
            return true;
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        public void recycle() {
            reset();
            sPool.release(this);
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected void reset() {
            super.reset();
            this.mLineWidth = 0;
            this.mUsedWidth = 0;
            for (int size = this.mItems.size() - 1; size >= 0; size--) {
                this.mItems.get(size).recycle();
            }
            this.mItems.clear();
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        void debugPrint(int lineIndex, StringBuilder output) {
            output.append('@');
            output.append(this.mPositionStart);
            output.append('-');
            output.append(validPositionEnd());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class NestedFlowLineInfo extends LineInfo {
        private static final Pools.Pool<NestedFlowLineInfo> sPool = new Pools.SimplePool(10);
        public ItemInfo mCreator;
        public boolean mCreatorHeightWrapsChildFlow;
        public int mExtraHeight;
        public int mFlowHeight;
        public int mFlowInsetBottom;
        public int mFlowInsetTop;
        public int mFlowStartOffset;
        public int mFlowWidth;
        public ParagraphInfo mParagraph;

        public static NestedFlowLineInfo obtain(int positionStart, int lineWidth, int offsetStart, ItemInfo measuredCreator, LayoutParams creatorLayoutParams) {
            NestedFlowLineInfo acquire = sPool.acquire();
            if (acquire == null) {
                acquire = new NestedFlowLineInfo();
            }
            acquire.mPositionStart = positionStart;
            acquire.mOffsetStart = offsetStart;
            acquire.init(measuredCreator, creatorLayoutParams, lineWidth);
            return acquire;
        }

        private NestedFlowLineInfo() {
            super();
            reset();
        }

        private void init(ItemInfo measuredCreator, LayoutParams layoutParams, int lineWidth) {
            if (!measuredCreator.mMeasuredInCurrentPass) {
                throw new IllegalArgumentException("creator not measured");
            }
            boolean z = (layoutParams.flow & 4) != 0;
            boolean z2 = (layoutParams.flow & 2) != 0;
            boolean z3 = (layoutParams.flow & 1) != 0;
            if (!z && !z2 && !z3) {
                String valueOf = String.valueOf(Integer.toHexString(layoutParams.flow));
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Unknown flow value: 0x".concat(valueOf) : new String("Unknown flow value: 0x"));
            }
            this.mCreator = measuredCreator;
            this.mCreatorHeightWrapsChildFlow = layoutParams.heightCompound == -4;
            int i = z ? 0 : this.mCreator.mMarginStart + this.mCreator.mDecoratedWidth + this.mCreator.mMarginEnd;
            int flowInsetStart = layoutParams.getFlowInsetStart(this.mCreator.mGridCellSize);
            int flowInsetEnd = layoutParams.getFlowInsetEnd(this.mCreator.mGridCellSize);
            if ((z2 || z) && Compound.isCompoundFloat(layoutParams.flowInsetStartCompound) && this.mCreator.mGridInsetStart != 0 && this.mOffsetStart < this.mCreator.mGridInsetStart) {
                flowInsetStart += this.mCreator.mGridInsetStart - this.mOffsetStart;
            }
            int flowWidth = layoutParams.getFlowWidth(this.mCreator.mGridCellSize);
            this.mFlowWidth = flowWidth;
            if (flowWidth < 0) {
                this.mFlowWidth = Math.max(0, ((lineWidth - i) - flowInsetStart) - flowInsetEnd);
            }
            if (z2) {
                ItemInfo itemInfo = this.mCreator;
                itemInfo.mMarginStart = (lineWidth - itemInfo.mMarginEnd) - this.mCreator.mDecoratedWidth;
                this.mFlowStartOffset = ((lineWidth - i) - flowInsetEnd) - this.mFlowWidth;
            } else {
                this.mFlowStartOffset = i + flowInsetStart;
            }
            this.mFlowInsetTop = layoutParams.getFlowInsetTop(this.mCreator.mGridCellSize);
            this.mFlowInsetBottom = layoutParams.getFlowInsetBottom(this.mCreator.mGridCellSize);
            int flowHeight = layoutParams.getFlowHeight(this.mCreator.mGridCellSize);
            this.mFlowHeight = flowHeight;
            if (flowHeight < 0) {
                this.mFlowHeight = Math.max(0, (this.mCreator.mDecoratedHeight - this.mFlowInsetTop) - this.mFlowInsetBottom);
            }
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        public void clearMeasuredInCurrentPass() {
            ItemInfo itemInfo = this.mCreator;
            if (itemInfo != null) {
                itemInfo.mMeasuredInCurrentPass = false;
            }
            ParagraphInfo paragraphInfo = this.mParagraph;
            if (paragraphInfo != null) {
                paragraphInfo.clearMeasuredInCurrentPass();
            }
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        public int validPositionEnd() {
            if (this.mCreator == null) {
                return this.mPositionStart;
            }
            ParagraphInfo paragraphInfo = this.mParagraph;
            return paragraphInfo == null ? this.mPositionStart + 1 : paragraphInfo.validPositionEnd();
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected int onArrange(boolean fullArrangementRequired, int totalItemCount) {
            int max;
            if (this.mCreator == null) {
                return 0;
            }
            boolean z = this.mPositionStart == 0;
            boolean z2 = this.mPositionStart + 1 == totalItemCount;
            ItemInfo itemInfo = this.mCreator;
            itemInfo.mTopOffset = z ? itemInfo.mMarginTopForFirstLine : itemInfo.mMarginTop;
            int max2 = Math.max(0, this.mCreator.mTopOffset + this.mCreator.mDecoratedHeight + (z2 ? this.mCreator.mMarginBottomForLastLine : this.mCreator.mMarginBottom));
            ParagraphInfo paragraphInfo = this.mParagraph;
            int arrangeIfNecessary = paragraphInfo != null ? paragraphInfo.arrangeIfNecessary(totalItemCount) : 0;
            if (this.mCreatorHeightWrapsChildFlow) {
                this.mExtraHeight = Math.max(0, ((this.mFlowInsetTop + arrangeIfNecessary) + this.mFlowInsetBottom) - this.mCreator.mDecoratedHeight);
                max = Math.max(this.mFlowHeight, arrangeIfNecessary) + this.mFlowInsetBottom;
            } else {
                this.mExtraHeight = 0;
                max = Math.max(this.mFlowHeight + this.mFlowInsetBottom, arrangeIfNecessary);
            }
            return Math.max(max2, this.mCreator.mTopOffset + this.mFlowInsetTop + max);
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        public int getItemTopOffset(int position) {
            if (position == this.mPositionStart) {
                return this.mCreator.mTopOffset;
            }
            if (this.mParagraph != null) {
                return this.mCreator.mTopOffset + this.mFlowInsetTop + this.mParagraph.getItemTopOffset(position);
            }
            return 0;
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected boolean invalidateFromInternal(int position) {
            int invalidateFrom;
            ParagraphInfo paragraphInfo = this.mParagraph;
            if (paragraphInfo == null || (invalidateFrom = paragraphInfo.invalidateFrom(position)) == 0) {
                return false;
            }
            if (invalidateFrom != 2) {
                return true;
            }
            this.mParagraph.recycle();
            this.mParagraph = null;
            return true;
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        public void offsetPositions(int delta) {
            super.offsetPositions(delta);
            ParagraphInfo paragraphInfo = this.mParagraph;
            if (paragraphInfo != null) {
                paragraphInfo.offsetPositions(delta);
            }
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        public void recycle() {
            reset();
            sPool.release(this);
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected void reset() {
            super.reset();
            ItemInfo itemInfo = this.mCreator;
            if (itemInfo != null) {
                itemInfo.recycle();
                this.mCreator = null;
            }
            this.mFlowWidth = 0;
            this.mFlowHeight = 0;
            this.mFlowStartOffset = 0;
            this.mFlowInsetTop = 0;
            this.mFlowInsetBottom = 0;
            this.mExtraHeight = 0;
            ParagraphInfo paragraphInfo = this.mParagraph;
            if (paragraphInfo != null) {
                paragraphInfo.recycle();
                this.mParagraph = null;
            }
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.LineInfo
        void debugPrint(int lineIndex, StringBuilder output) {
            output.append('@');
            output.append(this.mPositionStart);
            output.append("(flow");
            ParagraphInfo paragraphInfo = this.mParagraph;
            if (paragraphInfo != null) {
                paragraphInfo.debugPrint(output);
            } else {
                output.append("{}");
            }
            output.append(')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ParagraphInfo extends MultiItemInfo {
        private static final Pools.Pool<ParagraphInfo> sPool = new Pools.SimplePool(15);
        public final List<LineInfo> mLines;

        public static ParagraphInfo obtain(int positionStart) {
            ParagraphInfo acquire = sPool.acquire();
            if (acquire == null) {
                acquire = new ParagraphInfo();
            }
            acquire.mPositionStart = positionStart;
            return acquire;
        }

        private ParagraphInfo() {
            super();
            this.mLines = new ArrayList();
            reset();
        }

        public final LineInfo getLastLine() {
            if (this.mLines.isEmpty()) {
                return null;
            }
            List<LineInfo> list = this.mLines;
            return list.get(list.size() - 1);
        }

        public void addLine(LineInfo newLine) {
            this.mLines.add(newLine);
            invalidateHeight();
        }

        public void clearMeasuredInCurrentPass() {
            for (int size = this.mLines.size() - 1; size >= 0; size--) {
                this.mLines.get(size).clearMeasuredInCurrentPass();
            }
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        public int validPositionEnd() {
            if (this.mLines.isEmpty()) {
                return this.mPositionStart;
            }
            List<LineInfo> list = this.mLines;
            return list.get(list.size() - 1).validPositionEnd();
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected int onArrange(boolean fullArrangementRequired, int totalItemCount) {
            int size = this.mLines.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += this.mLines.get(i2).arrangeIfNecessary(totalItemCount);
            }
            return i;
        }

        public int getItemTopOffset(int position) {
            int i = 0;
            boolean z = false;
            for (int size = this.mLines.size() - 1; size >= 0; size--) {
                LineInfo lineInfo = this.mLines.get(size);
                if (z) {
                    i += lineInfo.mTotalHeight;
                } else if (lineInfo.mPositionStart <= position) {
                    i = lineInfo.getItemTopOffset(position);
                    z = true;
                }
            }
            return i;
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected boolean invalidateFromInternal(int position) {
            int size = this.mLines.size();
            if (size == 0) {
                return false;
            }
            int i = size - 1;
            int i2 = i;
            while (i2 >= 0) {
                LineInfo lineInfo = this.mLines.get(i2);
                int invalidateFrom = lineInfo.invalidateFrom(position);
                if (invalidateFrom == 0) {
                    return i2 != i;
                } else if (invalidateFrom != 1) {
                    if (invalidateFrom == 2) {
                        lineInfo.recycle();
                        this.mLines.remove(i2);
                    }
                    i2--;
                } else {
                    return true;
                }
            }
            throw new Error("Should not reach here");
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        public void offsetPositions(int delta) {
            super.offsetPositions(delta);
            for (int size = this.mLines.size() - 1; size >= 0; size--) {
                this.mLines.get(size).offsetPositions(delta);
            }
        }

        public void recycle() {
            reset();
            sPool.release(this);
        }

        @Override // com.google.android.play.layout.FlowLayoutManager.MultiItemInfo
        protected void reset() {
            super.reset();
            for (int size = this.mLines.size() - 1; size >= 0; size--) {
                this.mLines.get(size).recycle();
            }
            this.mLines.clear();
        }

        void debugPrint(StringBuilder output) {
            output.append('{');
            if (!this.mLines.isEmpty()) {
                this.mLines.get(0).debugPrint(0, output);
                for (int i = 1; i < this.mLines.size(); i++) {
                    output.append(',');
                    this.mLines.get(i).debugPrint(i, output);
                }
            }
            output.append('}');
        }
    }

    private int findSectionIndexByPosition(int position) {
        int size = this.mSections.size();
        if (size != 0) {
            int i = 0;
            if (this.mSections.get(0).mPositionStart <= position) {
                if (this.mSections.get(size - 1).validPositionEnd() <= position) {
                    return size ^ (-1);
                }
                while (i < size) {
                    int i2 = (i + size) / 2;
                    ParagraphInfo paragraphInfo = this.mSections.get(i2);
                    if (position < paragraphInfo.mPositionStart) {
                        size = i2;
                    } else if (position >= paragraphInfo.validPositionEnd()) {
                        i = i2 + 1;
                    } else {
                        return i2;
                    }
                }
                return i ^ (-1);
            }
        }
        return -1;
    }

    private void removeSectionAt(int sectionIndex) {
        this.mSections.remove(sectionIndex).recycle();
        if (sectionIndex == 0) {
            this.mTrueAnchorAtPositionZero = true;
        }
    }

    private void recycleAllSections() {
        for (int size = this.mSections.size() - 1; size >= 0; size--) {
            this.mSections.get(size).recycle();
        }
        this.mSections.clear();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        recycleAllSections();
        super.onDetachedFromWindow(view, recycler);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter oldAdapter, RecyclerView.Adapter newAdapter) {
        handleAutoRegisteredOnViewRenderedLister(newAdapter);
        recycleAllSections();
        super.onAdapterChanged(oldAdapter, newAdapter);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        recycleAllSections();
        super.onItemsChanged(recyclerView);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int positionStart, int itemCount) {
        invalidateAndOffsetPositions(positionStart, positionStart, itemCount);
        super.onItemsAdded(recyclerView, positionStart, itemCount);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int positionStart, int itemCount) {
        invalidateAndOffsetPositions(positionStart, positionStart + itemCount, -itemCount);
        super.onItemsRemoved(recyclerView, positionStart, itemCount);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int from, int to, int itemCount) {
        invalidateAndOffsetPositions(Math.min(from, to), Math.max(from + itemCount, to + itemCount), 0);
        super.onItemsMoved(recyclerView, from, to, itemCount);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int positionStart, int itemCount) {
        if (this.mItemChangesAffectFlow) {
            invalidateAndOffsetPositions(positionStart, positionStart + itemCount, 0);
        }
        super.onItemsUpdated(recyclerView, positionStart, itemCount);
    }

    private void invalidateAndOffsetPositions(int positionStart, int positionEnd, int offset) {
        if (this.mSections.isEmpty()) {
            return;
        }
        int i = 0;
        for (int size = this.mSections.size() - 1; size >= 0; size--) {
            ParagraphInfo paragraphInfo = this.mSections.get(size);
            if (paragraphInfo.mPositionStart >= positionEnd && (paragraphInfo.mPositionStart > 0 || this.mTrueAnchorAtPositionZero)) {
                paragraphInfo.offsetPositions(offset);
            } else {
                i = size + 1;
                break;
            }
        }
        for (int i2 = i - 1; i2 >= 0 && this.mSections.get(i2).invalidateFrom(positionStart) == 2; i2--) {
            removeSectionAt(i2);
        }
    }

    private void debugPrintSections() {
        int size = this.mSections.size();
        StringBuilder sb = new StringBuilder(45);
        sb.append("Layout in bookkeeping: ");
        sb.append(size);
        sb.append(" section(s)");
        Log.d("FlowLayoutManager", sb.toString());
        if (size > 0) {
            StringBuilder sb2 = new StringBuilder();
            ParagraphInfo paragraphInfo = this.mSections.get(0);
            sb2.append("  $0@");
            sb2.append(paragraphInfo.mPositionStart);
            if (paragraphInfo.mPositionStart == 0) {
                sb2.append(this.mTrueAnchorAtPositionZero ? "(real)" : "(fake)");
            }
            sb2.append(':');
            paragraphInfo.debugPrint(sb2);
            Log.d("FlowLayoutManager", sb2.toString());
            for (int i = 1; i < size; i++) {
                sb2.setLength(0);
                ParagraphInfo paragraphInfo2 = this.mSections.get(i);
                sb2.append("  $");
                sb2.append(i);
                sb2.append('@');
                sb2.append(paragraphInfo2.mPositionStart);
                sb2.append(':');
                paragraphInfo2.debugPrint(sb2);
                Log.d("FlowLayoutManager", sb2.toString());
            }
        }
    }

    private int findChildIndexByPosition(int position) {
        int childCount = getChildCount();
        if (childCount != 0) {
            int i = 0;
            if (getPosition(getChildAt(0)) <= position) {
                if (getPosition(getChildAt(childCount - 1)) < position) {
                    return childCount ^ (-1);
                }
                while (i < childCount) {
                    int i2 = (i + childCount) / 2;
                    int position2 = getPosition(getChildAt(i2));
                    if (position2 == position) {
                        return i2;
                    }
                    if (position2 < position) {
                        i = i2 + 1;
                    } else {
                        childCount = i2;
                    }
                }
                return i ^ (-1);
            }
        }
        return -1;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int position) {
        int findChildIndexByPosition = findChildIndexByPosition(position);
        if (findChildIndexByPosition < 0) {
            return null;
        }
        return getChildAt(findChildIndexByPosition);
    }

    private int getOrAddChildWithHint(RecyclerView.Recycler recycler, int position, int positionHint, int indexHint) {
        int i;
        int i2;
        boolean z;
        String debugGetViewHolderDump;
        int i3 = position - positionHint;
        int i4 = -1;
        if (i3 == -1) {
            i = indexHint - 1;
            i4 = indexHint;
        } else if (i3 == 0) {
            i = indexHint;
            i4 = i;
        } else if (i3 == 1) {
            i = indexHint + 1;
            i4 = i;
        } else {
            i = -1;
        }
        if (i >= 0 && i < getChildCount()) {
            int position2 = getPosition(getChildAt(i));
            if (position2 == position) {
                return i;
            }
            if ((i == i4) != (position2 > position)) {
                StringBuilder sb = new StringBuilder(201);
                sb.append("Wrong hint precondition.\n\t position=");
                sb.append(position);
                sb.append("\n\t positionHint=");
                sb.append(positionHint);
                sb.append("\n\t indexHint=");
                sb.append(indexHint);
                sb.append("\n\t potentialIndex=");
                sb.append(i);
                sb.append("\n\t insertIndex=");
                sb.append(i4);
                sb.append("\n\t realChildPosition(potentialIndex)=");
                sb.append(position2);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        if (i4 >= 0) {
            i2 = i;
            z = false;
        } else {
            int findChildIndexByPosition = findChildIndexByPosition(position);
            if (findChildIndexByPosition >= 0) {
                return findChildIndexByPosition;
            }
            i4 = findChildIndexByPosition ^ (-1);
            i2 = findChildIndexByPosition;
            z = true;
        }
        View viewForPosition = recycler.getViewForPosition(position);
        try {
            int position3 = getPosition(viewForPosition);
            if (position3 != position) {
                StringBuilder sb2 = new StringBuilder(69);
                sb2.append("Recycler.getViewForPosition(");
                sb2.append(position);
                sb2.append(") returned a view @");
                sb2.append(position3);
                throw new IllegalStateException(sb2.toString());
            }
            addView(viewForPosition, i4);
            int max = Math.max(0, i4 - 1);
            View childAt = getChildAt(max);
            int position4 = getPosition(childAt);
            String debugGetViewHolderDump2 = ((LayoutParams) childAt.getLayoutParams()).debugGetViewHolderDump();
            int min = Math.min(i4 + 1, getChildCount() - 1);
            int i5 = max + 1;
            String str = debugGetViewHolderDump2;
            int i6 = position4;
            while (i5 <= min) {
                int i7 = min;
                View childAt2 = getChildAt(i5);
                boolean z2 = z;
                int position5 = getPosition(childAt2);
                String debugGetViewHolderDump3 = ((LayoutParams) childAt2.getLayoutParams()).debugGetViewHolderDump();
                if (position5 <= i6) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 305 + String.valueOf(debugGetViewHolderDump3).length());
                    sb3.append("Index/position monotonicity broken!\n\t position=");
                    sb3.append(position);
                    sb3.append("\n\t positionHint=");
                    sb3.append(positionHint);
                    sb3.append("\n\t indexHint=");
                    sb3.append(indexHint);
                    sb3.append("\n\t potentialIndex=");
                    sb3.append(i2);
                    sb3.append("\n\t insertIndex=");
                    sb3.append(i4);
                    sb3.append("\n\t usedBinarySearch=");
                    sb3.append(z2);
                    sb3.append("\n\t p(childAt(");
                    sb3.append(i5 - 1);
                    sb3.append("))=");
                    sb3.append(i6);
                    sb3.append("\n\t   viewHolderDump=");
                    sb3.append(str);
                    sb3.append("\n\t p(childAt(");
                    sb3.append(i5);
                    sb3.append("))=");
                    sb3.append(position5);
                    sb3.append("\n\t   viewHolderDump=");
                    sb3.append(debugGetViewHolderDump3);
                    throw new IllegalStateException(sb3.toString());
                }
                i5++;
                str = debugGetViewHolderDump3;
                i6 = position5;
                z = z2;
                min = i7;
            }
            return i4;
        } catch (RuntimeException e) {
            LayoutParams layoutParams = (LayoutParams) viewForPosition.getLayoutParams();
            if (layoutParams == null) {
                debugGetViewHolderDump = "failed: no LayoutParams";
            } else {
                debugGetViewHolderDump = layoutParams.debugGetViewHolderDump();
            }
            StringBuilder sb4 = new StringBuilder(String.valueOf(debugGetViewHolderDump).length() + 224);
            sb4.append("getOrAddChildWithHint() states at exception:\n\t position=");
            sb4.append(position);
            sb4.append("\n\t positionHint=");
            sb4.append(positionHint);
            sb4.append("\n\t indexHint=");
            sb4.append(indexHint);
            sb4.append("\n\t potentialIndex=");
            sb4.append(i2);
            sb4.append("\n\t insertIndex=");
            sb4.append(i4);
            sb4.append("\n\t usedBinarySearch=");
            sb4.append(z);
            sb4.append("\n\t child's viewHolderDump=");
            sb4.append(debugGetViewHolderDump);
            Log.d("FlowLayoutManager", sb4.toString());
            throw e;
        }
    }

    private void recycleViewsBeforePosition(RecyclerView.Recycler recycler, int position) {
        int findChildIndexByPosition = findChildIndexByPosition(position);
        if (findChildIndexByPosition < 0) {
            findChildIndexByPosition ^= -1;
        }
        for (int i = findChildIndexByPosition - 1; i >= 0; i--) {
            removeAndRecycleViewAt(i, recycler);
        }
    }

    private void recycleViewsAtOrAfter(RecyclerView.Recycler recycler, int childIndex) {
        for (int childCount = getChildCount() - 1; childCount >= 0 && childCount >= childIndex; childCount--) {
            removeAndRecycleViewAt(childCount, recycler);
        }
    }

    private int getFirstVisibleChildAdapterPosition() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getBottom() > 0) {
                return ((LayoutParams) childAt.getLayoutParams()).getViewAdapterPosition();
            }
        }
        return -1;
    }

    private int getLastVisibleChildAdapterPosition() {
        int height = getHeight();
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getTop() < height) {
                return ((LayoutParams) childAt.getLayoutParams()).getViewAdapterPosition();
            }
        }
        return -1;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityEvent event) {
        super.onInitializeAccessibilityEvent(recycler, state, event);
        AccessibilityRecordCompat asRecord = AccessibilityEventCompat.asRecord(event);
        if (asRecord == null || asRecord.getItemCount() == 0) {
            return;
        }
        int firstVisibleChildAdapterPosition = getFirstVisibleChildAdapterPosition();
        int lastVisibleChildAdapterPosition = getLastVisibleChildAdapterPosition();
        if (firstVisibleChildAdapterPosition != -1 && lastVisibleChildAdapterPosition != -1) {
            asRecord.setFromIndex(firstVisibleChildAdapterPosition);
            asRecord.setToIndex(lastVisibleChildAdapterPosition);
        }
    }

    private void debugPrintChildren() {
        int childCount = getChildCount();
        StringBuilder sb = new StringBuilder(42);
        sb.append("current child list: ");
        sb.append(childCount);
        sb.append(" child(ren)");
        Log.d("FlowLayoutManager", sb.toString());
        if (childCount > 0) {
            RecyclerView recyclerView = (RecyclerView) getChildAt(0).getParent();
            StringBuilder sb2 = new StringBuilder();
            for (int i = 0; i < childCount; i++) {
                sb2.append("  #");
                sb2.append(i);
                sb2.append('@');
                View childAt = getChildAt(i);
                sb2.append(getPosition(childAt));
                sb2.append(',');
                sb2.append(recyclerView.getChildViewHolder(childAt));
                Log.d("FlowLayoutManager", sb2.toString());
                sb2.setLength(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class FillState {
        int mHeightFilled;
        int mNextAnchorPosition;
        ItemInfo mNextItem;
        int mNextItemChildIndex;
        LayoutParams mNextItemLayoutParams;
        int mNextItemPosition;

        private FillState() {
        }

        public ItemInfo takeNextItem() {
            ItemInfo itemInfo = this.mNextItem;
            this.mNextItem = null;
            return itemInfo;
        }

        public void reset() {
            this.mHeightFilled = 0;
            this.mNextAnchorPosition = -1;
            this.mNextItemPosition = -1;
            this.mNextItemChildIndex = -1;
            this.mNextItemLayoutParams = null;
            ItemInfo itemInfo = this.mNextItem;
            if (itemInfo != null) {
                itemInfo.recycle();
                this.mNextItem = null;
            }
        }

        public String toString() {
            int i = this.mHeightFilled;
            int i2 = this.mNextAnchorPosition;
            String str = this.mNextItem == null ? "null" : "notnull";
            int i3 = this.mNextItemPosition;
            int i4 = this.mNextItemChildIndex;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 140);
            sb.append("FillState{mHeightFilled=");
            sb.append(i);
            sb.append(",mNextAnchorPosition=");
            sb.append(i2);
            sb.append(",mNextItem=");
            sb.append(str);
            sb.append(",mNextItemPosition=");
            sb.append(i3);
            sb.append(",mNextItemChildIndex=");
            sb.append(i4);
            return sb.toString();
        }
    }

    private void resetFillState() {
        if (this.mFillState == null) {
            this.mFillState = new FillState();
        }
        this.mFillState.reset();
    }

    private View getNextChildIntoFillState(RecyclerView.Recycler recycler, int position, int fullContextWidth) {
        int orAddChildWithHint = getOrAddChildWithHint(recycler, position, this.mFillState.mNextItemPosition, this.mFillState.mNextItemChildIndex);
        View childAt = getChildAt(orAddChildWithHint);
        if (this.mFillState.mNextItemPosition == position) {
            if (this.mFillState.mNextItemChildIndex != orAddChildWithHint) {
                throw new IllegalStateException("Cached next child index incorrect");
            }
            if (this.mFillState.mNextItem == null) {
                throw new IllegalStateException("Cached next child missing ItemInfo");
            }
        } else {
            this.mFillState.mNextItemPosition = position;
            this.mFillState.mNextItemChildIndex = orAddChildWithHint;
            if (this.mFillState.mNextItem != null) {
                throw new IllegalStateException("Did not consume previous ItemInfo");
            }
            this.mFillState.mNextItemLayoutParams = (LayoutParams) childAt.getLayoutParams();
            this.mFillState.mNextItem = ItemInfo.obtain();
            this.mFillState.mNextItem.loadParams(this.mFillState.mNextItemLayoutParams, fullContextWidth);
        }
        return childAt;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f7 A[Catch: RuntimeException -> 0x010f, TryCatch #0 {RuntimeException -> 0x010f, blocks: (B:47:0x00e8, B:51:0x0102, B:50:0x00f7), top: B:57:0x00e8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int fillUpForPosition(android.support.v7.widget.RecyclerView.Recycler r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.layout.FlowLayoutManager.fillUpForPosition(android.support.v7.widget.RecyclerView$Recycler, int, int, int):int");
    }

    private int fillDownForHeight(RecyclerView.Recycler recycler, int startSectionIndex, int height, int totalItemCount) {
        resetFillState();
        int i = height;
        ParagraphInfo paragraphInfo = this.mSections.get(startSectionIndex);
        int i2 = startSectionIndex;
        while (i > 0) {
            int i3 = i2 + 1;
            try {
                ParagraphInfo paragraphInfo2 = i3 == this.mSections.size() ? null : this.mSections.get(i3);
                fillSection(recycler, paragraphInfo, -1, i, paragraphInfo2 == null ? totalItemCount : paragraphInfo2.mPositionStart, totalItemCount);
                i -= this.mFillState.mHeightFilled;
                int i4 = this.mFillState.mNextAnchorPosition;
                if (i4 != -1) {
                    paragraphInfo = ParagraphInfo.obtain(i4);
                    try {
                        this.mSections.add(i3, paragraphInfo);
                    } catch (RuntimeException e) {
                        e = e;
                        i2 = i3;
                        StringBuilder sb = new StringBuilder("fillDownForHeight() states at exception:\n\t startSectionIndex=");
                        sb.append(startSectionIndex);
                        sb.append("\n\t height=");
                        sb.append(height);
                        sb.append("\n\t totalItemCount=");
                        sb.append(totalItemCount);
                        sb.append("\n\t remainingHeight=");
                        sb.append(i);
                        sb.append("\n\t lastSectionIndex=");
                        sb.append(i2);
                        sb.append("\n\t lastSection=");
                        if (paragraphInfo == null) {
                            sb.append("null");
                        } else {
                            paragraphInfo.debugPrint(sb);
                        }
                        sb.append("\n\t mFillState=");
                        sb.append(this.mFillState);
                        Log.d("FlowLayoutManager", sb.toString());
                        throw e;
                    }
                } else if (paragraphInfo.validPositionEnd() == totalItemCount) {
                    break;
                } else {
                    paragraphInfo = paragraphInfo2;
                }
                i2 = i3;
            } catch (RuntimeException e2) {
                /* JADX unused: e = e2; */
            }
        }
        return i;
    }

    private void fillSection(RecyclerView.Recycler recycler, ParagraphInfo section, int positionToCover, int minHeight, int nextSectionStart, int totalItemCount) {
        int i;
        int i2 = nextSectionStart;
        int i3 = -1;
        if (positionToCover == -1 && minHeight <= 0) {
            throw new IllegalArgumentException("Both criteria met before any processing");
        }
        if (section.mPositionStart >= i2) {
            throw new IllegalArgumentException("Section started after limit");
        }
        if (positionToCover >= i2 || i2 > totalItemCount) {
            throw new IllegalArgumentException("positionToCover < nextSectionStart <= totalItemCount does not hold");
        }
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        this.mFillState.mNextAnchorPosition = -1;
        this.mFillState.mHeightFilled = section.arrangeIfNecessary(totalItemCount);
        int i4 = section.mPositionStart;
        LineInfo lastLine = section.getLastLine();
        if (lastLine != null) {
            this.mFillState.mHeightFilled -= lastLine.mTotalHeight;
            if (lastLine.mPositionStart > positionToCover && this.mFillState.mHeightFilled >= minHeight) {
                return;
            }
            int validPositionEnd = lastLine.validPositionEnd();
            i4 = fillExistingLine(recycler, lastLine, nextSectionStart, totalItemCount, width, false, -1);
            if (i4 != validPositionEnd) {
                section.invalidateHeight();
            }
            this.mFillState.mHeightFilled = section.arrangeIfNecessary(totalItemCount);
        }
        while (true) {
            if (i4 > positionToCover && this.mFillState.mHeightFilled >= minHeight) {
                i = -1;
                break;
            } else if (this.mFillState.mNextAnchorPosition != i3 || i4 >= i2) {
                break;
            } else {
                i4 = addLineToParagraph(recycler, section, nextSectionStart, totalItemCount, width, width, 0, false, -1);
                this.mFillState.mHeightFilled = section.arrangeIfNecessary(totalItemCount);
                i2 = nextSectionStart;
                i3 = -1;
            }
        }
        i = -1;
        if (this.mFillState.mNextAnchorPosition != i && i4 > positionToCover && this.mFillState.mHeightFilled >= minHeight) {
            this.mFillState.mNextAnchorPosition = i;
        }
    }

    private int fillExistingLine(RecyclerView.Recycler recycler, LineInfo line, int nextSectionStart, int totalItemCount, int fullContextWidth, boolean inNestedFlow, int remainingFlowHeight) {
        if (line instanceof InlineFlowLineInfo) {
            return fillInlineFlowLine(recycler, (InlineFlowLineInfo) line, nextSectionStart, fullContextWidth, inNestedFlow, remainingFlowHeight);
        }
        return fillNestedFlowLine(recycler, (NestedFlowLineInfo) line, nextSectionStart, totalItemCount, fullContextWidth);
    }

    private int fillInlineFlowLine(RecyclerView.Recycler recycler, InlineFlowLineInfo line, int nextSectionStart, int fullContextWidth, boolean inNestedFlow, int remainingFlowHeight) {
        if (line.mItems.isEmpty()) {
            throw new IllegalArgumentException("Line must not be empty");
        }
        int validPositionEnd = line.validPositionEnd();
        while (validPositionEnd < nextSectionStart && line.mLineWidth - line.mUsedWidth > 1) {
            if (!measureNextItem(recycler, validPositionEnd, fullContextWidth, line.mItems, line.mLineWidth, line.mUsedWidth, line.mOffsetStart, false, inNestedFlow, remainingFlowHeight)) {
                break;
            }
            line.addMeasuredItem(this.mFillState.takeNextItem());
            validPositionEnd++;
        }
        return validPositionEnd;
    }

    private int fillNestedFlowLine(RecyclerView.Recycler recycler, NestedFlowLineInfo line, int nextSectionStart, int totalItemCount, int fullContextWidth) {
        int i;
        ParagraphInfo paragraphInfo;
        int addLineToParagraph;
        if (line.mCreator == null) {
            throw new IllegalArgumentException("Line must not be empty");
        }
        int validPositionEnd = line.validPositionEnd();
        ParagraphInfo paragraphInfo2 = line.mParagraph;
        if (paragraphInfo2 == null) {
            if (line.mFlowWidth == 0 || line.mFlowHeight == 0) {
                return validPositionEnd;
            }
            ParagraphInfo obtain = ParagraphInfo.obtain(validPositionEnd);
            int addLineToParagraph2 = addLineToParagraph(recycler, obtain, nextSectionStart, totalItemCount, fullContextWidth, line.mFlowWidth, line.mOffsetStart + line.mFlowStartOffset, true, line.mFlowHeight);
            if (addLineToParagraph2 == obtain.mPositionStart) {
                obtain.recycle();
                return addLineToParagraph2;
            }
            line.mParagraph = obtain;
            paragraphInfo = obtain;
            i = addLineToParagraph2;
        } else {
            int arrangeIfNecessary = paragraphInfo2.arrangeIfNecessary(totalItemCount);
            LineInfo lastLine = paragraphInfo2.getLastLine();
            if (lastLine == null) {
                throw new IllegalStateException("Empty nested paragraph found!");
            }
            int fillExistingLine = fillExistingLine(recycler, lastLine, nextSectionStart, totalItemCount, fullContextWidth, true, line.mFlowHeight - (arrangeIfNecessary - lastLine.mTotalHeight));
            if (fillExistingLine > validPositionEnd) {
                paragraphInfo2.invalidateHeight();
            }
            i = fillExistingLine;
            paragraphInfo = paragraphInfo2;
        }
        while (true) {
            ParagraphInfo paragraphInfo3 = paragraphInfo;
            addLineToParagraph = addLineToParagraph(recycler, paragraphInfo3, nextSectionStart, totalItemCount, fullContextWidth, line.mFlowWidth, line.mOffsetStart + line.mFlowStartOffset, true, line.mFlowHeight - paragraphInfo.arrangeIfNecessary(totalItemCount));
            if (addLineToParagraph <= i) {
                break;
            }
            i = addLineToParagraph;
        }
        if (addLineToParagraph > validPositionEnd) {
            line.invalidateHeight();
        }
        return addLineToParagraph;
    }

    private int addLineToParagraph(RecyclerView.Recycler recycler, ParagraphInfo paragraph, int nextSectionStart, int totalItemCount, int fullContextWidth, int lineWidth, int lineOffsetStart, boolean inNestedFlow, int remainingFlowHeight) {
        int validPositionEnd = paragraph.validPositionEnd();
        if (validPositionEnd >= nextSectionStart) {
            if (validPositionEnd > nextSectionStart) {
                int i = paragraph.mPositionStart;
                StringBuilder sb = new StringBuilder(73);
                sb.append("p@[");
                sb.append(i);
                sb.append(",");
                sb.append(validPositionEnd);
                sb.append(") should not cover nextSectionStart@");
                sb.append(nextSectionStart);
                throw new IllegalArgumentException(sb.toString());
            }
            return validPositionEnd;
        }
        if (measureNextItem(recycler, validPositionEnd, fullContextWidth, null, lineWidth, 0, lineOffsetStart, paragraph.mPositionStart == validPositionEnd, inNestedFlow, remainingFlowHeight)) {
            if (this.mFillState.mNextItemLayoutParams.flow == 0) {
                InlineFlowLineInfo obtain = InlineFlowLineInfo.obtain(validPositionEnd, lineWidth, lineOffsetStart, this.mFillState.takeNextItem());
                int fillInlineFlowLine = fillInlineFlowLine(recycler, obtain, nextSectionStart, fullContextWidth, inNestedFlow, remainingFlowHeight);
                paragraph.addLine(obtain);
                return fillInlineFlowLine;
            }
            NestedFlowLineInfo obtain2 = NestedFlowLineInfo.obtain(validPositionEnd, lineWidth, lineOffsetStart, this.mFillState.takeNextItem(), this.mFillState.mNextItemLayoutParams);
            int fillNestedFlowLine = fillNestedFlowLine(recycler, obtain2, nextSectionStart, totalItemCount, fullContextWidth);
            paragraph.addLine(obtain2);
            return fillNestedFlowLine;
        }
        return validPositionEnd;
    }

    private boolean measureNextItem(RecyclerView.Recycler recycler, int nextPosition, int fullContextWidth, List<ItemInfo> previousItems, int lineWidth, int usedLineWidth, int lineOffsetStart, boolean atParagraphStart, boolean inNestedFlow, int remainingFlowHeight) {
        boolean z;
        int i;
        int i2;
        View nextChildIntoFillState = getNextChildIntoFillState(recycler, nextPosition, fullContextWidth);
        LayoutParams layoutParams = this.mFillState.mNextItemLayoutParams;
        boolean z2 = previousItems == null || previousItems.isEmpty();
        if (!layoutParams.isAnchorCandidate()) {
            z = true;
        } else if (!inNestedFlow && atParagraphStart) {
            z = false;
        } else {
            this.mFillState.mNextAnchorPosition = nextPosition;
            return false;
        }
        int lineWrapFlow = layoutParams.getLineWrapFlow();
        if (inNestedFlow) {
            if (lineWrapFlow != 4) {
                if (lineWrapFlow == 8) {
                    return false;
                }
                if (z2 && remainingFlowHeight <= 1) {
                    return false;
                }
            } else if (z2) {
                z = false;
            }
        }
        ItemInfo itemInfo = this.mFillState.mNextItem;
        int effectiveLineWrapAction = layoutParams.getEffectiveLineWrapAction();
        if (!z2 && effectiveLineWrapAction != 1) {
            if (effectiveLineWrapAction == 2) {
                return false;
            }
            if (effectiveLineWrapAction != 3) {
                if (!itemInfo.hasSameGridAs(previousItems.get(previousItems.size() - 1))) {
                    return false;
                }
            } else {
                z = false;
            }
        }
        if (layoutParams.widthCompound != -1 || lineWidth >= fullContextWidth) {
            if (z && z2 && lineWidth >= fullContextWidth) {
                z = false;
            }
            int max = Math.max(0, ((lineWidth - usedLineWidth) - itemInfo.mMarginStart) - itemInfo.mMarginEnd);
            if (Compound.isCompoundFloat(layoutParams.widthCompound) && (itemInfo.mGridInsetStart != 0 || itemInfo.mGridInsetEnd != 0)) {
                if (itemInfo.mGridInsetStart > 0) {
                    i2 = Math.max(0, ((itemInfo.mGridInsetStart - lineOffsetStart) - usedLineWidth) - itemInfo.mMarginStart);
                } else if (z2 && lineOffsetStart == 0 && itemInfo.mMarginStart == 0) {
                    i2 = itemInfo.mGridInsetStart;
                } else {
                    i2 = 0;
                }
                int i3 = (fullContextWidth - lineOffsetStart) - lineWidth;
                if (itemInfo.mGridInsetEnd > 0) {
                    i = Math.max(0, (itemInfo.mGridInsetEnd - i3) - itemInfo.mMarginEnd);
                } else if (i3 == 0 && itemInfo.mMarginEnd == 0) {
                    i = itemInfo.mGridInsetEnd;
                } else {
                    i = 0;
                }
                max = Math.max(0, (max - i2) - i);
            } else {
                i = 0;
                i2 = 0;
            }
            calculateItemDecorationsForChild(nextChildIntoFillState, sDecorInsets);
            int i4 = sDecorInsets.left + sDecorInsets.right;
            int i5 = sDecorInsets.top + sDecorInsets.bottom;
            int max2 = Math.max(0, max - i4);
            int resolveWidthAndMakeMeasureSpec = layoutParams.resolveWidthAndMakeMeasureSpec(itemInfo.mGridCellSize, max2, i4);
            int resolveHeightAndMakeMeasureSpec = layoutParams.resolveHeightAndMakeMeasureSpec(itemInfo.mGridCellSize, i5, this);
            if (!z || (max2 != 0 && View.MeasureSpec.getSize(resolveWidthAndMakeMeasureSpec) <= max2)) {
                nextChildIntoFillState.measure(resolveWidthAndMakeMeasureSpec, resolveHeightAndMakeMeasureSpec);
                if (!z || (nextChildIntoFillState.getMeasuredWidth() <= max2 && (ViewCompat.getMeasuredWidthAndState(nextChildIntoFillState) & 16777216) == 0)) {
                    itemInfo.loadMeasurements(this, nextChildIntoFillState, false);
                    if ((layoutParams.flow & 2) == 2) {
                        itemInfo.mMarginEnd += i;
                    } else {
                        itemInfo.mMarginStart += i2;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public FlowLayoutManager setOnViewRenderedListener(OnViewRenderedListener listener) {
        this.mViewRenderedListener = listener;
        this.mWasViewRenderedListenerAutoRegistered = false;
        return this;
    }

    private void handleAutoRegisteredOnViewRenderedLister(RecyclerView.Adapter newAdapter) {
        if (this.mWasViewRenderedListenerAutoRegistered) {
            setOnViewRenderedListener(null);
        }
        if (newAdapter instanceof AutoRegisteredOnViewRenderedListener) {
            this.mViewRenderedListener = (AutoRegisteredOnViewRenderedListener) newAdapter;
            this.mWasViewRenderedListenerAutoRegistered = true;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            this.mPendingScrollPosition = savedState.mReferencePosition;
            this.mPendingScrollPositionOffset = (int) (getHeight() * this.mPendingSavedState.mReferenceOffset);
            this.mPendingSavedState = null;
        }
        int i2 = this.mPendingScrollPosition;
        int i3 = -1;
        if (i2 != -1) {
            if (i2 < 0 || i2 >= state.getItemCount()) {
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = RecyclerView.UNDEFINED_DURATION;
            } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                this.mPendingScrollPositionOffset = getPaddingTop();
            }
        }
        int i4 = this.mPendingScrollPosition;
        if (i4 != -1) {
            i = this.mPendingScrollPositionOffset;
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = RecyclerView.UNDEFINED_DURATION;
            i3 = i4;
        } else {
            View referenceChild = getReferenceChild();
            if (referenceChild != null) {
                i3 = getPosition(referenceChild);
                i = getDecoratedTop(referenceChild);
            } else {
                i = 0;
            }
        }
        layoutViewport(recycler, state, i3, i);
    }

    private int layoutViewport(RecyclerView.Recycler recycler, RecyclerView.State state, int referencePosition, int referenceOffset) {
        int intBitsToFloat;
        int intBitsToFloat2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            int itemCount = state.getItemCount();
            if (itemCount == 0) {
                removeAndRecycleAllViews(recycler);
                recycleAllSections();
                return 0;
            }
            boolean z = referencePosition >= 0 && referencePosition < itemCount;
            int paddingTop = getPaddingTop();
            int max = Math.max(paddingTop, getHeight() - getPaddingBottom());
            if (!z) {
                intBitsToFloat = paddingTop;
            } else if (!Compound.isCompoundInt(this.mExtraRenderAreaTopCompound)) {
                intBitsToFloat = paddingTop - ((int) (((max - paddingTop) * Float.intBitsToFloat(this.mExtraRenderAreaTopCompound)) + 0.5f));
            } else {
                intBitsToFloat = paddingTop - this.mExtraRenderAreaTopCompound;
            }
            if (!Compound.isCompoundInt(this.mExtraRenderAreaBottomCompound)) {
                intBitsToFloat2 = ((int) (((max - paddingTop) * Float.intBitsToFloat(this.mExtraRenderAreaBottomCompound)) + 0.5f)) + max;
            } else {
                intBitsToFloat2 = this.mExtraRenderAreaBottomCompound + max;
            }
            if (state.didStructureChange()) {
                detachAndScrapAttachedViews(recycler);
            }
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = getChildAt(childCount);
                if (((LayoutParams) childAt.getLayoutParams()).viewNeedsUpdate()) {
                    detachAndScrapView(childAt, recycler);
                }
            }
            Integer valueOf = Integer.valueOf(getWidth());
            Integer valueOf2 = Integer.valueOf(getPaddingStart());
            Integer valueOf3 = Integer.valueOf(getPaddingEnd());
            if (!valueOf.equals(state.get(R.id.flm_width)) || !valueOf2.equals(state.get(R.id.flm_paddingStart)) || !valueOf3.equals(state.get(R.id.flm_paddingEnd))) {
                recycleAllSections();
                state.put(R.id.flm_width, valueOf);
                state.put(R.id.flm_paddingStart, valueOf2);
                state.put(R.id.flm_paddingEnd, valueOf3);
            }
            if (this.mRespectChildLayoutRequests) {
                int childCount2 = getChildCount() - 1;
                while (true) {
                    if (childCount2 < 0) {
                        break;
                    }
                    View childAt2 = getChildAt(childCount2);
                    if (childAt2.isLayoutRequested()) {
                        LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
                        if (layoutParams.widthCompound == -2 || layoutParams.widthCompound == -3 || layoutParams.heightCompound == -2 || layoutParams.heightCompound == -4) {
                            int viewAdapterPosition = layoutParams.getViewAdapterPosition();
                            if (viewAdapterPosition < 0) {
                                recycleAllSections();
                                break;
                            }
                            invalidateAndOffsetPositions(viewAdapterPosition, viewAdapterPosition, 0);
                        }
                    }
                    childCount2--;
                }
            }
            for (int size = this.mSections.size() - 1; size >= 0; size--) {
                this.mSections.get(size).clearMeasuredInCurrentPass();
            }
            int i6 = z ? referencePosition : 0;
            int findSectionIndexByPosition = findSectionIndexByPosition(i6);
            if (findSectionIndexByPosition < 0) {
                findSectionIndexByPosition = (findSectionIndexByPosition ^ (-1)) - 1;
            }
            int fillUpForPosition = fillUpForPosition(recycler, findSectionIndexByPosition, i6, itemCount);
            ParagraphInfo paragraphInfo = this.mSections.get(fillUpForPosition);
            if (z) {
                i = referenceOffset - paragraphInfo.getItemTopOffset(i6);
            } else {
                i = paddingTop;
            }
            int fillDownForHeight = intBitsToFloat2 - fillDownForHeight(recycler, fillUpForPosition, intBitsToFloat2 - i, itemCount);
            if (!z) {
                i2 = fillUpForPosition;
                i3 = 0;
            } else {
                i2 = fillUpForPosition;
                i3 = Math.max(0, max - fillDownForHeight);
                i += i3;
                fillDownForHeight += i3;
            }
            int i7 = i;
            int i8 = i2;
            int i9 = i8;
            while (i7 > intBitsToFloat && paragraphInfo.mPositionStart > 0) {
                int fillUpForPosition2 = fillUpForPosition(recycler, i8 - 1, paragraphInfo.mPositionStart - 1, itemCount);
                if (fillUpForPosition2 == i8) {
                    i9++;
                } else {
                    i8 = fillUpForPosition2;
                }
                paragraphInfo = this.mSections.get(i8);
                i7 -= paragraphInfo.mTotalHeight;
            }
            if (z) {
                int max2 = Math.max(0, i7 - paddingTop);
                int i10 = i7 - max2;
                int i11 = i - max2;
                fillDownForHeight -= max2;
                if (max2 > 0 && i3 == 0 && fillDownForHeight < intBitsToFloat2) {
                    fillDownForHeight = intBitsToFloat2 - fillDownForHeight(recycler, i9, intBitsToFloat2 - i11, itemCount);
                    i5 = max2;
                    i4 = i10;
                } else {
                    i5 = max2;
                    i4 = i10;
                }
            } else {
                i4 = i7;
                i5 = 0;
            }
            ParagraphInfo paragraphInfo2 = paragraphInfo;
            int renderAndRecycleViews = renderAndRecycleViews(recycler, intBitsToFloat, Math.min(fillDownForHeight, intBitsToFloat2), i8, i4, paddingTop, max, itemCount);
            if (renderAndRecycleViews < this.mSections.size()) {
                int i12 = this.mSections.get(renderAndRecycleViews).mPositionStart + 5;
                for (int size2 = this.mSections.size() - 1; size2 >= renderAndRecycleViews + 2 && this.mSections.get(size2).mPositionStart >= i12; size2--) {
                    removeSectionAt(size2);
                }
            }
            int i13 = paragraphInfo2.mPositionStart - 5;
            for (int i14 = (i8 - 2) - 1; i14 >= 0; i14--) {
                if (this.mSections.get(i14).mPositionStart < i13) {
                    removeSectionAt(i14);
                }
            }
            return i3 - i5;
        } catch (RuntimeException e) {
            int itemCount2 = state.getItemCount();
            boolean didStructureChange = state.didStructureChange();
            StringBuilder sb = new StringBuilder(160);
            sb.append("layoutViewport() state at exception:\n\t referencePosition=");
            sb.append(referencePosition);
            sb.append("\n\t referenceOffset=");
            sb.append(referenceOffset);
            sb.append("\n\t state.getItemCount()=");
            sb.append(itemCount2);
            sb.append("\n\t didStructureChange=");
            sb.append(didStructureChange);
            Log.d("FlowLayoutManager", sb.toString());
            debugPrintSections();
            debugPrintChildren();
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        r17 = r3;
        r18 = r5;
        r0 = renderLineAt(r15, r4, r1, r20, r10);
        addToComputedScroll(r25, r26, r15, r4);
        r1 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int renderAndRecycleViews(android.support.v7.widget.RecyclerView.Recycler r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27) {
        /*
            r19 = this;
            r6 = r19
            r7 = r20
            r8 = r22
            int r0 = r19.getLayoutDirection()
            r1 = 1
            if (r0 != r1) goto L11
            r10 = 1
            goto L12
        L11:
            r10 = 0
        L12:
            r0 = r27
            r6.startComputingScroll(r0)
            r11 = -1
            r12 = r23
            r0 = r24
            r1 = -1
        L1d:
            if (r0 >= r8) goto L8f
            java.util.List<com.google.android.play.layout.FlowLayoutManager$ParagraphInfo> r2 = r6.mSections
            int r2 = r2.size()
            if (r12 >= r2) goto L8f
            java.util.List<com.google.android.play.layout.FlowLayoutManager$ParagraphInfo> r2 = r6.mSections
            java.lang.Object r2 = r2.get(r12)
            r13 = r2
            com.google.android.play.layout.FlowLayoutManager$ParagraphInfo r13 = (com.google.android.play.layout.FlowLayoutManager.ParagraphInfo) r13
            java.util.List<com.google.android.play.layout.FlowLayoutManager$LineInfo> r2 = r13.mLines
            int r14 = r2.size()
            r15 = r0
            r5 = 0
        L38:
            if (r15 >= r8) goto L87
            if (r5 >= r14) goto L87
            java.util.List<com.google.android.play.layout.FlowLayoutManager$LineInfo> r0 = r13.mLines
            java.lang.Object r0 = r0.get(r5)
            r4 = r0
            com.google.android.play.layout.FlowLayoutManager$LineInfo r4 = (com.google.android.play.layout.FlowLayoutManager.LineInfo) r4
            int r0 = r4.mTotalHeight
            int r3 = r15 + r0
            if (r1 != r11) goto L56
            r2 = r21
            if (r3 <= r2) goto L58
            int r0 = r4.mPositionStart
            r6.recycleViewsBeforePosition(r7, r0)
            r1 = 0
            goto L58
        L56:
            r2 = r21
        L58:
            if (r1 == r11) goto L77
            r0 = r19
            r16 = r1
            r1 = r15
            r2 = r4
            r17 = r3
            r3 = r16
            r9 = r4
            r4 = r20
            r18 = r5
            r5 = r10
            int r0 = r0.renderLineAt(r1, r2, r3, r4, r5)
            r2 = r25
            r3 = r26
            r6.addToComputedScroll(r2, r3, r15, r9)
            r1 = r0
            goto L81
        L77:
            r2 = r25
            r16 = r1
            r17 = r3
            r18 = r5
            r3 = r26
        L81:
            int r5 = r18 + 1
            r15 = r17
            goto L38
        L87:
            r2 = r25
            r3 = r26
            int r12 = r12 + 1
            r0 = r15
            goto L1d
        L8f:
            r6.recycleViewsAtOrAfter(r7, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.layout.FlowLayoutManager.renderAndRecycleViews(android.support.v7.widget.RecyclerView$Recycler, int, int, int, int, int, int, int):int");
    }

    private int renderLineAt(int lineTop, LineInfo line, int nextChildIndex, RecyclerView.Recycler recycler, boolean isRtl) {
        if (line instanceof InlineFlowLineInfo) {
            return renderInlineFlowLineAt(lineTop, (InlineFlowLineInfo) line, nextChildIndex, recycler, isRtl);
        }
        return renderNestedFlowLineAt(lineTop, (NestedFlowLineInfo) line, nextChildIndex, recycler, isRtl);
    }

    private int renderInlineFlowLineAt(int lineTop, InlineFlowLineInfo line, int nextChildIndex, RecyclerView.Recycler recycler, boolean isRtl) {
        int paddingStart = getPaddingStart() + line.mOffsetStart;
        int size = line.mItems.size();
        int i = nextChildIndex;
        for (int i2 = 0; i2 < size; i2++) {
            ItemInfo itemInfo = line.mItems.get(i2);
            i = renderItemAt(lineTop, paddingStart, itemInfo, line.mPositionStart + i2, i, recycler, isRtl, null) + 1;
            paddingStart += itemInfo.mMarginStart + itemInfo.mDecoratedWidth + itemInfo.mMarginEnd;
        }
        return i;
    }

    private int renderNestedFlowLineAt(int lineTop, NestedFlowLineInfo line, int nextChildIndex, RecyclerView.Recycler recycler, boolean isRtl) {
        int renderItemAt = renderItemAt(lineTop, getPaddingStart() + line.mOffsetStart, line.mCreator, line.mPositionStart, nextChildIndex, recycler, isRtl, line) + 1;
        int size = line.mParagraph == null ? 0 : line.mParagraph.mLines.size();
        int i = renderItemAt;
        int i2 = line.mCreator.mTopOffset + lineTop + line.mFlowInsetTop;
        for (int i3 = 0; i3 < size; i3++) {
            LineInfo lineInfo = line.mParagraph.mLines.get(i3);
            i = renderLineAt(i2, lineInfo, i, recycler, isRtl);
            i2 += lineInfo.mTotalHeight;
        }
        return i;
    }

    private int renderItemAt(int itemTop, int itemStart, ItemInfo item, int position, int childIndex, RecyclerView.Recycler recycler, boolean isRtl, NestedFlowLineInfo itemLine) {
        int orAddChildWithHint = getOrAddChildWithHint(recycler, position, position, childIndex);
        View childAt = getChildAt(orAddChildWithHint);
        int i = item.mDecoratedHeight;
        if (itemLine != null && itemLine.mCreatorHeightWrapsChildFlow && itemLine.mExtraHeight > 0) {
            measureDecorated(childAt, item.mDecoratedWidth, item.mDecoratedHeight + itemLine.mExtraHeight);
            i = getDecoratedMeasuredHeight(childAt);
        } else if (!item.mMeasuredInCurrentPass) {
            measureDecorated(childAt, item.mDecoratedWidth, item.mDecoratedHeight);
            item.loadMeasurements(this, childAt, true);
            i = item.mDecoratedHeight;
        }
        int i2 = itemTop + item.mTopOffset;
        int i3 = i2 + i;
        int i4 = itemStart + item.mMarginStart;
        int i5 = item.mDecoratedWidth + i4;
        int width = isRtl ? getWidth() - i5 : i4;
        if (isRtl) {
            i5 = getWidth() - i4;
        }
        layoutDecorated(childAt, width, i2, i5, i3);
        if (this.mViewRenderedListener != null) {
            this.mViewRenderedListener.onViewRendered(((RecyclerView) childAt.getParent()).getChildViewHolder(childAt));
        }
        return orAddChildWithHint;
    }

    private void measureDecorated(View child, int exactDecoratedWidth, int exactDecoratedHeight) {
        calculateItemDecorationsForChild(child, sDecorInsets);
        child.measure(View.MeasureSpec.makeMeasureSpec((exactDecoratedWidth - sDecorInsets.left) - sDecorInsets.right, 1073741824), View.MeasureSpec.makeMeasureSpec((exactDecoratedHeight - sDecorInsets.top) - sDecorInsets.bottom, 1073741824));
    }

    private void startComputingScroll(int itemCount) {
        this.mComputedScrollRange = itemCount << 8;
        this.mComputedScrollOffset = 0;
        this.mComputedScrollExtent = 0;
    }

    private void addToComputedScroll(int viewportTop, int viewportBottom, int lineTop, LineInfo line) {
        int i = line.mTotalHeight + lineTop;
        if (i <= viewportTop || lineTop >= viewportBottom) {
            return;
        }
        int validPositionEnd = (line.validPositionEnd() - line.mPositionStart) << 8;
        if (lineTop <= viewportTop) {
            this.mComputedScrollOffset = (line.mPositionStart << 8) + (((viewportTop - lineTop) * validPositionEnd) / line.mTotalHeight);
        }
        int min = Math.min(i, viewportBottom) - Math.max(lineTop, viewportTop);
        if (line.mTotalHeight == 0) {
            this.mComputedScrollExtent += validPositionEnd;
        } else {
            this.mComputedScrollExtent += (validPositionEnd * min) / line.mTotalHeight;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return this.mComputedScrollRange;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return this.mComputedScrollOffset;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return this.mComputedScrollExtent;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
        smoothScrollToPositionWithOffset(recyclerView.getContext(), position, false, 0);
    }

    private void smoothScrollToPositionWithOffset(final Context context, int position, final boolean withOffset, final int offsetFromTop) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.google.android.play.layout.FlowLayoutManager.1
            @Override // android.support.v7.widget.RecyclerView.SmoothScroller
            public PointF computeScrollVectorForPosition(int targetPosition) {
                if (getChildCount() == 0) {
                    return null;
                }
                FlowLayoutManager flowLayoutManager = FlowLayoutManager.this;
                return new PointF(0.0f, targetPosition < flowLayoutManager.getPosition(flowLayoutManager.getChildAt(0)) ? -1 : 1);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.LinearSmoothScroller, android.support.v7.widget.RecyclerView.SmoothScroller
            public void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                super.onTargetFound(targetView, state, action);
                if (withOffset) {
                    action.setDy(action.getDy() - offsetFromTop);
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.LinearSmoothScroller
            public int getVerticalSnapPreference() {
                if (withOffset) {
                    return -1;
                }
                return super.getVerticalSnapPreference();
            }
        };
        linearSmoothScroller.setTargetPosition(position);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        this.mPendingScrollPosition = position;
        this.mPendingScrollPositionOffset = RecyclerView.UNDEFINED_DURATION;
        requestLayout();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View referenceChild = getReferenceChild();
        if (referenceChild == null) {
            return 0;
        }
        return dy - layoutViewport(recycler, state, getPosition(referenceChild), getDecoratedTop(referenceChild) - dy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.play.layout.FlowLayoutManager.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        };
        float mReferenceOffset;
        int mReferencePosition;

        public SavedState() {
        }

        SavedState(Parcel in) {
            this.mReferencePosition = in.readInt();
            this.mReferenceOffset = in.readFloat();
        }

        public SavedState(SavedState other) {
            this.mReferencePosition = other.mReferencePosition;
            this.mReferenceOffset = other.mReferenceOffset;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mReferencePosition);
            dest.writeFloat(this.mReferenceOffset);
        }
    }

    private View getReferenceChild() {
        int height = getHeight();
        int childCount = getChildCount();
        View view = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (!((LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                int decoratedTop = (getDecoratedTop(childAt) + getDecoratedBottom(childAt)) / 2;
                if (decoratedTop >= 0 && decoratedTop <= height) {
                    return childAt;
                }
                int i3 = decoratedTop < 0 ? -decoratedTop : decoratedTop - height;
                if (i3 < i) {
                    view = childAt;
                    i = i3;
                }
            }
        }
        return view;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        View referenceChild = getReferenceChild();
        if (referenceChild == null) {
            savedState.mReferencePosition = -1;
            savedState.mReferenceOffset = 0.0f;
        } else {
            savedState.mReferencePosition = getPosition(referenceChild);
            savedState.mReferenceOffset = getDecoratedTop(referenceChild) / getHeight();
        }
        return savedState;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof SavedState) {
            this.mPendingSavedState = (SavedState) state;
            requestLayout();
        }
    }
}
