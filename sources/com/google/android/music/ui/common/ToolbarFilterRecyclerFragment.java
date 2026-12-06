package com.google.android.music.ui.common;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v7.app.ActionBar;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.utils.AccessibilityUtils;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class ToolbarFilterRecyclerFragment<T extends Parcelable> extends FilterRecyclerFragment<T> implements ActionBar.OnNavigationListener, WindowInsetsListeningFragment {
    private AccessibilityManager mAccessibilityManager;
    private ActionBar mActionBar;
    private ArrayAdapter<T> mActionBarAdapter;

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mAccessibilityManager = (AccessibilityManager) getActivity().getSystemService("accessibility");
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected void setupFilterView(List<T> filters, int currentPosition) {
        BaseActivity baseActivity = getBaseActivity();
        if (baseActivity == null) {
            return;
        }
        ActionBar supportActionBar = baseActivity.getSupportActionBar();
        this.mActionBar = supportActionBar;
        supportActionBar.setDisplayShowTitleEnabled(false);
        this.mActionBar.setNavigationMode(1);
        this.mActionBarAdapter = new ToolbarFilterAdapter(this, this.mActionBar.getThemedContext(), filters);
        this.mActionBar.setSelectedNavigationItem(currentPosition);
        this.mActionBar.setListNavigationCallbacks(this.mActionBarAdapter, this);
    }

    @Override // android.support.v7.app.ActionBar.OnNavigationListener
    public final boolean onNavigationItemSelected(int position, long id) {
        if (position == getCurrentPosition()) {
            return true;
        }
        setCurrentFilter(position);
        if (!TextUtils.isEmpty(getSelectedFilterTitle())) {
            AccessibilityUtils.announceTextForAccessibility(this.mAccessibilityManager, getView(), getActivity().getString(R.string.accessibility_event_dropdown_item_selected, new Object[]{getSelectedFilterTitle()}), this.mActionBar.getClass().getName(), getActivity().getPackageName());
        }
        return true;
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment, com.google.android.music.ui.common.MediaListRecyclerFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ImmersiveModeUtils.setupTransparentGradientDelegate(this);
    }

    @Override // com.google.android.music.ui.common.WindowInsetsListeningFragment
    public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
        if (getMusicPhll() != null) {
            return getMusicPhll().dispatchApplyWindowInsets(insets);
        }
        return null;
    }

    /* loaded from: classes2.dex */
    private class ToolbarFilterAdapter<T> extends ArrayAdapter<T> {
        private Context mContext;
        private List<T> mFilters;
        private LayoutInflater mInflater;

        public ToolbarFilterAdapter(final ToolbarFilterRecyclerFragment this$0, Context context, List<T> filters) {
            super(context, R.layout.toolbar_filter_item, R.id.filter, filters);
            this.mContext = context;
            this.mFilters = filters;
        }

        private LayoutInflater getInflater() {
            if (this.mInflater == null) {
                this.mInflater = LayoutInflater.from(this.mContext);
            }
            return this.mInflater;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = getInflater().inflate(R.layout.toolbar_filter_title, (ViewGroup) null);
            }
            ((TextView) convertView.findViewById(R.id.filter)).setText(this.mFilters.get(position).toString());
            return super.getView(position, convertView, parent);
        }
    }
}
