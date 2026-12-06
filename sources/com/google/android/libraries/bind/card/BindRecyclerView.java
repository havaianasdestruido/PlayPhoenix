package com.google.android.libraries.bind.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.TraceCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.LinearSmoothScroller;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.google.android.libraries.bind.R;
import com.google.android.libraries.bind.data.RecyclerViewAdapter;
import com.google.android.libraries.bind.logging.Logd;
import com.google.android.libraries.bind.util.ParcelUtil;
import com.google.android.libraries.bind.util.Predicate;
import com.google.android.libraries.flowlayoutmanager.FlowLayoutManager;
import java.util.Locale;

/* loaded from: classes.dex */
public class BindRecyclerView extends RecyclerView {
    private static final Logd LOGD = Logd.get(BindRecyclerView.class);
    private final boolean disableParentTouchEventInterception;
    private final int mTouchSlop;
    private boolean shouldSaveOffset;
    private SavedState stashedSavedState;
    private float touchOriginX;
    private float touchOriginY;
    private final RecyclerView.AdapterDataObserver updateObserver;
    private boolean userInteractionEnabled;
    private VerticalScrollPxTracker verticalScrollPxTracker;

    public BindRecyclerView(Context context) {
        this(context, null);
    }

    public BindRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BindRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.verticalScrollPxTracker = new VerticalScrollPxTracker();
        this.userInteractionEnabled = true;
        this.updateObserver = new BindAdapterObserver() { // from class: com.google.android.libraries.bind.card.BindRecyclerView.1
            @Override // com.google.android.libraries.bind.card.BindRecyclerView.BindAdapterObserver, android.support.v7.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                BindRecyclerView.this.restoreStashedStateIfNeeded();
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.BindRecyclerView);
        setNestedScrollingEnabled(obtainStyledAttributes.getBoolean(R.styleable.BindRecyclerView_bind__nestedScrollingEnabled, true));
        this.shouldSaveOffset = obtainStyledAttributes.getBoolean(R.styleable.BindRecyclerView_bind__offsetSavedStateEnabled, true);
        this.disableParentTouchEventInterception = obtainStyledAttributes.getBoolean(R.styleable.BindRecyclerView_bind__disableParentTouchEventInterception, false);
        obtainStyledAttributes.recycle();
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        if (!isInEditMode()) {
            addItemDecoration(new BoundItemDecoration());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnScrollListener(this.verticalScrollPxTracker);
    }

