package com.google.android.play.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v7.view.CollapsibleActionView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.google.android.music.R;
import com.google.android.play.image.BitmapLoader;
import java.util.List;

/* loaded from: classes2.dex */
public class PlaySearch extends FrameLayout implements CollapsibleActionView, View.OnFocusChangeListener, PlaySearchListener {
    private static final boolean CAN_USE_RIPPLE_ANIMATION;
    private static final int DEFAULT_IDLE_BACKGROUND_RES_ID;
    private static final int DEFAULT_IDLE_CONTENT_DESCRIPTION_RES_ID;
    private boolean isOverlayEnabled;
    private PlaySearchController mController;
    private Drawable mIdleBackground;
    private CharSequence mIdleContentDescription;
    private PlaySearchListener mListener;
    private View mOverlay;
    private Point mRevealCenter;
    private View mSearchContainer;
    private PlaySearchPlate mSearchPlate;
    private int mSearchPlateMarginBottom;
    private int mSearchPlateMarginLeft;
    private int mSearchPlateMarginRight;
    private int mSearchPlateMarginTop;
    private PlaySearchSuggestionsList mSuggestionsList;

    static {
        CAN_USE_RIPPLE_ANIMATION = Build.VERSION.SDK_INT >= 21;
        DEFAULT_IDLE_BACKGROUND_RES_ID = R.drawable.ic_searchbox_google;
        DEFAULT_IDLE_CONTENT_DESCRIPTION_RES_ID = R.string.play_accessibility_search_plate_search_button;
    }

    public PlaySearch(Context context) {
        this(context, null);
    }

