package com.google.android.libraries.bind.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.os.TraceCompat;
import com.google.android.libraries.bind.R$styleable;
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

    /* loaded from: classes.dex */
    public class BindAdapterObserver extends RecyclerView.AdapterDataObserver {
        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
        }
    }

    /* loaded from: classes.dex */
    public class SavedState implements Parcelable {
        final Object cardId;
        final int offsetFromTop;
        private final Parcelable superState;
        final float verticalScrollState;
        public static final SavedState EMPTY_STATE = new SavedState();
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.libraries.bind.card.BindRecyclerView.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        SavedState() {
            this.superState = null;
            this.cardId = null;
            this.offsetFromTop = 0;
            this.verticalScrollState = 0.0f;
        }

        private SavedState(Parcel parcel) {
            Parcelable readParcelable = parcel.readParcelable(RecyclerView.class.getClassLoader());
            this.superState = readParcelable == null ? EMPTY_STATE : readParcelable;
            this.cardId = ParcelUtil.readObjectFromParcel(parcel, SavedState.class.getClassLoader());
            this.offsetFromTop = parcel.readInt();
            this.verticalScrollState = parcel.readFloat();
        }

        SavedState(Parcelable parcelable, Object obj, int i, float f) {
            this.superState = parcelable == EMPTY_STATE ? null : parcelable;
            this.cardId = obj;
            this.offsetFromTop = i;
            this.verticalScrollState = f;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Parcelable getSuperState() {
            return this.superState;
        }

        public String toString() {
            Object obj = this.cardId;
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.superState, i);
            ParcelUtil.writeObjectToParcel(this.cardId, parcel, i);
            parcel.writeInt(this.offsetFromTop);
            parcel.writeFloat(this.verticalScrollState);
        }
    }

    /* loaded from: classes.dex */
    public class VerticalScrollPxTracker extends RecyclerView.OnScrollListener {
        private int maxVerticalScrollOffset;
        private int verticalScrollOffset;
        private int verticalScrollPx;
        private int verticalScrollRange;

        protected VerticalScrollPxTracker() {
        }

        private boolean estimateVerticalScrollPxFromOffsets(BindRecyclerView bindRecyclerView) {
            int i = this.verticalScrollPx;
            int i2 = this.verticalScrollOffset;
            int i3 = this.verticalScrollRange;
            int computeVerticalScrollOffset = bindRecyclerView.computeVerticalScrollOffset();
            int computeVerticalScrollRange = bindRecyclerView.computeVerticalScrollRange();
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

        private static boolean isFinite(float f) {
            return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void restoreFromSavedState(int i) {
            this.verticalScrollPx = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onScrolled(android.support.v7.widget.RecyclerView r4, int r5, int r6) {
            /*
                r3 = this;
                int r5 = r4.computeVerticalScrollOffset()
                int r0 = r4.computeVerticalScrollRange()
                if (r0 == 0) goto L35
                int r1 = r4.getHeight()
                if (r1 != 0) goto L11
                goto L35
            L11:
                r1 = 0
                if (r5 != 0) goto L1b
                r3.verticalScrollPx = r1
                r3.verticalScrollRange = r0
            L18:
                r3.verticalScrollOffset = r5
                goto L2f
            L1b:
                int r2 = r3.verticalScrollRange
                if (r2 == r0) goto L25
                com.google.android.libraries.bind.card.BindRecyclerView r4 = (com.google.android.libraries.bind.card.BindRecyclerView) r4
                r3.estimateVerticalScrollPxFromOffsets(r4)
                goto L2f
            L25:
                int r4 = r3.verticalScrollPx
                int r4 = r4 + r6
                int r4 = java.lang.Math.max(r1, r4)
                r3.verticalScrollPx = r4
                goto L18
            L2f:
                int r4 = r3.maxVerticalScrollOffset
                if (r5 <= r4) goto L35
                r3.maxVerticalScrollOffset = r5
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.bind.card.BindRecyclerView.VerticalScrollPxTracker.onScrolled(android.support.v7.widget.RecyclerView, int, int):void");
        }
    }

    public BindRecyclerView(Context context) {
        this(context, null);
    }

    public BindRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BindRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.verticalScrollPxTracker = new VerticalScrollPxTracker();
        this.userInteractionEnabled = true;
        this.updateObserver = new BindAdapterObserver() { // from class: com.google.android.libraries.bind.card.BindRecyclerView.1
            @Override // com.google.android.libraries.bind.card.BindRecyclerView.BindAdapterObserver, android.support.v7.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                BindRecyclerView.this.restoreStashedStateIfNeeded();
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BindRecyclerView);
        setNestedScrollingEnabled(obtainStyledAttributes.getBoolean(R$styleable.BindRecyclerView_bind__nestedScrollingEnabled, true));
        this.shouldSaveOffset = obtainStyledAttributes.getBoolean(R$styleable.BindRecyclerView_bind__offsetSavedStateEnabled, true);
        this.disableParentTouchEventInterception = obtainStyledAttributes.getBoolean(R$styleable.BindRecyclerView_bind__disableParentTouchEventInterception, false);
        obtainStyledAttributes.recycle();
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        if (isInEditMode()) {
            return;
        }
        addItemDecoration(new BoundItemDecoration());
    }

    private SavedState captureState(Parcelable parcelable) {
        View firstMatchingChild = firstMatchingChild(new Predicate<View>(this) { // from class: com.google.android.libraries.bind.card.BindRecyclerView.4
            @Override // com.google.android.libraries.bind.util.Predicate
            public boolean apply(View view) {
                return view.getTop() >= 0;
            }
        }, true);
        if (firstMatchingChild != null) {
            Object dataId = getAdapter().getDataId(getChildAdapterPosition(firstMatchingChild));
            if (dataId != null) {
                return new SavedState(parcelable, dataId, this.shouldSaveOffset ? firstMatchingChild.getTop() : 0, verticalScrollPxToVerticalScrollState(this.verticalScrollPxTracker.verticalScrollPx));
            }
            return null;
        }
        return null;
    }

    private int convertScrollOffsetToPct(int i) {
        int computeVerticalScrollRange = computeVerticalScrollRange() - computeVerticalScrollExtent();
        if (computeVerticalScrollRange == 0) {
            return 0;
        }
        return Math.min(100, (i * 100) / computeVerticalScrollRange);
    }

    private void restoreSavedState(SavedState savedState) {
        RecyclerViewAdapter adapter = getAdapter();
        if (!adapter.hasRefreshedOnce()) {
            this.stashedSavedState = savedState;
            LOGD.i("Stashing restore state", new Object[0]);
            return;
        }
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

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getParent() != null) {
            LOGD.e("Attempt to add child: %s with parent: %s to RecyclerView.", view, view.getParent());
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.userInteractionEnabled) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public View firstMatchingChild(Predicate<View> predicate, boolean z) {
        if (getLayoutManager() == null) {
            return null;
        }
        int childCount = getLayoutManager().getChildCount();
        int i = z ? 0 : childCount - 1;
        while (true) {
            int i2 = -1;
            if (i == (z ? childCount : -1)) {
                return null;
            }
            View childAt = getLayoutManager().getChildAt(i);
            if (predicate.apply(childAt)) {
                return childAt;
            }
            if (z) {
                i2 = 1;
            }
            i += i2;
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public RecyclerViewAdapter getAdapter() {
        return (RecyclerViewAdapter) super.getAdapter();
    }

    public int getContentMaxScrollPercentage() {
        return convertScrollOffsetToPct(this.verticalScrollPxTracker.maxVerticalScrollOffset);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnScrollListener(this.verticalScrollPxTracker);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAdapter(null);
        clearOnScrollListeners();
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.disableParentTouchEventInterception) {
            if (motionEvent.getActionMasked() == 0) {
                this.touchOriginX = motionEvent.getX();
                this.touchOriginY = motionEvent.getY();
            } else if (motionEvent.getActionMasked() == 2) {
                float abs = Math.abs(motionEvent.getY() - this.touchOriginY);
                float abs2 = Math.abs(motionEvent.getX() - this.touchOriginX);
                if (abs2 > this.mTouchSlop && abs2 > abs) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TraceCompat.beginSection(String.valueOf(getClass().getSimpleName()).concat(" onLayout"));
        super.onLayout(z, i, i2, i3, i4);
        TraceCompat.endSection();
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        LOGD.i("onRestoreInstanceState", new Object[0]);
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        restoreSavedState(savedState);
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

    public void scrollToPositionWithOffset(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof FlowLayoutManager) {
            ((FlowLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
        } else if (!(layoutManager instanceof LinearLayoutManager)) {
            throw new UnsupportedOperationException(String.format(Locale.US, "Attempting to restore saved state with unsupported LayoutManager: %s", layoutManager.getClass().getSimpleName()));
        } else {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, i2);
        }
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

    public void setUserInteractionEnabled(boolean z) {
        this.userInteractionEnabled = z;
    }

    protected float verticalScrollPxToVerticalScrollState(int i) {
        return i;
    }

    protected int verticalScrollStateToVerticalScrollPx(float f) {
        return (int) f;
    }
}
