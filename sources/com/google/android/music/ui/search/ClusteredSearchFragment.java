package com.google.android.music.ui.search;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v7.util.DiffUtil;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.search.SearchClusterInfo;
import com.google.android.music.search.SearchCursor;
import com.google.android.music.search.SearchDocumentBuilder;
import com.google.android.music.search.models.SearchSuggestionSource;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.DocumentListActivity;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.SubscriptionUpsellController;
import com.google.android.music.ui.SubscriptionUpsellView;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.PortraitAndNotTabletFullWidthItemDecoration;
import com.google.android.music.ui.common.ViewTypes;
import com.google.android.music.ui.common.viewholders.PlayClusterHeaderViewHolder;
import com.google.android.music.ui.common.viewholders.RetryCardViewHolder;
import com.google.android.music.ui.common.viewholders.SuggestedQueryViewHolder;
import com.google.android.music.ui.search.AutoValue_ClusteredSearchFragment_SearchCluster;
import com.google.android.music.ui.search.SearchUIController;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.animation.ShuffleAddItemAnimator;
import com.google.android.play.headerlist.PlayHeaderListLayout;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ClusteredSearchFragment extends BaseFragment implements LoaderManager.LoaderCallbacks<Cursor> {
    private ClusteredSearchAdapter mAdapter;
    private EmptyScreen mEmptyScreen;
    private ViewGroup mEmptyScreenParent;
    private SearchCursorLoader mLoader;
    private boolean mLoaderStarted;
    private int mMinSearchLength;
    private String mQuery;
    private RecyclerView mRecyclerView;

    public static ClusteredSearchFragment newInstance(String query) {
        ClusteredSearchFragment clusteredSearchFragment = new ClusteredSearchFragment();
        Bundle bundle = new Bundle();
        bundle.putString("query", query);
        clusteredSearchFragment.setArguments(bundle);
        return clusteredSearchFragment;
    }

    public void setQuery(String newQuery) {
        Bundle arguments = getArguments();
        if (arguments == Bundle.EMPTY) {
            arguments = new Bundle();
            setArguments(arguments);
        }
        if (!newQuery.equals(arguments.getString("query", null))) {
            arguments.putString("query", newQuery);
            this.mQuery = newQuery;
            if (this.mLoaderStarted) {
                startSearch(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEmptyScreenState(boolean showEmpty) {
        boolean z = false;
        this.mEmptyScreenParent.setVisibility(showEmpty ? 0 : 4);
        this.mRecyclerView.setVisibility(showEmpty ? 4 : 0);
        String str = this.mQuery;
        if ((str == null || str.length() < this.mMinSearchLength) ? true : true) {
            this.mEmptyScreen.configureImageView(R.drawable.ic_grey_search_48px);
            if (getPreferences().isNautilusOrWoodstockUser()) {
                this.mEmptyScreen.configureTextView(R.string.empty_search_screen_helper_text);
                return;
            }
            return;
        }
        this.mEmptyScreen.configureImageView(R.drawable.ic_grey_meh_48px);
        this.mEmptyScreen.configureTextView(R.string.empty_screen_search);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mMinSearchLength = Gservices.getInt(getActivity().getContentResolver(), "music_min_search_length", 1);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        MusicPlayHeaderListLayout initializePlayHeaderListLayout = initializePlayHeaderListLayout(inflater, container, new SearchPhllConfigurator(getBaseActivity()));
        this.mRecyclerView = (RecyclerView) initializePlayHeaderListLayout.findViewById(R.id.fragment_list);
        ArrayList arrayList = new ArrayList();
        arrayList.add(2013);
        this.mRecyclerView.addItemDecoration(new PortraitAndNotTabletFullWidthItemDecoration(getResources(), arrayList));
        return initializePlayHeaderListLayout;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.empty_screen);
        this.mEmptyScreenParent = viewGroup;
        Preconditions.checkNotNull(viewGroup, "Empty screen root is null, this was unexpected");
        this.mEmptyScreen = EmptyScreen.createDefaultEmptyScreen(this.mEmptyScreenParent);
        ClusteredSearchAdapter clusteredSearchAdapter = new ClusteredSearchAdapter(this, null);
        this.mAdapter = clusteredSearchAdapter;
        this.mRecyclerView.setAdapter(clusteredSearchAdapter);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), getScreenColumns(), 1, false);
        this.mRecyclerView.setLayoutManager(gridLayoutManager);
        ShuffleAddItemAnimator shuffleAddItemAnimator = new ShuffleAddItemAnimator();
        shuffleAddItemAnimator.setSupportsChangeAnimations(true);
        this.mRecyclerView.setItemAnimator(shuffleAddItemAnimator);
        gridLayoutManager.setSpanSizeLookup(new ViewTypes.GridSpanLookup(this.mAdapter, getScreenColumns()));
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.mQuery = getArguments().getString("query", "");
        startSearch(false);
    }

    public void startSearch(boolean isRetry) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isRetry", isRetry);
        getLoaderManager().restartLoader(0, bundle, this);
        this.mLoaderStarted = true;
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        this.mEmptyScreen.showSpinner(true);
        this.mAdapter.clear();
        updateEmptyScreenState(true);
        SearchCursorLoader searchCursorLoader = new SearchCursorLoader(getContext(), MusicContent.Search.getClusteredSearchUri(this.mQuery, bundle.getBoolean("isRetry", false) ? 45000 : 15000), SearchDocumentBuilder.CURSOR_COLUMNS, null, null, null);
        this.mLoader = searchCursorLoader;
        return searchCursorLoader;
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        boolean z = loader == this.mLoader;
        String valueOf = String.valueOf(loader);
        String valueOf2 = String.valueOf(this.mLoader);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38 + String.valueOf(valueOf2).length());
        sb.append("unexpected loader, loader=");
        sb.append(valueOf);
        sb.append(", expecting ");
        sb.append(valueOf2);
        Preconditions.checkArgument(z, sb.toString());
        this.mAdapter.swapData(this.mLoader.items, this.mLoader.clusters, this.mLoader.visibleResults, this.mLoader.totalResultCount, this.mLoader.updateDifferences);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        this.mAdapter.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getViewType(SearchClusterInfo cluster, Document doc) {
        if (cluster.getCategory() == 1) {
            if (cluster.getType() == 1) {
                return 109;
            }
            if (cluster.getType() == 2) {
                return 107;
            }
            return cluster.getType() == 8 ? 110 : 104;
        }
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()];
        if (i == 1 || i == 2) {
            return 106;
        }
        if (i != 3) {
            if (i != 4) {
                return i != 5 ? 104 : 111;
            }
            return 107;
        }
        return 109;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.search.ClusteredSearchFragment$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.SITUATION.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.VIDEO.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    protected int getScreenColumns() {
        return ViewUtils.getScreenColumnCount(getResources());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logSearchActivity(int totalResultCount) {
        if (MusicUtils.isContextValid(getActivity())) {
            MusicEventLogger musicEventLogger = Factory.getMusicEventLogger();
            Intent intent = getActivity().getIntent();
            if (!intent.hasExtra("query")) {
                Log.d("ClusteredSearch", "Search was started in new search mode without providing logging information in the intent. This search will not be logged.");
                return;
            }
            String stringExtra = intent.getStringExtra("query");
            if (SearchUIController.SearchNavigationEvent.values()[intent.getIntExtra("searchEntryEvent", SearchUIController.SearchNavigationEvent.UNKNOWN.ordinal())] == SearchUIController.SearchNavigationEvent.USER_SUGGESTION_CLICK) {
                musicEventLogger.logSearchSuggestionClicked(intent.getStringExtra("originalQuery"), stringExtra, SearchSuggestionSource.fromCanonicalValue(intent.getIntExtra("suggestionSource", SearchSuggestionSource.UNKNOWN.canonicalValue)).loggingValue, intent.getIntExtra("suggestionPosition", -1), totalResultCount);
                return;
            }
            musicEventLogger.logSearchExplicitQuery(stringExtra, totalResultCount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ClusteredSearchAdapter extends RecyclerView.Adapter {
        private Map<SearchRVItem, SearchCluster> mClusters;
        private final PlayCardView.ContextMenuDelegate mContextMenuDelegate;
        private List<SearchRVItem> mItems;
        private final MusicEventLogger mLogger;

        /* synthetic */ ClusteredSearchAdapter(ClusteredSearchFragment clusteredSearchFragment, AnonymousClass1 anonymousClass1) {
            this();
        }

        private ClusteredSearchAdapter() {
            this.mClusters = new HashMap();
            this.mItems = new ArrayList();
            this.mContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(ClusteredSearchFragment.this);
            this.mLogger = Factory.getMusicEventLogger(ClusteredSearchFragment.this.getContext());
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            return ViewTypes.createViewHolder(parent, viewType);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            SearchRVItem searchRVItem = this.mItems.get(position);
            switch (searchRVItem.itemType) {
                case 1:
                    PlayCardViewHolder playCardViewHolder = (PlayCardViewHolder) holder;
                    playCardViewHolder.bind(searchRVItem.document, this.mContextMenuDelegate);
                    playCardViewHolder.setEnableInternalClickHandling(true);
                    this.mLogger.logCardImpressionAsync(searchRVItem.document);
                    return;
                case 2:
                    PlayClusterHeaderViewHolder playClusterHeaderViewHolder = (PlayClusterHeaderViewHolder) holder;
                    SearchCluster searchCluster = this.mClusters.get(searchRVItem);
                    if (searchCluster.getMoreDocumentCount() > 0) {
                        playClusterHeaderViewHolder.headerView.setContent(searchRVItem.cluster.getName(), null, ClusteredSearchFragment.this.getString(R.string.cluster_more, Integer.valueOf(searchCluster.getMoreDocumentCount())));
                        playClusterHeaderViewHolder.headerView.setMoreButtonClickHandler(searchCluster);
                        return;
                    }
                    playClusterHeaderViewHolder.headerView.setContent(searchRVItem.cluster.getName(), null, null);
                    return;
                case 3:
                    ((SuggestedQueryViewHolder) holder).setSuggestion(ClusteredSearchFragment.this, searchRVItem.suggestedQuery);
                    return;
                case 4:
                    holder.itemView.setMinimumHeight(PlayHeaderListLayout.getMinimumHeaderHeight(ClusteredSearchFragment.this.getContext(), 2, ViewUtils.getTabbedPhllBottomMargin(ClusteredSearchFragment.this.getContext())));
                    return;
                case 5:
                    ((RetryCardViewHolder) holder).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.search.ClusteredSearchFragment.ClusteredSearchAdapter.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            ClusteredSearchFragment.this.startSearch(true);
                        }
                    });
                    return;
                case 6:
                    new SubscriptionUpsellController((SubscriptionUpsellView) holder.itemView, SignupNavigationContext.UPSELL_SEARCH, ClusteredSearchFragment.this.getActivity());
                    return;
                case 7:
                    ((RemoteSearchClustersHeaderView) holder.itemView).setMode(1);
                    return;
                case 8:
                    ((RemoteSearchClustersHeaderView) holder.itemView).setMode(2);
                    return;
                default:
                    return;
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return this.mItems.get(position).viewType;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<SearchRVItem> list = this.mItems;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        void clear() {
            List<SearchRVItem> list = this.mItems;
            if (list != null && list.size() > 0) {
                notifyItemRangeRemoved(0, this.mItems.size());
            }
            this.mItems = null;
            this.mClusters = null;
        }

        void swapData(List<SearchRVItem> items, Map<SearchRVItem, SearchCluster> clusters, List<Document> visibleDocuments, int totalResultCount, DiffUtil.DiffResult diffResult) {
            List<SearchRVItem> list = this.mItems;
            if (list != null && list.size() > 0) {
                notifyItemRangeRemoved(0, this.mItems.size());
            }
            this.mItems = items;
            this.mClusters = clusters;
            diffResult.dispatchUpdatesTo(this);
            boolean z = this.mItems.size() <= 1;
            ClusteredSearchFragment.this.mEmptyScreen.showSpinner(false);
            ClusteredSearchFragment.this.updateEmptyScreenState(z);
            ClusteredSearchFragment.this.logSearchActivity(totalResultCount);
            this.mLogger.startNewImpressionSession();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SearchRVItem {
        final SearchClusterInfo cluster;
        final Document document;
        final int itemType;
        final String suggestedQuery;
        final int viewType;
        public static final SearchRVItem PHLL_SPACER = new SearchRVItem(4, null, null, null, 2000);
        public static final SearchRVItem RETRY_CARD = new SearchRVItem(5, null, null, null, 2011);
        public static final SearchRVItem UPSELL_CARD = new SearchRVItem(6, null, null, null, 2013);
        public static final SearchRVItem REMOTE_CLUSTERS_TITLE = new SearchRVItem(7, null, null, null, 2014);
        public static final SearchRVItem REMOTE_CLUSTERS_SEPARATOR = new SearchRVItem(8, null, null, null, 2014);

        private SearchRVItem(int itemType, Document document, SearchClusterInfo cluster, String suggestedQuery, int viewType) {
            this.itemType = itemType;
            this.document = document;
            this.cluster = cluster;
            this.suggestedQuery = suggestedQuery;
            this.viewType = viewType;
        }

        public static SearchRVItem forDocument(Document doc, int viewType) {
            return new SearchRVItem(1, doc, null, null, viewType);
        }

        public static SearchRVItem forCluster(SearchClusterInfo cluster) {
            return new SearchRVItem(2, null, cluster, null, 2001);
        }

        public static SearchRVItem forSuggestedQuery(String suggestedQuery) {
            return new SearchRVItem(3, null, null, suggestedQuery, 2002);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SearchRVItem searchRVItem = (SearchRVItem) o;
            if (this.itemType != searchRVItem.itemType || this.viewType != searchRVItem.viewType) {
                return false;
            }
            Document document = this.document;
            if (document == null ? searchRVItem.document != null : !document.equals(searchRVItem.document)) {
                return false;
            }
            SearchClusterInfo searchClusterInfo = this.cluster;
            SearchClusterInfo searchClusterInfo2 = searchRVItem.cluster;
            return searchClusterInfo != null ? searchClusterInfo.equals(searchClusterInfo2) : searchClusterInfo2 == null;
        }

        public boolean idEquals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SearchRVItem searchRVItem = (SearchRVItem) o;
            if (this.itemType != searchRVItem.itemType || this.viewType != searchRVItem.viewType) {
                return false;
            }
            Document document = this.document;
            if (document == null ? searchRVItem.document != null : document.idEquals(searchRVItem.document)) {
                return false;
            }
            SearchClusterInfo searchClusterInfo = this.cluster;
            SearchClusterInfo searchClusterInfo2 = searchRVItem.cluster;
            return searchClusterInfo != null ? searchClusterInfo.equals(searchClusterInfo2) : searchClusterInfo2 == null;
        }

        public int hashCode() {
            int i = ((this.itemType * 31) + this.viewType) * 31;
            Document document = this.document;
            int hashCode = (i + (document != null ? document.hashCode() : 0)) * 31;
            SearchClusterInfo searchClusterInfo = this.cluster;
            return hashCode + (searchClusterInfo != null ? searchClusterInfo.hashCode() : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class SearchCluster implements View.OnClickListener {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static abstract class Builder {
            abstract SearchCluster build();

            abstract Builder setClusterInfo(SearchClusterInfo clusterInfo);

            abstract Builder setContext(Context context);

            abstract Builder setDocuments(List<Document> documents);

            abstract Builder setViewType(int viewType);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract SearchClusterInfo getClusterInfo();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Context getContext();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract List<Document> getDocuments();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int getViewType();

        static Builder newBuilder(Context context) {
            AutoValue_ClusteredSearchFragment_SearchCluster.Builder builder = new AutoValue_ClusteredSearchFragment_SearchCluster.Builder();
            builder.setContext(context);
            return builder;
        }

        int getVisibleRows() {
            if (getViewType() == 109) {
                return getContext().getResources().getInteger(R.integer.track_cluster_rows);
            }
            return getContext().getResources().getInteger(R.integer.small_card_columns);
        }

        int getVisibleColumns() {
            if (getViewType() == 109) {
                return getContext().getResources().getInteger(R.integer.track_cluster_columns);
            }
            return ViewUtils.getScreenColumnCount(getContext().getResources());
        }

        int getVisibleItemCount() {
            int visibleRows = getVisibleRows() * getVisibleColumns();
            if (getDocuments().size() == 0) {
                return 0;
            }
            return Math.min(getDocuments().size(), visibleRows);
        }

        int getMoreDocumentCount() {
            return getDocuments().size() - getVisibleItemCount();
        }

        Iterable<Document> getVisibleDocuments() {
            if (getVisibleItemCount() == 0) {
                return new ArrayList();
            }
            return getDocuments().subList(0, getVisibleItemCount());
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = view.getContext();
            Document document = getDocuments().get(0);
            context.startActivity(DocumentListActivity.buildStartIntent(context, getClusterInfo().getName(), new ArrayList(getDocuments()), document.getType(), false, false, null, document.getType() == Document.Type.VIDEO, PlayMusicLogClient.PlaylogMusicClientExtension.Section.SEARCH, getClusterInfo().getResultToken(), true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SearchCursorLoader extends CursorLoader {
        public Map<SearchRVItem, SearchCluster> clusters;
        public List<SearchRVItem> items;
        public int totalResultCount;
        public DiffUtil.DiffResult updateDifferences;
        public List<Document> visibleResults;

        public SearchCursorLoader(Context context, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
            super(context, uri, projection, selection, selectionArgs, sortOrder);
            this.clusters = new HashMap(0);
            this.items = new ArrayList(0);
            this.visibleResults = new ArrayList(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.support.v4.content.CursorLoader, android.support.v4.content.AsyncTaskLoader
        public Cursor loadInBackground() {
            Cursor loadInBackground = super.loadInBackground();
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SearchCursor searchCursor = new SearchCursor(loadInBackground);
            arrayList.add(SearchRVItem.PHLL_SPACER);
            if (!TextUtils.isEmpty(searchCursor.getSuggestedQuery())) {
                arrayList.add(SearchRVItem.forSuggestedQuery(searchCursor.getSuggestedQuery()));
            }
            if (searchCursor.isConnectionTimeout()) {
                arrayList.add(SearchRVItem.RETRY_CARD);
            }
            int i = 1;
            int i2 = 0;
            int i3 = 0;
            boolean z = true;
            boolean z2 = false;
            while (i2 < searchCursor.getClusterCount()) {
                ArrayList arrayList3 = new ArrayList();
                SearchClusterInfo clusterInfo = searchCursor.getClusterInfo(i2);
                if (clusterInfo.getClusterOrigin() == i) {
                    if (Factory.getMusicPreferences(getContext()).isNonWoodstockUserAndEligibleForSubscription() && z) {
                        if (z2) {
                            arrayList.add(SearchRVItem.REMOTE_CLUSTERS_SEPARATOR);
                        } else {
                            arrayList.add(SearchRVItem.REMOTE_CLUSTERS_TITLE);
                        }
                    }
                    z = false;
                } else {
                    z2 = true;
                }
                i3 += clusterInfo.getLength();
                SearchRVItem forCluster = SearchRVItem.forCluster(clusterInfo);
                arrayList.add(forCluster);
                int i4 = 104;
                Iterator<Document> it = searchCursor.getClusterIterable(getContext(), i2).iterator();
                while (it.hasNext()) {
                    Document next = it.next();
                    arrayList3.add(next);
                    i4 = ClusteredSearchFragment.getViewType(clusterInfo, next);
                }
                SearchCluster build = SearchCluster.newBuilder(getContext()).setClusterInfo(clusterInfo).setDocuments(arrayList3).setViewType(i4).build();
                int i5 = 0;
                for (Document document : build.getVisibleDocuments()) {
                    document.setPosition(i5);
                    SearchRVItem forDocument = SearchRVItem.forDocument(document, ClusteredSearchFragment.getViewType(clusterInfo, document));
                    arrayList.add(forDocument);
                    arrayList2.add(forDocument.document);
                    hashMap.put(forDocument, build);
                    i5++;
                }
                hashMap.put(forCluster, build);
                i2++;
                i = 1;
            }
            if (Factory.getAnalysisExperimentsManager().isSubscriptionUpsellsInSearchActive() && UIStateManager.getInstance(getContext()).getPrefs().isEligibleForSubscription()) {
                arrayList.add(SearchRVItem.UPSELL_CARD);
            }
            DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(new SearchRVItemDiffUtilCallback(this.items, arrayList, null));
            this.clusters = hashMap;
            this.items = arrayList;
            this.visibleResults = arrayList2;
            this.totalResultCount = i3;
            this.updateDifferences = calculateDiff;
            return searchCursor;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class SearchRVItemDiffUtilCallback extends DiffUtil.Callback {
        private final List<SearchRVItem> mNewItems;
        private final List<SearchRVItem> mOldItems;

        /* synthetic */ SearchRVItemDiffUtilCallback(List list, List list2, AnonymousClass1 anonymousClass1) {
            this(list, list2);
        }

        private SearchRVItemDiffUtilCallback(List<SearchRVItem> oldItems, List<SearchRVItem> newItems) {
            this.mOldItems = oldItems;
            this.mNewItems = newItems;
        }

        @Override // android.support.v7.util.DiffUtil.Callback
        public int getOldListSize() {
            return this.mOldItems.size();
        }

        @Override // android.support.v7.util.DiffUtil.Callback
        public int getNewListSize() {
            return this.mNewItems.size();
        }

        @Override // android.support.v7.util.DiffUtil.Callback
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            SearchRVItem searchRVItem = this.mOldItems.get(oldItemPosition);
            SearchRVItem searchRVItem2 = this.mNewItems.get(newItemPosition);
            if (searchRVItem == null || searchRVItem2 != null) {
                if (searchRVItem != null || searchRVItem2 == null) {
                    return searchRVItem != null ? searchRVItem.idEquals(searchRVItem2) : searchRVItem2.idEquals(searchRVItem);
                }
                return false;
            }
            return false;
        }

        @Override // android.support.v7.util.DiffUtil.Callback
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            SearchRVItem searchRVItem = this.mOldItems.get(oldItemPosition);
            SearchRVItem searchRVItem2 = this.mNewItems.get(newItemPosition);
            if (searchRVItem == null || searchRVItem2 != null) {
                if (searchRVItem != null || searchRVItem2 == null) {
                    return searchRVItem != null ? searchRVItem.equals(searchRVItem2) : searchRVItem2.equals(searchRVItem);
                }
                return false;
            }
            return false;
        }
    }
}
