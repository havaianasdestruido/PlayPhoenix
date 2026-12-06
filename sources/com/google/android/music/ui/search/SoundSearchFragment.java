package com.google.android.music.ui.search;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.search.SearchClusterInfo;
import com.google.android.music.search.SearchDocumentBuilder;
import com.google.android.music.soundsearch.SoundSearchIntentBuilder;
import com.google.android.music.soundsearch.SoundSearchResults;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.MediaListRecyclerAdapter;
import com.google.android.music.ui.common.MediaListRecyclerFragment;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.utils.ConfigUtils;

/* loaded from: classes2.dex */
public class SoundSearchFragment extends MediaListRecyclerFragment {
    private boolean mHasStartedSearch;
    private SoundSearchAdapter mSoundSearchAdapter;
    private Uri mSoundSearchResult;

    public void forceShowSoundSearch() {
        startSoundSearch();
    }

    private void startSoundSearch() {
        this.mHasStartedSearch = true;
        if (Feature.get().isSoundSearchEnabled(getContext())) {
            Log.d("SoundSearchFragment", "Starting sound search intent");
            Factory.getMusicEventLogger(getContext()).logSoundSearchStart();
            startActivityForResult(SoundSearchIntentBuilder.build(), 1);
            return;
        }
        boolean isSoundSearchEnabled = ConfigUtils.isSoundSearchEnabled();
        boolean isStartable = SoundSearchIntentBuilder.isStartable(getContext());
        StringBuilder sb = new StringBuilder(71);
        sb.append("Can't start sound search; config flag: ");
        sb.append(isSoundSearchEnabled);
        sb.append(" intent availability: ");
        sb.append(isStartable);
        Log.w("SoundSearchFragment", sb.toString());
    }

    private void initFromSavedState(Bundle args) {
        if (args == null || args == Bundle.EMPTY) {
            return;
        }
        if (args.containsKey("result")) {
            this.mSoundSearchResult = Uri.parse(args.getString("result"));
        }
        if (args.containsKey("started")) {
            this.mHasStartedSearch = args.getBoolean("started");
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Uri uri = this.mSoundSearchResult;
        if (uri != null) {
            outState.putString("result", uri.toString());
        }
        outState.putBoolean("started", this.mHasStartedSearch);
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        initFromSavedState(savedInstanceState);
        super.onViewCreated(view, savedInstanceState);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mSoundSearchResult == null && !this.mHasStartedSearch) {
            startSoundSearch();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            Uri fromIntentResult = SoundSearchResults.fromIntentResult(data);
            MusicEventLogger musicEventLogger = Factory.getMusicEventLogger(getContext());
            musicEventLogger.startNewImpressionSession();
            musicEventLogger.logSoundSearchResult(fromIntentResult);
            setResult(fromIntentResult);
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private void setResult(Uri result) {
        this.mSoundSearchResult = result;
        if (isAdded()) {
            startLoading(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public int[] getSegmentIds() {
        return new int[]{1};
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean hasPhll() {
        return true;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MusicPlayHeaderListLayout.BaseConfigurator getPhllConfigurator() {
        return new SearchPhllConfigurator(getBaseActivity());
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id) {
        if (id == 1) {
            if (this.mSoundSearchAdapter == null) {
                this.mSoundSearchAdapter = new SoundSearchAdapter(this, getContext());
            }
            return this.mSoundSearchAdapter;
        }
        StringBuilder sb = new StringBuilder(30);
        sb.append("Unknown segment id ");
        sb.append(id);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        return SearchDocumentBuilder.CURSOR_COLUMNS;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        return null;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }

    private void updateEmptyScreen() {
        EmptyScreen emptyScreen = getEmptyScreen();
        if (emptyScreen == null) {
            return;
        }
        if (SoundSearchResults.isEmpty(this.mSoundSearchResult) || SoundSearchResults.isCanceled(this.mSoundSearchResult)) {
            emptyScreen.configureImageView(R.drawable.ic_grey_search_48px);
            if (UIStateManager.getInstance().getPrefs().isNautilusOrWoodstockUser()) {
                emptyScreen.configureTextView(R.string.empty_search_screen_helper_text);
                return;
            }
            return;
        }
        emptyScreen.configureImageView(R.drawable.ic_grey_meh_48px);
        emptyScreen.configureTextView(R.string.empty_screen_search);
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected Loader<Cursor> createLoaderForNonMediaListAdapter(int id, String[] projection) {
        return new CursorLoader(getContext(), getLoaderUri(), getAdapterProjection(id), null, null, null);
    }

    private Uri getLoaderUri() {
        Uri uri = this.mSoundSearchResult;
        if (uri == null) {
            return SoundSearchResults.newEmpty();
        }
        return uri;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public void startLoading(boolean restore) {
        if (getLoaderManager().getLoader(1) != null) {
            getLoaderManager().destroyLoader(1);
        }
        getLoaderManager().initLoader(1, null, this);
        updateEmptyScreen();
    }

    /* loaded from: classes2.dex */
    private class SoundSearchAdapter extends MediaListRecyclerAdapter {
        final SearchClusterInfo mClusterInfo;

        public SoundSearchAdapter(final SoundSearchFragment this$0, Context context) {
            super(context, context.getString(R.string.sound_search_result_title), null, new DocumentMenuHandler.DocumentContextMenuDelegate(this$0));
            this.mClusterInfo = SearchClusterInfo.newBuilder().setCategory(2).setClusterPosition(0).setId("sound_search").setName(context.getString(R.string.sound_search_result_title)).setStartIndex(0).setEndIndex(1).setType(1).setResultToken("").setClusterOrigin(3).build();
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            cursor.moveToPosition(position);
            Document document = SearchDocumentBuilder.getDocument(getContext(), cursor, this.mClusterInfo, null);
            document.setIsFromSoundSearch(true);
            return document;
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 109;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return 1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        public void bindToMediaListItem(RecyclerView.ViewHolder holder, int position, Cursor cursor, long id) {
            super.bindToMediaListItem(holder, position, cursor, id);
            if (holder instanceof PlayCardViewHolder) {
                ((PlayCardViewHolder) holder).setEnableInternalClickHandling(true);
            }
        }
    }
}
