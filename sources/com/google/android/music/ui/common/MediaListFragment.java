package com.google.android.music.ui.common;

import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ListView;
import com.google.android.music.Factory;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.ui.BaseListFragment;
import com.google.android.music.ui.NonUriMediaListCursorLoader;

/* loaded from: classes2.dex */
public abstract class MediaListFragment extends BaseListFragment implements LoaderManager.LoaderCallbacks<Cursor> {
    private MediaListCursorAdapter mAdapter;
    private boolean mAsync;
    private MediaList mMediaList;
    NetworkPolicyMonitor mNetworkPolicyMonitor;
    private String[] mProjection;
    private boolean mActivityCreated = false;
    private boolean mIsDataSetObserverRegistered = false;
    private DataSetObserver mDataSetObserver = new DataSetObserver() { // from class: com.google.android.music.ui.common.MediaListFragment.1
        @Override // android.database.DataSetObserver
        public void onChanged() {
            MediaListFragment.this.initEmptyScreen();
            MediaListFragment mediaListFragment = MediaListFragment.this;
            mediaListFragment.updateEmptyScreenVisibility(mediaListFragment.mAdapter.getCount() == 0);
        }
    };

    protected abstract MediaListCursorAdapter newAsyncCursorAdapter(Cursor c);

    protected abstract MediaListCursorAdapter newLoaderCursorAdapter();

    @Override // com.google.android.music.ui.BaseListFragment, com.google.android.music.ui.MusicFragment
    public MediaList getFragmentMediaList() {
        return this.mMediaList;
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
        if (!isInitialized() && !initFromArgs()) {
            Log.w("MediaListFragment", "Failed to init from args, expecting init() to be called by subclass.");
        }
    }

    protected void injectDependencies() {
        if (this.mNetworkPolicyMonitor == null) {
            this.mNetworkPolicyMonitor = Factory.getNetworkPolicyMonitor(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void init(MediaList mediaList, String[] projection, boolean async) {
        if (this.mMediaList != null) {
            throw new IllegalStateException("Already initialized");
        }
        if (mediaList == null) {
            Log.wtf("MediaListFragment", "Tried to initialize with null MediaList.");
        }
        this.mMediaList = mediaList;
        this.mProjection = projection;
        this.mAsync = async;
        if (this.mActivityCreated) {
            initializeListView();
        }
    }

    public void saveMediaListAsArguments() {
        if (this.mMediaList == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("list", this.mMediaList.freeze());
        arguments.putStringArray("proj", this.mProjection);
        arguments.putBoolean("async", this.mAsync);
        setArguments(arguments);
    }

    private boolean initFromArgs() {
        MediaList thaw;
        String[] stringArray;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        String string = arguments.getString("list");
        if (TextUtils.isEmpty(string) || (thaw = MediaList.thaw(string)) == null || (stringArray = arguments.getStringArray("proj")) == null || stringArray.length == 0) {
            return false;
        }
        this.mMediaList = thaw;
        this.mProjection = stringArray;
        this.mAsync = arguments.getBoolean("async");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isInitialized() {
        return this.mMediaList != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaList getMediaList() {
        return this.mMediaList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NetworkPolicyMonitor getNetworkPolicyMonitor() {
        return this.mNetworkPolicyMonitor;
    }

    private void initializeListView() {
        FragmentActivity activity = (FragmentActivity) getActivity();
        if (this.mAsync) {
            MediaListCursorAdapter newAsyncCursorAdapter = newAsyncCursorAdapter(this.mMediaList.getCursor(activity, this.mProjection));
            this.mAdapter = newAsyncCursorAdapter;
            setListAdapter(newAsyncCursorAdapter);
        } else {
            MediaListCursorAdapter newLoaderCursorAdapter = newLoaderCursorAdapter();
            this.mAdapter = newLoaderCursorAdapter;
            setListAdapter(newLoaderCursorAdapter);
            getLoaderManager().initLoader(0, null, this);
        }
        MediaListCursorAdapter mediaListCursorAdapter = this.mAdapter;
        if (mediaListCursorAdapter != null && !this.mIsDataSetObserverRegistered) {
            mediaListCursorAdapter.registerDataSetObserver(this.mDataSetObserver);
            this.mIsDataSetObserverRegistered = true;
        }
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (isInitialized()) {
            initializeListView();
        }
        this.mActivityCreated = true;
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        MediaListCursorAdapter mediaListCursorAdapter;
        if (this.mIsDataSetObserverRegistered) {
            this.mIsDataSetObserverRegistered = false;
            this.mAdapter.unregisterDataSetObserver(this.mDataSetObserver);
        }
        if (this.mAsync && (mediaListCursorAdapter = this.mAdapter) != null) {
            mediaListCursorAdapter.changeCursor(null);
        }
        super.onDestroy();
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int id, Bundle args) {
        if (this.mAsync) {
            throw new IllegalStateException("Attempt to use loader with async cursor");
        }
        if (this.mMediaList.getFullContentUri(getActivity()) == null) {
            return new NonUriMediaListCursorLoader(getActivity(), this.mMediaList, this.mProjection);
        }
        return new MediaListCursorLoader(getActivity(), this.mMediaList, this.mProjection);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor data) {
        if (this.mAsync) {
            throw new IllegalStateException("Attempt to use loader with async cursor");
        }
        this.mAdapter.swapCursor(data);
        updateEmptyScreenVisibility(data == null || data.getCount() == 0);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (this.mAsync) {
            throw new IllegalStateException("Attempt to use loader with async cursor");
        }
        this.mAdapter.swapCursor(null);
    }

    protected boolean getSupportsFastScroll() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEmptyScreenVisibility(boolean visible) {
        setEmptyScreenVisible(visible);
        ListView listView = getListView();
        if (visible) {
            listView.setFastScrollAlwaysVisible(false);
            listView.setFastScrollEnabled(false);
            return;
        }
        listView.setFastScrollAlwaysVisible(getSupportsFastScroll());
        listView.setFastScrollEnabled(getSupportsFastScroll());
    }
}
