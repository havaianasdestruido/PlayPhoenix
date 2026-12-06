package com.google.android.music.ui;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.music.R;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.cardlib.layout.LegacyPopupMenu;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public abstract class BaseListFragment extends Fragment implements MusicFragment {
    private EmptyScreen mEmptyScreen;
    private ListAdapter mListAdapter;
    private ViewGroup mListContainer;
    private ListView mListView;
    private boolean mShouldShowEmptyScreen = false;
    private boolean mIsCardHeaderShowing = false;

    @Override // com.google.android.music.ui.MusicFragment
    public final Fragment getFragment() {
        return this;
    }

    @Override // com.google.android.music.ui.MusicFragment
    public MediaList getFragmentMediaList() {
        return null;
    }

    @Override // com.google.android.music.ui.MusicFragment
    public String getArtistMetajamId() {
        return null;
    }

    @Override // com.google.android.music.ui.MusicFragment
    public String getAlbumMetajamId() {
        return null;
    }

    @Override // com.google.android.music.ui.MusicFragment
    public long getArtistId() {
        return -1L;
    }

    @Override // com.google.android.music.ui.MusicFragment
    public long getAlbumId() {
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseActivity getBaseActivity() {
        return (BaseActivity) getActivity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MusicPreferences getPreferences() {
        return getBaseActivity().getPreferences();
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View inflate = inflater.inflate(R.layout.base_list_content, container, false);
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        return inflate;
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        initEmptyScreen();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EmptyScreen getEmptyScreen() {
        return this.mEmptyScreen;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setEmptyScreenVisible(boolean visible) {
        this.mShouldShowEmptyScreen = visible;
        refreshEmptyScreen();
    }

    private void refreshEmptyScreen() {
        EmptyScreen emptyScreen = this.mEmptyScreen;
        if (emptyScreen != null) {
            emptyScreen.root().setVisibility((!this.mShouldShowEmptyScreen || this.mIsCardHeaderShowing) ? 8 : 0);
            this.mEmptyScreen.showSpinner(!this.mShouldShowEmptyScreen);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ListView listView = (ListView) getView().findViewById(R.id.fragment_list);
        this.mListView = listView;
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.music.ui.BaseListFragment.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view2, int position, long id) {
                BaseListFragment baseListFragment = BaseListFragment.this;
                baseListFragment.onListItemClick(baseListFragment.mListView, view2, position, id);
            }
        });
        getListView().setItemsCanFocus(true);
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        LegacyPopupMenu.dismiss();
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
        this.mEmptyScreen = null;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    @Override // android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        DebugUtils.maybeLogMethodName(DebugUtils.MusicTag.CALLS, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initEmptyScreen() {
        if (this.mEmptyScreen == null) {
            this.mListContainer = (ViewGroup) getListView().getParent();
            EmptyScreen createDefaultEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) View.inflate(getActivity(), R.layout.empty_screen, null));
            this.mEmptyScreen = createDefaultEmptyScreen;
            this.mListContainer.addView(createDefaultEmptyScreen.root());
            setEmptyScreenVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ListView getListView() {
        return this.mListView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setListAdapter(ListAdapter adapter) {
        this.mListAdapter = adapter;
        getListView().setAdapter(adapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ListAdapter getListAdapter() {
        return this.mListAdapter;
    }

    protected void onListItemClick(ListView l, View v, int position, long id) {
    }
}
