package com.google.android.music.ui;

import android.accounts.Account;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.StartupLatencyLogger;
import com.google.android.music.document.Document;
import com.google.android.music.document.MainstageDocumentHelper;
import com.google.android.music.document.RecentDocumentBuilder;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.medialist.MainstageList;
import com.google.android.music.medialist.RecentItemsList;
import com.google.android.music.messages.LocalMessageManager;
import com.google.android.music.messages.MessageEventLogger;
import com.google.android.music.messages.MessagesContentProviderRepository;
import com.google.android.music.messages.models.LocalMessageContext;
import com.google.android.music.messages.models.MessageSlot;
import com.google.android.music.messages.models.MessageType;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.cardlib.utils.Utils;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.FullWidthSearchPhllConfigurator;
import com.google.android.music.ui.common.GenericRecyclerPhllConfigurator;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.ui.common.MediaListCursorLoader;
import com.google.android.music.ui.common.ViewTypes;
import com.google.android.music.ui.common.WindowInsetsListeningFragment;
import com.google.android.music.ui.common.viewholders.MainstageSituationsViewHolder;
import com.google.android.music.ui.common.viewholders.MultiRowClusterViewHolder;
import com.google.android.music.ui.common.viewholders.MusicPhllSpacerViewHolder;
import com.google.android.music.ui.common.viewholders.PlayClusterHeaderViewHolder;
import com.google.android.music.ui.messages.LocalMessageRepository;
import com.google.android.music.ui.messages.MessagePresenterFactory;
import com.google.android.music.ui.messages.MessageUIHelper;
import com.google.android.music.ui.navigation.ShortcutTrampolineActivity;
import com.google.android.music.ui.songza.SituationCardHelper;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.android.music.utils.async.HandlerExecutor;
import com.google.common.collect.ImmutableList;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;

