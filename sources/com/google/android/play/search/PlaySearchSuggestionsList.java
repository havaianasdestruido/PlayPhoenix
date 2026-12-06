package com.google.android.play.search;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.google.android.play.R;
import com.google.android.play.image.BitmapLoader;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class PlaySearchSuggestionsList extends LinearLayout implements PlaySearchListener {
    private PlaySearchAdapter mAdapter;
    private RecyclerView.AdapterDataObserver mAdapterDataObserver;
    private PlaySearchController mController;
    private final float mDensity;
    private int mMaxUsableScreenHeight;
    private RecyclerView mRecyclerView;
    private Animation mRecyclerViewAnimation;
    private int mScreenHeight;
    private boolean mShouldShow;
    private final int mSuggestionsListBottomMargin;

    public PlaySearchSuggestionsList(Context context) {
        this(context, null);
    }

    public PlaySearchSuggestionsList(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mSuggestionsListBottomMargin = context.getResources().getDimensionPixelOffset(R.dimen.play_search_suggestions_list_bottom_margin);
        this.mDensity = getResources().getDisplayMetrics().density;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.suggestion_list_recycler_view);
        this.mRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.google.android.play.search.PlaySearchSuggestionsList.1
            @Override // android.support.v7.widget.RecyclerView.LayoutManager
            public View onInterceptFocusSearch(View focused, int direction) {
                if (direction == 130 && focused.getParent() == PlaySearchSuggestionsList.this.mRecyclerView && getPosition(focused) >= getItemCount() - 1) {
                    return focused;
                }
                return super.onInterceptFocusSearch(focused, direction);
            }
        });
        setAdapter(new PlaySearchSuggestionAdapter());
        final InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        this.mRecyclerView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.google.android.play.search.PlaySearchSuggestionsList.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                return false;
            }
        });
        this.mScreenHeight = getContext().getResources().getDisplayMetrics().heightPixels;
    }

    public void setAdapter(PlaySearchAdapter adapter) {
        if (this.mAdapterDataObserver == null) {
            this.mAdapterDataObserver = new SimpleAdapterDataObserver() { // from class: com.google.android.play.search.PlaySearchSuggestionsList.3
                @Override // com.google.android.play.search.PlaySearchSuggestionsList.SimpleAdapterDataObserver, android.support.v7.widget.RecyclerView.AdapterDataObserver
                public void onChanged() {
                    PlaySearchSuggestionsList.this.updateVisibility();
                }
            };
        }
        PlaySearchAdapter playSearchAdapter = this.mAdapter;
        if (playSearchAdapter != null) {
            playSearchAdapter.getRecyclerViewAdapter().unregisterAdapterDataObserver(this.mAdapterDataObserver);
            this.mAdapter.setPlaySearchController(null);
        }
        this.mAdapter = adapter;
        if (adapter != null) {
            adapter.getRecyclerViewAdapter().registerAdapterDataObserver(this.mAdapterDataObserver);
            this.mRecyclerView.setAdapter(this.mAdapter.getRecyclerViewAdapter());
            this.mAdapter.setPlaySearchController(this.mController);
        }
    }

    public void setBitmapLoader(BitmapLoader bitmapLoader) {
        this.mAdapter.setBitmapLoader(bitmapLoader);
    }

    public void setPlaySearchController(PlaySearchController playSearchController) {
        PlaySearchController playSearchController2 = this.mController;
        if (playSearchController2 != null) {
            playSearchController2.removePlaySearchListener(this);
        }
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
        PlaySearchAdapter playSearchAdapter = this.mAdapter;
        if (playSearchAdapter != null) {
            playSearchAdapter.setPlaySearchController(this.mController);
        }
    }

    public void setSuggestions(List<? extends PlaySearchSuggestionModel> suggestionModels) {
        this.mAdapter.updateData(suggestionModels);
    }

    public void configureFocus(View.OnFocusChangeListener listener, int nextFocusUpId) {
        this.mRecyclerView.setOnFocusChangeListener(listener);
        this.mRecyclerView.setNextFocusUpId(nextFocusUpId);
    }

    public int getFocusViewId() {
        return this.mRecyclerView.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVisibility() {
        PlaySearchController playSearchController = this.mController;
        if (playSearchController == null) {
            return;
        }
        int mode = playSearchController.getMode();
        if (this.mAdapter.getRecyclerViewAdapter().getItemCount() < 1 || mode == 1 || mode == 2 || mode == 4) {
            animateView(false);
        } else {
            animateView(true);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int searchMode) {
        if (searchMode == 1) {
            clearAdapterData();
        } else {
            updateVisibility();
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onQueryChanged(String query, boolean canUpdateSuggestions) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSearch(String query) {
        clearAdapterData();
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSuggestionClicked(PlaySearchSuggestionModel model) {
        clearAdapterData();
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel model) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animation animation = this.mRecyclerViewAnimation;
        if (animation != null) {
            animation.cancel();
            ViewGroup.LayoutParams layoutParams = this.mRecyclerView.getLayoutParams();
            layoutParams.height = 0;
            this.mRecyclerView.setLayoutParams(layoutParams);
            this.mShouldShow = false;
            this.mRecyclerView.setVisibility(8);
            setVisibility(8);
            this.mRecyclerView.layout(0, 0, 0, 0);
        }
    }

    private void clearAdapterData() {
        PlaySearchAdapter playSearchAdapter = this.mAdapter;
        if (playSearchAdapter != null) {
            playSearchAdapter.updateData(Collections.emptyList());
        }
    }

    private void animateView(final boolean show) {
        this.mShouldShow = show;
        Animation animation = this.mRecyclerViewAnimation;
        if (animation != null) {
            animation.cancel();
        }
        int i = 0;
        if (show) {
            setVisibility(0);
            this.mRecyclerView.setVisibility(0);
            if (this.mMaxUsableScreenHeight == 0) {
                return;
            }
        }
        final int height = this.mRecyclerView.getHeight();
        if (show) {
            this.mRecyclerView.measure(0, View.MeasureSpec.makeMeasureSpec(this.mMaxUsableScreenHeight, RecyclerView.UNDEFINED_DURATION));
            i = this.mRecyclerView.getMeasuredHeight();
        }
        if (height == i) {
            return;
        }
        final int i2 = i - height;
        Animation animation2 = new Animation() { // from class: com.google.android.play.search.PlaySearchSuggestionsList.4
            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                PlaySearchSuggestionsList.this.mRecyclerView.getLayoutParams().height = height + ((int) (i2 * interpolatedTime));
                PlaySearchSuggestionsList.this.mRecyclerView.requestLayout();
            }

            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }
        };
        animation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.google.android.play.search.PlaySearchSuggestionsList.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation3) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation3) {
                if (!PlaySearchSuggestionsList.this.mShouldShow) {
                    PlaySearchSuggestionsList.this.setVisibility(8);
                    PlaySearchSuggestionsList.this.mRecyclerView.setVisibility(8);
                    PlaySearchSuggestionsList.this.mRecyclerView.layout(0, 0, 0, 0);
                }
                PlaySearchSuggestionsList.this.mRecyclerViewAnimation = null;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation3) {
            }
        });
        animation2.setDuration(Math.max(50, Math.min(200, (int) (i2 / this.mDensity))));
        this.mRecyclerViewAnimation = animation2;
        this.mRecyclerView.startAnimation(animation2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        if (this.mMaxUsableScreenHeight == 0) {
            Rect rect = new Rect();
            getGlobalVisibleRect(rect);
            if (rect.top > 0) {
                this.mMaxUsableScreenHeight = ((this.mScreenHeight - rect.top) - this.mRecyclerView.getTop()) + this.mSuggestionsListBottomMargin;
            }
            updateVisibility();
        }
    }

    /* loaded from: classes2.dex */
    private static class SimpleAdapterDataObserver extends RecyclerView.AdapterDataObserver {
        private SimpleAdapterDataObserver() {
        }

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
}