    public PlaySearch(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isOverlayEnabled = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PlaySearch);
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.PlaySearch_idleBackgroundSrc);
        this.mIdleBackground = drawable == null ? getResources().getDrawable(DEFAULT_IDLE_BACKGROUND_RES_ID) : drawable;
        CharSequence text = obtainStyledAttributes.getText(R.styleable.PlaySearch_idleBackgroundContentDescription);
        obtainStyledAttributes.recycle();
        this.mIdleContentDescription = text == null ? context.getText(DEFAULT_IDLE_CONTENT_DESCRIPTION_RES_ID) : text;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mSearchPlate = (PlaySearchPlate) findViewById(R.id.play_search_plate);
        this.mSuggestionsList = (PlaySearchSuggestionsList) findViewById(R.id.play_search_suggestions_list);
        this.mOverlay = findViewById(R.id.play_search_overlay);
        this.mSearchContainer = findViewById(R.id.play_search_container);
        this.mOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.search.PlaySearch.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlaySearch.this.switchToSteadyStateMode();
            }
        });
        PlaySearchController playSearchController = new PlaySearchController();
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
        this.mSearchPlate.setPlaySearchController(this.mController, new PlaySearchVoiceController(this.mController));
        this.mSuggestionsList.setPlaySearchController(this.mController);
        this.mSearchPlate.configureFocus(this, this.mSuggestionsList.getFocusViewId());
        this.mSuggestionsList.configureFocus(this, this.mSearchPlate.getFocusViewId());
        updateSearchPlateIdleState();
    }

    private void updateSearchPlateIdleState() {
        this.mSearchPlate.setIdleBackgroundDrawable(this.mIdleBackground);
        this.mSearchPlate.setIdleContentDescription(this.mIdleContentDescription);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View v, boolean hasFocus) {
        if (!hasFocus) {
            post(new Runnable() { // from class: com.google.android.play.search.PlaySearch.2
                @Override // java.lang.Runnable
                public void run() {
                    if (PlaySearch.this.mController != null && !PlaySearch.this.hasFocus()) {
                        PlaySearch.this.mController.switchToSteadyStateMode();
                    }
                }
            });
        }
    }

    public void configure(BitmapLoader bitmapLoader) {
        this.mSuggestionsList.setBitmapLoader(bitmapLoader);
    }

    public void setAdapter(PlaySearchAdapter adapter) {
        this.mSuggestionsList.setAdapter(adapter);
    }

    public void setHint(CharSequence hint) {
        this.mSearchPlate.setHint(hint);
    }

    public void setUseHintOnIdle(boolean useHintOnIdle) {
        this.mSearchPlate.setUseHintOnIdle(useHintOnIdle);
    }

    public void setIdleBackground(Drawable idleBackground) {
        if (idleBackground == null) {
            idleBackground = getResources().getDrawable(DEFAULT_IDLE_BACKGROUND_RES_ID);
        }
        this.mIdleBackground = idleBackground;
        updateSearchPlateIdleState();
    }

    public void setIdleContentDescription(CharSequence idleContentDescription) {
        if (idleContentDescription == null) {
            idleContentDescription = getContext().getText(DEFAULT_IDLE_CONTENT_DESCRIPTION_RES_ID);
        }
        this.mIdleContentDescription = idleContentDescription;
        updateSearchPlateIdleState();
    }

    public void setListener(PlaySearchListener listener) {
        this.mListener = listener;
    }

    public void switchToMode(int searchMode) {
        this.mController.setMode(searchMode);
    }

    public void setSteadyStateMode(int searchBoxSteadyStateMode) {
        if (searchBoxSteadyStateMode != 1 && searchBoxSteadyStateMode != 2) {
            throw new UnsupportedOperationException("Unsupported search box steady state mode");
        }
        this.mController.setSteadyStateMode(searchBoxSteadyStateMode);
    }

    public int getSteadyStateMode() {
        return this.mController.getSteadyStateMode();
    }

    public void setIdleModeDrawerIconState(int idleIconState) {
        this.mSearchPlate.setIdleModeDrawerIconState(idleIconState);
    }

    public void setBurgerMenuOpenDescription(int description) {
        this.mSearchPlate.setBurgerMenuOpenDescription(description);
    }

    public void switchToSteadyStateMode() {
        this.mController.switchToSteadyStateMode();
    }

    public void setQuery(String query) {
        this.mController.setQuery(query);
    }

    public String getQuery() {
        return this.mController.getQuery();
    }

    public void setSuggestions(List<? extends PlaySearchSuggestionModel> suggestionModels) {
        this.mSuggestionsList.setSuggestions(suggestionModels);
    }

    public int getMode() {
        return this.mController.getMode();
    }

    public boolean isInSteadyStateMode() {
        return this.mController.isInSteadyStateMode();
    }

    public void setOnNavButtonClickListener(View.OnClickListener listener) {
        this.mController.setOnNavButtonClickListener(listener);
    }

    protected void setIsOverlayEnabled(boolean isOverlayEnabled) {
        this.isOverlayEnabled = isOverlayEnabled;
    }

    public void addActionItem(View itemView) {
        this.mSearchPlate.addActionItem(itemView);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onQueryChanged(String query, boolean canUpdateSuggestions) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onQueryChanged(query, canUpdateSuggestions);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int searchMode) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onModeChanged(searchMode);
        }
        if (this.isOverlayEnabled) {
            boolean z = true;
            boolean z2 = searchMode == 3;
            if (!z2 && searchMode != 2) {
                z = false;
            }
            updateOverlayVisibility(z2, z);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSearch(String query) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onSearch(query);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSuggestionClicked(PlaySearchSuggestionModel model) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onSuggestionClicked(model);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel model) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            return playSearchListener.onSuggestionLongClicked(model);
        }
        return false;
    }

    @Override // android.support.v7.view.CollapsibleActionView
    public void onActionViewExpanded() {
        setVisibility(0);
        if (CAN_USE_RIPPLE_ANIMATION) {
            animateExpansion();
        } else {
            switchToMode(3);
        }
    }

    @Override // android.support.v7.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        switchToSteadyStateMode();
    }

    public void collapseWithAnimation(final Runnable callback) {
        if (CAN_USE_RIPPLE_ANIMATION) {
            animateCollapse(new AnimatorListenerAdapter(this) { // from class: com.google.android.play.search.PlaySearch.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    super.onAnimationEnd(animation);
                    Runnable runnable = callback;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            });
            return;
        }
        setVisibility(4);
        if (callback != null) {
            callback.run();
        }
    }

    public void setRevealCenter(Point center) {
        this.mRevealCenter = new Point(center);
    }

    public void setSearchBoxMargins(int left, int top, int right, int bottom, boolean requestLayout) {
        this.mSearchPlateMarginLeft = left;
        this.mSearchPlateMarginTop = top;
        this.mSearchPlateMarginRight = right;
        this.mSearchPlateMarginBottom = bottom;
        if (requestLayout) {
            requestLayout();
        }
    }

    public int getSearchPlateMarginLeft() {
        return this.mSearchPlateMarginLeft;
    }

    public int getSearchPlateMarginRight() {
        return this.mSearchPlateMarginRight;
    }

    public int getSearchPlateMarginTop() {
        return this.mSearchPlateMarginTop;
    }

    public int getSearchPlateMarginBottom() {
        return this.mSearchPlateMarginBottom;
    }

    private void animateExpansion() {
        View view;
        View view2 = (View) getParent();
        if (view2 == null || (view = this.mSearchContainer) == null || !view.isAttachedToWindow()) {
            return;
        }
        Point revealCenter = getRevealCenter();
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(this.mSearchContainer, revealCenter.x, revealCenter.y, 0.0f, view2.getWidth());
        createCircularReveal.setDuration(300L);
        switchToSteadyStateMode();
        createCircularReveal.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.play.search.PlaySearch.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                PlaySearch.this.switchToMode(3);
            }
        });
        createCircularReveal.start();
    }

    private void animateCollapse(Animator.AnimatorListener listener) {
        View view;
        View view2 = (View) getParent();
        if (view2 == null || (view = this.mSearchContainer) == null || !view.isAttachedToWindow()) {
            return;
        }
        Point revealCenter = getRevealCenter();
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(this.mSearchContainer, revealCenter.x, revealCenter.y, view2.getWidth(), 0.0f);
        createCircularReveal.setDuration(300L);
        createCircularReveal.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.play.search.PlaySearch.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                PlaySearch.this.setVisibility(4);
                PlaySearch.this.mOverlay.setVisibility(8);
            }
        });
        if (listener != null) {
            createCircularReveal.addListener(listener);
        }
        createCircularReveal.start();
    }

    private Point getRevealCenter() {
        if (this.mRevealCenter != null) {
            Point point = new Point(this.mRevealCenter);
            Rect rect = new Rect();
            Point point2 = new Point();
            getGlobalVisibleRect(rect, point2);
            point.offset(-point2.x, -point2.y);
            return point;
        }
        View view = (View) getParent();
        return new Point(view.getRight() - (view.getHeight() / 2), (view.getTop() + view.getBottom()) / 2);
    }

    private void updateOverlayVisibility(final boolean show, boolean runAnimation) {
        View view = this.mOverlay;
        if (view == null) {
            return;
        }
        if (show) {
            view.setVisibility(0);
        } else if (view.getVisibility() == 8) {
            return;
        } else {
            if (!show && !runAnimation) {
                this.mOverlay.setVisibility(8);
                return;
            }
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(show ? 0.0f : 1.0f, show ? 1.0f : 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.google.android.play.search.PlaySearch.6
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (!show) {
                    PlaySearch.this.mOverlay.setVisibility(8);
                }
            }
        });
        this.mOverlay.startAnimation(alphaAnimation);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        updateOverlayVisibility(false, false);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (size2 == 0 && View.MeasureSpec.getMode(heightMeasureSpec) == 0) {
            size2 = getContext().getResources().getDisplayMetrics().heightPixels;
        }
        this.mSearchContainer.measure(View.MeasureSpec.makeMeasureSpec((size - this.mSearchPlateMarginLeft) - this.mSearchPlateMarginRight, 1073741824), 0);
        boolean z = this.mOverlay.getVisibility() == 8;
        if (!z) {
            this.mOverlay.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        if (z) {
            size2 = this.mSearchPlateMarginBottom + this.mSearchContainer.getMeasuredHeight() + this.mSearchPlateMarginTop;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (this.mOverlay.getVisibility() != 8) {
            View view = this.mOverlay;
            view.layout(0, 0, view.getMeasuredWidth(), this.mOverlay.getMeasuredHeight());
        }
        View view2 = this.mSearchContainer;
        int i = this.mSearchPlateMarginLeft;
        view2.layout(i, this.mSearchPlateMarginTop, view2.getMeasuredWidth() + i, this.mSearchPlateMarginTop + this.mSearchContainer.getMeasuredHeight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("play_search.parent_instance_state", super.onSaveInstanceState());
        if (this.mController != null) {
            bundle.putInt("play_search.mode_state", getMode());
            bundle.putString("play_search.query_state", this.mController.getQuery());
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            super.onRestoreInstanceState(bundle.getParcelable("play_search.parent_instance_state"));
            int i = bundle.getInt("play_search.mode_state", -1);
            if (i >= 0) {
                switchToMode(i);
            }
            String string = bundle.getString("play_search.query_state");
            if (string != null) {
                setQuery(string);
                return;
            }
            return;
        }
        super.onRestoreInstanceState(state);
    }
}