/* loaded from: classes2.dex */
public class MaterialMainstageFragment extends BaseFragment implements LoaderManager.LoaderCallbacks<Cursor>, WindowInsetsListeningFragment {
    public static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private boolean mClearedFromOnStop;
    private Account mCurrentAccount;
    private EmptyScreen mEmptyScreen;
    MessageUIHelper mMessageUIHelper;
    MusicEventLogger mMusicEventLogger;
    MusicPreferences mMusicPreferences;
    private View mPhllBackgroundView;
    private RecyclerAdapter mRecyclerAdapter;
    private RecyclerView mRecyclerView;
    private SituationCardHelper.TopSituationsAdapter mTopSituationsAdapter;
    protected final DocumentMenuHandler.DocumentContextMenuDelegate mCardContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);
    private PlayCardClusterMetadata.CardMetadata mTileMetadata1x1 = PlayCardClusterMetadata.CARD_MATERIAL_MAINSTAGE_1x1;
    private PlayCardClusterMetadata.CardMetadata mTileMetadata2x1 = PlayCardClusterMetadata.CARD_MATERIAL_MAINSTAGE_2x1;
    private boolean mShouldShowMessageAfterRotate = true;

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
        this.mCurrentAccount = this.mMusicPreferences.getSyncAccount();
        if (savedInstanceState != null) {
            this.mShouldShowMessageAfterRotate = savedInstanceState.getBoolean("wasMessageShownBeforeRotate", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseFragment
    public void injectDependencies() {
        super.injectDependencies();
        if (this.mMusicEventLogger == null) {
            this.mMusicEventLogger = Factory.getMusicEventLogger(getContext());
        }
        if (this.mMessageUIHelper == null) {
            MessagesContentProviderRepository messagesContentProviderRepository = new MessagesContentProviderRepository(getContext());
            LocalMessageContext create = LocalMessageContext.create(getContext(), MessageSlot.LISTEN_NOW, getPreferences(), getNetworkConnectivityMonitor());
            LocalMessageManager localMessageManager = new LocalMessageManager(Factory.getClock(), getContext().getContentResolver(), getPreferences());
            LocalMessageRepository localMessageRepository = new LocalMessageRepository();
            MessageSlot messageSlot = MessageSlot.LISTEN_NOW;
            this.mMessageUIHelper = new MessageUIHelper(messageSlot, ImmutableList.of(MessageType.BOTTOM_SHEET), messagesContentProviderRepository, new MessagePresenterFactory(Factory.getActionRegistry(getContext()), getContext(), localMessageManager, messageSlot, new MessageEventLogger(this.mMusicEventLogger), this.mMusicEventLogger), create, localMessageRepository, localMessageManager, new HandlerExecutor(AsyncWorkers.getUIBackgroundWorker()));
        }
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = Factory.getMusicPreferences(getContext());
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        StartupLatencyLogger.getInstance().registerMaterialMainstageOnCreateViewBegin();
        MusicPlayHeaderListLayout initializePlayHeaderListLayout = initializePlayHeaderListLayout(inflater, container, Feature.get().isFullWidthSearchEnabled() ? new FullWidthConfigurator(this) : new NonFullWidthConfigurator(this));
        this.mRecyclerView = (RecyclerView) initializePlayHeaderListLayout.findViewById(R.id.fragment_list);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setSupportsChangeAnimations(true);
        this.mRecyclerView.setItemAnimator(defaultItemAnimator);
        this.mRecyclerView.setHasFixedSize(true);
        createEmptyScreen(initializePlayHeaderListLayout);
        return initializePlayHeaderListLayout;
    }

    private void createEmptyScreen(View root) {
        EmptyScreen createDefaultEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) root.findViewById(R.id.empty_screen));
        this.mEmptyScreen = createDefaultEmptyScreen;
        createDefaultEmptyScreen.setTopPadding(ViewUtils.getActionBarHeight(getContext()));
        this.mEmptyScreen.configureDownloadOnlyModeScreen();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.mRecyclerView.setLayoutManager(new StaggeredGridLayoutManager(getResources().getInteger(R.integer.large_card_columns), 1));
        this.mRecyclerView.addItemDecoration(new MainstageItemDecoration(getResources()));
        RecyclerAdapter recyclerAdapter = new RecyclerAdapter(this, this.mMusicEventLogger, getNetworkConnectivityMonitor(), this.mMusicPreferences);
        this.mRecyclerAdapter = recyclerAdapter;
        recyclerAdapter.setHasStableIds(true);
        this.mTopSituationsAdapter = new SituationCardHelper.TopSituationsAdapter(this);
        this.mRecyclerView.setAdapter(this.mRecyclerAdapter);
        LoaderManager loaderManager = getLoaderManager();
        loaderManager.initLoader(100, null, this);
        loaderManager.initLoader(101, null, this);
        if (getPreferences().shouldShowConciergeListenNow()) {
            initSituationsLoaders(this);
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle savedInstanceState) {
        super.onSaveInstanceState(savedInstanceState);
        savedInstanceState.putBoolean("wasMessageShownBeforeRotate", this.mMessageUIHelper.hasShownMessage());
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int id, Bundle args) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("onCreateLoader: id=");
            sb.append(id);
            Log.v("MusicMaterialMainstage", sb.toString());
        }
        if (id == 100) {
            return new MediaListCursorLoader(getActivity(), new MainstageList(), MainstageDocumentHelper.MAINSTAGE_PROJECTION);
        }
        if (id == 101) {
            return new MediaListCursorLoader(getActivity(), new RecentItemsList(), RecentDocumentBuilder.RECENT_PROJECTION);
        }
        if (id == 102) {
            return SituationCardHelper.initHeaderLoader(getActivity());
        }
        if (id == 103) {
            return SituationCardHelper.initTopSituationsLoader(getActivity());
        }
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append("Invalid loader id: ");
        sb2.append(id);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor data) {
        if (LOGV) {
            int id = loader.getId();
            StringBuilder sb = new StringBuilder(32);
            sb.append("onLoaderFinished: id=");
            sb.append(id);
            Log.v("MusicMaterialMainstage", sb.toString());
        }
        if (loader.getId() == 100) {
            this.mRecyclerAdapter.swapMainstageCursor(data);
        } else if (loader.getId() == 101) {
            this.mRecyclerAdapter.swapRecentCardCursor(data);
        } else if (loader.getId() == 102) {
            this.mRecyclerAdapter.swapSituationHeaderCursor(data);
        } else if (loader.getId() == 103) {
            this.mRecyclerAdapter.swapTopSituationsCursor(data);
        } else {
            int id2 = loader.getId();
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Invalid loader id: ");
            sb2.append(id2);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (LOGV) {
            String valueOf = String.valueOf(loader);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
            sb.append("onLoaderReset: loader=");
            sb.append(valueOf);
            Log.v("MusicMaterialMainstage", sb.toString());
        }
        if (loader == null) {
            Log.wtf("MusicMaterialMainstage", "We got null for a loader reset, something is clearly wrong here");
            return;
        }
        switch (loader.getId()) {
            case 100:
                this.mRecyclerAdapter.swapMainstageCursor(null);
                return;
            case 101:
                this.mRecyclerAdapter.swapRecentCardCursor(null);
                return;
            case 102:
                this.mRecyclerAdapter.swapSituationHeaderCursor(null);
                return;
            case 103:
                this.mRecyclerAdapter.swapTopSituationsCursor(null);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmptyViewVisibility(boolean visible) {
        this.mEmptyScreen.root().setVisibility(visible ? 0 : 8);
        this.mEmptyScreen.showSpinner(!visible);
        this.mRecyclerView.setVisibility(visible ? 8 : 0);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.mClearedFromOnStop) {
            this.mRecyclerAdapter.notifyDataSetChanged();
            SituationCardHelper.TopSituationsAdapter topSituationsAdapter = this.mTopSituationsAdapter;
            if (topSituationsAdapter != null) {
                topSituationsAdapter.notifyDataSetChanged();
            }
            this.mClearedFromOnStop = false;
        }
        this.mMusicEventLogger.startNewImpressionSession();
        StartupLatencyLogger.getInstance().registerMaterialMainstageOnStartEnd();
        Account syncAccount = this.mMusicPreferences.getSyncAccount();
        if (syncAccount != null && !syncAccount.equals(this.mCurrentAccount)) {
            this.mCurrentAccount = syncAccount;
            this.mMessageUIHelper.reset();
            this.mShouldShowMessageAfterRotate = true;
        }
        if (this.mShouldShowMessageAfterRotate) {
            this.mMessageUIHelper.onStart(this);
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        this.mMessageUIHelper.onStop(this);
        this.mClearedFromOnStop = true;
        Utils.clearPlayCardThumbnails(this.mRecyclerView);
        RecyclerAdapter recyclerAdapter = this.mRecyclerAdapter;
        if (recyclerAdapter != null && recyclerAdapter.mSituationCard != null) {
            Utils.clearPlayCardThumbnails(this.mRecyclerAdapter.mSituationCard.topSituations);
        }
        super.onStop();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRecyclerView.setAdapter(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initSituationsLoaders(MaterialMainstageFragment fragment) {
        LoaderManager loaderManager = fragment.getLoaderManager();
        loaderManager.initLoader(102, null, fragment);
        loaderManager.initLoader(103, null, fragment);
    }

    @Override // com.google.android.music.ui.common.WindowInsetsListeningFragment
    public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
        if (getMusicPhll() != null) {
            return getMusicPhll().dispatchApplyWindowInsets(insets);
        }
        return null;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ImmersiveModeUtils.setupTransparentGradientDelegate(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class RecyclerAdapter extends MatrixRecyclerViewAdapter implements View.OnClickListener {
        private final Context mContext;
        private final MaterialMainstageFragment mFragment;
        private boolean mMainStageCursorLoaded;
        private Cursor mMainstageCursor;
        private final MusicEventLogger mMusicEventLogger;
        private final MusicPreferences mMusicPreferences;
        private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
        private Cursor mRecentCardCursor;
        private boolean mRecentCardCursorLoaded;
        private MainstageSituationsViewHolder mSituationCard;
        private Cursor mSituationCardHeaderCursor;
        private boolean mSituationCardHeaderCursorLoaded;
        private Cursor mTopSituationsCursor;
        private boolean mTopSituationsCursorLoaded;

        private RecyclerAdapter(MaterialMainstageFragment fragment, MusicEventLogger musicEventLogger, NetworkConnectivityMonitor networkConnectivityMonitor, MusicPreferences musicPreferences) {
            this.mMainStageCursorLoaded = false;
            this.mRecentCardCursorLoaded = false;
            this.mSituationCardHeaderCursorLoaded = false;
            this.mTopSituationsCursorLoaded = false;
            this.mFragment = fragment;
            this.mContext = fragment.getActivity();
            this.mMusicEventLogger = musicEventLogger;
            this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
            this.mMusicPreferences = musicPreferences;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
            if (MaterialMainstageFragment.LOGV) {
                StringBuilder sb = new StringBuilder(39);
                sb.append("onCreateViewHolder viewType=");
                sb.append(viewType);
                Log.v("MusicMaterialMainstage", sb.toString());
            }
            RecyclerView.ViewHolder createViewHolder = ViewTypes.createViewHolder(viewGroup, viewType);
            if (viewType == 1000) {
                MainstageSituationsViewHolder mainstageSituationsViewHolder = (MainstageSituationsViewHolder) createViewHolder;
                this.mSituationCard = mainstageSituationsViewHolder;
                mainstageSituationsViewHolder.topSituations.setAdapter(this.mFragment.mTopSituationsAdapter);
            } else if (viewType != 1001) {
                if (viewType == 2000) {
                    ((MusicPhllSpacerViewHolder) createViewHolder).setMinimumHeight(this.mFragment.getPhllHeaderHeight());
                } else {
                    switch (viewType) {
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                            ((PlayCardViewHolder) createViewHolder).playCardView.setOnClickListener(this);
                            break;
                    }
                }
            } else if (this.mRecentCardCursor.getCount() < 1) {
                createViewHolder.itemView.setVisibility(8);
            }
            return createViewHolder;
        }

        private void setFullSpan(RecyclerView.ViewHolder viewHolder) {
            StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
            layoutParams.setFullSpan(true);
            viewHolder.itemView.setLayoutParams(layoutParams);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
            int itemViewType = viewHolder.getItemViewType();
            if (itemViewType == 1000) {
                setFullSpan(viewHolder);
                updateSituationCard((MainstageSituationsViewHolder) viewHolder);
            } else if (itemViewType == 1001) {
                if (this.mRecentCardCursor.getCount() < 1) {
                    return;
                }
                setFullSpan(viewHolder);
                updateRecentActivityCard((MultiRowClusterViewHolder) viewHolder);
            } else if (itemViewType == 2000) {
                setFullSpan(viewHolder);
            } else if (itemViewType != 2001) {
                switch (itemViewType) {
                    case 100:
                    case 101:
                    case 102:
                        PlayCardViewHolder playCardViewHolder = (PlayCardViewHolder) viewHolder;
                        bindRecommendationDocument(playCardViewHolder, position);
                        playCardViewHolder.playCardView.bind(playCardViewHolder.document, this.mFragment.mCardContextMenuDelegate);
                        this.mMusicEventLogger.logCardImpressionAsync(playCardViewHolder.document);
                        return;
                    case 103:
                        Document imFeelingLuckyDocument = Document.getImFeelingLuckyDocument(this.mContext, false, true, true, true);
                        imFeelingLuckyDocument.setMainstageReason(7);
                        PlayCardViewHolder playCardViewHolder2 = (PlayCardViewHolder) viewHolder;
                        playCardViewHolder2.document = imFeelingLuckyDocument;
                        PlayCardView playCardView = playCardViewHolder2.playCardView;
                        playCardView.bind(imFeelingLuckyDocument, this.mFragment.mCardContextMenuDelegate);
                        this.mMusicEventLogger.logCardImpressionAsync(imFeelingLuckyDocument);
                        playCardView.setTag(playCardViewHolder2);
                        return;
                    default:
                        Log.w("MusicMaterialMainstage", "wrong type");
                        return;
                }
            } else {
                setFullSpan(viewHolder);
                PlayClusterHeaderViewHolder playClusterHeaderViewHolder = (PlayClusterHeaderViewHolder) viewHolder;
                playClusterHeaderViewHolder.headerView.setContent(this.mFragment.getResources().getString(R.string.listennow_cluster_header_recommendations), null, null);
                playClusterHeaderViewHolder.headerView.setFocusable(true);
            }
        }

        private void bindRecommendationDocument(PlayCardViewHolder holder, int index) {
            if (MaterialMainstageFragment.LOGV) {
                StringBuilder sb = new StringBuilder(45);
                sb.append("bindRecommendationDocument: index=");
                sb.append(index);
                Log.v("MusicMaterialMainstage", sb.toString());
            }
            holder.document = new Document();
            Cursor itemData = getItemData(index);
            holder.document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.LISTEN_NOW);
            holder.document.setCollectionId("listen_now_recommended");
            MainstageDocumentHelper.buildMainstageDocument(this.mFragment.getActivity(), holder.document, itemData);
        }

        public void swapMainstageCursor(Cursor newCursor) {
            if (MaterialMainstageFragment.LOGV) {
                String valueOf = String.valueOf(newCursor);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                sb.append("swapMainstageCursor newCursor=");
                sb.append(valueOf);
                Log.v("MusicMaterialMainstage", sb.toString());
            }
            this.mMainstageCursor = newCursor;
            this.mMainStageCursorLoaded = newCursor != null;
            tryUpdateContent();
        }

        public void swapRecentCardCursor(Cursor newCursor) {
            if (MaterialMainstageFragment.LOGV) {
                String valueOf = String.valueOf(newCursor);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
                sb.append("swapRecentCursor newCursor=");
                sb.append(valueOf);
                Log.v("MusicMaterialMainstage", sb.toString());
            }
            this.mRecentCardCursor = newCursor;
            this.mRecentCardCursorLoaded = newCursor != null;
            tryUpdateContent();
        }

        public void swapSituationHeaderCursor(Cursor newCursor) {
            if (MaterialMainstageFragment.LOGV) {
                String valueOf = String.valueOf(newCursor);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
                sb.append("swapSituationHeaderCursor newCursor=");
                sb.append(valueOf);
                Log.v("MusicMaterialMainstage", sb.toString());
            }
            this.mSituationCardHeaderCursor = newCursor;
            this.mSituationCardHeaderCursorLoaded = newCursor != null;
            notifyDataSetChanged();
        }

        public void swapTopSituationsCursor(Cursor newCursor) {
            if (MaterialMainstageFragment.LOGV) {
                String valueOf = String.valueOf(newCursor);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
                sb.append("swapTopSituationsCursor newCursor=");
                sb.append(valueOf);
                Log.v("MusicMaterialMainstage", sb.toString());
            }
            this.mTopSituationsCursor = newCursor;
            this.mTopSituationsCursorLoaded = newCursor != null;
            if (this.mFragment.mTopSituationsAdapter != null) {
                this.mFragment.mTopSituationsAdapter.swapCursor(newCursor);
            }
            notifyDataSetChanged();
        }

        private void tryUpdateContent() {
            if (this.mMainStageCursorLoaded && this.mRecentCardCursorLoaded) {
                setupMatrixAdapterItems();
                updateEmptyViewVisibility();
                notifyDataSetChanged();
            }
        }

        private void updateEmptyViewVisibility() {
            boolean z = true;
            this.mFragment.setEmptyViewVisibility((showSituationCard() || (this.mRecentCardCursorLoaded && this.mRecentCardCursor.moveToFirst()) || (this.mMainStageCursorLoaded && this.mMainstageCursor.moveToFirst())) ? false : false);
        }

        private static boolean cursorHasContent(Cursor c) {
            return c != null && c.getCount() > 0;
        }

        private boolean showOnlineContent() {
            return this.mNetworkConnectivityMonitor.isConnected() && !this.mFragment.getPreferences().isDownloadedOnlyMode();
        }

        private boolean showSituationCard() {
            return this.mFragment.getPreferences().shouldShowConciergeListenNow() && showOnlineContent();
        }

        private void setupMatrixAdapterItems() {
            int i;
            showOnlineContent();
            clearItems();
            setItemId(-106L, 0);
            setItemViewType(2000, 0);
            if (!showSituationCard()) {
                if (this.mFragment.mPhllBackgroundView != null) {
                    this.mFragment.mPhllBackgroundView.setMinimumHeight(0);
                    this.mFragment.mPhllBackgroundView.setVisibility(8);
                }
                i = 1;
            } else {
                setItemId(-100L, 1);
                setItemViewType(1000, 1);
                MaterialMainstageFragment.initSituationsLoaders(this.mFragment);
                if (this.mFragment.mPhllBackgroundView != null) {
                    this.mFragment.mPhllBackgroundView.setMinimumHeight(this.mFragment.getResources().getDimensionPixelSize(R.dimen.phll_background_view_height_mainstage));
                    this.mFragment.mPhllBackgroundView.setVisibility(0);
                }
                i = 2;
            }
            if (cursorHasContent(this.mRecentCardCursor)) {
                setItemViewType(1001, i);
                setItemId(-102L, i);
                i++;
            }
            if (shouldShowRecommendationCluster()) {
                setItemViewType(2001, i);
                setItemId(-104L, i);
                int i2 = i + 1;
                setItemViewType(103, i2);
                setItemId(-105L, i2);
                int i3 = i2 + 1;
                this.mMainstageCursor.moveToPosition(-1);
                int i4 = 0;
                while (this.mMainstageCursor.moveToNext()) {
                    int i5 = this.mMainstageCursor.getInt(20);
                    boolean z = i5 == 4;
                    boolean z2 = i5 == 5;
                    boolean z3 = i5 == 1 || i5 == 2;
                    boolean z4 = i5 == 3;
                    boolean z5 = !this.mMainstageCursor.isNull(3) && this.mMainstageCursor.isNull(5) && this.mMainstageCursor.getInt(5) == 50;
                    if (z) {
                        setItemViewType(101, i3);
                    } else if (z2 || z3 || z4 || z5) {
                        setItemViewType(102, i3);
                    } else {
                        setItemViewType(100, i3);
                    }
                    setItemId(this.mMainstageCursor.getLong(0), i3);
                    setItemData(this.mMainstageCursor, i4, i3);
                    i3++;
                    i4++;
                }
            }
        }

        private boolean shouldShowRecommendationCluster() {
            boolean z = this.mNetworkConnectivityMonitor.isConnected() && !this.mFragment.getPreferences().isDownloadedOnlyMode();
            if (cursorHasContent(this.mMainstageCursor)) {
                return true;
            }
            return z && this.mFragment.getPreferences().isNautilusEnabled();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) v.getTag();
            switch (viewHolder.getItemViewType()) {
                case 100:
                case 101:
                case 102:
                case 103:
                    new DocumentClickHandler(this.mContext, ((PlayCardViewHolder) v.getTag()).document, null, this.mMusicEventLogger, this.mMusicPreferences, PlaybackClient.getInstance(this.mContext)).onClick(v);
                    return;
                default:
                    int itemViewType = viewHolder.getItemViewType();
                    StringBuilder sb = new StringBuilder(38);
                    sb.append("Unknown view type clicked: ");
                    sb.append(itemViewType);
                    Log.wtf("MusicMaterialMainstage", sb.toString());
                    return;
            }
        }

        private void updateRecentActivityCard(MultiRowClusterViewHolder viewHolder) {
            int i;
            int i2 = (!shouldShowRecommendationCluster()) ? 1 : 0;
            MultiRowClusterView multiRowClusterView = viewHolder.headerView;
            int count = this.mRecentCardCursor.getCount();
            multiRowClusterView.setShownCardCount(count + i2);
            if (i2 != 0) {
                populateIFLPlayCard(multiRowClusterView.getCard(0));
            }
            for (int i3 = i2; i3 < multiRowClusterView.getCardCount() && (i = i3 - i2) < count; i3++) {
                populateRecentPlayCard(this.mRecentCardCursor, multiRowClusterView.getCard(i3), i, this.mFragment.mCardContextMenuDelegate);
            }
            String string = this.mContext.getResources().getString(R.string.listennow_cluster_header_recents_title);
            String string2 = this.mContext.getResources().getString(R.string.listennow_cluster_header_recents_subtitle);
            String string3 = this.mContext.getResources().getString(R.string.listennow_cluster_header_recents_more);
            if (this.mRecentCardCursor.getCount() > multiRowClusterView.getCardCount()) {
                multiRowClusterView.setContent(string, string2, string3);
                multiRowClusterView.setMoreButtonClickHandler(new View.OnClickListener() { // from class: com.google.android.music.ui.MaterialMainstageFragment.RecyclerAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        RecyclerAdapter.this.startRecentActivity();
                    }
                });
                return;
            }
            multiRowClusterView.setContent(string, string2, null);
            multiRowClusterView.setMoreButtonClickHandler(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startRecentActivity() {
            if (Build.VERSION.SDK_INT >= 25) {
                ShortcutTrampolineActivity.logShortcutActionTaken(this.mContext, ShortcutTrampolineActivity.StaticShortcut.RECENT_ACTIVITY);
            }
            this.mContext.startActivity(RecentActivity.newRecentActivityIntent(this.mContext));
        }

        private void updateSituationCard(MainstageSituationsViewHolder viewHolder) {
            Cursor cursor;
            Cursor cursor2 = this.mSituationCardHeaderCursor;
            if (cursor2 == null || !cursor2.moveToFirst() || (cursor = this.mTopSituationsCursor) == null || !cursor.moveToFirst()) {
                if (MaterialMainstageFragment.LOGV) {
                    Log.v("MusicMaterialMainstage", "Failed to get valid header cursor");
                }
                if (this.mTopSituationsCursorLoaded && this.mSituationCardHeaderCursorLoaded) {
                    viewHolder.failureView.setVisibility(0);
                    viewHolder.spinner.setVisibility(4);
                    return;
                }
                return;
            }
            if (!this.mSituationCardHeaderCursor.isNull(0)) {
                viewHolder.headerView.setText(this.mSituationCardHeaderCursor.getString(0));
            } else {
                viewHolder.headerView.setText("");
            }
            if (this.mSituationCardHeaderCursor.moveToNext() && !this.mSituationCardHeaderCursor.isNull(0)) {
                viewHolder.subtitleView.setText(this.mSituationCardHeaderCursor.getString(0));
            } else {
                viewHolder.subtitleView.setText("");
            }
            viewHolder.headerView.setVisibility(0);
            viewHolder.subtitleView.setVisibility(0);
            viewHolder.spinner.setVisibility(4);
            viewHolder.failureView.setVisibility(4);
            StartupLatencyLogger.getInstance().registerMaterialMainstageSituationsRendered();
        }

        private void populateIFLPlayCard(PlayCardView card) {
            Document imFeelingLuckyDocument = Document.getImFeelingLuckyDocument(this.mContext, true, false, false, true);
            imFeelingLuckyDocument.setMainstageReason(7);
            card.setThumbnailAspectRatio(PlayCardClusterMetadata.CARD_SMALL.getThumbnailAspectRatio());
            card.bind(imFeelingLuckyDocument, (PlayCardView.ContextMenuDelegate) null);
            this.mMusicEventLogger.logCardImpressionAsync(imFeelingLuckyDocument);
            Context context = this.mContext;
            card.setOnClickListener(new DocumentClickHandler(context, imFeelingLuckyDocument, null, this.mMusicEventLogger, this.mMusicPreferences, PlaybackClient.getInstance(context)));
        }

        private void populateRecentPlayCard(Cursor cursor, PlayCardView card, int position, PlayCardView.ContextMenuDelegate delegate) {
            Document buildSingleDocument = RecentDocumentBuilder.buildSingleDocument(this.mContext, cursor, position);
            if (buildSingleDocument == null) {
                card.setVisibility(4);
                return;
            }
            card.setVisibility(0);
            card.setAlpha(1.0f);
            card.setThumbnailAspectRatio(PlayCardClusterMetadata.CARD_SMALL.getThumbnailAspectRatio());
            card.bind(buildSingleDocument, delegate);
            this.mMusicEventLogger.logCardImpressionAsync(buildSingleDocument);
            Context context = this.mContext;
            card.setOnClickListener(new DocumentClickHandler(context, buildSingleDocument, null, this.mMusicEventLogger, this.mMusicPreferences, PlaybackClient.getInstance(context)));
        }
    }

    /* loaded from: classes2.dex */
    private static class MainstageItemDecoration extends RecyclerView.ItemDecoration {
        private final int mLeftRightPadding;

        private MainstageItemDecoration(Resources res) {
            this.mLeftRightPadding = res.getDimensionPixelSize(R.dimen.content_padding_lr);
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            super.getItemOffsets(outRect, view, parent, state);
            int itemViewType = parent.getChildViewHolder(view).getItemViewType();
            if (itemViewType == 1000 || itemViewType == 2000) {
                outRect.left = -this.mLeftRightPadding;
                outRect.right = -this.mLeftRightPadding;
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class NonFullWidthConfigurator extends GenericRecyclerPhllConfigurator {
        private MaterialMainstageFragment mFragment;

        protected NonFullWidthConfigurator(MaterialMainstageFragment fragment) {
            super(fragment.getBaseActivity());
            this.mFragment = fragment;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
            this.mFragment.mPhllBackgroundView = inflater.inflate(R.layout.phll_background_view_mainstage, root);
        }
    }

    /* loaded from: classes2.dex */
    private static class FullWidthConfigurator extends FullWidthSearchPhllConfigurator {
        private MaterialMainstageFragment mFragment;

        protected FullWidthConfigurator(MaterialMainstageFragment fragment) {
            super(fragment.getBaseActivity());
            this.mFragment = fragment;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
            this.mFragment.mPhllBackgroundView = inflater.inflate(R.layout.phll_background_view_mainstage, root);
        }

        @Override // com.google.android.music.ui.common.FullWidthSearchPhllConfigurator, com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getToolbarTitleMode() {
            return 1;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean alwaysUseFloatingBackground() {
            return false;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean allowImmersiveBackground() {
            return true;
        }
    }
}
