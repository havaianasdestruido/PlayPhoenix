package com.google.android.music.ui.mylibrary;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Toast;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.AlbumList;
import com.google.android.music.medialist.ArtistAlbumList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.NautilusArtistAlbumList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.Store;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.Cluster;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.PlayTrackDocumentsClickListener;
import com.google.android.music.ui.cardlib.ContainerMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.cardlib.model.ExploreDocumentClusterBuilder;
import com.google.android.music.ui.cardlib.model.VideoDocumentClusterBuilder;
import com.google.android.music.ui.common.ClusterAdapter;
import com.google.android.music.ui.common.GenericRecyclerPhllConfigurator;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.ui.common.MediaListRecyclerFragment;
import com.google.android.music.ui.common.PortraitAndNotTabletFullWidthItemDecoration;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.common.WindowInsetsListeningFragment;
import com.google.android.music.ui.common.viewholders.GenericAnimatedViewHolder;
import com.google.android.music.ui.playback.PlaybackUtils;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class ArtistContainerFragment extends MediaListRecyclerFragment implements WindowInsetsListeningFragment {
    private AlbumList mAlbumList;
    private SegmentedRecyclerAdapter.AdapterSegment mAllAlbumsAdapter;
    private String mArtistName;
    private ArtistSongList mArtistSongList;
    private SegmentedRecyclerAdapter.AdapterSegment mContainerHeaderSegment;
    private ArtistContainerHeaderView mContainerHeaderView;
    private ArtistContainerImageView mContainerImageView;
    private ContainerMetadata mContainerMetadata;
    private SegmentedRecyclerAdapter.AdapterSegment mMyAlbumsAdapter;
    private NautilusArtistSongList mNautilusArtistSongList;
    private SegmentedRecyclerAdapter.AdapterSegment mRelatedArtistsAdapter;
    private SegmentedRecyclerAdapter.AdapterSegment mTopSongsAdapter;
    private SegmentedRecyclerAdapter.AdapterSegment mVideosAdapter;
    private final float HEADER_RATIO_FOR_WIDE_ART = 0.75f;
    private long mArtistId = -1;
    private String mArtistMetajamId = null;

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected void init() {
        Bundle arguments = getArguments();
        final AlbumList albumList = (AlbumList) arguments.getParcelable("AlbumList");
        final String string = arguments.getString("albumMetajamId");
        final boolean z = arguments.getBoolean("autoplay", false);
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.ArtistContainerFragment.1
            final Context mContext;
            boolean mSuccess;

            {
                this.mContext = ArtistContainerFragment.this.getContext();
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mSuccess = ArtistContainerFragment.this.getData(this.mContext, albumList, string);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!MusicUtils.isContextValid(this.mContext)) {
                    return;
                }
                if (!this.mSuccess) {
                    Toast.makeText(this.mContext, ArtistContainerFragment.this.getResources().getString(R.string.artist_information_fetch_failure), 0).show();
                    ArtistContainerFragment.this.getActivity().finish();
                    return;
                }
                ArtistContainerFragment.this.startLoading(false);
                ArtistContainerFragment.this.mContainerImageView.setAlbumList(ArtistContainerFragment.this.mAlbumList);
                if (z) {
                    if ((albumList instanceof NautilusArtistAlbumList) && ArtistContainerFragment.this.mNautilusArtistSongList != null) {
                        PlaybackUtils.playArtistShuffle(this.mContext, ArtistContainerFragment.this.mNautilusArtistSongList, ArtistContainerFragment.this.getPreferences());
                    } else if ((albumList instanceof ArtistAlbumList) && ArtistContainerFragment.this.mArtistSongList != null) {
                        PlaybackUtils.playArtistShuffle(this.mContext, ArtistContainerFragment.this.mArtistSongList, ArtistContainerFragment.this.getPreferences());
                    }
                    ArtistContainerFragment.this.getArguments().putBoolean("autoplay", false);
                }
            }
        });
        createSegmentedAdapter();
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ImmersiveModeUtils.setupTransparentGradientDelegate(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public void startLoading(boolean restore) {
        addSegments();
        super.startLoading(restore);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public void configureRecyclerView() {
        super.configureRecyclerView();
        ArrayList arrayList = new ArrayList();
        arrayList.add(2003);
        getRecyclerView().addItemDecoration(new PortraitAndNotTabletFullWidthItemDecoration(getResources(), arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getData(Context context, AlbumList albumList, String albumMetajamId) {
        ColumnIndexableCursor columnIndexableCursor;
        ColumnIndexableCursor columnIndexableCursor2 = null;
        String string = null;
        if (!TextUtils.isEmpty(albumMetajamId)) {
            try {
                columnIndexableCursor = MusicUtils.query(context, AlbumContract.getNautilusAlbumsUri(albumMetajamId), new String[]{"ArtistMetajamId", "album_artist"}, null, null, null);
                if (columnIndexableCursor != null) {
                    try {
                        if (columnIndexableCursor.moveToFirst()) {
                            this.mArtistMetajamId = columnIndexableCursor.isNull("ArtistMetajamId") ? null : columnIndexableCursor.getString("ArtistMetajamId");
                            this.mArtistName = columnIndexableCursor.isNull("album_artist") ? null : columnIndexableCursor.getString("album_artist");
                        }
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.safeClose(columnIndexableCursor);
                        throw th;
                    }
                }
                IOUtils.safeClose(columnIndexableCursor);
                if (TextUtils.isEmpty(this.mArtistMetajamId)) {
                    return false;
                }
                this.mAlbumList = new NautilusArtistAlbumList(this.mArtistMetajamId, this.mArtistName);
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
                columnIndexableCursor = null;
            }
        } else if (albumList == null) {
            return false;
        } else {
            this.mArtistName = albumList.getName(context);
            this.mAlbumList = albumList;
        }
        ContainerMetadata containerMetadata = new ContainerMetadata();
        this.mContainerMetadata = containerMetadata;
        containerMetadata.primaryTitle = this.mArtistName;
        AlbumList albumList2 = this.mAlbumList;
        if (albumList2 instanceof NautilusArtistAlbumList) {
            this.mArtistId = Store.canonicalizeAndGenerateId(TagNormalizer.getDefaultInstance(), this.mArtistName).first.longValue();
            this.mArtistMetajamId = ((NautilusArtistAlbumList) albumList2).getNautilusId();
            this.mNautilusArtistSongList = new NautilusArtistSongList(this.mArtistMetajamId, this.mArtistName);
        } else if (albumList2 instanceof ArtistAlbumList) {
            long artistId = albumList2.getArtistId(context);
            this.mArtistId = artistId;
            if (artistId > 0) {
                try {
                    ColumnIndexableCursor query = MusicUtils.query(context, ArtistContract.getArtistsUri(albumList.getArtistId(context)), new String[]{"ArtistMetajamId"}, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                if (!query.isNull(0)) {
                                    string = query.getString(0);
                                }
                                this.mArtistMetajamId = string;
                            }
                        } catch (Throwable th) {
                            columnIndexableCursor2 = query;
                            IOUtils.safeClose(columnIndexableCursor2);
                            throw th;
                        }
                    }
                    IOUtils.safeClose(query);
                    if (!TextUtils.isEmpty(this.mArtistMetajamId)) {
                        this.mNautilusArtistSongList = new NautilusArtistSongList(this.mArtistMetajamId, this.mArtistName);
                    }
                } catch (Throwable th4) {
                    /* JADX unused: th = th4; */
                }
            }
            this.mArtistSongList = new ArtistSongList(this.mArtistId, this.mArtistName, 0, true);
        }
        return (TextUtils.isEmpty(this.mArtistMetajamId) && this.mArtistId == -1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public int[] getSegmentIds() {
        ArrayList<Integer> arrayList = new ArrayList();
        arrayList.add(100);
        if (!TextUtils.isEmpty(this.mArtistMetajamId) && getPreferences().isNautilusEnabled()) {
            arrayList.add(102);
            arrayList.add(103);
        }
        arrayList.add(101);
        if (!TextUtils.isEmpty(this.mArtistMetajamId) && getPreferences().isNautilusEnabled()) {
            arrayList.add(104);
        }
        if (!TextUtils.isEmpty(this.mArtistMetajamId) && Feature.get().isYouTubeContentAvailableAndNotCasting(getActivity())) {
            arrayList.add(105);
        }
        int[] iArr = new int[arrayList.size()];
        int i = 0;
        for (Integer num : arrayList) {
            iArr[i] = num.intValue();
            i++;
        }
        return iArr;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean hasPhll() {
        return true;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MusicPlayHeaderListLayout.BaseConfigurator getPhllConfigurator() {
        return new ArtistPhllConfigurator(getBaseActivity());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment, android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> cursorLoader, Cursor cursor) {
        super.onLoadFinished(cursorLoader, cursor);
    }

    @Override // com.google.android.music.ui.common.WindowInsetsListeningFragment
    public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
        if (getMusicPhll() != null) {
            return getMusicPhll().dispatchApplyWindowInsets(insets);
        }
        return null;
    }

    /* loaded from: classes2.dex */
    private class ArtistPhllConfigurator extends GenericRecyclerPhllConfigurator {
        private ArtistPhllConfigurator(BaseActivity activity) {
            super(activity);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
            View inflate = inflater.inflate(R.layout.artist_header, root, true);
            ArtistContainerFragment.this.mContainerImageView = (ArtistContainerImageView) inflate.findViewById(R.id.artist_header_root);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getHeaderShadowMode() {
            return 0;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getToolbarTitleMode() {
            return 0;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        public int getHeaderHeight() {
            if (Build.VERSION.SDK_INT >= 21) {
                return calculateHeaderImageViewHeight() - ArtistContainerFragment.this.getResources().getDimensionPixelSize(R.dimen.play_header_list_banner_height);
            }
            return calculateHeaderImageViewHeight();
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean alwaysUseFloatingBackground() {
            return false;
        }

        private int calculateHeaderImageViewHeight() {
            Point point = new Point();
            ArtistContainerFragment.this.getActivity().getWindowManager().getDefaultDisplay().getSize(point);
            float f = point.x * 0.5f;
            if (ArtistContainerFragment.this.getPreferences().isTabletMusicExperience() || MusicUtils.isLandscape(ArtistContainerFragment.this.getActivity())) {
                f *= 0.75f;
            }
            return (int) f;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean allowImmersiveBackground() {
            return true;
        }

        @Override // com.google.android.music.ui.common.GenericRecyclerPhllConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getStatusBarUnderlayColor() {
            return ViewUtils.underlayColor(this.mContext.getResources().getColor(R.color.music_banner_color), getStatusBarOverlayColor());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        switch (id) {
            case 100:
                return null;
            case 101:
                return AlbumsRecyclerAdapter.PROJECTION;
            case 102:
                return ExploreDocumentClusterBuilder.SONG_COLUMNS;
            case 103:
                return ExploreDocumentClusterBuilder.ALBUM_COLUMNS;
            case 104:
                return ExploreDocumentClusterBuilder.ARTIST_COLUMNS;
            case 105:
                return VideoDocumentClusterBuilder.SONG_COLUMNS;
            default:
                StringBuilder sb = new StringBuilder(45);
                sb.append("Invalid loader id for projection: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        if (id == 101) {
            return new ArtistAlbumList(this.mArtistId, this.mArtistName, true);
        }
        return null;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected Loader<Cursor> createLoaderForNonMediaListAdapter(int id, String[] projection) {
        switch (id) {
            case 102:
                return new CursorLoader(getActivity(), ArtistContract.getTopSongsByArtistUri(this.mArtistMetajamId), projection, null, null, null);
            case 103:
                return new CursorLoader(getActivity(), ArtistContract.getAlbumsByNautilusArtistsUri(this.mArtistMetajamId), projection, null, null, null);
            case 104:
                return new CursorLoader(getActivity(), ArtistContract.getRelatedArtistsUri(this.mArtistMetajamId), projection, null, null, null);
            case 105:
                return new CursorLoader(getActivity(), ArtistContract.addHasVideoParam(ArtistContract.getTopSongsByArtistUri(this.mArtistMetajamId)), projection, null, null, null);
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Invalid loader id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id) {
        switch (id) {
            case 100:
                return getContainerHeaderSegment();
            case 101:
                return getMyAlbumsAdapter();
            case 102:
                return getTopSongsAdapter();
            case 103:
                return getAllAlbumsAdapter();
            case 104:
                return getRelatedArtistsAdapter();
            case 105:
                return getVideosAdapter();
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Invalid loader id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    private SegmentedRecyclerAdapter.AdapterSegment getContainerHeaderSegment() {
        if (this.mContainerHeaderSegment == null) {
            this.mContainerHeaderSegment = new ContainerHeaderSegment();
        }
        return this.mContainerHeaderSegment;
    }

    private SegmentedRecyclerAdapter.AdapterSegment getMyAlbumsAdapter() {
        String string = getString(R.string.in_my_library_title);
        DocumentMenuHandler.DocumentContextMenuDelegate documentContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);
        if (this.mMyAlbumsAdapter == null) {
            this.mMyAlbumsAdapter = new MyAlbumsAdapter(getActivity(), string, documentContextMenuDelegate);
        }
        return this.mMyAlbumsAdapter;
    }

    private SegmentedRecyclerAdapter.AdapterSegment getAllAlbumsAdapter() {
        if (this.mAllAlbumsAdapter == null) {
            this.mAllAlbumsAdapter = new AllAlbumsAdapter(this);
        }
        return this.mAllAlbumsAdapter;
    }

    private SegmentedRecyclerAdapter.AdapterSegment getTopSongsAdapter() {
        if (this.mTopSongsAdapter == null) {
            this.mTopSongsAdapter = new TopSongsAdapter(this);
        }
        return this.mTopSongsAdapter;
    }

    private SegmentedRecyclerAdapter.AdapterSegment getRelatedArtistsAdapter() {
        if (this.mRelatedArtistsAdapter == null) {
            this.mRelatedArtistsAdapter = new RelatedArtistsAdapter(this);
        }
        return this.mRelatedArtistsAdapter;
    }

    private SegmentedRecyclerAdapter.AdapterSegment getVideosAdapter() {
        if (this.mVideosAdapter == null) {
            this.mVideosAdapter = new VideosAdapter(this);
        }
        return this.mVideosAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ContainerHeaderSegment implements SegmentedRecyclerAdapter.AdapterSegment {
        private ContainerHeaderSegment() {
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getItemViewType(int position) {
            return 2003;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentStartIndex() {
            return 0;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentLength() {
            return 1;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void registerAdapterSegmentObserver(SegmentedRecyclerAdapter.AdapterSegmentObserver observer) {
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void unregisterAdapterSegmentObserver(SegmentedRecyclerAdapter.AdapterSegmentObserver observer) {
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return 100;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void bind(RecyclerView.ViewHolder holder, int position) {
            ArtistContainerFragment.this.mContainerHeaderView = (ArtistContainerHeaderView) ((GenericAnimatedViewHolder) holder).itemView;
            ArtistContainerFragment.this.mContainerHeaderView.setContainerMetadata(ArtistContainerFragment.this.mContainerMetadata);
            ArtistContainerFragment.this.mContainerHeaderView.setNautilusArtistSongList(ArtistContainerFragment.this.mNautilusArtistSongList);
            ArtistContainerFragment.this.mContainerHeaderView.setArtistSongList(ArtistContainerFragment.this.mArtistSongList);
            if (TextUtils.isEmpty(ArtistContainerFragment.this.mArtistMetajamId)) {
                ArtistContainerFragment.this.mContainerHeaderView.DisableRadioAndShare();
            }
            fetchAndPopulateArtistDescription();
        }

        private void fetchAndPopulateArtistDescription() {
            if (TextUtils.isEmpty(ArtistContainerFragment.this.mArtistMetajamId) || ArtistContainerFragment.this.getPreferences().isDownloadedOnlyMode() || !ArtistContainerFragment.this.getNetworkConnectivityMonitor().isConnected()) {
                return;
            }
            final Context applicationContext = ArtistContainerFragment.this.getActivity().getApplicationContext();
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.ArtistContainerFragment.ContainerHeaderSegment.1
                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    ArtistContainerFragment.getDescriptionForArtist(applicationContext, ArtistContainerFragment.this.mArtistMetajamId, ArtistContainerFragment.this.mContainerMetadata);
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    if (ArtistContainerFragment.this.getBaseActivity() != null && !ArtistContainerFragment.this.getBaseActivity().isActivityDestroyed()) {
                        ArtistContainerFragment.this.mContainerHeaderView.setContainerMetadata(ArtistContainerFragment.this.mContainerMetadata);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class MyAlbumsAdapter extends AlbumsRecyclerAdapter {
        MyAlbumsAdapter(Context context, String title, PlayCardView.ContextMenuDelegate menuDelegate) {
            super(context, title, menuDelegate);
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapterWithFakeCard
        protected Document getFakeDocument() {
            Document document = new Document();
            document.setType(Document.Type.ALL_SONGS_ARTIST);
            document.setId(ArtistContainerFragment.this.mArtistId);
            document.setArtistId(ArtistContainerFragment.this.mArtistId);
            document.setArtistName(ArtistContainerFragment.this.mArtistName);
            document.setTitle(ArtistContainerFragment.this.mArtistName);
            document.setSubTitle(ArtistContainerFragment.this.getActivity().getString(R.string.songs_all));
            return document;
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapterWithFakeCard
        protected boolean showFakeCard() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AllAlbumsAdapter extends ClusterAdapter {
        private AllAlbumsAdapter(MediaListRecyclerFragment fragment) {
            super(fragment);
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            return ExploreDocumentClusterBuilder.getAlbumDocument(cursor);
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter, com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 104;
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter
        protected Cluster createCluster(Cursor cursor) {
            return ArtistContainerFragment.this.getClusterInfo(2, cursor);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return 103;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class TopSongsAdapter extends ClusterAdapter {
        private TopSongsAdapter(MediaListRecyclerFragment fragment) {
            super(fragment);
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            return ExploreDocumentClusterBuilder.getTrackDocument(cursor);
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter, com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 109;
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter
        protected Cluster createCluster(Cursor cursor) {
            return ArtistContainerFragment.this.getClusterInfo(1, cursor);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return 102;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class RelatedArtistsAdapter extends ClusterAdapter {
        private RelatedArtistsAdapter(MediaListRecyclerFragment fragment) {
            super(fragment);
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            return ExploreDocumentClusterBuilder.getArtistDocument(cursor);
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter, com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 107;
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter
        protected Cluster createCluster(Cursor cursor) {
            return ArtistContainerFragment.this.getClusterInfo(3, cursor);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return 104;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class VideosAdapter extends ClusterAdapter {
        private VideosAdapter(MediaListRecyclerFragment fragment) {
            super(fragment);
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            return VideoDocumentClusterBuilder.getVideoDocument(cursor, false);
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter, com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 110;
        }

        @Override // com.google.android.music.ui.common.ClusterAdapter
        protected Cluster createCluster(Cursor cursor) {
            return ArtistContainerFragment.this.getClusterInfo(4, cursor);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return 105;
        }
    }

    public static ArtistContainerFragment newInstance(AlbumList albumlist, boolean autoPlay) {
        Preconditions.checkNotNull(albumlist, "albumList should not be null");
        ArtistContainerFragment artistContainerFragment = new ArtistContainerFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("AlbumList", albumlist);
        bundle.putBoolean("autoplay", autoPlay);
        artistContainerFragment.setArguments(bundle);
        return artistContainerFragment;
    }

    public static ArtistContainerFragment newInstance(String albumMetajamId) {
        Preconditions.checkArgument(!TextUtils.isEmpty(albumMetajamId), "albumMetajamId should not be null");
        ArtistContainerFragment artistContainerFragment = new ArtistContainerFragment();
        Bundle bundle = new Bundle();
        bundle.putString("albumMetajamId", albumMetajamId);
        artistContainerFragment.setArguments(bundle);
        return artistContainerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Cluster getClusterInfo(int groupType, Cursor cursor) {
        String str;
        int i;
        int i2;
        PlayCardClusterMetadata.CardMetadata cardMetadata;
        ContainerDescriptor containerDescriptor;
        ArrayList<Document> arrayList;
        Document.Type type;
        PlayTrackDocumentsClickListener playTrackDocumentsClickListener;
        int screenColumns = getScreenColumns();
        int integer = getResources().getInteger(R.integer.small_card_columns);
        if (groupType == 1) {
            String string = getResources().getString(R.string.top_songs_title);
            PlayCardClusterMetadata.CardMetadata cardMetadata2 = PlayCardClusterMetadata.CARD_ROW;
            int integer2 = getResources().getInteger(R.integer.track_cluster_columns);
            int integer3 = getResources().getInteger(R.integer.track_cluster_rows);
            ArrayList<Document> buildTrackDocumentList = ExploreDocumentClusterBuilder.buildTrackDocumentList(cursor);
            Document.Type type2 = Document.Type.TRACK;
            ContainerDescriptor newTopSongsArtistDescriptor = ContainerDescriptor.newTopSongsArtistDescriptor(this.mArtistMetajamId, this.mArtistName);
            str = string;
            i = integer2;
            i2 = integer3;
            cardMetadata = cardMetadata2;
            containerDescriptor = newTopSongsArtistDescriptor;
            arrayList = buildTrackDocumentList;
            type = type2;
            playTrackDocumentsClickListener = new PlayTrackDocumentsClickListener(buildTrackDocumentList, newTopSongsArtistDescriptor);
        } else if (groupType == 2) {
            String string2 = getResources().getString(R.string.all_albums_title);
            str = string2;
            i = screenColumns;
            i2 = integer;
            cardMetadata = PlayCardClusterMetadata.CARD_SMALL_WRAPPED;
            playTrackDocumentsClickListener = null;
            containerDescriptor = null;
            arrayList = ExploreDocumentClusterBuilder.buildAlbumDocumentList(cursor);
            type = Document.Type.ALBUM;
        } else if (groupType == 3) {
            String string3 = getResources().getString(R.string.related_artists_title);
            str = string3;
            i = screenColumns;
            i2 = integer;
            cardMetadata = PlayCardClusterMetadata.CARD_SMALL_2x1;
            playTrackDocumentsClickListener = null;
            containerDescriptor = null;
            arrayList = ExploreDocumentClusterBuilder.buildArtistDocumentList(cursor);
            type = Document.Type.ARTIST;
        } else if (groupType == 4) {
            String string4 = getString(R.string.videos_cluster_title);
            str = string4;
            i = screenColumns;
            i2 = integer;
            cardMetadata = PlayCardClusterMetadata.CARD_VIDEO_THUMBNAIL;
            playTrackDocumentsClickListener = null;
            containerDescriptor = null;
            arrayList = VideoDocumentClusterBuilder.buildVideoDocumentList(cursor, false);
            type = Document.Type.VIDEO;
        } else {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Unexpected type value:");
            sb.append(groupType);
            throw new IllegalStateException(sb.toString());
        }
        return new Cluster(getActivity(), cardMetadata, str, null, arrayList, type, i, i2, playTrackDocumentsClickListener, containerDescriptor, PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION, null);
    }

    public static ContainerMetadata getDescriptionForArtist(Context context, String artistMetajamId, ContainerMetadata metadata) {
        ColumnIndexableCursor columnIndexableCursor;
        if (metadata == null) {
            metadata = new ContainerMetadata();
        }
        String str = null;
        try {
            columnIndexableCursor = MusicUtils.query(context, ArtistContract.getNautilusArtistsUri(artistMetajamId), new String[]{"description", "artist_description_attr_license_title", "artist_description_attr_license_url", "artist_description_attr_source_title", "artist_description_attr_source_url"}, null, null, null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst()) {
                        metadata.description = columnIndexableCursor.isNull(0) ? null : columnIndexableCursor.getString(0);
                        metadata.descriptionAttrLicenseTitle = columnIndexableCursor.isNull(1) ? null : columnIndexableCursor.getString(1);
                        metadata.descriptionAttrLicenseUrl = columnIndexableCursor.isNull(2) ? null : columnIndexableCursor.getString(2);
                        metadata.descriptionAttrSourceTitle = columnIndexableCursor.isNull(3) ? null : columnIndexableCursor.getString(3);
                        if (!columnIndexableCursor.isNull(4)) {
                            str = columnIndexableCursor.getString(4);
                        }
                        metadata.descriptionAttrSourceUrl = str;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return metadata;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return null;
    }
}
