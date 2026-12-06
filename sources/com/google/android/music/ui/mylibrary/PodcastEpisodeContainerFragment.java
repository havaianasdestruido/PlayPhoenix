package com.google.android.music.ui.mylibrary;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.content.Loader;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.TextView;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.medialist.PodcastEpisodeList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SinglePodcastEpisodeList;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.ui.PlayableObjectListAdapter;
import com.google.android.music.ui.PodcastPodlistEpisodeListAdapter;
import com.google.android.music.ui.PodcastSeriesEpisodeListAdapter;
import com.google.android.music.ui.dialogs.PodcastEpisodeDetailsFragment;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;

/* loaded from: classes2.dex */
public class PodcastEpisodeContainerFragment extends TrackContainerFragment {
    private int mEpisodeFetchThreshold;
    private TextView mLoadingFooterError;
    private View mLoadingFooterSpinner;
    private View mLoadingFooterView;
    private boolean mIsLoadPending = true;
    private boolean footerIsOpen = false;

    @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment, com.google.android.music.ui.BaseTrackListFragment, com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View onCreateView = super.onCreateView(inflater, container, savedInstanceState);
        View inflate = inflater.inflate(R.layout.podcast_episode_container_continuation_footer, (ViewGroup) null);
        this.mLoadingFooterView = inflate;
        this.mLoadingFooterSpinner = inflate.findViewById(R.id.loading_spinner);
        this.mLoadingFooterError = (TextView) this.mLoadingFooterView.findViewById(R.id.loading_error_text);
        return onCreateView;
    }

    @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment, com.google.android.music.ui.common.MediaListFragment, android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        super.onLoaderReset(loader);
        this.mIsLoadPending = false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment, com.google.android.music.ui.common.MediaListFragment, android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        super.onLoadFinished(loader, cursor);
        hideFooter();
        cursor.moveToFirst();
        this.mIsLoadPending = false;
    }

    @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment, com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        this.mEpisodeFetchThreshold = Gservices.getInt(getContext().getApplicationContext().getContentResolver(), "music_podcast_episode_fetch_threshold", 20);
        getMusicPhll().setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.google.android.music.ui.mylibrary.PodcastEpisodeContainerFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int scrollState) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                if ((totalItemCount - (firstVisibleItem + visibleItemCount)) - PodcastEpisodeContainerFragment.this.getTrackListView().getFooterViewsCount() <= PodcastEpisodeContainerFragment.this.mEpisodeFetchThreshold && !PodcastEpisodeContainerFragment.this.mIsLoadPending && PodcastEpisodeContainerFragment.this.hasMoreEpisodes()) {
                    PodcastEpisodeContainerFragment.this.requestMoreEpisodes();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasMoreEpisodes() {
        return (Factory.getMusicPreferences(getContext()).isDownloadedOnlyMode() || getContainerMetadata() == null || !getContainerMetadata().hasMoreContent) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestMoreEpisodes() {
        this.mIsLoadPending = true;
        showFooterLoading();
        Context context = getContext();
        MusicUtils.query(context, getMediaList().getContentUri(context).buildUpon().appendQueryParameter("pcSeriesContinueFetch", TrackJson.MEDIA_TYPE_TRACK).build(), new String[]{"PodcastSeriesFetchStatus"}, "", new String[0], "", false, true, new MusicUtils.QueryCallback() { // from class: com.google.android.music.ui.mylibrary.PodcastEpisodeContainerFragment.2
            @Override // com.google.android.music.utils.MusicUtils.QueryCallback
            public void onQueryComplete(ColumnIndexableCursor cursor) {
                boolean z = false;
                if (cursor != null && cursor.moveToFirst() && cursor.getInt(0) == 0) {
                    z = true;
                }
                if (!z) {
                    PodcastEpisodeContainerFragment.this.mIsLoadPending = true;
                    PodcastEpisodeContainerFragment.this.showFooterError();
                }
            }
        });
    }

    @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment
    protected PlayableObjectListAdapter instantiateAdapter(Cursor cursor) {
        if (getMediaList() instanceof PodcastSeriesEpisodeList) {
            return new PodcastSeriesEpisodeListAdapter(this, R.layout.podcast_episode_list_item, getMediaList(), cursor, getNetworkPolicyMonitor());
        }
        return new PodcastPodlistEpisodeListAdapter(this, R.layout.podcast_podlist_episode_list_item, getMediaList(), cursor, getNetworkPolicyMonitor());
    }

    @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment
    protected PlayableObjectListAdapter instantiateAdapter() {
        if (getMediaList() instanceof PodcastSeriesEpisodeList) {
            return new PodcastSeriesEpisodeListAdapter(this, R.layout.podcast_episode_list_item, getMediaList(), getNetworkPolicyMonitor());
        }
        return new PodcastPodlistEpisodeListAdapter(this, R.layout.podcast_podlist_episode_list_item, getMediaList(), getNetworkPolicyMonitor());
    }

    @Override // com.google.android.music.ui.mylibrary.TrackContainerFragment
    protected PlayableObjectContainerHeaderView getHeaderView(LayoutInflater inflater) {
        return (PodcastEpisodeContainerHeaderView) inflater.inflate(R.layout.episode_container_info, (ViewGroup) null);
    }

    @Override // com.google.android.music.ui.BaseTrackListFragment, com.google.android.music.ui.common.MediaListFragment, com.google.android.music.ui.BaseListFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        final String string;
        final String string2;
        boolean z;
        super.onActivityCreated(savedInstanceState);
        Intent intent = getActivity().getIntent();
        if (savedInstanceState == null) {
            string = intent.getStringExtra("episodeId");
        } else {
            string = savedInstanceState.getString("episodeId");
        }
        if (savedInstanceState == null) {
            string2 = intent.getStringExtra("seriesId");
        } else {
            string2 = savedInstanceState.getString("seriesId");
        }
        if (!TextUtils.isEmpty(string)) {
            if (savedInstanceState == null) {
                z = intent.getBooleanExtra("autoplay", false);
            } else {
                z = savedInstanceState.getBoolean("autoplay", false);
            }
            if (z) {
                MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.PodcastEpisodeContainerFragment.3
                    Cursor c;

                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void backgroundTask() {
                        this.c = MusicUtils.query(PodcastEpisodeContainerFragment.this.getContext(), PodcastEpisodeContract.getEpisodeUri(string), new String[]{"episode_title"}, null, null, null);
                    }

                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void taskCompleted() {
                        Cursor cursor = this.c;
                        if (cursor != null && cursor.moveToFirst()) {
                            String string3 = this.c.isNull(0) ? null : this.c.getString(0);
                            if (!TextUtils.isEmpty(string3)) {
                                PlaybackClient.getInstance(PodcastEpisodeContainerFragment.this.getContext()).playSongList(new SinglePodcastEpisodeList(string, string2, string3));
                            }
                        }
                        IOUtils.safeClose(this.c);
                    }
                });
            } else {
                FragmentUtils.addFragment((FragmentActivity) getContext(), PodcastEpisodeDetailsFragment.newInstance(getContext(), string, string2, ((PodcastEpisodeList) getMediaList()).getType() == 1), null);
            }
        }
    }

    private void showFooterLoading() {
        if (!this.footerIsOpen) {
            getTrackListView().addFooterView(this.mLoadingFooterView, null, false);
            this.footerIsOpen = true;
        }
        this.mLoadingFooterSpinner.setVisibility(0);
        this.mLoadingFooterError.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFooterError() {
        if (!this.footerIsOpen) {
            getTrackListView().addFooterView(this.mLoadingFooterView, null, false);
            this.footerIsOpen = true;
        }
        this.mLoadingFooterSpinner.setVisibility(4);
        this.mLoadingFooterError.setVisibility(0);
        this.mLoadingFooterError.setText(R.string.podcast_series_episodes_fetch_failure);
    }

    private void hideFooter() {
        if (getTrackListView() != null && this.footerIsOpen) {
            this.footerIsOpen = false;
            getTrackListView().removeFooterView(this.mLoadingFooterView);
        }
    }
}
