package com.google.android.play.search;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.view.ActionProvider;
import android.support.v4.view.MenuItemCompat;
import android.support.v4.view.ViewCompat;
import android.support.v7.widget.Toolbar;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.play.image.BitmapLoader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class PlaySearchToolbar extends Toolbar implements MenuItemCompat.OnActionExpandListener {
    private PlaySearchToolbarActionListener mActionListener;
    private ActionProvider mActionProvider;
    private PlaySearch mActionView;
    private Drawable mBackground;
    private int mExpandedMenuItemId;
    private boolean mIsInSearchBoxOnlyMode;
    private View mLegacySearchActionView;
    private PlaySearchListener mListener;
    private int mOriginalPaddingBottom;
    private int mOriginalPaddingEnd;
    private int mOriginalPaddingStart;
    private int mOriginalPaddingTop;
    private final Map<View, Integer> mPreviousVisibility;
    private int mSearchBoxTopMargin;
    private MenuItem mSearchItem;
    private PlaySearch mSearchView;
    private Toolbar.LayoutParams mSearchViewLayoutParams;

    /* loaded from: classes2.dex */
    public interface PlaySearchToolbarActionListener {
        void onEnterSearchMode();

        void onExitSearchMode();
    }

    public static int getToolbarHeight(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.play_search_toolbar_height);
    }

    public PlaySearchToolbar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPreviousVisibility = new HashMap();
        Resources resources = getContext().getResources();
        this.mSearchBoxTopMargin = resources.getDimensionPixelSize(R.dimen.play_search_toolbar_padding_top) + resources.getDimensionPixelSize(R.dimen.play_card_default_inset);
    }

    public void configure(Configurator configurator) {
        int searchBoxHorizontalMargin = configurator.getSearchBoxHorizontalMargin();
        this.mSearchView = (PlaySearch) LayoutInflater.from(getContext()).inflate(configurator.getPlaySearchLayoutId(), (ViewGroup) this, false);
        this.mSearchViewLayoutParams = new Toolbar.LayoutParams(-1, -2, 17);
        this.mSearchView.setSearchBoxMargins(searchBoxHorizontalMargin, this.mSearchBoxTopMargin, searchBoxHorizontalMargin, 0, true);
        this.mSearchView.setAdapter(configurator.getAdapter());
        this.mSearchView.configure(configurator.getBitmapLoader());
        this.mSearchView.setUseHintOnIdle(configurator.getUseHintOnIdleSearchView());
        this.mSearchView.setSteadyStateMode(1);
        this.mSearchView.switchToSteadyStateMode();
        this.mSearchView.setListener(new PlaySearchListener() { // from class: com.google.android.play.search.PlaySearchToolbar.1
            @Override // com.google.android.play.search.PlaySearchListener
            public void onModeChanged(int searchMode) {
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onModeChanged(searchMode);
                }
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public void onQueryChanged(String query, boolean canUpdateSuggestions) {
                if (PlaySearchToolbar.this.mActionView != null) {
                    PlaySearchToolbar.this.mActionView.setQuery(query);
                }
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onQueryChanged(query, canUpdateSuggestions);
                }
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public void onSuggestionClicked(PlaySearchSuggestionModel model) {
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onSuggestionClicked(model);
                }
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public boolean onSuggestionLongClicked(PlaySearchSuggestionModel model) {
                if (PlaySearchToolbar.this.mListener != null) {
                    return PlaySearchToolbar.this.mListener.onSuggestionLongClicked(model);
                }
                return false;
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public void onSearch(String query) {
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onSearch(query);
                }
            }
        });
        this.mBackground = getBackground();
        PlaySearch createActionSearchView = configurator.createActionSearchView(this);
        this.mActionView = createActionSearchView;
        createActionSearchView.setAdapter(configurator.getActionViewAdapter());
        this.mActionView.configure(configurator.getBitmapLoader());
        this.mActionView.setUseHintOnIdle(configurator.getUseHintOnIdleActionView());
        this.mActionView.setSteadyStateMode(2);
        this.mActionView.switchToSteadyStateMode();
        this.mActionView.setListener(new PlaySearchListener() { // from class: com.google.android.play.search.PlaySearchToolbar.2
            @Override // com.google.android.play.search.PlaySearchListener
            public void onModeChanged(int searchMode) {
                if (searchMode == 1 || searchMode == 2) {
                    PlaySearchToolbar.this.mActionView.collapseWithAnimation(new Runnable() { // from class: com.google.android.play.search.PlaySearchToolbar.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PlaySearchToolbar.this.onExitSearchMode();
                            PlaySearchToolbar.this.collapseActionView();
                            PlaySearchToolbar.this.updateHeightAndPadding();
                        }
                    });
                }
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onModeChanged(searchMode);
                }
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public void onQueryChanged(String query, boolean canUpdateSuggestions) {
                if (PlaySearchToolbar.this.mSearchView != null) {
                    PlaySearchToolbar.this.mSearchView.setQuery(query);
                }
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onQueryChanged(query, canUpdateSuggestions);
                }
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public void onSuggestionClicked(PlaySearchSuggestionModel model) {
                if (!PlaySearchToolbar.this.shouldKeepSearchActive()) {
                    PlaySearchToolbar.this.mActionView.switchToSteadyStateMode();
                } else {
                    PlaySearchToolbar.this.setMode(true, 2);
                }
                PlaySearchToolbar.this.mActionView.switchToSteadyStateMode();
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onSuggestionClicked(model);
                }
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public boolean onSuggestionLongClicked(PlaySearchSuggestionModel model) {
                if (PlaySearchToolbar.this.mListener != null) {
                    return PlaySearchToolbar.this.mListener.onSuggestionLongClicked(model);
                }
                return false;
            }

            @Override // com.google.android.play.search.PlaySearchListener
            public void onSearch(String query) {
                if (!PlaySearchToolbar.this.shouldKeepSearchActive()) {
                    PlaySearchToolbar.this.mActionView.switchToSteadyStateMode();
                } else {
                    PlaySearchToolbar.this.setMode(true, 2);
                }
                if (PlaySearchToolbar.this.mListener != null) {
                    PlaySearchToolbar.this.mListener.onSearch(query);
                }
            }
        });
    }

    public void setIdleModeDrawerIconState(int idleState) {
        this.mSearchView.setIdleModeDrawerIconState(idleState);
    }

    protected boolean shouldKeepSearchActive() {
        return false;
    }

    public void setMode(boolean searchBoxOnly, int searchBoxSteadyStateMode) {
        if (searchBoxOnly == this.mIsInSearchBoxOnlyMode && searchBoxSteadyStateMode == this.mSearchView.getSteadyStateMode()) {
            return;
        }
        if (searchBoxOnly) {
            if (!supportsSearchBoxMode()) {
                throw new UnsupportedOperationException("search-box-only mode is not supported.");
            }
            if (hasExpandedActionView()) {
                collapseActionView();
            }
            this.mSearchView.setSteadyStateMode(searchBoxSteadyStateMode);
            this.mSearchView.switchToSteadyStateMode();
            if (this.mSearchView.getParent() == null) {
                addView(this.mSearchView, this.mSearchViewLayoutParams);
            }
        } else if (this.mSearchView.getParent() == this) {
            this.mSearchView.switchToSteadyStateMode();
            removeView(this.mSearchView);
        }
        if (this.mIsInSearchBoxOnlyMode != searchBoxOnly) {
            this.mIsInSearchBoxOnlyMode = searchBoxOnly;
            super.setBackgroundDrawable(searchBoxOnly ? null : this.mBackground);
        }
        updateHeightAndPadding();
    }

    public void setPlaySearchListener(PlaySearchListener listener) {
        this.mListener = listener;
    }

    public void setPlaySearchToolbarActionListener(PlaySearchToolbarActionListener listener) {
        this.mActionListener = listener;
    }

    public void setQuery(String query) {
        this.mSearchView.setQuery(query);
    }

    public String getQuery() {
        PlaySearch activeSearchView = getActiveSearchView();
        if (activeSearchView != null) {
            return activeSearchView.getQuery();
        }
        return null;
    }

    protected PlaySearch getActiveSearchView() {
        return hasExpandedActionView() ? this.mActionView : this.mSearchView;
    }

    public void setSuggestions(List<? extends PlaySearchSuggestionModel> suggestionModels) {
        if (!supportsSearchBoxMode()) {
            throw new UnsupportedOperationException("Suggestions cannot be set if search-box mode is not supported.");
        }
        getActiveSearchView().setSuggestions(suggestionModels);
    }

    public void addActionItem(View itemView) {
        this.mSearchView.addActionItem(itemView);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        this.mBackground = background;
        if (this.mIsInSearchBoxOnlyMode) {
            background = null;
        }
        super.setBackgroundDrawable(background);
    }

    @Override // android.support.v7.widget.Toolbar
    public void setNavigationOnClickListener(final View.OnClickListener listener) {
        PlaySearch playSearch;
        super.setNavigationOnClickListener(listener);
        if (supportsSearchBoxMode() && (playSearch = this.mSearchView) != null) {
            playSearch.setOnNavButtonClickListener(new View.OnClickListener() { // from class: com.google.android.play.search.PlaySearchToolbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    View.OnClickListener onClickListener;
                    if (PlaySearchToolbar.this.mSearchView != null && PlaySearchToolbar.this.mSearchView.isInSteadyStateMode() && (onClickListener = listener) != null) {
                        onClickListener.onClick(v);
                    }
                }
            });
        }
    }

    public void configureSearchMenuItem(Menu menu, int searchMenuItemId) {
        MenuItem findItem = menu.findItem(searchMenuItemId);
        View actionView = MenuItemCompat.getActionView(findItem);
        if (this.mLegacySearchActionView == null && actionView != null && !(actionView instanceof PlaySearch)) {
            this.mLegacySearchActionView = actionView;
        }
        MenuItem menuItem = this.mSearchItem;
        if (menuItem != null) {
            MenuItemCompat.setActionProvider(menuItem, null);
            MenuItemCompat.setOnActionExpandListener(this.mSearchItem, null);
        }
        if (findItem != null) {
            MenuItemCompat.setActionProvider(findItem, getActionProvider());
            MenuItemCompat.setOnActionExpandListener(findItem, this);
            if (this.mExpandedMenuItemId == searchMenuItemId && !hasExpandedActionView()) {
                MenuItemCompat.expandActionView(findItem);
            }
        }
        this.mSearchItem = findItem;
    }

    public boolean isSearchBoxPresent() {
        return this.mIsInSearchBoxOnlyMode || (supportsSearchBoxMode() && hasExpandedActionView());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isInSearchBoxOnlyMode() {
        return this.mIsInSearchBoxOnlyMode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PlaySearch getSearchView() {
        return this.mSearchView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PlaySearch getActionView() {
        return this.mActionView;
    }

    protected void onEnterSearchMode() {
        PlaySearchToolbarActionListener playSearchToolbarActionListener = this.mActionListener;
        if (playSearchToolbarActionListener != null) {
            playSearchToolbarActionListener.onEnterSearchMode();
        }
    }

    protected void onExitSearchMode() {
        PlaySearchToolbarActionListener playSearchToolbarActionListener = this.mActionListener;
        if (playSearchToolbarActionListener != null) {
            playSearchToolbarActionListener.onExitSearchMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("play_search_toolbar.parent_instance_state", super.onSaveInstanceState());
        bundle.putInt("play_search_toolbar.expanded_menu_item_id", this.mExpandedMenuItemId);
        bundle.putParcelable("play_search_toolbar.search_view_state", this.mSearchView.onSaveInstanceState());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            this.mExpandedMenuItemId = bundle.getInt("play_search_toolbar.expanded_menu_item_id");
            this.mSearchView.onRestoreInstanceState(bundle.getParcelable("play_search_toolbar.search_view_state"));
            super.onRestoreInstanceState(bundle.getParcelable("play_search_toolbar.parent_instance_state"));
            return;
        }
        super.onRestoreInstanceState(state);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.Toolbar, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ensureChildrenVisibilityForCurrentMode();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    protected boolean supportsSearchBoxMode() {
        return true;
    }

    private ActionProvider getActionProvider() {
        if (this.mActionProvider == null) {
            this.mActionProvider = new ActionProvider(getContext()) { // from class: com.google.android.play.search.PlaySearchToolbar.4
                @Override // android.support.v4.view.ActionProvider
                public View onCreateActionView() {
                    return PlaySearchToolbar.this.supportsSearchBoxMode() ? PlaySearchToolbar.this.mActionView : PlaySearchToolbar.this.mLegacySearchActionView;
                }
            };
        }
        return this.mActionProvider;
    }

    private void ensureChildrenVisibilityForCurrentMode() {
        if (isSearchBoxPresent()) {
            if (hasExpandedActionView()) {
                setActionViewLayoutParams();
            }
            hideChildren();
        } else {
            restoreChildrenVisibility();
        }
        this.mSearchView.setVisibility(this.mIsInSearchBoxOnlyMode ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHeightAndPadding() {
        updateHeightAndPadding(isSearchBoxPresent());
    }

    private void updateHeightAndPadding(boolean searchBoxPresent) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int toolbarHeight = searchBoxPresent ? -2 : getToolbarHeight(getContext());
            int toolbarHeight2 = searchBoxPresent ? 0 : getToolbarHeight(getContext());
            if (layoutParams.height != toolbarHeight || ViewCompat.getMinimumHeight(this) != toolbarHeight2) {
                layoutParams.height = toolbarHeight;
                setMinimumHeight(toolbarHeight2);
            }
            if (searchBoxPresent) {
                int paddingStart = ViewCompat.getPaddingStart(this);
                int paddingEnd = ViewCompat.getPaddingEnd(this);
                if (paddingStart != 0) {
                    this.mOriginalPaddingStart = paddingStart;
                }
                if (paddingEnd != 0) {
                    this.mOriginalPaddingEnd = paddingEnd;
                }
                if (getPaddingTop() != 0) {
                    this.mOriginalPaddingTop = getPaddingTop();
                }
                if (getPaddingBottom() != 0) {
                    this.mOriginalPaddingBottom = getPaddingBottom();
                }
                setPadding(0, 0, 0, 0);
                return;
            }
            ViewCompat.setPaddingRelative(this, this.mOriginalPaddingStart, this.mOriginalPaddingTop, this.mOriginalPaddingEnd, this.mOriginalPaddingBottom);
        }
    }

    private void restoreChildrenVisibility() {
        if (this.mPreviousVisibility.size() == 0) {
            return;
        }
        for (Map.Entry<View, Integer> entry : this.mPreviousVisibility.entrySet()) {
            if (entry.getKey() != null) {
                entry.getKey().setVisibility(entry.getValue().intValue());
            }
        }
        this.mPreviousVisibility.clear();
    }

    private void hideChildren() {
        PlaySearch activeSearchView = getActiveSearchView();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt != activeSearchView && childAt.getVisibility() != 8) {
                this.mPreviousVisibility.put(childAt, Integer.valueOf(childAt.getVisibility()));
                childAt.setVisibility(8);
            }
        }
    }

    private void setActionViewLayoutParams() {
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.mActionView.getLayoutParams();
        if (layoutParams.width != -1) {
            layoutParams.width = -1;
            this.mActionView.setLayoutParams(layoutParams);
        }
    }

    @Override // android.support.v4.view.MenuItemCompat.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem item) {
        View findViewById;
        if (supportsSearchBoxMode() && Build.VERSION.SDK_INT >= 21 && (findViewById = findViewById(item.getItemId())) != null) {
            Rect rect = new Rect();
            findViewById.getGlobalVisibleRect(rect);
            this.mActionView.setRevealCenter(new Point(rect.centerX(), rect.centerY()));
        }
        this.mExpandedMenuItemId = item.getItemId();
        updateHeightAndPadding(supportsSearchBoxMode());
        onEnterSearchMode();
        return true;
    }

    @Override // android.support.v4.view.MenuItemCompat.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem item) {
        if (!supportsSearchBoxMode()) {
            onExitSearchMode();
        }
        this.mExpandedMenuItemId = -1;
        return true;
    }

    /* loaded from: classes2.dex */
    public static abstract class Configurator {
        protected final Context mContext;
        private PlaySearchAdapter mPlaySearchActionViewAdapter;
        private PlaySearchAdapter mPlaySearchAdapter;

        public abstract BitmapLoader getBitmapLoader();

        public Configurator(Context context) {
            this.mContext = context;
        }

        public int getPlaySearchLayoutId() {
            return R.layout.play_search;
        }

        public boolean getUseHintOnIdleActionView() {
            return false;
        }

        public boolean getUseHintOnIdleSearchView() {
            return false;
        }

        public int getSearchBoxHorizontalMargin() {
            return this.mContext.getResources().getDimensionPixelSize(R.dimen.play_collection_edge_padding_minus_card_half_spacing);
        }

        public PlaySearch createActionSearchView(ViewGroup root) {
            return (PlaySearch) LayoutInflater.from(this.mContext).inflate(R.layout.play_search, root, false);
        }

        public PlaySearchAdapter getAdapter() {
            if (this.mPlaySearchAdapter == null) {
                this.mPlaySearchAdapter = createAdapter();
            }
            return this.mPlaySearchAdapter;
        }

        public PlaySearchAdapter getActionViewAdapter() {
            if (this.mPlaySearchActionViewAdapter == null) {
                this.mPlaySearchActionViewAdapter = createAdapter();
            }
            return this.mPlaySearchActionViewAdapter;
        }

        protected PlaySearchAdapter createAdapter() {
            return new PlaySearchSuggestionAdapter();
        }
    }
}
