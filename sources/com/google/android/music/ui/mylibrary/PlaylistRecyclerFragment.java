package com.google.android.music.ui.mylibrary;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.database.Cursor;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.QueuedImpressionLoggingHelper;
import com.google.android.music.medialist.AllAutoPlaylists;
import com.google.android.music.medialist.AllPlaylists;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.RecentPlaylists;
import com.google.android.music.ui.ModifyPlaylistFragment;
import com.google.android.music.ui.PlaylistClustersHelper;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.MediaListRecyclerAdapter;
import com.google.android.music.ui.common.MediaListRecyclerFragment;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class PlaylistRecyclerFragment extends MediaListRecyclerFragment {
    private PlaylistAdapter mAutoAdapter;
    private PlaylistAdapter mContentAdapter;
    private PlayCardView.ContextMenuDelegate mContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);
    private PlaylistAdapter mRecentsAdapter;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public int[] getSegmentIds() {
        return new int[]{100, 101, 102};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public EmptyScreen createEmptyScreen(ViewGroup parent) {
        EmptyScreen createEmptyScreen = super.createEmptyScreen(parent);
        createEmptyScreen.setTopPadding(ViewUtils.getTabbedPhllSpacerHeight(getContext()));
        if (getPreferences().isDownloadedOnlyMode()) {
            createEmptyScreen.configureDownloadOnlyModeScreen();
        } else if (getPreferences().isEligibleForSubscription()) {
            createEmptyScreen.configureSubscribeScreen(R.string.empty_screen_woodstock_playlists_subtext);
        } else {
            createEmptyScreen.configureImageView(R.drawable.ic_grey_playlistadd_48px);
            createEmptyScreen.configureTextView(R.string.empty_screen_playlists_text);
            createEmptyScreen.configureSubTextView(R.string.empty_screen_playlists_subtext);
            createEmptyScreen.configureButtonView(R.string.empty_screen_create_playlist_button, new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.PlaylistRecyclerFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    FragmentActivity activity = (FragmentActivity) PlaylistRecyclerFragment.this.getActivity();
                    ModifyPlaylistFragment.newPlaylistDialog(null, !UIStateManager.getInstance(activity).getPrefs().hasStreamingAccount()).show(activity.getSupportFragmentManager(), "ModifyPlaylistFragment");
                }
            });
        }
        return createEmptyScreen;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean hasPhll() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public boolean isInsidePhllPager() {
        return true;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id) {
        switch (id) {
            case 100:
                return getRecentsAdapter();
            case 101:
                return getAutosAdapter();
            case 102:
                return getContentAdapter();
            default:
                StringBuilder sb = new StringBuilder(31);
                sb.append("Unknown adapter id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    private MediaListRecyclerAdapter getContentAdapter() {
        if (this.mContentAdapter == null) {
            this.mContentAdapter = new PlaylistAdapter(this, getResources().getString(R.string.all_playlists_title), null, this.mContextMenuDelegate, 102);
        }
        return this.mContentAdapter;
    }

    private MediaListRecyclerAdapter getAutosAdapter() {
        if (this.mAutoAdapter == null) {
            PlaylistAdapter playlistAdapter = new PlaylistAdapter(this, getResources().getString(R.string.auto_playlists_title), null, this.mContextMenuDelegate, 101);
            this.mAutoAdapter = playlistAdapter;
            playlistAdapter.setSegmentParameters(0, getClusterItemCount());
        }
        return this.mAutoAdapter;
    }

    private int getClusterItemCount() {
        return getResources().getInteger(R.integer.small_card_columns) * ViewUtils.getScreenColumnCount(getActivity().getResources());
    }

    private MediaListRecyclerAdapter getRecentsAdapter() {
        if (this.mRecentsAdapter == null) {
            PlaylistAdapter playlistAdapter = new PlaylistAdapter(this, getResources().getString(R.string.recent_playlists_title), null, this.mContextMenuDelegate, 100);
            this.mRecentsAdapter = playlistAdapter;
            playlistAdapter.setSegmentParameters(0, getClusterItemCount());
        }
        return this.mRecentsAdapter;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        return PlaylistClustersHelper.CURSOR_COLUMNS;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        switch (id) {
            case 100:
                return new RecentPlaylists();
            case 101:
                return new AllAutoPlaylists();
            case 102:
                return new AllPlaylists();
            default:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown adapter ID ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        PlaylistAdapter playlistAdapter = this.mAutoAdapter;
        if (playlistAdapter != null) {
            playlistAdapter.mImpressionLoggingHelper.notifyUserHintVisibleChanged();
        }
        PlaylistAdapter playlistAdapter2 = this.mContentAdapter;
        if (playlistAdapter2 != null) {
            playlistAdapter2.mImpressionLoggingHelper.notifyUserHintVisibleChanged();
        }
        PlaylistAdapter playlistAdapter3 = this.mRecentsAdapter;
        if (playlistAdapter3 != null) {
            playlistAdapter3.mImpressionLoggingHelper.notifyUserHintVisibleChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PlaylistAdapter extends MediaListRecyclerAdapter {
        final QueuedImpressionLoggingHelper mImpressionLoggingHelper;
        private final int mSegmentId;

        public PlaylistAdapter(Fragment fragment, String title, String subtitle, PlayCardView.ContextMenuDelegate menuDelegate, int segmentId) {
            super(fragment.getActivity(), title, subtitle, menuDelegate);
            this.mSegmentId = segmentId;
            this.mImpressionLoggingHelper = new QueuedImpressionLoggingHelper(fragment, Factory.getMusicEventLogger(fragment.getContext()));
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            Document newPlaylistDocument = PlaylistClustersHelper.newPlaylistDocument(cursor, getContext());
            newPlaylistDocument.setCollectionId("my_library_playlists");
            newPlaylistDocument.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.MY_LIBRARY);
            newPlaylistDocument.setPosition(position);
            return newPlaylistDocument;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        public void bindToMediaListItem(RecyclerView.ViewHolder holder, int position, Cursor cursor, long id) {
            super.bindToMediaListItem(holder, position, cursor, id);
            this.mImpressionLoggingHelper.logCardImpression(getDocument(cursor, position));
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 104;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return this.mSegmentId;
        }
    }
}
