package com.google.android.music.ui.songza;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.TextView;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.SituationRadiosContract;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.cardlib.layout.CuratedRadioPlayCard;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.ui.common.WindowInsetsListeningFragment;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class SituationStationsFragment extends BaseFragment implements LoaderManager.LoaderCallbacks<Cursor>, WindowInsetsListeningFragment {
    public static final String[] RADIO_PROJECTION = {"_id", "radio_name", "radio_description", "radio_art", "radio_seed_source_id", "radio_seed_source_type", "radio_source_id", "radio_art_composite_wide", "radio_content_type", "radio_content_category"};
    private CuratedRadiosRVAdapter mAdapter;
    private final DocumentMenuHandler.DocumentContextMenuDelegate mCardContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);
    MusicEventLogger mLogger;
    private Document mParentSituationDoc;
    MusicPreferences mPrefs;
    private RecyclerView mRecyclerView;
    private Document mSituationDoc;
    private SimpleArtView mSubSituationArtView;

    public static SituationStationsFragment newInstance(Document situationDoc, Document parentSituationDoc) {
        SituationStationsFragment situationStationsFragment = new SituationStationsFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("document", situationDoc);
        bundle.putParcelable("parent_document", parentSituationDoc);
        situationStationsFragment.setArguments(bundle);
        return situationStationsFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseFragment
    public void injectDependencies() {
        super.injectDependencies();
        if (this.mLogger == null) {
            this.mLogger = Factory.getMusicEventLogger(getContext());
        }
        if (this.mPrefs == null) {
            this.mPrefs = Factory.getMusicPreferences(getContext());
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        MusicPlayHeaderListLayout initializePlayHeaderListLayout = initializePlayHeaderListLayout(inflater, container, new SubSituationConfigurator(getBaseActivity()));
        ImmersiveModeUtils.setupTransparentGradientDelegate(this);
        Bundle arguments = getArguments();
        if (arguments == null || arguments.getParcelable("document") == null) {
            throw new IllegalArgumentException("SituationStationsFragment must be created with a situation Document");
        }
        this.mSituationDoc = (Document) arguments.getParcelable("document");
        this.mParentSituationDoc = (Document) arguments.getParcelable("parent_document");
        RecyclerView recyclerView = (RecyclerView) initializePlayHeaderListLayout.findViewById(R.id.curated_radio_rv);
        this.mRecyclerView = recyclerView;
        recyclerView.setHasFixedSize(true);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setSupportsChangeAnimations(true);
        this.mRecyclerView.setItemAnimator(defaultItemAnimator);
        SimpleArtView simpleArtView = (SimpleArtView) initializePlayHeaderListLayout.findViewById(R.id.situation_art);
        this.mSubSituationArtView = simpleArtView;
        simpleArtView.setAspectRatio(0.5625f);
        this.mSubSituationArtView.bind(this.mSituationDoc, ArtType.CONTAINER_HEADER);
        CuratedRadiosRVAdapter curatedRadiosRVAdapter = new CuratedRadiosRVAdapter(this);
        this.mAdapter = curatedRadiosRVAdapter;
        this.mRecyclerView.setAdapter(curatedRadiosRVAdapter);
        return initializePlayHeaderListLayout;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getBaseActivity().forceImmersiveMode();
        getLoaderManager().initLoader(0, null, this);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        return new CursorLoader(getActivity(), SituationRadiosContract.getRadioStationsUri(this.mSituationDoc.getSituationId()), RADIO_PROJECTION, null, null, null);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        this.mAdapter.swapCursor(cursor);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        this.mAdapter.swapCursor(null);
    }

    @Override // com.google.android.music.ui.common.WindowInsetsListeningFragment
    public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
        if (getMusicPhll() != null) {
            return getMusicPhll().dispatchApplyWindowInsets(insets);
        }
        return null;
    }

    /* loaded from: classes2.dex */
    private static final class SubSituationConfigurator extends MusicPlayHeaderListLayout.BaseConfigurator {
        public SubSituationConfigurator(BaseActivity activity) {
            super(activity);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
            inflater.inflate(R.layout.situation_header, root);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addContentView(LayoutInflater inflater, ViewGroup root) {
            inflater.inflate(R.layout.curated_radios_recycler_view, root);
            ((RecyclerView) root.findViewById(R.id.curated_radio_rv)).setLayoutManager(new LinearLayoutManager(this.mContext));
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getListViewId() {
            return R.id.curated_radio_rv;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean alwaysUseFloatingBackground() {
            return false;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean allowImmersiveBackground() {
            return true;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getStatusBarUnderlayColor() {
            return ViewUtils.underlayColor(this.mContext.getResources().getColor(R.color.music_banner_color), getStatusBarOverlayColor());
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getToolbarTitleMode() {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public class CuratedRadiosRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements View.OnClickListener {
        private Cursor mCursor;
        private SituationStationsFragment mFragment;

        public CuratedRadiosRVAdapter(SituationStationsFragment fragment) {
            this.mFragment = fragment;
            setHasStableIds(true);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            Cursor cursor = this.mCursor;
            if (cursor == null || cursor.getCount() == 0) {
                return 0;
            }
            return this.mCursor.getCount() + 1;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            if (position == 0) {
                return 0;
            }
            return 1;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            int itemViewType = holder.getItemViewType();
            if (itemViewType == 0) {
                SubSituationTitleViewHolder subSituationTitleViewHolder = (SubSituationTitleViewHolder) holder;
                subSituationTitleViewHolder.subSituationTitleView.setText(this.mFragment.mSituationDoc.getTitle());
                subSituationTitleViewHolder.situationDescriptionView.setText(this.mFragment.mSituationDoc.getDescription());
            } else if (itemViewType == 1) {
                PlayCardViewHolder playCardViewHolder = (PlayCardViewHolder) holder;
                playCardViewHolder.bind(createRadioDocument(position - 1), this.mFragment.mCardContextMenuDelegate, SituationStationsFragment.this.mParentSituationDoc == null ? SituationStationsFragment.this.mSituationDoc : SituationStationsFragment.this.mParentSituationDoc);
                SituationStationsFragment.this.mLogger.logCardImpressionAsync(playCardViewHolder.document);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            if (viewType != 0) {
                if (viewType == 1) {
                    PlayCardClusterMetadata.CardMetadata cardMetadata = PlayCardClusterMetadata.CARD_CURATED_RADIO;
                    CuratedRadioPlayCard curatedRadioPlayCard = (CuratedRadioPlayCard) LayoutInflater.from(parent.getContext()).inflate(cardMetadata.getLayoutId(), parent, false);
                    curatedRadioPlayCard.setOnClickListener(this);
                    curatedRadioPlayCard.setThumbnailAspectRatio(cardMetadata.getThumbnailAspectRatio());
                    return new PlayCardViewHolder(curatedRadioPlayCard, SituationStationsFragment.this.mLogger, SituationStationsFragment.this.mPrefs);
                }
                return null;
            }
            return new SubSituationTitleViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.situation_title_spacer, parent, false));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ContainerStartContext build;
            PlayCardViewHolder playCardViewHolder = (PlayCardViewHolder) view.getTag();
            Document document = SituationStationsFragment.this.mParentSituationDoc == null ? SituationStationsFragment.this.mSituationDoc : SituationStationsFragment.this.mParentSituationDoc;
            FragmentActivity activity = (FragmentActivity) this.mFragment.getActivity();
            Document document2 = playCardViewHolder.document;
            if (document == null) {
                build = null;
            } else {
                build = ContainerStartContext.builder().setTopLevelSituationId(document.getSituationId()).build();
            }
            new DocumentClickHandler(activity, document2, build, SituationStationsFragment.this.mLogger, SituationStationsFragment.this.mPrefs, PlaybackClient.getInstance(this.mFragment.getActivity())).onClick(view);
        }

        public void swapCursor(Cursor cursor) {
            this.mCursor = cursor;
            if (cursor != null && cursor.getCount() == 0) {
                AppNavigation.goListenNow(this.mFragment.getActivity());
            } else {
                notifyDataSetChanged();
            }
        }

        private Document createRadioDocument(int index) {
            Cursor cursor = this.mCursor;
            if (cursor == null || !cursor.moveToPosition(index)) {
                return null;
            }
            Document document = new Document();
            if (this.mCursor.getInt(8) == 2) {
                document.setType(Document.Type.PODCAST_PODLIST);
                document.setPodcastPodlistId(this.mCursor.isNull(4) ? null : this.mCursor.getString(4));
            } else {
                long j = this.mCursor.getLong(0);
                document.setType(Document.Type.RADIO);
                document.setId(j);
                if (!this.mCursor.isNull(3)) {
                    document.setArtUrl(this.mCursor.getString(3));
                }
                document.setRadioSeedId(this.mCursor.isNull(4) ? null : this.mCursor.getString(4));
                document.setRadioSeedType(this.mCursor.isNull(5) ? -1 : this.mCursor.getInt(5));
                document.setRadioRemoteId(this.mCursor.isNull(6) ? null : this.mCursor.getString(6));
                document.setRadioContentCategory(this.mCursor.isNull(9) ? null : this.mCursor.getString(9));
            }
            document.setPosition(index);
            document.setMainstageReason(7);
            if (!this.mCursor.isNull(1)) {
                document.setTitle(this.mCursor.getString(1));
            }
            if (!this.mCursor.isNull(2)) {
                document.setDescription(this.mCursor.getString(2));
            }
            document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.LISTEN_NOW);
            document.setCollectionId("listen_now_concierge_3");
            if (!this.mCursor.isNull(7)) {
                document.setCompositeWideArtUrl(this.mCursor.getString(7));
            }
            return document;
        }
    }

    /* loaded from: classes2.dex */
    private static class SubSituationTitleViewHolder extends RecyclerView.ViewHolder {
        final TextView situationDescriptionView;
        final TextView subSituationTitleView;

        public SubSituationTitleViewHolder(View itemView) {
            super(itemView);
            this.subSituationTitleView = (TextView) itemView.findViewById(R.id.situation_title);
            this.situationDescriptionView = (TextView) itemView.findViewById(R.id.situation_description);
        }
    }
}
