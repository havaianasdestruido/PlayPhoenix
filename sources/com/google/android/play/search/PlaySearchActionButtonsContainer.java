package com.google.android.play.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.play.R$id;

/* loaded from: classes.dex */
public class PlaySearchActionButtonsContainer extends LinearLayout implements PlaySearchListener {
    private PlaySearchController mController;
    private PlaySearchActionButton mMainActionButton;

    public PlaySearchActionButtonsContainer(Context context) {
        this(context, null);
    }

    public PlaySearchActionButtonsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlaySearchActionButtonsContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private void handleMode(int i) {
        updateActionsVisibility(i == 1 ? 0 : 8);
    }

    private void updateActionsVisibility(int i) {
        if (getChildCount() == 1) {
            return;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt != this.mMainActionButton) {
                childAt.setVisibility(i);
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mMainActionButton = (PlaySearchActionButton) findViewById(R$id.action_button);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int i) {
        handleMode(i);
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

    public void setPlaySearchController(PlaySearchController playSearchController) {
        this.mMainActionButton.setPlaySearchController(playSearchController);
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
    }
}
