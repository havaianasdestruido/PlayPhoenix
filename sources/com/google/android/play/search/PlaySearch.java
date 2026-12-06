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
import com.google.android.play.R$drawable;
import com.google.android.play.R$id;
import com.google.android.play.R$string;
import com.google.android.play.R$styleable;
import java.util.List;

/* loaded from: classes.dex */
public class PlaySearch extends FrameLayout implements PlaySearchListener, CollapsibleActionView, View.OnFocusChangeListener {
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
        DEFAULT_IDLE_BACKGROUND_RES_ID = R$drawable.ic_searchbox_google;
        DEFAULT_IDLE_CONTENT_DESCRIPTION_RES_ID = R$string.play_accessibility_search_plate_search_button;
    }

    public PlaySearch(Context context) {
        this(context, null);
    }

    public PlaySearch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isOverlayEnabled = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PlaySearch);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.PlaySearch_idleBackgroundSrc);
        this.mIdleBackground = drawable == null ? getResources().getDrawable(DEFAULT_IDLE_BACKGROUND_RES_ID) : drawable;
        CharSequence text = obtainStyledAttributes.getText(R$styleable.PlaySearch_idleBackgroundContentDescription);
        obtainStyledAttributes.recycle();
        this.mIdleContentDescription = text == null ? context.getText(DEFAULT_IDLE_CONTENT_DESCRIPTION_RES_ID) : text;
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
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                PlaySearch.this.switchToMode(3);
            }
        });
        createCircularReveal.start();
    }

    private Point getRevealCenter() {
        if (this.mRevealCenter == null) {
            View view = (View) getParent();
            return new Point(view.getRight() - (view.getHeight() / 2), (view.getTop() + view.getBottom()) / 2);
        }
        Point point = new Point(this.mRevealCenter);
        Rect rect = new Rect();
        Point point2 = new Point();
        getGlobalVisibleRect(rect, point2);
        point.offset(-point2.x, -point2.y);
        return point;
    }

    private void updateOverlayVisibility(final boolean z, boolean z2) {
        View view = this.mOverlay;
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else if (view.getVisibility() == 8) {
            return;
        } else {
            if (!z && !z2) {
                this.mOverlay.setVisibility(8);
                return;
            }
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.google.android.play.search.PlaySearch.6
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (z) {
                    return;
                }
                PlaySearch.this.mOverlay.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        this.mOverlay.startAnimation(alphaAnimation);
    }

    private void updateSearchPlateIdleState() {
        this.mSearchPlate.setIdleBackgroundDrawable(this.mIdleBackground);
        this.mSearchPlate.setIdleContentDescription(this.mIdleContentDescription);
    }

    public int getMode() {
        return this.mController.getMode();
    }

    public String getQuery() {
        return this.mController.getQuery();
    }

    public int getSearchPlateMarginBottom() {
        return this.mSearchPlateMarginBottom;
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

    public int getSteadyStateMode() {
        return this.mController.getSteadyStateMode();
    }

    public boolean isInSteadyStateMode() {
        return this.mController.isInSteadyStateMode();
    }

    @Override // android.support.v7.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        switchToSteadyStateMode();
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        updateOverlayVisibility(false, false);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mSearchPlate = (PlaySearchPlate) findViewById(R$id.play_search_plate);
        this.mSuggestionsList = (PlaySearchSuggestionsList) findViewById(R$id.play_search_suggestions_list);
        this.mOverlay = findViewById(R$id.play_search_overlay);
        this.mSearchContainer = findViewById(R$id.play_search_container);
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

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            return;
        }
        post(new Runnable() { // from class: com.google.android.play.search.PlaySearch.2
            @Override // java.lang.Runnable
            public void run() {
                if (PlaySearch.this.mController == null || PlaySearch.this.hasFocus()) {
                    return;
                }
                PlaySearch.this.mController.switchToSteadyStateMode();
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mOverlay.getVisibility() != 8) {
            View view = this.mOverlay;
            view.layout(0, 0, view.getMeasuredWidth(), this.mOverlay.getMeasuredHeight());
        }
        View view2 = this.mSearchContainer;
        int i5 = this.mSearchPlateMarginLeft;
        view2.layout(i5, this.mSearchPlateMarginTop, view2.getMeasuredWidth() + i5, this.mSearchPlateMarginTop + this.mSearchContainer.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 == 0 && View.MeasureSpec.getMode(i2) == 0) {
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

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int i) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onModeChanged(i);
        }
        if (this.isOverlayEnabled) {
            boolean z = true;
            boolean z2 = i == 3;
            if (!z2 && i != 2) {
                z = false;
            }
            updateOverlayVisibility(z2, z);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onQueryChanged(String str, boolean z) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onQueryChanged(str, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("play_search.parent_instance_state"));
        int i = bundle.getInt("play_search.mode_state", -1);
        if (i >= 0) {
            switchToMode(i);
        }
        String string = bundle.getString("play_search.query_state");
        if (string != null) {
            setQuery(string);
        }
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

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSearch(String str) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onSearch(str);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSuggestionClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            playSearchListener.onSuggestionClicked(playSearchSuggestionModel);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
        PlaySearchListener playSearchListener = this.mListener;
        if (playSearchListener != null) {
            return playSearchListener.onSuggestionLongClicked(playSearchSuggestionModel);
        }
        return false;
    }

    public void setAdapter(PlaySearchAdapter playSearchAdapter) {
        this.mSuggestionsList.setAdapter(playSearchAdapter);
    }

    public void setBurgerMenuOpenDescription(int i) {
        this.mSearchPlate.setBurgerMenuOpenDescription(i);
    }

    public void setHint(CharSequence charSequence) {
        this.mSearchPlate.setHint(charSequence);
    }

    public void setIdleBackground(Drawable drawable) {
        if (drawable == null) {
            drawable = getResources().getDrawable(DEFAULT_IDLE_BACKGROUND_RES_ID);
        }
        this.mIdleBackground = drawable;
        updateSearchPlateIdleState();
    }

    public void setIdleContentDescription(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getContext().getText(DEFAULT_IDLE_CONTENT_DESCRIPTION_RES_ID);
        }
        this.mIdleContentDescription = charSequence;
        updateSearchPlateIdleState();
    }

    public void setIdleModeDrawerIconState(int i) {
        this.mSearchPlate.setIdleModeDrawerIconState(i);
    }

    protected void setIsOverlayEnabled(boolean z) {
        this.isOverlayEnabled = z;
    }

    public void setListener(PlaySearchListener playSearchListener) {
        this.mListener = playSearchListener;
    }

    public void setOnNavButtonClickListener(View.OnClickListener onClickListener) {
        this.mController.setOnNavButtonClickListener(onClickListener);
    }

    public void setQuery(String str) {
        this.mController.setQuery(str);
    }

    public void setRevealCenter(Point point) {
        this.mRevealCenter = new Point(point);
    }

    public void setSteadyStateMode(int i) {
        if (i != 1 && i != 2) {
            throw new UnsupportedOperationException("Unsupported search box steady state mode");
        }
        this.mController.setSteadyStateMode(i);
    }

    public void setSuggestions(List<? extends PlaySearchSuggestionModel> list) {
        this.mSuggestionsList.setSuggestions(list);
    }

    public void setUseHintOnIdle(boolean z) {
        this.mSearchPlate.setUseHintOnIdle(z);
    }

    public void switchToMode(int i) {
        this.mController.setMode(i);
    }

    public void switchToSteadyStateMode() {
        this.mController.switchToSteadyStateMode();
    }
}
