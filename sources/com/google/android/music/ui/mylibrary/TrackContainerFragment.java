package com.google.android.music.ui.mylibrary;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.content.Loader;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.ListView;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.PodcastEpisodeList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.medialist.ThumbsUpSongList;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.BaseTrackListFragment;
import com.google.android.music.ui.BaseTrackListView;
import com.google.android.music.ui.Cluster;
import com.google.android.music.ui.ContainerPlayHeaderListLayout;
import com.google.android.music.ui.MusicFragment;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.PlayableObjectListAdapter;
import com.google.android.music.ui.TrackListAdapter;
import com.google.android.music.ui.cardlib.PlayCardClusterView;
import com.google.android.music.ui.cardlib.TrackContainerMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardHeap;
import com.google.android.music.ui.cardlib.model.VideoDocumentClusterBuilder;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.ui.common.MediaListCursorAdapter;
import com.google.android.music.ui.common.MediaListCursorLoader;
import com.google.android.music.ui.common.WindowInsetsListeningFragment;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.TypefaceUtil;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class TrackContainerFragment extends BaseTrackListFragment implements MusicFragment, WindowInsetsListeningFragment {
    private String mAlbumMetajamId;
    private boolean mAutoPlay;
    private Document mContainerDocument;
    private TrackContainerMetadata mDetailsMetadata;
    private TrackContainerHeaderBg mHeaderBg;
    private PlayableObjectContainerHeaderView mMaterialHeader;
    private ContainerPlayHeaderListLayout mPlayHeaderListLayout;
    private SongList mSongList;
    private ContentObserver mSongListMetadataObserver;
    private BaseTrackListView mTrackList;
    private PlayCardClusterView mVideoCluster;
    private View mView;
    private PlayCardHeap mCardHeap = new PlayCardHeap();
    private long mAlbumId = -1;
    private long mHighlightTrackSongId = -1;
    private String mHighlightTrackMetajamId = null;

    protected abstract PlayableObjectContainerHeaderView getHeaderView(LayoutInflater inflater);

    protected abstract PlayableObjectListAdapter instantiateAdapter();

    protected abstract PlayableObjectListAdapter instantiateAdapter(Cursor cursor);

    @Override // com.google.android.music.ui.common.ImmersiveModeUtils.ImmersiveGradientFragment
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    public static TrackContainerFragment newInstance(SongList songlist, Document doc, long highlightTrackSongId, String highlightTrackMetajamId, boolean autoPlay) {
        TrackContainerFragment trackList;
        Preconditions.checkNotNull(songlist);
        if (songlist instanceof PodcastEpisodeList) {
            trackList = new PodcastEpisodeContainerFragment();
        } else {
            trackList = new TrackList();
        }
        trackList.init(songlist, doc, songlist.getProjection(), false, highlightTrackSongId, highlightTrackMetajamId, autoPlay);
        trackList.saveMediaListAsArguments();
        return trackList;
    }

    private void init(SongList songList, Document doc, String[] projection, boolean async, long highlightTrackSongId, String highlightTrackMetajamId, boolean autoPlay) {
        super.init(songList, projection, async);
        this.mHighlightTrackSongId = highlightTrackSongId;
        this.mHighlightTrackMetajamId = highlightTrackMetajamId;
        this.mContainerDocument = doc;
        this.mAutoPlay = autoPlay;
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putParcelable("document", this.mContainerDocument);
    }

    @Override // com.google.android.music.ui.BaseTrackListFragment, com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        SongList songList = (SongList) getMediaList();
        this.mSongList = songList;
        if (songList == null) {
            Log.wtf("TrackContainerFragment", "Fragment was not initialized with a songlist. Abort.");
            return null;
        }
        View inflate = inflater.inflate(R.layout.material_container_main, container, false);
        this.mView = inflate;
        ContainerPlayHeaderListLayout containerPlayHeaderListLayout = (ContainerPlayHeaderListLayout) inflate.findViewById(R.id.play_header_list);
        this.mPlayHeaderListLayout = containerPlayHeaderListLayout;
        containerPlayHeaderListLayout.initialize(new ContainerConfigurator(getBaseActivity()), getBaseActivity(), getPreferences());
        ImmersiveModeUtils.setupTransparentGradientDelegate(this);
        TrackContainerHeaderBg trackContainerHeaderBg = (TrackContainerHeaderBg) this.mPlayHeaderListLayout.findViewById(R.id.container_bg);
        this.mHeaderBg = trackContainerHeaderBg;
        trackContainerHeaderBg.setSongList(this.mSongList);
        if (savedInstanceState != null && this.mContainerDocument == null) {
            this.mContainerDocument = (Document) savedInstanceState.getParcelable("document");
        }
        this.mHeaderBg.setContainerDocument(this.mContainerDocument);
        BaseTrackListView baseTrackListView = (BaseTrackListView) this.mPlayHeaderListLayout.findViewById(R.id.fragment_list);
        this.mTrackList = baseTrackListView;
        baseTrackListView.setDivider(null);
        this.mTrackList.disableFlingRemove();
        this.mTrackList.setImportantForAccessibility(2);
        PlayableObjectContainerHeaderView headerView = getHeaderView(inflater);
        this.mMaterialHeader = headerView;
        headerView.setClickable(false);
        this.mMaterialHeader.setFragment(this);
        this.mMaterialHeader.setup(this.mSongList, this.mContainerDocument);
        this.mTrackList.setClipChildren(false);
        this.mTrackList.addHeaderView(this.mMaterialHeader, null, false);
        this.mTrackList.setFastScrollEnabled(false);
        addUpsellIfNeeded(this.mMaterialHeader);
        if (this.mSongList.hasMetaData()) {
            final Context applicationContext = getActivity().getApplicationContext();
            this.mSongListMetadataObserver = new ContentObserver(new Handler()) { // from class: com.google.android.music.ui.mylibrary.TrackContainerFragment.1
                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange) {
                    MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.TrackContainerFragment.1.1
                        @Override // com.google.android.music.utils.async.AsyncRunner
                        public void backgroundTask() {
                            TrackContainerFragment.this.mSongList.refreshMetaData(applicationContext);
                        }

                        @Override // com.google.android.music.utils.async.AsyncRunner
                        public void taskCompleted() {
                            if (TrackContainerFragment.this.getActivity() != null && TrackContainerFragment.this.isVisible()) {
                                TrackContainerFragment.this.asyncPopulateContainerMetadata();
                            }
                        }
                    });
                }
            };
            this.mSongList.registerMetaDataObserver(getActivity(), this.mSongListMetadataObserver);
        }
        asyncPopulateContainerMetadata();
        return this.mView;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.ui.common.MediaListFragment, android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        int i;
        if ((cursor == null || cursor.getCount() == 0) && shouldCheckPlaylistId()) {
            showPlaylistNotFoundDialog();
            return;
        }
        if (loader.getId() == 100) {
            if (cursor == null) {
                return;
            }
            populateVideoCluster(cursor);
        } else {
            super.onLoadFinished(loader, cursor);
            if ((this.mHighlightTrackSongId != -1 || !TextUtils.isEmpty(this.mHighlightTrackMetajamId)) && cursor != null) {
                int columnIndex = cursor.getColumnIndex("Nid");
                int columnIndex2 = cursor.getColumnIndex("SongId");
                if (columnIndex != -1 && columnIndex2 != -1) {
                    while (cursor.moveToNext()) {
                        boolean z = true;
                        boolean z2 = (columnIndex == -1 || cursor.isNull(columnIndex) || !cursor.getString(columnIndex).equals(this.mHighlightTrackMetajamId)) ? false : true;
                        z = (columnIndex2 == -1 || cursor.isNull(columnIndex2) || this.mHighlightTrackSongId != cursor.getLong(columnIndex2)) ? false : false;
                        if (!z2) {
                            if (z) {
                            }
                        }
                        this.mTrackList.scrollToPositionAsCentered(cursor.getPosition());
                        i = cursor.getPosition();
                    }
                }
                i = -1;
                cursor.moveToPosition(-1);
            } else {
                i = -1;
            }
            if (this.mAutoPlay) {
                PlaybackClient.getInstance(getActivity()).playSongList(this.mSongList, i);
                this.mAutoPlay = false;
            }
        }
        this.mMaterialHeader.setCursor(cursor);
        this.mHeaderBg.setCursor(cursor);
    }

    private boolean shouldCheckPlaylistId() {
        return getArguments().getBoolean("checkPlaylistId", false);
    }

    private void showPlaylistNotFoundDialog() {
        new AlertDialog.Builder(getActivity()).setTitle(R.string.track_container_playlist_invalid_title).setMessage(R.string.track_container_playlist_invalid_message).setPositiveButton(17039370, (DialogInterface.OnClickListener) null).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.google.android.music.ui.mylibrary.TrackContainerFragment.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                AppNavigation.showMyLibraryScreen(TrackContainerFragment.this.getActivity(), 0);
                TrackContainerFragment.this.getActivity().finish();
            }
        }).create().show();
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        PlayCardClusterView playCardClusterView = this.mVideoCluster;
        if (playCardClusterView != null) {
            playCardClusterView.createContent();
        }
        this.mHeaderBg.onStart();
    }

    @Override // com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onStop() {
        this.mHeaderBg.onStop();
        super.onStop();
    }

    @Override // com.google.android.music.ui.BaseTrackListFragment, com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (this.mSongListMetadataObserver != null) {
            this.mSongList.unregisterMetaDataObserver(getActivity(), this.mSongListMetadataObserver);
            this.mSongListMetadataObserver = null;
        }
        super.onDestroyView();
    }

    private void addUpsellIfNeeded(PlayableObjectContainerHeaderView headerView) {
        View findViewById;
        if (!(this.mSongList instanceof ThumbsUpSongList) || !getPreferences().isWoodstockUserAndEligibleForSubscription() || (findViewById = headerView.findViewById(R.id.thumbs_up_upsell)) == null) {
            return;
        }
        Button button = (Button) findViewById.findViewById(R.id.upsell_button);
        TypefaceUtil.setMediumOrBold(button);
        button.setText(ConfigUtils.getUpsellThumbsUpMessage(getActivity()));
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.TrackContainerFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                TutorialUtils.launchUpsell((Activity) TrackContainerFragment.this.getActivity(), SignupNavigationContext.UPSELL_THUMBS_UP, false);
            }
        });
        findViewById.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncPopulateContainerMetadata() {
        final Context applicationContext = getActivity().getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.TrackContainerFragment.4
            private Document mMetadataDocument;
            private TrackContainerMetadata mSavedMetadata = null;
            private final SongList mSavedSongList;

            {
                this.mSavedSongList = TrackContainerFragment.this.mSongList;
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mSavedMetadata = TrackContainerMetadata.create(applicationContext, this.mSavedSongList);
                if (TrackContainerFragment.this.mContainerDocument == null) {
                    this.mMetadataDocument = this.mSavedSongList.makeDocument(applicationContext);
                    if (!TextUtils.isEmpty(this.mSavedMetadata.profileImageUrl)) {
                        this.mMetadataDocument.setProfilePhotoUrl(this.mSavedMetadata.profileImageUrl);
                    }
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (TrackContainerFragment.this.mSongList != this.mSavedSongList || !FragmentUtils.isFragmentViewValid(TrackContainerFragment.this)) {
                    return;
                }
                TrackContainerFragment.this.mDetailsMetadata = this.mSavedMetadata;
                TrackContainerFragment.this.mMaterialHeader.setContainerMetadata(TrackContainerFragment.this.mDetailsMetadata);
                if (TrackContainerFragment.this.mContainerDocument == null) {
                    TrackContainerFragment.this.mContainerDocument = this.mMetadataDocument;
                }
                TrackContainerFragment.this.mHeaderBg.setContainerDocument(TrackContainerFragment.this.mContainerDocument);
                TrackContainerFragment.this.mHeaderBg.setHeaderArt(TrackContainerFragment.this.mDetailsMetadata, TrackContainerFragment.this.mContainerDocument);
                TrackContainerFragment.this.mMaterialHeader.setup(TrackContainerFragment.this.mSongList, TrackContainerFragment.this.mContainerDocument);
                TrackContainerFragment.this.mAlbumId = this.mSavedMetadata.albumId;
                TrackContainerFragment.this.mAlbumMetajamId = this.mSavedMetadata.metajamAlbumId;
                if (TrackContainerFragment.this.mSongList.supportsVideoCluster() && Feature.get().isYouTubeContentAvailableAndNotCasting(TrackContainerFragment.this.getActivity())) {
                    TrackContainerFragment.this.initVideoCluster();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TrackContainerMetadata getContainerMetadata() {
        return this.mDetailsMetadata;
    }

    @Override // com.google.android.music.ui.common.MediaListFragment, android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (loader.getId() == 100) {
            this.mVideoCluster.setVisibility(8);
        } else {
            super.onLoaderReset(loader);
        }
    }

    @Override // com.google.android.music.ui.common.WindowInsetsListeningFragment
    public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
        ContainerPlayHeaderListLayout containerPlayHeaderListLayout = this.mPlayHeaderListLayout;
        if (containerPlayHeaderListLayout != null) {
            return containerPlayHeaderListLayout.dispatchApplyWindowInsets(insets);
        }
        return null;
    }

    @Override // com.google.android.music.ui.common.ImmersiveModeUtils.ImmersiveGradientFragment
    public MusicPlayHeaderListLayout getMusicPhll() {
        return this.mPlayHeaderListLayout;
    }

    @Override // com.google.android.music.ui.BaseTrackListFragment, com.google.android.music.ui.common.MediaListFragment
    protected MediaListCursorAdapter newLoaderCursorAdapter() {
        PlayableObjectListAdapter instantiateAdapter = instantiateAdapter();
        long j = this.mHighlightTrackSongId;
        if (j != -1) {
            instantiateAdapter.setHighlightTrack(j);
        } else if (!TextUtils.isEmpty(this.mHighlightTrackMetajamId)) {
            instantiateAdapter.setHighlightTrack(this.mHighlightTrackMetajamId);
        }
        return instantiateAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseTrackListFragment, com.google.android.music.ui.common.MediaListFragment
    public MediaListCursorAdapter newAsyncCursorAdapter(Cursor c) {
        PlayableObjectListAdapter instantiateAdapter = instantiateAdapter(c);
        long j = this.mHighlightTrackSongId;
        if (j != -1) {
            instantiateAdapter.setHighlightTrack(j);
        } else if (!TextUtils.isEmpty(this.mHighlightTrackMetajamId)) {
            instantiateAdapter.setHighlightTrack(this.mHighlightTrackMetajamId);
        }
        return instantiateAdapter;
    }

    @Override // com.google.android.music.ui.common.MediaListFragment, android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int id, Bundle args) {
        MediaList albumSongList;
        if (id == 100) {
            if (!TextUtils.isEmpty(this.mAlbumMetajamId)) {
                albumSongList = new NautilusAlbumSongList(this.mAlbumMetajamId);
            } else if (this.mAlbumId != -1) {
                albumSongList = new AlbumSongList(this.mAlbumId, true);
            } else {
                Log.w("TrackContainerFragment", "Trying to initialize video cluster without a valid video id.");
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unexpected loader id=");
                sb.append(id);
                throw new IllegalStateException(sb.toString());
            }
            return new MediaListCursorLoader(getActivity(), albumSongList, VideoDocumentClusterBuilder.SONG_COLUMNS);
        }
        return super.onCreateLoader(id, args);
    }

    @Override // com.google.android.music.ui.BaseListFragment, com.google.android.music.ui.MusicFragment
    public String getAlbumMetajamId() {
        return this.mAlbumMetajamId;
    }

    @Override // com.google.android.music.ui.BaseListFragment, com.google.android.music.ui.MusicFragment
    public long getAlbumId() {
        return this.mAlbumId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseListFragment
    public void initEmptyScreen() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initVideoCluster() {
        if (!MusicUtils.isContextValid(getActivity()) || !Feature.get().isYouTubeContentAvailableAndNotCasting(getActivity())) {
            return;
        }
        LayoutInflater layoutInflater = getActivity().getLayoutInflater();
        ListView listView = getListView();
        PlayCardClusterView buildEmptyVideoCluster = buildEmptyVideoCluster(layoutInflater, listView);
        this.mVideoCluster = buildEmptyVideoCluster;
        listView.addFooterView(buildEmptyVideoCluster, null, false);
        getLoaderManager().initLoader(100, null, this);
    }

    private static PlayCardClusterView buildEmptyVideoCluster(LayoutInflater inflater, ListView lv) {
        PlayCardClusterView playCardClusterView = (PlayCardClusterView) inflater.inflate(R.layout.play_card_cluster, (ViewGroup) lv, false);
        playCardClusterView.setMetadata(new PlayCardClusterMetadata(1, 1), null, null);
        playCardClusterView.setVisibility(8);
        playCardClusterView.hideHeader();
        return playCardClusterView;
    }

    private void populateVideoCluster(Cursor cursor) {
        String str;
        if (cursor.getCount() == 0) {
            this.mVideoCluster.setVisibility(8);
            return;
        }
        Cluster videoClusterInfo = getVideoClusterInfo(cursor);
        int nbColumns = videoClusterInfo.getNbColumns();
        List<Document> fullContent = videoClusterInfo.getFullContent();
        List<Document> visibleContent = videoClusterInfo.getVisibleContent();
        PlayCardClusterMetadata.CardMetadata cardType = videoClusterInfo.getCardType();
        PlayCardClusterMetadata playCardClusterMetadata = new PlayCardClusterMetadata(cardType.getHSpan() * nbColumns, (((visibleContent.size() + nbColumns) - 1) / nbColumns) * cardType.getVSpan());
        int size = visibleContent.size();
        for (int i = 0; i < size; i++) {
            playCardClusterMetadata.addTile(cardType, (i % nbColumns) * cardType.getHSpan(), (i / nbColumns) * cardType.getVSpan());
        }
        this.mVideoCluster.setMetadata(playCardClusterMetadata, visibleContent, null, videoClusterInfo.getItemOnClickListener());
        if (!this.mVideoCluster.hasCards()) {
            this.mVideoCluster.inflateContent(this.mCardHeap);
        }
        this.mVideoCluster.createContent();
        int size2 = fullContent.size() - playCardClusterMetadata.getTileCount();
        if (size2 <= 0) {
            str = null;
        } else {
            str = getResources().getString(R.string.cluster_more, Integer.valueOf(size2));
        }
        this.mVideoCluster.showHeader(videoClusterInfo.getTitle(), null, str);
        this.mVideoCluster.setMoreClickHandler(videoClusterInfo.getMoreOnClickListener());
        if (fullContent.size() > 0) {
            this.mVideoCluster.setVisibility(0);
            return;
        }
        this.mVideoCluster.setVisibility(8);
        this.mVideoCluster.hideHeader();
    }

    private Cluster getVideoClusterInfo(Cursor cursor) {
        return new Cluster(getActivity(), PlayCardClusterMetadata.CARD_VIDEO_THUMBNAIL, getString(R.string.videos_cluster_title), null, VideoDocumentClusterBuilder.buildVideoDocumentList(cursor, true), Document.Type.VIDEO, ViewUtils.getScreenColumnCount(getResources()), getResources().getInteger(R.integer.small_card_columns), null, null, PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION, null);
    }

    /* loaded from: classes2.dex */
    public static class TrackList extends TrackContainerFragment {
        @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment, com.google.android.music.ui.common.ImmersiveModeUtils.ImmersiveGradientFragment
        public /* bridge */ /* synthetic */ Activity getActivity() {
            return super.getActivity();
        }

        @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment
        protected PlayableObjectListAdapter instantiateAdapter(Cursor cursor) {
            return new TrackListAdapter(this, R.layout.material_track_list_item, getMediaList(), cursor, getNetworkPolicyMonitor());
        }

        @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment
        protected PlayableObjectListAdapter instantiateAdapter() {
            return new TrackListAdapter(this, R.layout.material_track_list_item, getMediaList(), getNetworkPolicyMonitor());
        }

        @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment
        protected PlayableObjectContainerHeaderView getHeaderView(LayoutInflater inflater) {
            return (TrackContainerHeaderView) inflater.inflate(R.layout.track_container_info, (ViewGroup) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ContainerConfigurator extends MusicPlayHeaderListLayout.BaseConfigurator {
        public ContainerConfigurator(BaseActivity activity) {
            super(activity);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
            inflater.inflate(R.layout.track_container_bg, root);
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected void addContentView(LayoutInflater inflater, ViewGroup root) {
            inflater.inflate(R.layout.material_container_track_list, root);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean allowImmersiveBackground() {
            return true;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getToolbarTitleMode() {
            return 0;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected boolean alwaysUseFloatingBackground() {
            return false;
        }

        @Override // com.google.android.music.ui.MusicPlayHeaderListLayout.BaseConfigurator, com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getHeaderShadowMode() {
            return 0;
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.Configurator
        protected int getStatusBarUnderlayColor() {
            return ViewUtils.underlayColor(this.mContext.getResources().getColor(R.color.music_banner_color), getStatusBarOverlayColor());
        }
    }
}
