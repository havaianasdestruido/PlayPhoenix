package com.google.android.music.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.google.android.music.R;
import com.google.android.music.medialist.SongList;
import com.google.android.music.ui.common.MediaListCursorAdapter;
import com.google.android.music.ui.common.MediaListFragment;

/* loaded from: classes2.dex */
public abstract class BaseTrackListFragment extends MediaListFragment {
    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.track_list, container, false);
    }

    @Override // com.google.android.music.ui.common.MediaListFragment, com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getTrackListView().setSongList((SongList) getMediaList());
        getTrackListView().setImportantForAccessibility(1);
    }

    @Override // com.google.android.music.ui.common.MediaListFragment
    protected MediaListCursorAdapter newLoaderCursorAdapter() {
        return new AllTracksListAdapter(this, R.layout.material_track_list_item, getMediaList(), getNetworkPolicyMonitor());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListFragment
    public MediaListCursorAdapter newAsyncCursorAdapter(Cursor cursor) {
        return new AllTracksListAdapter(this, R.layout.material_track_list_item, getMediaList(), cursor, getNetworkPolicyMonitor());
    }

    @Override // com.google.android.music.ui.BaseListFragment
    public void onListItemClick(ListView l, View v, int position, long id) {
        if (l instanceof BaseTrackListView) {
            ((BaseTrackListView) l).handleItemClick(l, v, position, id);
        } else {
            Log.w("BaseTrackListFragment", "Unknown listview type");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseTrackListView getTrackListView() {
        return (BaseTrackListView) getListView();
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        ((PlayableObjectListAdapter) getListAdapter()).disablePlaybackIndicator();
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onResume() {
        ((PlayableObjectListAdapter) getListAdapter()).enablePlaybackIndicator();
        super.onResume();
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        getTrackListView().onDestroyView();
        super.onDestroyView();
    }
}
