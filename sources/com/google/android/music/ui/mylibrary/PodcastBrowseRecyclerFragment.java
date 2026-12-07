package com.google.android.music.ui.mylibrary;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.projection.PodcastSeriesListProjection;
import com.google.android.music.provider.contracts.PodcastBrowseCategoryContract;
import com.google.android.music.provider.contracts.PodcastSeriesContract;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.MediaListRecyclerAdapter;
import com.google.android.music.ui.common.SegmentFilterRecyclerFragment;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.mylibrary.C$AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class PodcastBrowseRecyclerFragment extends SegmentFilterRecyclerFragment<PodcastBrowseRecyclerFragment.CategoryFilter> {
    private String mBrowseId;
    private MediaListRecyclerAdapter mPodcastSeriesAdapter;
    private PodcastSeriesListProjection mProjection = new PodcastSeriesListProjection();
    private PlayCardView.ContextMenuDelegate mContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mBrowseId = arguments.getString("browseId");
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected int[] getSegmentIds() {
        return new int[]{100, 101};
    }

    @Override // com.google.android.music.ui.common.SegmentFilterRecyclerFragment
    protected int[] getFilteredSegmentIds() {
        return new int[]{101};
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected EmptyScreen createEmptyScreen(ViewGroup parent) {
        EmptyScreen createEmptyScreen = super.createEmptyScreen(parent);
        createEmptyScreen.setTopPadding(ViewUtils.getTabbedPhllSpacerHeight(getContext()));
        createEmptyScreen.configureTextView(R.string.empty_screen_connection_error_text);
        createEmptyScreen.configureSubTextView(R.string.empty_screen_connection_error_subtext);
        createEmptyScreen.configureImageView(R.drawable.ic_grey_nowifi_48px);
        return createEmptyScreen;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean hasPhll() {
        return false;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isInsidePhllPager() {
        return true;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id) {
        if (id != 100) {
            if (id == 101) {
                return getMyPodcastsAdapterSegment();
            }
            return null;
        }
        return getFilterSegment(100);
    }

    private MediaListRecyclerAdapter getMyPodcastsAdapterSegment() {
        if (this.mPodcastSeriesAdapter == null) {
            this.mPodcastSeriesAdapter = new PodcastSeriesRecyclerAdapter(this.mProjection, getActivity(), null, this.mContextMenuDelegate, 101);
        }
        return this.mPodcastSeriesAdapter;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        return this.mProjection.getAsArray();
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        return null;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected Loader<Cursor> createLoaderForNonMediaListAdapter(int id, String[] projection) {
        if (id == 101) {
            return new CursorLoader(getActivity(), PodcastSeriesContract.getBrowseUri(getCurrentFilterId()), this.mProjection.getAsArray(), null, null, null);
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append("Unexpected loader id=");
        sb.append(id);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected void fetchFilterList() {
        final Context context = getContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.PodcastBrowseRecyclerFragment.1
            ArrayList<CategoryFilter> filters = new ArrayList<>();

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                if (!MusicUtils.isContextValid(context)) {
                    return;
                }
                ColumnIndexableCursor columnIndexableCursor = null;
                try {
                    try {
                        columnIndexableCursor = MusicUtils.safeQuery(context, PodcastBrowseCategoryContract.getBrowseSubtreeUri(PodcastBrowseRecyclerFragment.this.mBrowseId), new String[]{"category_display_title", "category_id"}, null, null, null);
                        while (columnIndexableCursor.moveToNext()) {
                            this.filters.add(CategoryFilter.builder().displayName(columnIndexableCursor.getString("category_display_title")).id(columnIndexableCursor.getString("category_id")).build());
                        }
                    } catch (MusicUtils.QueryException e) {
                        Log.e("PodcastBrowseRF", "Failed to load browse categories.", e);
                    }
                } finally {
                    IOUtils.safeClose(columnIndexableCursor);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (MusicUtils.isContextValid(context)) {
                    PodcastBrowseRecyclerFragment.this.setFilterList(this.filters);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    public void notifyFilterChanged(CategoryFilter newFilter) {
        MediaListRecyclerAdapter mediaListRecyclerAdapter = this.mPodcastSeriesAdapter;
        if (mediaListRecyclerAdapter != null) {
            mediaListRecyclerAdapter.swapCursor(null);
        }
        startLoading(false);
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected void notifyFilterCleared() {
        notifyFilterChanged((CategoryFilter) null);
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected String getSelectedFilterTitle() {
        if (getCurrentFilter() == 0) {
            return null;
        }
        return ((CategoryFilter) getCurrentFilter()).displayName();
    }

    private String getCurrentFilterId() {
        return getCurrentFilter() == 0 ? this.mBrowseId : ((CategoryFilter) getCurrentFilter()).id();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static abstract class CategoryFilter implements Parcelable {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract CategoryFilter build();

            public abstract Builder displayName(String displayName);

            public abstract Builder id(String id);
        }

        public abstract String displayName();

        public abstract String id();

        public static Builder builder() {
            return new C$AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter.Builder();
        }

        public String toString() {
            return displayName();
        }
    }
}
