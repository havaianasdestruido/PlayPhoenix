package com.google.android.music.ui.explore;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.content.Loader;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.cloudclient.GenreRefJson;
import com.google.android.music.cloudclient.GetNewReleaseGenresResponseJson;
import com.google.android.music.medialist.ExploreNewReleasesAlbumList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.RecommendedNewReleasesAlbumList;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.GenericRecyclerPhllConfigurator;
import com.google.android.music.ui.common.GenreEntry;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.common.ToolbarFilterRecyclerFragment;
import com.google.android.music.ui.explore.NewReleasesUpsellSegment;
import com.google.android.music.ui.mylibrary.AlbumsRecyclerAdapter;
import com.google.android.music.utils.MusicUtils;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class NewReleasesFragment extends ToolbarFilterRecyclerFragment<GenreEntry> implements GenreEntry.GetGenreEntriesCallback {
    private int mBigCardSpanWidth;
    protected final DocumentMenuHandler.DocumentContextMenuDelegate mCardsContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);
    private NewReleasePhllConfigurator mConfigurator;
    private GenreEntry.GenreFetcherRunnable mNewReleaseGenresFetchRunnable;
    private NewReleasesRecyclerAdapter mNewReleasesAdapter;
    private RecommendedNewReleasesAdapter mRecommendedReleasesAdapter;
    private int mScreenColumns;
    private SegmentedRecyclerAdapter.AdapterSegment mUpsellAdapter;

    @Override // com.google.android.music.ui.common.ToolbarFilterRecyclerFragment, com.google.android.music.ui.common.FilterRecyclerFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mScreenColumns = getResources().getInteger(R.integer.new_releases_columns);
        this.mBigCardSpanWidth = getResources().getInteger(R.integer.new_releases_large_card_size);
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mNewReleaseGenresFetchRunnable = new GenreEntry.GenreFetcherRunnable(this, context, this, R.string.top_menu_new_releases) { // from class: com.google.android.music.ui.explore.NewReleasesFragment.1
            @Override // com.google.android.music.ui.common.GenreEntry.GenreFetcherRunnable
            protected List<GenreRefJson> fetchGenres(Context context2) {
                GetNewReleaseGenresResponseJson getNewReleaseGenresResponseJson;
                try {
                    getNewReleaseGenresResponseJson = Factory.getMusicCloud(context2).getNewReleaseGenres();
                } catch (IOException | InterruptedException e) {
                    getClass();
                    Log.w("GenreFetcherRunnable", e.getMessage(), e);
                    getNewReleaseGenresResponseJson = null;
                }
                if (getNewReleaseGenresResponseJson == null) {
                    return null;
                }
                return getNewReleaseGenresResponseJson.mNewReleaseGenres;
            }
        };
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MusicPlayHeaderListLayout.BaseConfigurator getPhllConfigurator() {
        if (this.mConfigurator == null) {
            this.mConfigurator = new NewReleasePhllConfigurator(getBaseActivity());
        }
        return this.mConfigurator;
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected String getSelectedFilterTitle() {
        GenreEntry genreEntry = (GenreEntry) getCurrentFilter();
        if (genreEntry == null) {
            return null;
        }
        return genreEntry.genreTitle;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        Factory.getMusicEventLogger(getActivity()).startNewImpressionSession();
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected void fetchFilterList() {
        MusicUtils.runAsync(this.mNewReleaseGenresFetchRunnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    public void notifyFilterChanged(GenreEntry newFilter) {
        RecommendedNewReleasesAdapter recommendedNewReleasesAdapter = this.mRecommendedReleasesAdapter;
        if (recommendedNewReleasesAdapter != null) {
            recommendedNewReleasesAdapter.setIsHidden((newFilter == null || newFilter.genreId == null) ? false : true);
            this.mRecommendedReleasesAdapter.swapCursor(null);
        }
        NewReleasesRecyclerAdapter newReleasesRecyclerAdapter = this.mNewReleasesAdapter;
        if (newReleasesRecyclerAdapter != null) {
            newReleasesRecyclerAdapter.swapCursor(null);
        }
        startLoading(false);
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getMusicPhll().getToolbarContainer().setBackground(new ColorDrawable(0));
    }

    @Override // com.google.android.music.ui.common.GenreEntry.GetGenreEntriesCallback
    public void setGenreEntries(List<GenreEntry> entries) {
        setFilterList(entries);
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected int[] getSegmentIds() {
        if (getPreferences().isEligibleForSubscription()) {
            return new int[]{302, 300, 301};
        }
        return new int[]{300, 301};
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected void notifyFilterCleared() {
        notifyFilterChanged((GenreEntry) null);
    }

    @Override // com.google.android.music.ui.common.ToolbarFilterRecyclerFragment, com.google.android.music.ui.common.FilterRecyclerFragment, com.google.android.music.ui.common.MediaListRecyclerFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ImmersiveModeUtils.setupTransparentGradientDelegate(this);
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean hasPhll() {
        return true;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id) {
        switch (id) {
            case 300:
                return getRecommendedReleasesAdapter();
            case 301:
                return getNewReleasesAdapter();
            case 302:
                return getUpsellAdapter();
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Invalid loader id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        switch (id) {
            case 300:
                return RecommendedNewReleasesAdapter.PROJECTION;
            case 301:
                return AlbumsRecyclerAdapter.PROJECTION;
            case 302:
                return null;
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Invalid loader id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        switch (id) {
            case 300:
                return new RecommendedNewReleasesAlbumList();
            case 301:
                return new ExploreNewReleasesAlbumList(getGenreId());
            case 302:
                return null;
            default:
                StringBuilder sb = new StringBuilder(23);
                sb.append("Unknown ID: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected Loader<Cursor> createLoaderForNonMediaListAdapter(int id, String[] projection) {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Unexpected loader id=");
        sb.append(id);
        throw new IllegalStateException(sb.toString());
    }

    private String getGenreId() {
        GenreEntry genreEntry = (GenreEntry) getCurrentFilter();
        if (genreEntry == null) {
            return null;
        }
        return genreEntry.genreId;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected void configureRecyclerView() {
        super.configureRecyclerView();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), getScreenColumns(), 1, false);
        gridLayoutManager.setSpanSizeLookup(new NewReleaseSpanLookup(getSegmentedAdapter(), getScreenColumns()));
        getRecyclerView().setLayoutManager(gridLayoutManager);
        getRecyclerView().addItemDecoration(new NewReleasesUpsellSegment.NewReleasesUpsellItemDecoration(getResources()));
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected int getScreenColumns() {
        return this.mScreenColumns;
    }

    private SegmentedRecyclerAdapter.AdapterSegment getUpsellAdapter() {
        if (this.mUpsellAdapter == null) {
            this.mUpsellAdapter = new NewReleasesUpsellSegment(getActivity(), 302);
        }
        return this.mUpsellAdapter;
    }

    private RecommendedNewReleasesAdapter getRecommendedReleasesAdapter() {
        if (this.mRecommendedReleasesAdapter == null) {
            this.mRecommendedReleasesAdapter = new RecommendedNewReleasesAdapter(getActivity(), getString(R.string.recommended_new_release_title), this.mCardsContextMenuDelegate, 300);
        }
        return this.mRecommendedReleasesAdapter;
    }

    private NewReleasesRecyclerAdapter getNewReleasesAdapter() {
        if (this.mNewReleasesAdapter == null) {
            this.mNewReleasesAdapter = new NewReleasesRecyclerAdapter(getActivity(), getString(R.string.all_new_release_title), this.mCardsContextMenuDelegate);
        }
        return this.mNewReleasesAdapter;
    }

    /* loaded from: classes2.dex */
    public class NewReleaseSpanLookup extends GridLayoutManager.SpanSizeLookup {
        private final RecyclerView.Adapter mAdapter;
        private final int mFullSpanWidth;

        public NewReleaseSpanLookup(RecyclerView.Adapter adapter, int fullSpanWidth) {
            this.mAdapter = adapter;
            this.mFullSpanWidth = fullSpanWidth;
        }

        @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            int itemViewType = this.mAdapter.getItemViewType(position);
            if (itemViewType != 100) {
                if (itemViewType == 2007 || itemViewType == 2000 || itemViewType == 2001) {
                    return this.mFullSpanWidth;
                }
                return 1;
            }
            return NewReleasesFragment.this.mBigCardSpanWidth;
        }
    }

    /* loaded from: classes2.dex */
    private class NewReleasePhllConfigurator extends GenericRecyclerPhllConfigurator {
        private NewReleasePhllConfigurator(final NewReleasesFragment this$0, BaseActivity activity) {
            super(activity);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getHeaderShadowMode() {
            return 0;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getToolbarTitleMode() {
            return 1;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean alwaysUseFloatingBackground() {
            return true;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean allowImmersiveBackground() {
            return true;
        }
    }
}
