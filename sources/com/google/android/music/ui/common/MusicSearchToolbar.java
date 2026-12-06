package com.google.android.music.ui.common;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.mediarouter.app.MediaRouteButton;
import com.google.android.music.R;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.mrp.UiMediaRouterController;
import com.google.android.play.search.PlaySearch;
import com.google.android.play.search.PlaySearchToolbar;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class MusicSearchToolbar extends PlaySearchToolbar {
    private boolean mIsAttached;
    private MediaRouteButton mMediaRouteButton;

    public MusicSearchToolbar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    private void setDefaultHint() {
        getActionView().setHint(getResources().getString(R.string.search_hint_music));
        getSearchView().setHint(getResources().getString(R.string.search_hint_music));
    }

    public void closeToolbar() {
        if (isInSearchBoxOnlyMode()) {
            getSearchView().switchToSteadyStateMode();
        } else {
            getActionView().switchToSteadyStateMode();
        }
    }

    public void openToolbar() {
        MenuItem findItem = getMenu().findItem(R.id.search);
        if (findItem != null) {
            findItem.expandActionView();
        }
    }

    public boolean isToolbarClosed() {
        return getSearchView().isInSteadyStateMode() && getActionView().isInSteadyStateMode();
    }

    @Override // com.google.android.play.search.PlaySearchToolbar
    public void configure(PlaySearchToolbar.Configurator configurator) {
        super.configure(configurator);
        setDefaultHint();
        getSearchView().setIdleBackground(ProductLogo.getLogo(getContext()));
        if (this.mMediaRouteButton == null) {
            addCastIcon();
        }
    }

    public void addSuggestionListItemDecoration(RecyclerView.ItemDecoration decoration) {
        ((RecyclerView) getCurrentSearchView().findViewById(R.id.suggestion_list_recycler_view)).addItemDecoration(decoration);
    }

    private PlaySearch getCurrentSearchView() {
        if (isInSearchBoxOnlyMode()) {
            return getSearchView();
        }
        return getActionView();
    }

    @Override // com.google.android.play.search.PlaySearchToolbar
    public void setMode(boolean searchBoxOnly, int searchBoxSteadyStateMode) {
        super.setMode(searchBoxOnly, searchBoxSteadyStateMode);
        setContentInsetStartWithNavigation(0);
    }

    private void inflateCastIcon() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.searchbar_cast_button, (ViewGroup) this, false);
        this.mMediaRouteButton = (MediaRouteButton) inflate.findViewById(R.id.searchbar_route_picker);
        addActionItem(inflate);
    }

    private void addCastIcon() {
        inflateCastIcon();
        Preconditions.checkNotNull(this.mMediaRouteButton);
        setupCastIcon();
    }

    private void setupCastIcon() {
        Optional<UiMediaRouterController> uiMediaRouterController = UIStateManager.getInstance(getContext()).getUiMediaRouterController();
        if (this.mIsAttached && uiMediaRouterController.isPresent()) {
            uiMediaRouterController.get().addButton(this.mMediaRouteButton);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsAttached = true;
        if (this.mMediaRouteButton != null) {
            Optional<UiMediaRouterController> uiMediaRouterController = UIStateManager.getInstance(getContext()).getUiMediaRouterController();
            if (uiMediaRouterController.isPresent()) {
                uiMediaRouterController.get().addButton(this.mMediaRouteButton);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsAttached = false;
        if (this.mMediaRouteButton != null) {
            Optional<UiMediaRouterController> uiMediaRouterController = UIStateManager.getInstance(getContext()).getUiMediaRouterController();
            if (uiMediaRouterController.isPresent()) {
                uiMediaRouterController.get().removeButton(this.mMediaRouteButton);
            }
        }
    }
}
