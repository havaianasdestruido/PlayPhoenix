package com.google.android.music.ui.mylibrary;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.database.Cursor;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.QueuedImpressionLoggingHelper;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.MyRadioStationsList;
import com.google.android.music.medialist.RecentRadioStationsList;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.MediaListRecyclerAdapter;
import com.google.android.music.ui.common.MediaListRecyclerFragment;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class MyRadioFragment extends MediaListRecyclerFragment {
    public static final String[] PROJECTION = {"_id", "radio_name", "radio_description", "radio_art", "hasLocal", "radio_seed_source_id", "radio_seed_source_type", "radio_source_id", "radio_is_in_library", "radio_art_composite_square", "radio_content_category"};
    private RadioRecyclerAdapter mMyStationsAdapter;
    private RadioRecyclerAdapter mRecentStationsAdapter;
    private final int RECENT_STATIONS_ID = 101;
    private final int MY_STATIONS_ID = 102;
    private PlayCardView.ContextMenuDelegate mContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public EmptyScreen createEmptyScreen(ViewGroup parent) {
        int i;
        EmptyScreen createEmptyScreen = super.createEmptyScreen(parent);
        createEmptyScreen.setTopPadding(ViewUtils.getTabbedPhllSpacerHeight(getContext()));
        if (getPreferences().isDownloadedOnlyMode()) {
            createEmptyScreen.configureDownloadOnlyModeScreen();
        } else if (getPreferences().isEligibleForSubscription()) {
            createEmptyScreen.configureSubscribeScreen(R.string.empty_screen_woodstock_recommended_radio_subtext);
        } else {
            createEmptyScreen.configureImageView(R.drawable.ic_grey_radio_48px);
            if (getPreferences().displayRadioAsInstantMix()) {
                i = R.string.empty_screen_recommended_mixes;
            } else {
                i = R.string.empty_screen_recommended_radio_text;
            }
            createEmptyScreen.configureTextView(i);
            createEmptyScreen.configureSubTextView(R.string.empty_screen_recommended_radio_subtext);
            createEmptyScreen.configureButtonView(R.string.empty_screen_search_button, new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.MyRadioFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MyRadioFragment.this.getBaseActivity().openSearchToolbar();
                }
            });
        }
        return createEmptyScreen;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public int[] getSegmentIds() {
        return new int[]{101, 102};
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        if (id == 101 || id == 102) {
            return PROJECTION;
        }
        StringBuilder sb = new StringBuilder(61);
        sb.append("Unexpected request for adapter projection for id: ");
        sb.append(id);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        if (id != 101) {
            if (id == 102) {
                return new MyRadioStationsList();
            }
            StringBuilder sb = new StringBuilder(61);
            sb.append("Unexpected request for adapter media list for id: ");
            sb.append(id);
            throw new IllegalStateException(sb.toString());
        }
        return new RecentRadioStationsList();
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id) {
        if (id != 101) {
            if (id == 102) {
                return getMyStationsAdapter();
            }
            StringBuilder sb = new StringBuilder(58);
            sb.append("Unexpected request for adapter segment for id: ");
            sb.append(id);
            throw new IllegalStateException(sb.toString());
        }
        return getRecentStationsAdapter();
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

    private RadioRecyclerAdapter getMyStationsAdapter() {
        String string;
        if (this.mMyStationsAdapter == null) {
            if (getPreferences().displayRadioAsInstantMix()) {
                string = getString(R.string.instant_mixes_my_mixes_title);
            } else {
                string = getString(R.string.radio_my_stations_title);
            }
            this.mMyStationsAdapter = new RadioRecyclerAdapter(this, string, this.mContextMenuDelegate, 102);
        }
        return this.mMyStationsAdapter;
    }

    private RadioRecyclerAdapter getRecentStationsAdapter() {
        String string;
        if (this.mRecentStationsAdapter == null) {
            if (getPreferences().displayRadioAsInstantMix()) {
                string = getString(R.string.instant_mixes_recent_mixes_title);
            } else {
                string = getString(R.string.radio_recent_stations_title);
            }
            RadioRecyclerAdapter radioRecyclerAdapter = new RadioRecyclerAdapter(this, string, this.mContextMenuDelegate, 101);
            this.mRecentStationsAdapter = radioRecyclerAdapter;
            radioRecyclerAdapter.setSegmentParameters(0, 4);
        }
        return this.mRecentStationsAdapter;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        RadioRecyclerAdapter radioRecyclerAdapter = this.mMyStationsAdapter;
        if (radioRecyclerAdapter != null) {
            radioRecyclerAdapter.mImpressionLoggingHelper.notifyUserHintVisibleChanged();
        }
        RadioRecyclerAdapter radioRecyclerAdapter2 = this.mRecentStationsAdapter;
        if (radioRecyclerAdapter2 == null) {
            return;
        }
        radioRecyclerAdapter2.mImpressionLoggingHelper.notifyUserHintVisibleChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class RadioRecyclerAdapter extends MediaListRecyclerAdapter {
        private final QueuedImpressionLoggingHelper mImpressionLoggingHelper;
        private final int mSegmentId;

        private RadioRecyclerAdapter(final MyRadioFragment this$0, Fragment fragment, String title, PlayCardView.ContextMenuDelegate menuDelegate, int segmentId) {
            super(fragment.getActivity(), title, null, menuDelegate);
            this.mSegmentId = segmentId;
            this.mImpressionLoggingHelper = new QueuedImpressionLoggingHelper(fragment, Factory.getMusicEventLogger(fragment.getContext()));
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            Document document = new Document();
            long j = cursor.getLong(0);
            String string = cursor.getString(1);
            String string2 = cursor.getString(2);
            String string3 = cursor.getString(3);
            boolean z = cursor.getInt(4) != 0;
            String string4 = cursor.isNull(5) ? null : cursor.getString(5);
            int i = cursor.getInt(6);
            String string5 = cursor.getString(7);
            boolean isRadioInLibrary = MusicContent.RadioStations.isRadioInLibrary(cursor.getInt(8));
            String string6 = cursor.isNull(9) ? null : cursor.getString(9);
            String string7 = cursor.getString(10);
            document.setType(Document.Type.RADIO);
            document.setId(j);
            document.setTitle(string);
            document.setDescription(string2);
            document.setArtUrl(string3);
            document.setHasLocal(z);
            document.setRadioSeedId(string4);
            document.setRadioSeedType(i);
            document.setRadioRemoteId(string5);
            document.setCanRemoveFromLibrary(isRadioInLibrary);
            document.setCanAddToLibrary(!isRadioInLibrary);
            document.setCompositeSquareArtUrl(string6);
            document.setRadioContentCategory(string7);
            document.setCollectionId("my_library_stations");
            document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.MY_LIBRARY);
            document.setPosition(cursor.getPosition());
            return document;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        public void bindToMediaListItem(RecyclerView.ViewHolder holder, int position, Cursor cursor, long id) {
            super.bindToMediaListItem(holder, position, cursor, id);
            this.mImpressionLoggingHelper.logCardImpression(getDocument(cursor, position));
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 106;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return this.mSegmentId;
        }
    }
}
