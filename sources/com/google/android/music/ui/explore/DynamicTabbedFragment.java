package com.google.android.music.ui.explore;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.music.R;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.FragmentTabInfo;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.TabbedFragmentPagerAdapter;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes2.dex */
public class DynamicTabbedFragment extends BaseFragment {
    private AccessibilityManager mAccessibilityManager;
    private EmptyScreen mEmptyScreen;
    private ViewPager mPager;
    private TabbedFragmentPagerAdapter mPagerAdapter;
    private MusicPlayHeaderListLayout mRoot;
    protected int mLastSelectedTab = 0;
    private BroadcastReceiver mDownloadOnlyReceiver = new BroadcastReceiver() { // from class: com.google.android.music.ui.explore.DynamicTabbedFragment.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (DynamicTabbedFragment.this.mPagerAdapter != null && "com.google.android.music.DOWNLOADED_ONLY_CHANGED".equals(intent.getAction())) {
                DynamicTabbedFragment.this.mPagerAdapter.notifyDataSetChanged();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    public void initializeTabs(List<FragmentTabInfo> tabs, int tabToSelect) {
        TabbedFragmentPagerAdapter tabbedFragmentPagerAdapter = new TabbedFragmentPagerAdapter(getActivity(), getChildFragmentManager(), tabs);
        this.mPagerAdapter = tabbedFragmentPagerAdapter;
        this.mPager.setAdapter(tabbedFragmentPagerAdapter);
        this.mPager.setCurrentItem(tabToSelect);
        this.mPager.setOffscreenPageLimit(3);
        this.mRoot.notifyPagerAdapterChanged();
        int i = this.mPagerAdapter.getCount() > 1 ? 0 : 2;
        if (i == 0) {
            this.mRoot.setTabMode(i, ViewUtils.getTabbedPhllSpacerHeight(getActivity()));
        }
        if (tabToSelect == 0) {
            announceTabSelected(tabToSelect);
        }
    }

    public void selectTab(int tabToSelect) {
        this.mPager.setCurrentItem(tabToSelect, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void announceTabSelected(int position) {
        PagerAdapter adapter = this.mPager.getAdapter();
        Preconditions.checkState(adapter != null, "ViewPager adapter must not be null when announceTabSelected is called, but it is");
        boolean z = position >= 0 && position < adapter.getCount();
        int count = adapter.getCount();
        StringBuilder sb = new StringBuilder(138);
        sb.append("requested position must be within range of the adapter, but it's not. requested position was ");
        sb.append(position);
        sb.append(" and adapter length is ");
        sb.append(count);
        Preconditions.checkState(z, sb.toString());
        CharSequence pageTitle = adapter.getPageTitle(position);
        if (!TextUtils.isEmpty(pageTitle)) {
            AccessibilityUtils.announceTextForAccessibility(this.mAccessibilityManager, this.mPager, getActivity().getString(R.string.accessibility_event_tab_selected, new Object[]{pageTitle}), this.mPager.getClass().getName(), getActivity().getPackageName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void toggleEmptyScreenVisibility(boolean visible) {
        this.mEmptyScreen.root().setVisibility(visible ? 0 : 8);
        this.mPager.setVisibility(visible ? 8 : 0);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.mAccessibilityManager = (AccessibilityManager) getActivity().getSystemService("accessibility");
        FragmentPagerConfigurator fragmentPagerConfigurator = new FragmentPagerConfigurator(this);
        MusicPlayHeaderListLayout initializePlayHeaderListLayout = initializePlayHeaderListLayout(inflater, container, fragmentPagerConfigurator);
        this.mRoot = initializePlayHeaderListLayout;
        this.mPager = (ViewPager) initializePlayHeaderListLayout.findViewById(fragmentPagerConfigurator.getViewPagerId());
        this.mEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) this.mRoot.findViewById(R.id.empty_screen));
        this.mRoot.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.google.android.music.ui.explore.DynamicTabbedFragment.2
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                DynamicTabbedFragment.this.mLastSelectedTab = i;
                DynamicTabbedFragment.this.announceTabSelected(i);
            }
        });
        return this.mRoot;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setupFragments();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        getContext().registerReceiver(this.mDownloadOnlyReceiver, new IntentFilter("com.google.android.music.DOWNLOADED_ONLY_CHANGED"));
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        getContext().unregisterReceiver(this.mDownloadOnlyReceiver);
        super.onStop();
    }

    protected void setupFragments() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getCurrentTabIndex() {
        return this.mPager.getCurrentItem();
    }

    /* loaded from: classes2.dex */
    private class FragmentPagerConfigurator extends MusicPlayHeaderListLayout.BaseConfigurator {
        private FragmentPagerConfigurator(DynamicTabbedFragment fragment) {
            super(fragment.getBaseActivity());
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean hasViewPager() {
            return true;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getTabMode() {
            return 2;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getViewPagerId() {
            return R.id.pf_view_pager;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
            if (DynamicTabbedFragment.this.usePhllBackground()) {
                inflater.inflate(R.layout.phll_background_view_fragment_pager, root);
            }
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addContentView(LayoutInflater inflater, ViewGroup root) {
            inflater.inflate(R.layout.pager_fragment, root);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getTabAccessibilityMode() {
            return 3;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        public int getHeaderHeight() {
            if (getTabMode() == 2) {
                return super.getHeaderHeight();
            }
            return ViewUtils.getTabbedPhllSpacerHeight(DynamicTabbedFragment.this.getActivity());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        public int getHeaderBottomMargin() {
            if (getTabMode() == 2) {
                return super.getHeaderBottomMargin();
            }
            return ViewUtils.getTabbedPhllBottomMargin(DynamicTabbedFragment.this.getActivity());
        }
    }

    protected boolean usePhllBackground() {
        return true;
    }
}
