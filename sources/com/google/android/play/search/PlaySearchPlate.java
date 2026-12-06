package com.google.android.play.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.play.R;

/* loaded from: classes2.dex */
public class PlaySearchPlate extends FrameLayout {
    private PlaySearchActionButtonsContainer mActionsContainer;
    private PlaySearchNavigationButton mNavButton;
    private PlaySearchPlateTextContainer mSearchPlateTextContainer;

    public PlaySearchPlate(Context context) {
        this(context, null);
    }

    public PlaySearchPlate(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlaySearchPlate(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mNavButton = (PlaySearchNavigationButton) findViewById(R.id.navigation_button);
        this.mSearchPlateTextContainer = (PlaySearchPlateTextContainer) findViewById(R.id.text_container);
        this.mActionsContainer = (PlaySearchActionButtonsContainer) findViewById(R.id.search_plate_actions_container);
    }

    public void setPlaySearchController(PlaySearchController playSearchController, PlaySearchVoiceController playSearchVoiceController) {
        this.mNavButton.setPlaySearchController(playSearchController);
        this.mSearchPlateTextContainer.setPlaySearchController(playSearchController, playSearchVoiceController);
        this.mActionsContainer.setPlaySearchController(playSearchController);
    }

    public void setHint(CharSequence hint) {
        this.mSearchPlateTextContainer.setHint(hint);
    }

    public void configureFocus(View.OnFocusChangeListener listener, int nextFocusDownId) {
        this.mSearchPlateTextContainer.configureFocus(listener, nextFocusDownId);
    }

    public int getFocusViewId() {
        return R.id.search_box_text_input;
    }

    public void setIdleModeDrawerIconState(int idleState) {
        this.mNavButton.setIdleModeDrawerIconState(idleState);
    }

    public void setBurgerMenuOpenDescription(int descriptionResId) {
        this.mNavButton.setBurgerMenuOpenDescription(descriptionResId);
    }

    public void setIdleBackgroundDrawable(Drawable idleBackground) {
        this.mSearchPlateTextContainer.setIdleBackgroundDrawable(idleBackground);
    }

    public void setIdleContentDescription(CharSequence idleContentDescription) {
        this.mSearchPlateTextContainer.setIdleContentDescription(idleContentDescription);
    }

    public void addActionItem(View itemView) {
        this.mActionsContainer.addActionItem(itemView);
    }

    public void setUseHintOnIdle(boolean useHintOnIdle) {
        this.mSearchPlateTextContainer.setUseHintOnIdle(useHintOnIdle);
    }
}
