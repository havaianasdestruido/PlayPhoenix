package com.google.android.music.ui.wear;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.wearable.Node;
import com.google.android.music.R;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.FragmentTabInfo;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.TabbedFragmentPagerAdapter;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.play.headerlist.PlayHeaderListLayout;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public final class ManageWearDownloadsFragment extends BaseFragment {
    private List<FragmentTabInfo> mTabs;

    public static ManageWearDownloadsFragment create(Collection<Node> nodes) {
        ManageWearDownloadsFragment manageWearDownloadsFragment = new ManageWearDownloadsFragment();
        Bundle bundle = new Bundle();
        String[] strArr = new String[nodes.size()];
        String[] strArr2 = new String[nodes.size()];
        int i = 0;
        for (Node node : nodes) {
            strArr[i] = node.getId();
            strArr2[i] = node.getDisplayName();
            i++;
        }
        bundle.putStringArray("node_names", strArr2);
        bundle.putStringArray("node_ids", strArr);
        manageWearDownloadsFragment.setArguments(bundle);
        return manageWearDownloadsFragment;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getArguments().getStringArray("node_names");
        String[] stringArray2 = getArguments().getStringArray("node_ids");
        Preconditions.checkArgument(stringArray.length == stringArray2.length);
        for (int i = 0; i < stringArray.length; i++) {
            Bundle bundle = new Bundle();
            bundle.putString("node_id", stringArray2[i]);
            arrayList.add(new FragmentTabInfo(stringArray[i], ManageWearDownloadsOneDeviceFragment.class, bundle, false));
        }
        this.mTabs = arrayList;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        final AccessibilityManager accessibilityManager = (AccessibilityManager) getActivity().getSystemService("accessibility");
        FragmentPagerConfigurator fragmentPagerConfigurator = new FragmentPagerConfigurator(getBaseActivity());
        MusicPlayHeaderListLayout initializePlayHeaderListLayout = initializePlayHeaderListLayout(inflater, container, fragmentPagerConfigurator);
        if (!this.mTabs.isEmpty()) {
            final ViewPager viewPager = (ViewPager) initializePlayHeaderListLayout.findViewById(fragmentPagerConfigurator.getViewPagerId());
            viewPager.setPadding(0, fragmentPagerConfigurator.getHeaderHeight() - fragmentPagerConfigurator.getHeaderBottomMargin(), 0, 0);
            initializePlayHeaderListLayout.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.google.android.music.ui.wear.ManageWearDownloadsFragment.1
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    CharSequence pageTitle = viewPager.getAdapter().getPageTitle(i);
                    if (!TextUtils.isEmpty(pageTitle)) {
                        AccessibilityUtils.announceTextForAccessibility(accessibilityManager, viewPager, ManageWearDownloadsFragment.this.getActivity().getString(R.string.accessibility_event_tab_selected, new Object[]{pageTitle}), viewPager.getClass().getName(), ManageWearDownloadsFragment.this.getActivity().getPackageName());
                    }
                }
            });
        }
        return initializePlayHeaderListLayout;
    }

    /* loaded from: classes2.dex */
    private final class FragmentPagerConfigurator extends MusicPlayHeaderListLayout.BaseConfigurator {
        private FragmentPagerConfigurator(BaseActivity activity) {
            super(activity);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean hasViewPager() {
            return true;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getTabMode() {
            return ManageWearDownloadsFragment.this.mTabs.size() > 1 ? 0 : 2;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getHeaderMode() {
            if (ManageWearDownloadsFragment.this.mTabs.size() > 1) {
                return 3;
            }
            return 2;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getHeaderShadowMode() {
            return 0;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getViewPagerId() {
            return R.id.pf_view_pager;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addContentView(LayoutInflater inflater, ViewGroup view) {
            if (ManageWearDownloadsFragment.this.mTabs.isEmpty()) {
                EmptyScreen createDefaultEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) inflater.inflate(R.layout.empty_screen, view, false));
                createDefaultEmptyScreen.showSpinner(false);
                createDefaultEmptyScreen.setTopPadding(ViewUtils.getActionBarHeight(ManageWearDownloadsFragment.this.getContext()));
                createDefaultEmptyScreen.configureImageView(R.drawable.ic_grey_wear_48px);
                createDefaultEmptyScreen.configureTextView(R.string.empty_wear_screen_no_devices_text);
                createDefaultEmptyScreen.configureSubTextView(R.string.empty_wear_screen_no_devices_sub_text);
                view.addView(createDefaultEmptyScreen.root());
                return;
            }
            inflater.inflate(R.layout.pager_fragment, view);
            ViewPager viewPager = (ViewPager) view.findViewById(R.id.pf_view_pager);
            viewPager.setAdapter(new TabbedFragmentPagerAdapter(this.mContext, ManageWearDownloadsFragment.this.getChildFragmentManager(), ManageWearDownloadsFragment.this.mTabs));
            viewPager.setCurrentItem(0);
            viewPager.setOffscreenPageLimit(3);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getTabAccessibilityMode() {
            return 3;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        public int getHeaderHeight() {
            return PlayHeaderListLayout.getMinimumHeaderHeight(ManageWearDownloadsFragment.this.getActivity(), getTabMode(), getHeaderBottomMargin());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        public int getHeaderBottomMargin() {
            return ViewUtils.getTabbedPhllBottomMargin(ManageWearDownloadsFragment.this.getActivity());
        }
    }
}
