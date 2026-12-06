package com.google.android.music.ui.adaptivehome;

import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.innerjam.InnerjamDocumentBuilder;
import com.google.android.music.innerjam.actions.ActionRegistry;
import com.google.android.music.innerjam.models.InnerjamCluster;
import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.innerjam.models.InnerjamScreen;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.AdaptiveHomeContract;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.common.AlwaysFullWidthItemDecoration;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.GenericRecyclerPhllConfigurator;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.ui.common.ViewTypes;
import com.google.android.music.ui.common.WindowInsetsListeningFragment;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.common.base.Preconditions;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class AdaptiveHomeModuleFragment extends BaseFragment implements WindowInsetsListeningFragment {
    private ActionRegistry mActionRegistry;
    private AdaptiveHomeModuleBackground mBackground;
    private InnerjamCluster mContentCluster;
    private EmptyScreen mEmptyScreen;
    private InnerjamPage mInnerjamPage;
    private AdaptiveHomeItemAdapter mItemAdapter;
    private String mModuleToken;
    private MusicEventLogger mMusicEventLogger;
    private RecyclerView mRecyclerView;
    protected View mRoot;
    private String mVersion;

    public static AdaptiveHomeModuleFragment newInstance(String moduleToken, String version) {
        AdaptiveHomeModuleFragment adaptiveHomeModuleFragment = new AdaptiveHomeModuleFragment();
        Bundle bundle = new Bundle();
        bundle.putString("moduleToken", moduleToken);
        bundle.putString("adaptiveHomeVersion", version);
        adaptiveHomeModuleFragment.setArguments(bundle);
        return adaptiveHomeModuleFragment;
    }

    @Override // com.google.android.music.ui.common.WindowInsetsListeningFragment
    public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
        if (getMusicPhll() != null) {
            return getMusicPhll().dispatchApplyWindowInsets(insets);
        }
        return null;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getBaseActivity().forceImmersiveMode();
        ImmersiveModeUtils.setupTransparentGradientDelegate(this);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
        initFromArgs(getArguments());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseFragment
    public void injectDependencies() {
        super.injectDependencies();
        if (this.mMusicEventLogger == null) {
            this.mMusicEventLogger = Factory.getMusicEventLogger(getContext());
        }
        if (this.mActionRegistry == null) {
            this.mActionRegistry = Factory.getActionRegistry(getContext());
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        MusicPlayHeaderListLayout initializePlayHeaderListLayout = initializePlayHeaderListLayout(inflater, container, new FullBleedConfigurator(this, this));
        this.mRoot = initializePlayHeaderListLayout;
        this.mBackground = (AdaptiveHomeModuleBackground) initializePlayHeaderListLayout.findViewById(R.id.bg_view);
        this.mRecyclerView = (RecyclerView) this.mRoot.findViewById(R.id.fragment_list);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setSupportsChangeAnimations(true);
        this.mRecyclerView.setItemAnimator(defaultItemAnimator);
        this.mRecyclerView.setHasFixedSize(true);
        this.mEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) this.mRoot.findViewById(R.id.empty_screen));
        startLoader();
        return this.mRoot;
    }

    private void initFromArgs(Bundle args) {
        Preconditions.checkNotNull(args, "arguments must not be null");
        Preconditions.checkArgument(args.containsKey("moduleToken"), "module token missing");
        this.mModuleToken = args.getString("moduleToken");
        this.mVersion = args.getString("adaptiveHomeVersion");
    }

    private void startLoader() {
        LoaderManager loaderManager = getLoaderManager();
        if (loaderManager.getLoader(100) == null) {
            loaderManager.initLoader(100, null, new InnerjamPageLoaderManagerCallbacks());
        } else {
            loaderManager.restartLoader(100, null, new InnerjamPageLoaderManagerCallbacks());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpAdapter(boolean pageHasChanged) {
        View view = this.mRoot;
        if (view != null) {
            view.setBackgroundColor(this.mInnerjamPage.getBackgroundColor());
        }
        AdaptiveHomeItemAdapter adaptiveHomeItemAdapter = this.mItemAdapter;
        if (adaptiveHomeItemAdapter == null) {
            this.mItemAdapter = new AdaptiveHomeItemAdapter(this, this.mInnerjamPage, this.mVersion, getPreferences(), this.mMusicEventLogger, this.mActionRegistry);
            setupItemAdapterAndRecyclerView();
        } else if (pageHasChanged) {
            adaptiveHomeItemAdapter.setInnerjamPage(this.mInnerjamPage, this.mVersion);
        }
    }

    private void setupItemAdapterAndRecyclerView() {
        RecyclerView recyclerView;
        AdaptiveHomeItemAdapter adaptiveHomeItemAdapter = this.mItemAdapter;
        if (adaptiveHomeItemAdapter != null && (recyclerView = this.mRecyclerView) != null) {
            recyclerView.setAdapter(adaptiveHomeItemAdapter);
            if (shouldUseStaggeredGridLayout(this.mContentCluster)) {
                this.mRecyclerView.setLayoutManager(new StaggeredGridLayoutManager(getScreenColumns(), 1));
            } else {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), getScreenColumns(), 1, false);
                this.mRecyclerView.setLayoutManager(gridLayoutManager);
                gridLayoutManager.setSpanSizeLookup(new ViewTypes.GridSpanLookup(this.mItemAdapter, getScreenColumns()));
            }
            setFullWidthType();
        }
    }

    private static boolean shouldUseStaggeredGridLayout(InnerjamCluster cluster) {
        int clusterDisplayType = cluster.getClusterDisplayType();
        if (clusterDisplayType == 3 || clusterDisplayType == 4) {
            return true;
        }
        return false;
    }

    private void setFullWidthType() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(4003);
        arrayList.add(2000);
        this.mRecyclerView.addItemDecoration(new AlwaysFullWidthItemDecoration(getResources(), arrayList));
    }

    protected void toggleEmptyScreenVisibility(boolean visible) {
        this.mEmptyScreen.root().setVisibility(visible ? 0 : 8);
        this.mRecyclerView.setVisibility(visible ? 8 : 0);
    }

    private int getScreenColumns() {
        return AdaptiveHomeUtils.getAdaptiveHomeScreenColumnCount(this.mContentCluster.getClusterDisplayType(), getResources());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class InnerjamPageLoaderManagerCallbacks implements LoaderManager.LoaderCallbacks<Cursor> {
        private InnerjamPageLoaderManagerCallbacks() {
        }

        @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
        public Loader<Cursor> onCreateLoader(int id, Bundle args) {
            Preconditions.checkState(id == 100);
            AdaptiveHomeModuleFragment.this.toggleEmptyScreenVisibility(true);
            if (TextUtils.isEmpty(AdaptiveHomeModuleFragment.this.mVersion)) {
                throw new IllegalStateException("adaptive home version must be non empty");
            }
            return new CursorLoader(AdaptiveHomeModuleFragment.this.getContext(), AdaptiveHomeContract.getHomeByVersion(ClientContextV1Proto.ClientType.ANDROID, AdaptiveHomeModuleFragment.this.mVersion), InnerjamDocumentBuilder.PROJECTION, null, null, null);
        }

        @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
        public void onLoadFinished(Loader<Cursor> loader, Cursor data) {
            Preconditions.checkState(loader.getId() == 100);
            if (AdaptiveHomeModuleFragment.this.getPreferences().isDownloadedOnlyMode()) {
                AdaptiveHomeModuleFragment.this.getBaseActivity().finish();
            } else if (data == null) {
                String valueOf = String.valueOf(AdaptiveHomeModuleFragment.this.mModuleToken);
                Log.w("ModuleFragment", valueOf.length() != 0 ? "we got null cursor for innerjam page with token ".concat(valueOf) : new String("we got null cursor for innerjam page with token "));
                AdaptiveHomeModuleFragment.this.getBaseActivity().finish();
            } else {
                InnerjamScreen newInstance = InnerjamScreen.newInstance(AdaptiveHomeModuleFragment.this.getContext(), ColumnIndexableCursor.newCursor(data));
                Preconditions.checkState(newInstance != null, "InnerjamScreen cannot be null");
                InnerjamPage page = newInstance.getPage(newInstance.getPageIndex(AdaptiveHomeModuleFragment.this.mModuleToken));
                boolean z = AdaptiveHomeModuleFragment.this.mInnerjamPage == null || !AdaptiveHomeModuleFragment.this.mInnerjamPage.equals(page);
                AdaptiveHomeModuleFragment.this.mInnerjamPage = page;
                boolean z2 = AdaptiveHomeModuleFragment.this.mInnerjamPage != null;
                String valueOf2 = String.valueOf(AdaptiveHomeModuleFragment.this.mModuleToken);
                Preconditions.checkState(z2, valueOf2.length() != 0 ? "Cannot find innerjamPage with module token: ".concat(valueOf2) : new String("Cannot find innerjamPage with module token: "));
                AdaptiveHomeModuleFragment adaptiveHomeModuleFragment = AdaptiveHomeModuleFragment.this;
                adaptiveHomeModuleFragment.mContentCluster = adaptiveHomeModuleFragment.mInnerjamPage.getClusterList().get(0);
                AdaptiveHomeModuleFragment.this.mBackground.bindHeaderView(AdaptiveHomeModuleFragment.this.mInnerjamPage);
                AdaptiveHomeModuleFragment.this.setUpAdapter(z);
                AdaptiveHomeModuleFragment.this.toggleEmptyScreenVisibility(false);
            }
        }

        @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Cursor> loader) {
            Preconditions.checkState(loader.getId() == 100);
        }
    }

    /* loaded from: classes2.dex */
    private class FullBleedConfigurator extends GenericRecyclerPhllConfigurator {
        protected FullBleedConfigurator(final AdaptiveHomeModuleFragment this$0, AdaptiveHomeModuleFragment fragment) {
            super(fragment.getBaseActivity());
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
            inflater.inflate(R.layout.adaptive_home_module_background, root);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean allowImmersiveBackground() {
            return true;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean alwaysUseFloatingBackground() {
            return false;
        }
    }
}
