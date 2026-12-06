package com.google.android.play.search;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.google.android.play.R$color;
import com.google.android.play.R$string;
import com.google.android.play.drawer.PlayDrawerArrowDrawable;

/* loaded from: classes.dex */
public class PlaySearchNavigationButton extends ImageView implements PlaySearchListener {
    private PlayDrawerArrowDrawable mArrowOrBurgerDrawable;
    private int mBurgerMenuOpenDescriptionResId;
    private PlaySearchController mController;
    private int mCurrentMode;
    private int mIdleModeDrawerIconState;
    private boolean mNavDrawerOpen;

    public PlaySearchNavigationButton(Context context) {
        this(context, null);
    }

    public PlaySearchNavigationButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlaySearchNavigationButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIdleModeDrawerIconState = 0;
        PlayDrawerArrowDrawable playDrawerArrowDrawable = new PlayDrawerArrowDrawable(context);
        this.mArrowOrBurgerDrawable = playDrawerArrowDrawable;
        setArrowOrBurgerDrawableColorFilter(playDrawerArrowDrawable);
    }

    private void setMode(int i) {
        if (this.mCurrentMode == i) {
            if (this.mIdleModeDrawerIconState == 1) {
                updateContentDescription(i, false);
                return;
            }
            return;
        }
        this.mArrowOrBurgerDrawable.setState(i, 2);
        updateContentDescription(i, false);
        this.mCurrentMode = i;
    }

    private void updateContentDescription(int i, boolean z) {
        int i2;
        if (i == 0) {
            i2 = z ? R$string.play_drawer_close : this.mBurgerMenuOpenDescriptionResId;
        } else {
            PlaySearchController playSearchController = this.mController;
            i2 = (playSearchController == null || playSearchController.getMode() != 1) ? R$string.play_accessibility_search_plate_back_button : R$string.play_accessibility_search_plate_navigate_up_button;
        }
        setContentDescription(getContext().getText(i2));
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setImageDrawable(this.mArrowOrBurgerDrawable);
        this.mArrowOrBurgerDrawable.setState(0, 0);
        this.mBurgerMenuOpenDescriptionResId = R$string.play_drawer_open;
        setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.search.PlaySearchNavigationButton.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PlaySearchNavigationButton.this.mController != null) {
                    PlaySearchNavigationButton.this.mController.onNavigationClicked(view);
                    if (PlaySearchNavigationButton.this.mCurrentMode == 1) {
                        PlaySearchNavigationButton.this.mController.switchToSteadyStateMode();
                    }
                }
            }
        });
        setMode(0);
        updateContentDescription(0, false);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int i) {
        if (i == 1) {
            setMode(this.mIdleModeDrawerIconState);
        } else if (i == 3 || i == 2) {
            setMode(1);
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onQueryChanged(String str, boolean z) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSearch(String str) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSuggestionClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
        return false;
    }

    protected void setArrowOrBurgerDrawableColorFilter(PlayDrawerArrowDrawable playDrawerArrowDrawable) {
        playDrawerArrowDrawable.setColorFilter(new PorterDuffColorFilter(getResources().getColor(R$color.play_search_plate_navigation_button_color), PorterDuff.Mode.SRC_IN));
    }

    public void setBurgerMenuOpenDescription(int i) {
        this.mBurgerMenuOpenDescriptionResId = i;
        updateContentDescription(this.mCurrentMode, this.mNavDrawerOpen);
    }

    public void setIdleModeDrawerIconState(int i) {
        this.mIdleModeDrawerIconState = i;
        setMode(i);
    }

    public void setPlaySearchController(PlaySearchController playSearchController) {
        PlaySearchController playSearchController2 = this.mController;
        if (playSearchController2 != null) {
            playSearchController2.removePlaySearchListener(this);
        }
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
    }
}
