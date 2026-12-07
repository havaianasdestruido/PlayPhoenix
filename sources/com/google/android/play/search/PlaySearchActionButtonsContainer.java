package com.google.android.play.search;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.music.R;
/* loaded from: classes2.dex */
public class PlaySearchActionButtonsContainer extends LinearLayout implements PlaySearchListener {
    private PlaySearchController mController;
    private PlaySearchActionButton mMainActionButton;

    public PlaySearchActionButtonsContainer(Context context) {
        this(context, null);
    }

    public PlaySearchActionButtonsContainer(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlaySearchActionButtonsContainer(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mMainActionButton = (PlaySearchActionButton) findViewById(R.id.action_button);
    }

    public void setPlaySearchController(PlaySearchController playSearchController) {
        this.mMainActionButton.setPlaySearchController(playSearchController);
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
    }

    public void addActionItem(View itemView) {
        int i;
        int i2;
        Resources resources = getResources();
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.play_search_plate_action_button_size);
        if (layoutParams != null) {
            i2 = layoutParams.width;
            i = layoutParams.height;
        } else {
            i = dimensionPixelSize;
            i2 = -2;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, i);
        layoutParams2.gravity = 8388613;
        addView(itemView, 0, layoutParams2);
        PlaySearchController playSearchController = this.mController;
        if (playSearchController != null) {
            handleMode(playSearchController.getMode());
        }
    }

    private void handleMode(int searchMode) {
        updateActionsVisibility(searchMode == 1 ? 0 : 8);
    }

    private void updateActionsVisibility(int visibility) {
        if (getChildCount() == 1) {
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt != this.mMainActionButton) {
                childAt.setVisibility(visibility);
            }
        }
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int searchMode) {
        handleMode(searchMode);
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
}
