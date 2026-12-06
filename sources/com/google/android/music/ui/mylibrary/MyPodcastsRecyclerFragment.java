package com.google.android.music.ui.mylibrary;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.PodcastSeriesMediaList;
import com.google.android.music.projection.PodcastSeriesListProjection;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.MediaListRecyclerAdapter;
import com.google.android.music.ui.common.MediaListRecyclerFragment;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class MyPodcastsRecyclerFragment extends MediaListRecyclerFragment {
    private MediaListRecyclerAdapter mMyPodcastsAdapter;
    private PodcastSeriesListProjection mProjection = new PodcastSeriesListProjection();
    private PlayCardView.ContextMenuDelegate mContextMenuDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public int[] getSegmentIds() {
        return new int[]{100};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public EmptyScreen createEmptyScreen(ViewGroup parent) {
        EmptyScreen createEmptyScreen = super.createEmptyScreen(parent);
        createEmptyScreen.setTopPadding(ViewUtils.getTabbedPhllSpacerHeight(getContext()));
        if (Factory.getMusicPreferences(getContext()).isDownloadedOnlyMode()) {
            createEmptyScreen.configureImageView(R.drawable.ic_grey_download_48px);
            createEmptyScreen.configureTextView(R.string.empty_screen_podcasts_offline_text);
            createEmptyScreen.configureSubTextView(R.string.empty_screen_podcasts_offline_subtext);
            createEmptyScreen.configureButtonView(R.string.empty_screen_offline_button, new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.MyPodcastsRecyclerFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MyPodcastsRecyclerFragment.this.getPreferences().setDownloadOnlyMode(false);
                }
            });
        } else {
            createEmptyScreen.configureImageView(R.drawable.ic_grey_podcast_48px);
            createEmptyScreen.configureTextView(R.string.empty_screen_podcasts_text);
            createEmptyScreen.configureSubTextView(R.string.empty_screen_podcasts_subtext);
            createEmptyScreen.configureButtonView(R.string.empty_screen_search_button, new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.MyPodcastsRecyclerFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MyPodcastsRecyclerFragment.this.getBaseActivity().openSearchToolbar();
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
        if (id == 100) {
            return getMyPodcastsAdapterSegment();
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("Unknown adapter id: ");
        sb.append(id);
        throw new IllegalArgumentException(sb.toString());
    }

    private MediaListRecyclerAdapter getMyPodcastsAdapterSegment() {
        if (this.mMyPodcastsAdapter == null) {
            this.mMyPodcastsAdapter = new PodcastSeriesRecyclerAdapter(this.mProjection, getActivity(), getContext().getString(R.string.my_podcasts_recently_updated), this.mContextMenuDelegate, 100);
        }
        return this.mMyPodcastsAdapter;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        return this.mProjection.getAsArray();
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        if (id == 100) {
            return new PodcastSeriesMediaList();
        }
        StringBuilder sb = new StringBuilder(30);
        sb.append("Unknown adapter ID ");
        sb.append(id);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }
}
