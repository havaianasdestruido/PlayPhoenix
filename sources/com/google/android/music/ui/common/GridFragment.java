package com.google.android.music.ui.common;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.music.NautilusStatus;
import com.google.android.music.R;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class GridFragment extends BaseFragment {
    private ListAdapter mAdapter;
    private EmptyScreen mEmptyScreen;
    private ListView mGrid;
    private FrameLayout mGridContainer;
    private boolean mGridShown;
    private View mProgressContainer;
    private final Handler mHandler = new Handler();
    private final Runnable mRequestFocus = new Runnable() { // from class: com.google.android.music.ui.common.GridFragment.1
        @Override // java.lang.Runnable
        public void run() {
            GridFragment.this.mGrid.focusableViewAvailable(GridFragment.this.mGrid);
        }
    };
    private boolean mShouldShowEmptyScreen = false;
    private boolean mIsCardHeaderShowing = false;
    private final UIStateManager.UIStateChangeListener mUIStateChangeListener = new UIStateManager.UIStateChangeListener() { // from class: com.google.android.music.ui.common.GridFragment.2
        @Override // com.google.android.music.ui.UIStateManager.UIStateChangeListener
        public void onAccountStatusUpdate(Account account, NautilusStatus newStatus) {
            GridFragment.this.onNewNautilusStatus(newStatus);
        }
    };

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View inflate = inflater.inflate(R.layout.grid_content, container, false);
        UIStateManager.getInstance().registerUIStateChangeListener(this.mUIStateChangeListener);
        return inflate;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ensureGrid();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initEmptyScreen();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        UIStateManager.getInstance().unregisterUIStateChangeListener(this.mUIStateChangeListener);
        this.mHandler.removeCallbacks(this.mRequestFocus);
        this.mGrid = null;
        this.mGridShown = false;
        this.mGridContainer = null;
        this.mProgressContainer = null;
        this.mEmptyScreen = null;
        super.onDestroyView();
    }

    public void setListAdapter(ListAdapter adapter) {
        boolean z = this.mAdapter != null;
        this.mAdapter = adapter;
        ListView listView = this.mGrid;
        if (listView != null) {
            listView.setAdapter(adapter);
            if (!this.mGridShown && !z) {
                setGridShown(true, getView().getWindowToken() != null);
            }
        }
    }

    public ListView getListView() {
        ensureGrid();
        return this.mGrid;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EmptyScreen getEmptyScreen() {
        return this.mEmptyScreen;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setEmptyScreenVisible(boolean visible) {
        if (this.mEmptyScreen != null) {
            ensureGrid();
            this.mShouldShowEmptyScreen = visible;
            refreshEmptyScreen();
        }
    }

    private void refreshEmptyScreen() {
        EmptyScreen emptyScreen = this.mEmptyScreen;
        if (emptyScreen != null) {
            emptyScreen.root().setVisibility((!this.mShouldShowEmptyScreen || this.mIsCardHeaderShowing) ? 8 : 0);
            this.mEmptyScreen.showSpinner(!this.mShouldShowEmptyScreen);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initEmptyScreen() {
        if (this.mEmptyScreen == null) {
            ensureGrid();
            EmptyScreen createDefaultEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) View.inflate(getActivity(), R.layout.empty_screen, null));
            this.mEmptyScreen = createDefaultEmptyScreen;
            this.mGridContainer.addView(createDefaultEmptyScreen.root());
            setEmptyScreenVisible(false);
        }
    }

    protected void onNewNautilusStatus(NautilusStatus newStatus) {
    }

    private void setGridShown(boolean shown, boolean animate) {
        ensureGrid();
        View view = this.mProgressContainer;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.mGridShown == shown) {
            return;
        }
        this.mGridShown = shown;
        if (shown) {
            if (animate) {
                view.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432577));
                this.mGridContainer.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432576));
            } else {
                view.clearAnimation();
                this.mGridContainer.clearAnimation();
            }
            this.mProgressContainer.setVisibility(8);
            this.mGridContainer.setVisibility(0);
            return;
        }
        if (animate) {
            view.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432576));
            this.mGridContainer.startAnimation(AnimationUtils.loadAnimation(getActivity(), 17432577));
        } else {
            view.clearAnimation();
            this.mGridContainer.clearAnimation();
        }
        this.mProgressContainer.setVisibility(0);
        this.mGridContainer.setVisibility(8);
    }

    public ListAdapter getListAdapter() {
        return this.mAdapter;
    }

    private void ensureGrid() {
        if (this.mGrid != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.mGrid = (ListView) view;
        } else {
            this.mProgressContainer = view.findViewById(R.id.progress_container);
            this.mGridContainer = (FrameLayout) view.findViewById(R.id.grid_content);
            View findViewById = view.findViewById(R.id.fragment_list);
            if (!(findViewById instanceof ListView)) {
                throw new RuntimeException("Content has view with id attribute 'R.id.fragment_list' that is not a ListView class");
            }
            ListView listView = (ListView) findViewById;
            this.mGrid = listView;
            if (listView == null) {
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'R.id.fragment_list'");
            }
        }
        this.mGridShown = true;
        this.mGrid.setItemsCanFocus(true);
        ListAdapter listAdapter = this.mAdapter;
        if (listAdapter != null) {
            this.mAdapter = null;
            setListAdapter(listAdapter);
        } else if (this.mProgressContainer != null) {
            setGridShown(false, false);
        }
        this.mHandler.post(this.mRequestFocus);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getScreenColumns() {
        return ViewUtils.getScreenColumnCount(getResources());
    }
}
