package com.google.android.music.ui.common;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import com.google.android.music.R;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ExpandingScrollView extends ScrollableViewGroup {
    public static final ExpandingStateTransition DEFAULT_EXPANDING_STATE_TRANSITION = new ExpandingStateTransition();
    public static final ExpandingStateTransition NO_TWO_THIRDS_EXPANDING_STATE_TRANSITION = new NoTwoThirdsExpandingStateTransition();
    private static final Interpolator bounceInterpolator = new OvershootInterpolator();
    private static boolean initialized;
    private boolean alwaysExpanded;
    private Runnable animateInRunnable;
    private ConsistentTouchEventDispatcher childDispatcher;
    private boolean childHasScrolled;
    private ExpandingState coercedState;
    private int collapsedHeaderViewId;
    private View contentView;
    private ExpandingState desiredState;
    private ExpandingState expandingState;
    private ExpandingStateTransition expandingStateTransition;
    private final float[] exposurePercentages;
    private float lastChildDownY;
    private float lastDownX;
    private float lastDownY;
    private float lastDownYOffset;
    private float lastY;
    private List<ExpandingScrollViewListener> listeners;
    private int maxExpandPixels;
    private int minExposure;
    private int pagingTouchSlop;
    private ConsistentTouchEventDispatcher parentDispatcher;
    private ExpandingStateTransition portraitExpandingStateTransition;
    private ScrollState scrollState;
    private Drawable shadow;
    private int shadowHeight;
    private int touchSlop;

    /* loaded from: classes2.dex */
    public interface ExpandingScrollViewListener {
        void onDragEnded(ExpandingScrollView source, ExpandingState endState);

        void onDragStarted(ExpandingScrollView source, ExpandingState currentState);

        void onExpandingStateChanged(ExpandingScrollView source, ExpandingState oldState, ExpandingState newState);

        void onMoving(ExpandingScrollView source, ExpandingState baseState, float ratio);
    }

    /* loaded from: classes2.dex */
    public enum ScrollState {
        NO_SCROLL,
        START_TOUCH,
        HORIZONTAL_SCROLL,
        VERTICAL_SCROLL
    }

    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.music.ui.common.ExpandingScrollView.SavedState.1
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
        private ExpandingState expandingState;
        private float[] exposurePercentages;

        public SavedState(Parcelable superState, ExpandingState expandingState, float[] exposurePercentages) {
            super(superState);
            this.expandingState = expandingState;
            this.exposurePercentages = exposurePercentages;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            super.writeToParcel(out, flags);
            out.writeString(this.expandingState.toString());
            out.writeFloatArray(this.exposurePercentages);
        }

        private SavedState(Parcel in) {
            super(in);
            this.expandingState = ExpandingState.valueOf(in.readString());
            this.exposurePercentages = in.createFloatArray();
        }
    }

    /* loaded from: classes2.dex */
    public enum ExpandingState {
        HIDDEN(0.0f),
        COLLAPSED(25.0f),
        FULLY_EXPANDED(100.0f);
        
        final float defaultExposurePercentage;
        ExpandingState next;
        ExpandingState previous;

        static {
            ExpandingState expandingState = FULLY_EXPANDED;
            ExpandingState expandingState2 = HIDDEN;
            ExpandingState expandingState3 = COLLAPSED;
            expandingState2.previous = expandingState2;
            expandingState2.next = expandingState2;
            expandingState3.previous = expandingState3;
            expandingState3.next = expandingState;
            expandingState.previous = expandingState3;
            expandingState.next = expandingState;
        }

        ExpandingState(float exposurePercentage) {
            this.defaultExposurePercentage = exposurePercentage;
        }
    }

    public ExpandingScrollView(Context context) {
        super(context);
        this.alwaysExpanded = false;
        this.scrollState = ScrollState.NO_SCROLL;
        ExpandingStateTransition expandingStateTransition = DEFAULT_EXPANDING_STATE_TRANSITION;
        this.expandingStateTransition = expandingStateTransition;
        this.portraitExpandingStateTransition = expandingStateTransition;
        this.expandingState = ExpandingState.HIDDEN;
        this.exposurePercentages = new float[ExpandingState.values().length];
        this.listeners = new ArrayList();
        Context context2 = getContext();
        Resources resources = context2.getResources();
        if (!initialized) {
            updateStateTransition(resources.getConfiguration());
            initialized = true;
        }
        this.shadow = resources.getDrawable(R.drawable.bottom_shadow);
        this.shadowHeight = resources.getDimensionPixelSize(R.dimen.shadow_height);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        this.pagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.parentDispatcher = new ConsistentTouchEventDispatcher(new ConsistentTouchEventDispatcher.TouchEventDispatcher() { // from class: com.google.android.music.ui.common.ExpandingScrollView.1
            @Override // com.google.android.music.ui.common.ExpandingScrollView.ConsistentTouchEventDispatcher.TouchEventDispatcher
            public boolean dispatchEvent(MotionEvent event) {
                return ExpandingScrollView.super.onTouchEvent(event);
            }
        });
        resetExposurePercentages();
    }

    public ExpandingScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.alwaysExpanded = false;
        this.scrollState = ScrollState.NO_SCROLL;
        ExpandingStateTransition expandingStateTransition = DEFAULT_EXPANDING_STATE_TRANSITION;
        this.expandingStateTransition = expandingStateTransition;
        this.portraitExpandingStateTransition = expandingStateTransition;
        this.expandingState = ExpandingState.HIDDEN;
        this.exposurePercentages = new float[ExpandingState.values().length];
        this.listeners = new ArrayList();
        Context context2 = getContext();
        Resources resources = context2.getResources();
        if (!initialized) {
            updateStateTransition(resources.getConfiguration());
            initialized = true;
        }
        this.shadow = resources.getDrawable(R.drawable.bottom_shadow);
        this.shadowHeight = resources.getDimensionPixelSize(R.dimen.shadow_height);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        this.pagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.parentDispatcher = new ConsistentTouchEventDispatcher(new ConsistentTouchEventDispatcher.TouchEventDispatcher() { // from class: com.google.android.music.ui.common.ExpandingScrollView.1
            @Override // com.google.android.music.ui.common.ExpandingScrollView.ConsistentTouchEventDispatcher.TouchEventDispatcher
            public boolean dispatchEvent(MotionEvent event) {
                return ExpandingScrollView.super.onTouchEvent(event);
            }
        });
        resetExposurePercentages();
    }

    public ExpandingScrollView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.alwaysExpanded = false;
        this.scrollState = ScrollState.NO_SCROLL;
        ExpandingStateTransition expandingStateTransition = DEFAULT_EXPANDING_STATE_TRANSITION;
        this.expandingStateTransition = expandingStateTransition;
        this.portraitExpandingStateTransition = expandingStateTransition;
        this.expandingState = ExpandingState.HIDDEN;
        this.exposurePercentages = new float[ExpandingState.values().length];
        this.listeners = new ArrayList();
        Context context2 = getContext();
        Resources resources = context2.getResources();
        if (!initialized) {
            updateStateTransition(resources.getConfiguration());
            initialized = true;
        }
        this.shadow = resources.getDrawable(R.drawable.bottom_shadow);
        this.shadowHeight = resources.getDimensionPixelSize(R.dimen.shadow_height);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        this.pagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.parentDispatcher = new ConsistentTouchEventDispatcher(new ConsistentTouchEventDispatcher.TouchEventDispatcher() { // from class: com.google.android.music.ui.common.ExpandingScrollView.1
            @Override // com.google.android.music.ui.common.ExpandingScrollView.ConsistentTouchEventDispatcher.TouchEventDispatcher
            public boolean dispatchEvent(MotionEvent event) {
                return ExpandingScrollView.super.onTouchEvent(event);
            }
        });
        resetExposurePercentages();
    }

    public View getContent() {
        return this.contentView;
    }

    public void setContent(View contentView) {
        removeAllViews();
        this.contentView = contentView;
        if (contentView != null) {
            addView(contentView);
            this.childDispatcher = new ConsistentTouchEventDispatcher(new ConsistentTouchEventDispatcher.TouchEventDispatcher() { // from class: com.google.android.music.ui.common.ExpandingScrollView.2
                @Override // com.google.android.music.ui.common.ExpandingScrollView.ConsistentTouchEventDispatcher.TouchEventDispatcher
                public boolean dispatchEvent(MotionEvent event) {
                    return ExpandingScrollView.this.contentView.dispatchTouchEvent(event);
                }
            });
            return;
        }
        this.childDispatcher = null;
    }

    public void resetExposurePercentages() {
        ExpandingState[] values;
        for (ExpandingState expandingState : ExpandingState.values()) {
            this.exposurePercentages[expandingState.ordinal()] = expandingState.defaultExposurePercentage;
        }
    }

    public void setAlwaysExpanded(boolean alwaysExpanded) {
        this.alwaysExpanded = alwaysExpanded;
    }

    public void setExpandingStateTransition(ExpandingStateTransition newTransition) {
        this.portraitExpandingStateTransition = newTransition;
        updateStateTransition(getContext().getResources().getConfiguration());
        this.desiredState = null;
        this.coercedState = null;
    }

    private void updateStateTransition(Configuration config) {
        this.expandingStateTransition = config.orientation == 2 ? NO_TWO_THIRDS_EXPANDING_STATE_TRANSITION : this.portraitExpandingStateTransition;
        setExpandingState(this.expandingState);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        ExpandingState expandingState = this.expandingState;
        updateStateTransition(newConfig);
        ExpandingState expandingState2 = this.expandingState;
        if (expandingState2 != expandingState) {
            this.desiredState = expandingState;
            this.coercedState = expandingState2;
        } else if (this.desiredState != null && this.expandingStateTransition.getScrollableStates().contains(this.desiredState)) {
            if (this.expandingState == this.coercedState) {
                setExpandingState(this.desiredState);
            }
            this.desiredState = null;
            this.coercedState = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Runnable runnable = this.animateInRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.animateInRunnable = null;
        }
        clearAnimation();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.minExposure = 0;
        this.maxExpandPixels = size + 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            getChildAt(i2).measure(widthMeasureSpec, makeMeasureSpec);
            i = Math.max(i, getChildAt(i2).getMeasuredWidth());
        }
        setMeasuredDimension(i, size);
    }

    private void setScrollLimits() {
        if (this.expandingState == ExpandingState.HIDDEN) {
            int exposurePixels = getExposurePixels(ExpandingState.HIDDEN);
            setScrollLimits(exposurePixels, exposurePixels);
            return;
        }
        setScrollLimits(getExposurePixels(ExpandingState.COLLAPSED), getExposurePixels(ExpandingState.FULLY_EXPANDED));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int i = this.alwaysExpanded ? 0 : this.maxExpandPixels;
        this.shadow.setBounds(left, i, right, this.shadowHeight + i);
        int i2 = right - left;
        int i3 = i + this.shadowHeight;
        int i4 = 0;
        while (i4 < getChildCount()) {
            View childAt = getChildAt(i4);
            int measuredHeight = childAt.getMeasuredHeight() + i3;
            childAt.layout(getPaddingLeft(), i3, i2 - getPaddingRight(), measuredHeight);
            i4++;
            i3 = measuredHeight;
        }
        setExposurePixels(ExpandingState.COLLAPSED, getHeaderHeight() + getContext().getResources().getDimensionPixelSize(R.dimen.shadow_height));
        setScrollLimits();
        scrollTo(0, this.alwaysExpanded ? 0 : getExposurePixels(this.expandingState), false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.shadow.draw(canvas);
        super.dispatchDraw(canvas);
    }

    private int getHeaderHeight() {
        View findViewById = findViewById(this.collapsedHeaderViewId);
        if (findViewById == null) {
            return 0;
        }
        return findViewById.getHeight();
    }

    @Override // com.google.android.music.ui.common.ScrollableViewGroup, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    @Override // com.google.android.music.ui.common.ScrollableViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.ui.common.ExpandingScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.common.ExpandingScrollView$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState;

        static {
            int[] iArr = new int[ExpandingState.values().length];
            $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState = iArr;
            try {
                iArr[ExpandingState.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[ExpandingState.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[ExpandingState.FULLY_EXPANDED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public boolean collapse() {
        if (AnonymousClass3.$SwitchMap$com$google$android$music$ui$common$ExpandingScrollView$ExpandingState[this.expandingState.ordinal()] == 3) {
            moveToExpandingState(ExpandingState.COLLAPSED);
            return true;
        }
        return false;
    }

    @Override // com.google.android.music.ui.common.ScrollableViewGroup
    protected void onMoveFinished(float velocity) {
        ExpandingState previousExpandingState;
        if (this.expandingState == ExpandingState.HIDDEN) {
            return;
        }
        ExpandingState nearestState = nearestState((int) ((velocity * 0.3f) + getScroll()));
        if (nearestState == this.expandingState) {
            if (getScroll() > getExposurePixels(this.expandingState)) {
                previousExpandingState = getNextExpandingState(this.expandingState);
            } else {
                previousExpandingState = getPreviousExpandingState(this.expandingState);
            }
            ExpandingState expandingState = this.expandingState;
            if (previousExpandingState != expandingState) {
                int exposurePixels = getExposurePixels(expandingState);
                if ((getScroll() - exposurePixels) / (getExposurePixels(previousExpandingState) - exposurePixels) > 0.1f) {
                    nearestState = previousExpandingState;
                }
            }
        }
        moveToExpandingState(nearestState);
    }

    private ExpandingState nearestState(int scroll) {
        ExpandingState expandingState = null;
        int i = Integer.MAX_VALUE;
        for (ExpandingState expandingState2 : this.expandingStateTransition.getScrollableStates()) {
            int abs = Math.abs(getExposurePixels(expandingState2) - scroll);
            if (abs < i) {
                expandingState = expandingState2;
                i = abs;
            }
        }
        return expandingState;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.expandingState, this.exposurePercentages);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        for (ExpandingScrollViewListener expandingScrollViewListener : this.listeners) {
            expandingScrollViewListener.onExpandingStateChanged(this, this.expandingState, savedState.expandingState);
        }
        this.expandingState = savedState.expandingState;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent event) {
        return false;
    }

    public void moveToExpandingState(ExpandingState newState) {
        setExpandingState(newState);
        smoothScrollTo(getExposurePixels(this.expandingState), false);
    }

    public void setExpandingState(ExpandingState newState) {
        ExpandingState expandingState = this.expandingState;
        this.expandingState = this.expandingStateTransition.convertToAllowedState(newState);
        setScrollLimits();
        if (this.expandingState != expandingState) {
            for (ExpandingScrollViewListener expandingScrollViewListener : this.listeners) {
                expandingScrollViewListener.onExpandingStateChanged(this, expandingState, this.expandingState);
            }
        }
    }

    public int getExposurePixels(ExpandingState state) {
        return Math.round((this.maxExpandPixels * this.exposurePercentages[state.ordinal()]) / 100.0f);
    }

    public void setExposurePixels(ExpandingState state, int pixels) {
        setExposurePercentage(state, (pixels * 100.0f) / this.maxExpandPixels);
    }

    public void setExposurePercentage(ExpandingState state, float percentage) {
        int ordinal = state.ordinal();
        if (this.exposurePercentages[ordinal] == percentage) {
            return;
        }
        ExpandingState previousExpandingState = getPreviousExpandingState(state);
        if (state != previousExpandingState && percentage < this.exposurePercentages[previousExpandingState.ordinal()]) {
            Log.w("ExpandingScrollView", String.format("Exposure percentage less than previous state: state=%s, percentage=%f, prevStatePercentage=%f", state, Float.valueOf(percentage), Float.valueOf(this.exposurePercentages[previousExpandingState.ordinal()])));
        }
        ExpandingState nextExpandingState = getNextExpandingState(state);
        if (state != nextExpandingState && percentage > this.exposurePercentages[nextExpandingState.ordinal()]) {
            Log.w("ExpandingScrollView", String.format("Exposure percentage more than next state: state=%s, percentage=%f, nextStatePercentage=%f", state, Float.valueOf(percentage), Float.valueOf(this.exposurePercentages[nextExpandingState.ordinal()])));
        }
        this.exposurePercentages[ordinal] = percentage;
        setScrollLimits();
        if (this.isBeingDragged) {
            int scroll = getScroll();
            while (scroll < getExposurePixels(getPreviousExpandingState(this.expandingState))) {
                ExpandingState previousExpandingState2 = getPreviousExpandingState(this.expandingState);
                ExpandingState expandingState = this.expandingState;
                if (previousExpandingState2 == expandingState) {
                    break;
                }
                setExpandingState(getPreviousExpandingState(expandingState));
            }
            while (scroll > getExposurePixels(getNextExpandingState(this.expandingState))) {
                ExpandingState nextExpandingState2 = getNextExpandingState(this.expandingState);
                ExpandingState expandingState2 = this.expandingState;
                if (nextExpandingState2 != expandingState2) {
                    setExpandingState(getNextExpandingState(expandingState2));
                } else {
                    return;
                }
            }
        } else if (this.expandingState == state) {
            smoothScrollTo(getExposurePixels(state));
        }
    }

    ExpandingState getNextExpandingState(ExpandingState state) {
        return this.expandingStateTransition.getNext(state);
    }

    private ExpandingState getPreviousExpandingState(ExpandingState state) {
        return this.expandingStateTransition.getPrevious(state);
    }

    public void setViewIdForSizingCollapsedState(int id) {
        this.collapsedHeaderViewId = id;
    }

    public void setHidden(boolean hidden) {
        if (hidden) {
            moveToExpandingState(ExpandingState.HIDDEN);
        } else if (this.expandingState == ExpandingState.HIDDEN) {
            moveToExpandingState(ExpandingState.COLLAPSED);
        }
    }

    public void addListener(ExpandingScrollViewListener listener) {
        this.listeners.add(listener);
        ExpandingState expandingState = this.expandingState;
        listener.onExpandingStateChanged(this, expandingState, expandingState);
    }

    public boolean removeListener(ExpandingScrollViewListener listener) {
        return this.listeners.remove(listener);
    }

    @Override // android.view.View
    public void scrollTo(int x, int y) {
        scrollTo(x, y, true);
    }

    private void scrollTo(int x, int y, boolean notifyListeners) {
        super.scrollTo(x, y);
        if (!notifyListeners || this.listeners.isEmpty()) {
            return;
        }
        notifyOnMoving(this.listeners);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.music.ui.common.ScrollableViewGroup
    public void dragStarted() {
        super.dragStarted();
        for (ExpandingScrollViewListener expandingScrollViewListener : this.listeners) {
            expandingScrollViewListener.onDragStarted(this, this.expandingState);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.music.ui.common.ScrollableViewGroup
    public void dragEnded() {
        super.dragEnded();
        for (ExpandingScrollViewListener expandingScrollViewListener : this.listeners) {
            expandingScrollViewListener.onDragEnded(this, this.expandingState);
        }
    }

    public ExpandingState getExpandingState() {
        return this.expandingState;
    }

    private void notifyOnMoving(Iterable<ExpandingScrollViewListener> listeners) {
        int scroll = getScroll();
        int i = 0;
        ExpandingState expandingState = ExpandingState.values()[0];
        ExpandingState[] values = ExpandingState.values();
        int length = values.length;
        while (i < length) {
            ExpandingState expandingState2 = values[i];
            if (scroll < getExposurePixels(expandingState2)) {
                break;
            }
            i++;
            expandingState = expandingState2;
        }
        if (this.exposurePercentages[expandingState.ordinal()] == 100.0f) {
            for (ExpandingScrollViewListener expandingScrollViewListener : listeners) {
                expandingScrollViewListener.onMoving(this, expandingState, 1.0f);
            }
            return;
        }
        int exposurePixels = getExposurePixels(expandingState);
        float exposurePixels2 = (scroll - exposurePixels) / (getExposurePixels(expandingState == ExpandingState.HIDDEN ? ExpandingState.COLLAPSED : getNextExpandingState(expandingState)) - exposurePixels);
        for (ExpandingScrollViewListener expandingScrollViewListener2 : listeners) {
            expandingScrollViewListener2.onMoving(this, expandingState, exposurePixels2);
        }
    }

    public void requestRedraw() {
        invalidate();
    }

    /* loaded from: classes2.dex */
    public static class ExpandingStateTransition {
        private final ImmutableList<ExpandingState> scrollableStates;

        protected ExpandingStateTransition(ImmutableList<ExpandingState> scrollableStates) {
            this.scrollableStates = scrollableStates;
        }

        ExpandingStateTransition() {
            this(ImmutableList.of(ExpandingState.COLLAPSED, ExpandingState.FULLY_EXPANDED));
        }

        public List<ExpandingState> getScrollableStates() {
            return this.scrollableStates;
        }

        public ExpandingState getNext(ExpandingState oldState) {
            return convertToAllowedState(oldState.next);
        }

        public ExpandingState getPrevious(ExpandingState oldState) {
            return oldState.previous;
        }

        public ExpandingState convertToAllowedState(ExpandingState expandingState) {
            return expandingState;
        }
    }

    /* loaded from: classes2.dex */
    private static class NoTwoThirdsExpandingStateTransition extends ExpandingStateTransition {
        NoTwoThirdsExpandingStateTransition() {
            super(ImmutableList.of(ExpandingState.COLLAPSED, ExpandingState.FULLY_EXPANDED));
        }

        @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingStateTransition
        public ExpandingState convertToAllowedState(ExpandingState expandingState) {
            return expandingState;
        }

        @Override // com.google.android.music.ui.common.ExpandingScrollView.ExpandingStateTransition
        public ExpandingState getPrevious(ExpandingState x) {
            return super.getPrevious(x);
        }
    }

    /* loaded from: classes2.dex */
    private static class ConsistentTouchEventDispatcher {
        private TouchEventDispatcher dispatcher;
        private MotionEvent lastSentEvent;

        /* loaded from: classes2.dex */
        public interface TouchEventDispatcher {
            boolean dispatchEvent(MotionEvent event);
        }

        public ConsistentTouchEventDispatcher(TouchEventDispatcher dispatcher) {
            this.dispatcher = dispatcher;
        }

        public boolean dispatchEvent(MotionEvent event) {
            int actionMasked = event.getActionMasked();
            if (actionMasked != 3) {
                int pointerCount = event.getPointerCount();
                if (actionMasked == 5 || actionMasked == 0) {
                    pointerCount--;
                }
                int pointerCountAfterEvent = getPointerCountAfterEvent(this.lastSentEvent);
                if (pointerCountAfterEvent < pointerCount) {
                    MotionEvent obtain = MotionEvent.obtain(event);
                    if (pointerCountAfterEvent == 0) {
                        obtain.setAction(0);
                        this.dispatcher.dispatchEvent(obtain);
                        pointerCountAfterEvent++;
                    }
                    while (pointerCountAfterEvent < pointerCount) {
                        obtain.setAction((pointerCountAfterEvent << 8) | 5);
                        this.dispatcher.dispatchEvent(obtain);
                        pointerCountAfterEvent++;
                    }
                    obtain.recycle();
                } else if (pointerCountAfterEvent > pointerCount) {
                    MotionEvent obtain2 = MotionEvent.obtain(this.lastSentEvent);
                    int max = Math.max(pointerCount, 1);
                    while (pointerCountAfterEvent > max) {
                        pointerCountAfterEvent--;
                        obtain2.setAction((pointerCountAfterEvent << 8) | 6);
                        this.dispatcher.dispatchEvent(obtain2);
                    }
                    if (pointerCount == 0) {
                        obtain2.setAction(1);
                        this.dispatcher.dispatchEvent(obtain2);
                    }
                    obtain2.recycle();
                }
            }
            if (actionMasked != 1 && actionMasked != 3) {
                this.lastSentEvent = MotionEvent.obtain(event);
            } else {
                this.lastSentEvent = null;
            }
            return this.dispatcher.dispatchEvent(event);
        }

        public void cancelEventStream() {
            MotionEvent motionEvent = this.lastSentEvent;
            if (motionEvent != null) {
                motionEvent.setAction(3);
                this.dispatcher.dispatchEvent(this.lastSentEvent);
                this.lastSentEvent.recycle();
                this.lastSentEvent = null;
            }
        }

        public boolean hasActiveEventStream() {
            return this.lastSentEvent != null;
        }

        private static int getPointerCountAfterEvent(MotionEvent event) {
            if (event == null) {
                return 0;
            }
            int pointerCount = event.getPointerCount();
            int actionMasked = event.getActionMasked();
            if (actionMasked == 3) {
                return 0;
            }
            if (actionMasked == 6 || actionMasked == 1) {
                return pointerCount - 1;
            }
            return pointerCount;
        }
    }
}