    @Override // android.support.v7.widget.RecyclerView
    public RecyclerViewAdapter getAdapter() {
        return (RecyclerViewAdapter) super.getAdapter();
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter != null && !(adapter instanceof RecyclerViewAdapter)) {
            throw new IllegalArgumentException(String.format(Locale.US, "Adapter must be a RecyclerViewAdapter, got %s instead", adapter.getClass().getSimpleName()));
        }
        RecyclerViewAdapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.updateObserver);
        }
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.updateObserver);
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public void swapAdapter(RecyclerView.Adapter adapter, boolean removeAndRecycleExistingViews) {
        if (adapter != null && !(adapter instanceof RecyclerViewAdapter)) {
            throw new IllegalArgumentException(String.format(Locale.US, "Adapter must be a RecyclerViewAdapter, got %s instead", adapter.getClass().getSimpleName()));
        }
        RecyclerViewAdapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.updateObserver);
        }
        super.swapAdapter(adapter, removeAndRecycleExistingViews);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.updateObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        TraceCompat.beginSection(String.valueOf(getClass().getSimpleName()).concat(" onLayout"));
        super.onLayout(changed, l, t, r, b);
        TraceCompat.endSection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAdapter(null);
        clearOnScrollListeners();
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        SavedState savedState = this.stashedSavedState;
        if (savedState == null) {
            savedState = captureState(onSaveInstanceState);
        }
        return savedState == null ? onSaveInstanceState : savedState;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        LOGD.i("onRestoreInstanceState", new Object[0]);
        if (state instanceof SavedState) {
            SavedState savedState = (SavedState) state;
            super.onRestoreInstanceState(savedState.getSuperState());
            restoreSavedState(savedState);
            return;
        }
        super.onRestoreInstanceState(state);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (child != null && child.getParent() != null) {
            LOGD.e("Attempt to add child: %s with parent: %s to RecyclerView.", child, child.getParent());
        }
        super.addView(child, index, params);
    }

    public View firstMatchingChild(Predicate<View> predicate, boolean startFromTop) {
        if (getLayoutManager() == null) {
            return null;
        }
        int childCount = getLayoutManager().getChildCount();
        int i = startFromTop ? 0 : childCount - 1;
        while (true) {
            int i2 = -1;
            if (i == (startFromTop ? childCount : -1)) {
                return null;
            }
            View childAt = getLayoutManager().getChildAt(i);
            if (predicate.apply(childAt)) {
                return childAt;
            }
            if (startFromTop) {
                i2 = 1;
            }
            i += i2;
        }
    }

    private SavedState captureState(Parcelable superState) {
        View firstMatchingChild = firstMatchingChild(new Predicate<View>(this) { // from class: com.google.android.libraries.bind.card.BindRecyclerView.4
            @Override // com.google.android.libraries.bind.util.Predicate
            public boolean apply(View view) {
                return view.getTop() >= 0;
            }
        }, true);
        if (firstMatchingChild != null) {
            Object dataId = getAdapter().getDataId(getChildAdapterPosition(firstMatchingChild));
            if (dataId != null) {
                return new SavedState(superState, dataId, this.shouldSaveOffset ? firstMatchingChild.getTop() : 0, verticalScrollPxToVerticalScrollState(this.verticalScrollPxTracker.verticalScrollPx));
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreStashedStateIfNeeded() {
        SavedState savedState = this.stashedSavedState;
        if (savedState != null) {
            this.stashedSavedState = null;
            if (savedState.offsetFromTop == 0) {
                LOGD.ii("restoreStashedStateIfNeeded() saved state: %s", savedState);
            }
            LOGD.i("Trying to restore stashed state", new Object[0]);
            restoreSavedState(savedState);
        }
    }

    private void restoreSavedState(SavedState savedState) {
        RecyclerViewAdapter adapter = getAdapter();
        if (adapter.hasRefreshedOnce()) {
            int findPositionForId = adapter.findPositionForId(savedState.cardId);
            if (findPositionForId == -1) {
                LOGD.ii("restoreSavedState() no recycler view adapter position found for offset %d, cardId: %s", Integer.valueOf(savedState.offsetFromTop), savedState.cardId);
                return;
            }
            this.verticalScrollPxTracker.restoreFromSavedState(verticalScrollStateToVerticalScrollPx(savedState.verticalScrollState));
            if (savedState.offsetFromTop == 0) {
                LOGD.ii("restoreSavedState() directly scroll to position %d with offset = 0", Integer.valueOf(findPositionForId));
            }
            scrollToPositionWithOffset(findPositionForId, savedState.offsetFromTop);
            LOGD.i("Restoring to position %d", Integer.valueOf(findPositionForId));
            return;
        }
        this.stashedSavedState = savedState;
        LOGD.i("Stashing restore state", new Object[0]);
    }

    protected float verticalScrollPxToVerticalScrollState(int verticalScrollPx) {
        return verticalScrollPx;
    }

    protected int verticalScrollStateToVerticalScrollPx(float verticalScrollState) {
        return (int) verticalScrollState;
    }

    public void scrollToPositionWithOffset(int position, int offsetFromTop) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof FlowLayoutManager) {
            ((FlowLayoutManager) layoutManager).scrollToPositionWithOffset(position, offsetFromTop);
        } else if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(position, offsetFromTop);
        } else {
            throw new UnsupportedOperationException(String.format(Locale.US, "Attempting to restore saved state with unsupported LayoutManager: %s", layoutManager.getClass().getSimpleName()));
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public void smoothScrollToPosition(int position) {
        smoothScrollToPositionWithOffset(position, 0, 25.0f);
    }

    public void smoothScrollToPositionWithOffset(int position, int offsetFromTop, float scrollFactor) {
        smoothScrollToPositionWithOffset(position, offsetFromTop, scrollFactor, true);
    }

    public void smoothScrollToPositionWithOffset(final int position, final int offsetFromTop, final float scrollFactor, final boolean allowUserInterruption) {
        smoothScrollToPositionWithOffset(position, offsetFromTop, scrollFactor, allowUserInterruption, -1);
    }

    public void smoothScrollToPositionWithOffset(final int position, final int offsetFromTop, final float scrollFactor, final boolean allowUserInterruption, final int snapType) {
        if (offsetFromTop == 0 && position == 0) {
            LOGD.ii("Smooth scroll to 0 position with 0 offset %d", new Object[0]);
        }
        final RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(getContext()) { // from class: com.google.android.libraries.bind.card.BindRecyclerView.5
                private boolean prevUserInteractionEnabled;

                @Override // android.support.v7.widget.RecyclerView.SmoothScroller
                public PointF computeScrollVectorForPosition(int targetPosition) {
                    RecyclerView.LayoutManager layoutManager2 = layoutManager;
                    if (layoutManager2 instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
                        return ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager2).computeScrollVectorForPosition(targetPosition);
                    }
                    if (layoutManager2.getChildCount() == 0) {
                        return null;
                    }
                    RecyclerView.LayoutManager layoutManager3 = layoutManager;
                    return new PointF(0.0f, targetPosition < layoutManager3.getPosition(layoutManager3.getChildAt(0)) ? -1 : 1);
                }

                @Override // android.support.v7.widget.LinearSmoothScroller
                public int calculateDtToFit(int viewStart, int viewEnd, int boxStart, int boxEnd, int snapPreference) {
                    if (snapType == 10) {
                        return (boxStart + ((boxEnd - boxStart) / 2)) - (viewStart + ((viewEnd - viewStart) / 2));
                    }
                    return super.calculateDtToFit(viewStart, viewEnd, boxStart, boxEnd, snapPreference);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.support.v7.widget.LinearSmoothScroller, android.support.v7.widget.RecyclerView.SmoothScroller
                public void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    RecyclerView.SmoothScroller.Action action2 = new RecyclerView.SmoothScroller.Action(0, 0);
                    action2.update(action.getDx(), action.getDy(), action.getDuration(), action.getInterpolator());
                    super.onTargetFound(targetView, state, action2);
                    if (action2.getDuration() > 0) {
                        if (action2.getDy() != 0) {
                            action2.setDy(action2.getDy() - offsetFromTop);
                        } else if (action2.getDx() != 0) {
                            action2.setDx(action2.getDx() - offsetFromTop);
                        }
                        if (action2.getDy() != 0 || action2.getDx() != 0 || action2.getInterpolator() != action.getInterpolator()) {
                            action.update(action2.getDx(), action2.getDy(), action2.getDuration(), action2.getInterpolator());
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.support.v7.widget.LinearSmoothScroller
                public int getVerticalSnapPreference() {
                    return -1;
                }

                @Override // android.support.v7.widget.LinearSmoothScroller
                protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return scrollFactor / displayMetrics.densityDpi;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.support.v7.widget.LinearSmoothScroller, android.support.v7.widget.RecyclerView.SmoothScroller
                public void onStart() {
                    if (!allowUserInterruption) {
                        this.prevUserInteractionEnabled = BindRecyclerView.this.userInteractionEnabled;
                        BindRecyclerView.this.setUserInteractionEnabled(false);
                    }
                    super.onStart();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.support.v7.widget.LinearSmoothScroller, android.support.v7.widget.RecyclerView.SmoothScroller
                public void onStop() {
                    if (!allowUserInterruption) {
                        BindRecyclerView.this.setUserInteractionEnabled(this.prevUserInteractionEnabled);
                    }
                    super.onStop();
                }
            };
            linearSmoothScroller.setTargetPosition(position);
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    public void setUserInteractionEnabled(boolean enabled) {
        this.userInteractionEnabled = enabled;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (this.userInteractionEnabled) {
            return super.dispatchTouchEvent(ev);
        }
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e) {
        if (this.disableParentTouchEventInterception) {
            if (e.getActionMasked() == 0) {
                this.touchOriginX = e.getX();
                this.touchOriginY = e.getY();
            } else if (e.getActionMasked() == 2) {
                float abs = Math.abs(e.getY() - this.touchOriginY);
                float abs2 = Math.abs(e.getX() - this.touchOriginX);
                if (abs2 > this.mTouchSlop && abs2 > abs) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return super.onInterceptTouchEvent(e);
    }

    public int getContentMaxScrollPercentage() {
        return convertScrollOffsetToPct(this.verticalScrollPxTracker.maxVerticalScrollOffset);
    }

    private int convertScrollOffsetToPct(int scrollOffset) {
        int computeVerticalScrollRange = computeVerticalScrollRange() - computeVerticalScrollExtent();
        if (computeVerticalScrollRange == 0) {
            return 0;
        }
        return Math.min(100, (scrollOffset * 100) / computeVerticalScrollRange);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        final Object cardId;
        final int offsetFromTop;
        private final Parcelable superState;
        final float verticalScrollState;
        public static final SavedState EMPTY_STATE = new SavedState();
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.libraries.bind.card.BindRecyclerView.SavedState.1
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

        SavedState() {
            this.superState = null;
            this.cardId = null;
            this.offsetFromTop = 0;
            this.verticalScrollState = 0.0f;
        }

        SavedState(Parcelable superState, Object cardId, int offsetFromTop, float verticalScrollState) {
            this.superState = superState == EMPTY_STATE ? null : superState;
            this.cardId = cardId;
            this.offsetFromTop = offsetFromTop;
            this.verticalScrollState = verticalScrollState;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            out.writeParcelable(this.superState, flags);
            ParcelUtil.writeObjectToParcel(this.cardId, out, flags);
            out.writeInt(this.offsetFromTop);
            out.writeFloat(this.verticalScrollState);
        }

        public String toString() {
            Object obj = this.cardId;
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }

        private SavedState(Parcel in) {
            Parcelable readParcelable = in.readParcelable(RecyclerView.class.getClassLoader());
            this.superState = readParcelable == null ? EMPTY_STATE : readParcelable;
            this.cardId = ParcelUtil.readObjectFromParcel(in, SavedState.class.getClassLoader());
            this.offsetFromTop = in.readInt();
            this.verticalScrollState = in.readFloat();
        }

        public Parcelable getSuperState() {
            return this.superState;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class BindAdapterObserver extends RecyclerView.AdapterDataObserver {
        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            onChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            onChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            onChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            onChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class VerticalScrollPxTracker extends RecyclerView.OnScrollListener {
        private int maxVerticalScrollOffset;
        private int verticalScrollOffset;
        private int verticalScrollPx;
        private int verticalScrollRange;

        protected VerticalScrollPxTracker() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int computeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
            if (computeVerticalScrollRange == 0 || recyclerView.getHeight() == 0) {
                return;
            }
            if (computeVerticalScrollOffset == 0) {
                this.verticalScrollPx = 0;
                this.verticalScrollRange = computeVerticalScrollRange;
                this.verticalScrollOffset = computeVerticalScrollOffset;
            } else if (this.verticalScrollRange == computeVerticalScrollRange) {
                this.verticalScrollPx = Math.max(0, this.verticalScrollPx + dy);
                this.verticalScrollOffset = computeVerticalScrollOffset;
            } else {
                estimateVerticalScrollPxFromOffsets((BindRecyclerView) recyclerView);
            }
            if (computeVerticalScrollOffset > this.maxVerticalScrollOffset) {
                this.maxVerticalScrollOffset = computeVerticalScrollOffset;
            }
        }

        private boolean estimateVerticalScrollPxFromOffsets(BindRecyclerView recyclerView) {
            int i = this.verticalScrollPx;
            int i2 = this.verticalScrollOffset;
            int i3 = this.verticalScrollRange;
            int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int computeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
            float f = (i * computeVerticalScrollOffset) / i2;
            this.verticalScrollRange = computeVerticalScrollRange;
            BindRecyclerView.LOGD.d("Vertical scroll range changed from %d to %d.", Integer.valueOf(i3), Integer.valueOf(computeVerticalScrollRange));
            if (isFinite(f)) {
                BindRecyclerView.LOGD.d("oldVerticalScrollPx: %d, newVerticalScrollPx: %f\noldVerticalScrollOffset: %d, newVerticalScrollOffset: %d", Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2), Integer.valueOf(computeVerticalScrollOffset));
                this.verticalScrollPx = (int) f;
                return false;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void restoreFromSavedState(int verticalScrollPx) {
            this.verticalScrollPx = verticalScrollPx;
        }

        private static boolean isFinite(float f) {
            return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
        }
    }
}
