package com.google.android.play.search;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.google.android.music.R;
import com.google.android.play.drawer.PlayDrawerArrowDrawable;

/* loaded from: classes2.dex */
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

    public PlaySearchNavigationButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlaySearchNavigationButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mIdleModeDrawerIconState = 0;
        PlayDrawerArrowDrawable playDrawerArrowDrawable = new PlayDrawerArrowDrawable(context);
        this.mArrowOrBurgerDrawable = playDrawerArrowDrawable;
        setArrowOrBurgerDrawableColorFilter(playDrawerArrowDrawable);
    }

    protected void setArrowOrBurgerDrawableColorFilter(PlayDrawerArrowDrawable arrowOrBurgerDrawable) {
        arrowOrBurgerDrawable.setColorFilter(new PorterDuffColorFilter(getResources().getColor(R.color.play_search_plate_navigation_button_color), PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setImageDrawable(this.mArrowOrBurgerDrawable);
        this.mArrowOrBurgerDrawable.setState(0, 0);
        this.mBurgerMenuOpenDescriptionResId = R.string.play_drawer_open;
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

    public void setPlaySearchController(PlaySearchController playSearchController) {
        PlaySearchController playSearchController2 = this.mController;
        if (playSearchController2 != null) {
            playSearchController2.removePlaySearchListener(this);
        }
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
    }

    public void setIdleModeDrawerIconState(int idleState) {
        this.mIdleModeDrawerIconState = idleState;
        setMode(idleState);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int searchMode) {
        if (searchMode == 1) {
            setMode(this.mIdleModeDrawerIconState);
        } else if (searchMode == 3 || searchMode == 2) {
            setMode(1);
        }
    }

    public void setBurgerMenuOpenDescription(int descriptionResId) {
        this.mBurgerMenuOpenDescriptionResId = descriptionResId;
        updateContentDescription(this.mCurrentMode, this.mNavDrawerOpen);
    }

    private void updateContentDescription(int mode, boolean navDrawerOpen) {
        int i;
        if (mode == 0) {
            if (navDrawerOpen) {
                i = R.string.play_drawer_close;
            } else {
                i = this.mBurgerMenuOpenDescriptionResId;
            }
        } else {
            PlaySearchController playSearchController = this.mController;
            if (playSearchController != null && playSearchController.getMode() == 1) {
                i = R.string.play_accessibility_search_plate_navigate_up_button;
            } else {
                i = R.string.play_accessibility_search_plate_back_button;
            }
        }
        setContentDescription(getContext().getText(i));
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onQueryChanged(String query, boolean canUpdateSuggestions) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSuggestionClicked(PlaySearchSuggestionModel model) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel model) {
        return false;
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSearch(String query) {
    }

    private void setMode(int mode) {
        if (this.mCurrentMode == mode) {
            if (this.mIdleModeDrawerIconState == 1) {
                updateContentDescription(mode, false);
                return;
            }
            return;
        }
        this.mArrowOrBurgerDrawable.setState(mode, 2);
        updateContentDescription(mode, false);
        this.mCurrentMode = mode;
    }
}
