package com.google.android.music.ui.common;

import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.music.R;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.NonUriMediaListCursorLoader;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.common.ViewTypes;
import com.google.android.music.ui.common.viewholders.MusicPhllSpacerViewHolder;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.animation.ShuffleAddItemAnimator;
import com.google.android.play.utils.collections.Sets;
import com.google.common.base.Preconditions;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class MediaListRecyclerFragment extends BaseFragment implements LoaderManager.LoaderCallbacks<Cursor>, SegmentedRecyclerAdapter.PhllBindDelegate {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private SegmentedRecyclerAdapter mAdapter;
    private EmptyScreen mEmptyScreen;
    private ViewGroup mEmptyScreenParent;
    private final Set<Integer> mLoadingSegments = Sets.newHashSet();
    private RecyclerView mRecyclerView;
    private boolean mSegmentsAdded;

    protected abstract MediaList getAdapterMediaList(int id);

    protected abstract String[] getAdapterProjection(int id);

    protected abstract SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int[] getSegmentIds();

    protected abstract boolean hasPhll();

    protected abstract boolean isAdapterAsync(int id);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isInsidePhllPager() {
        return false;
    }

    protected MusicPlayHeaderListLayout.BaseConfigurator getPhllConfigurator() {
        return new GenericRecyclerPhllConfigurator(getBaseActivity());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void configureRecyclerView() {
        final RecyclerView recyclerView = getRecyclerView();
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.music.ui.common.MediaListRecyclerFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                recyclerView.post(new Runnable() { // from class: com.google.android.music.ui.common.MediaListRecyclerFragment.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MediaListRecyclerFragment.this.getSegmentedAdapter().stopDeferringNotifyEvents();
                    }
                });
            }
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), getScreenColumns(), 1, false);
        recyclerView.setLayoutManager(gridLayoutManager);
        ShuffleAddItemAnimator shuffleAddItemAnimator = new ShuffleAddItemAnimator();
        shuffleAddItemAnimator.setSupportsChangeAnimations(true);
        recyclerView.setItemAnimator(shuffleAddItemAnimator);
        gridLayoutManager.setSpanSizeLookup(new ViewTypes.GridSpanLookup(getSegmentedAdapter(), getScreenColumns()));
    }

    protected void doAsyncQuery(int id) {
        throw new UnsupportedOperationException("Default doAsyncQuery cannot be called");
    }

    protected Loader<Cursor> createLoaderForNonMediaListAdapter(int id, String[] projection) {
        throw new UnsupportedOperationException("createLoaderForNonMediaListAdapter needs to be overridden by subclasses in order to be called");
    }

    protected void onInit() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void configureFakeAdapterSegment(int id) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EmptyScreen createEmptyScreen(ViewGroup parent) {
        return EmptyScreen.createDefaultEmptyScreen(parent);
    }

    protected void onLoadingFinished() {
    }

    protected void init() {
        onInit();
        createSegmentedAdapter();
        addSegments();
        startLoading(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void createSegmentedAdapter() {
        SegmentedRecyclerAdapter.PhllBindDelegate phllBindDelegate;
        if (isInsidePhllPager()) {
            phllBindDelegate = new SegmentedRecyclerAdapter.PhllPagerBindDelegate(getActivity());
        } else {
            phllBindDelegate = this;
        }
        SegmentedRecyclerAdapter segmentedRecyclerAdapter = new SegmentedRecyclerAdapter();
        this.mAdapter = segmentedRecyclerAdapter;
        segmentedRecyclerAdapter.setFragment(this);
        this.mAdapter.deferNotifyEvents();
        this.mAdapter.setPhllBindDelegate(phllBindDelegate);
        configureRecyclerView();
        this.mRecyclerView.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addSegments() {
        if (this.mSegmentsAdded && LOGV) {
            Log.i("MusicRecyclerFragment", "addSegments has been called more than once. The additional call is being ignored");
            return;
        }
        this.mSegmentsAdded = true;
        int[] segmentIds = getSegmentIds();
        if (segmentIds.length == 0) {
            this.mEmptyScreen.showSpinner(false);
        }
        for (int i : segmentIds) {
            this.mAdapter.addSegment(getAdapterSegment(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startLoading(boolean restore) {
        int[] segmentIds;
        LoaderManager loaderManager = getLoaderManager();
        for (int i : getSegmentIds()) {
            if (getAdapterSegment(i) instanceof MediaListRecyclerAdapter) {
                if (!isAdapterAsync(i)) {
                    Loader loader = loaderManager.getLoader(i);
                    if (loader != null && !restore) {
                        loader.cancelLoad();
                        loaderManager.restartLoader(i, null, this);
                    } else {
                        loaderManager.initLoader(i, null, this);
                    }
                    this.mLoadingSegments.add(Integer.valueOf(i));
                } else {
                    doAsyncQuery(i);
                }
            } else {
                configureFakeAdapterSegment(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void reset() {
        this.mRecyclerView.setAdapter(null);
        this.mRecyclerView.setLayoutManager(null);
        this.mSegmentsAdded = false;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        reset();
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.empty_screen);
        this.mEmptyScreenParent = viewGroup;
        if (viewGroup != null) {
            this.mEmptyScreen = createEmptyScreen(viewGroup);
        }
        init();
        getSegmentedAdapter().setScreenViews(this.mEmptyScreen.root(), this.mRecyclerView);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View inflate;
        if (hasPhll()) {
            inflate = initializePlayHeaderListLayout(inflater, container, getPhllConfigurator());
        } else {
            inflate = inflater.inflate(R.layout.recycler_fragment_root, container, false);
        }
        this.mRecyclerView = (RecyclerView) inflate.findViewById(R.id.fragment_list);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SegmentedRecyclerAdapter getSegmentedAdapter() {
        return this.mAdapter;
    }

    public final RecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getScreenColumns() {
        return ViewUtils.getScreenColumnCount(getResources());
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int id, Bundle bundle) {
        MediaList adapterMediaList = getAdapterMediaList(id);
        String[] adapterProjection = getAdapterProjection(id);
        Preconditions.checkState(!isAdapterAsync(id), "Attempt to use loader with async cursor");
        if (adapterMediaList != null) {
            if (adapterMediaList.getContentUri(getActivity()) == null) {
                return new NonUriMediaListCursorLoader(getActivity(), adapterMediaList, adapterProjection);
            }
            return new MediaListCursorLoader(getActivity(), adapterMediaList, adapterProjection);
        }
        return createLoaderForNonMediaListAdapter(id, adapterProjection);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        int[] segmentIds;
        for (int i : getSegmentIds()) {
            if (isAdapterAsync(i) && (getAdapterSegment(i) instanceof MediaListRecyclerAdapter)) {
                ((MediaListRecyclerAdapter) getAdapterSegment(i)).setAsyncCursor(null);
            }
        }
        super.onDestroy();
    }

    public boolean isLoadingFinished() {
        return this.mLoadingSegments.isEmpty();
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> cursorLoader, Cursor cursor) {
        int id = cursorLoader.getId();
        Preconditions.checkState(!isAdapterAsync(id), "Attempt to use loader with async cursor");
        SegmentedRecyclerAdapter.AdapterSegment adapterSegment = getAdapterSegment(id);
        StringBuilder sb = new StringBuilder(30);
        sb.append("Unknown segment ID ");
        sb.append(id);
        Preconditions.checkNotNull(adapterSegment, sb.toString());
        Preconditions.checkState(adapterSegment instanceof MediaListRecyclerAdapter, "Loader configured with something other than a MediaListRecyclerAdapter");
        MediaListRecyclerAdapter mediaListRecyclerAdapter = (MediaListRecyclerAdapter) adapterSegment;
        RecyclerView.ItemAnimator itemAnimator = this.mRecyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.endAnimations();
        }
        if (!MusicUtils.isContextValid(getActivity())) {
            cursor = null;
        }
        mediaListRecyclerAdapter.swapCursor(cursor);
        this.mLoadingSegments.remove(Integer.valueOf(id));
        if (this.mAdapter.shouldShowEmptyScreen() && this.mLoadingSegments.isEmpty()) {
            this.mEmptyScreen.showSpinner(false);
        } else {
            this.mEmptyScreen.showSpinner(true);
        }
        if (isLoadingFinished()) {
            onLoadingFinished();
        }
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> cursorLoader) {
        int id = cursorLoader.getId();
        Preconditions.checkState(!isAdapterAsync(id), "Attempt to use loader with async cursor");
        SegmentedRecyclerAdapter.AdapterSegment adapterSegment = getAdapterSegment(id);
        StringBuilder sb = new StringBuilder(30);
        sb.append("Unknown segment ID ");
        sb.append(id);
        Preconditions.checkNotNull(adapterSegment, sb.toString());
        Preconditions.checkState(adapterSegment instanceof MediaListRecyclerAdapter, "Loader configured with something other than a MediaListRecyclerAdapter");
        ((MediaListRecyclerAdapter) adapterSegment).swapCursor(null);
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.PhllBindDelegate
    public final void bindPhllSpacer(MusicPhllSpacerViewHolder holder) {
        holder.setMinimumHeight(getPhllHeaderHeight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EmptyScreen getEmptyScreen() {
        return this.mEmptyScreen;
    }
}
