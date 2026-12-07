package com.google.android.music.ui.mylibrary;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.AllArtistsList;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.MediaListCardAdapter;
import com.google.android.music.ui.common.MediaListCursorAdapter;
import com.google.android.music.ui.common.MediaListGridFragment;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class ArtistsGridViewFragment extends MediaListGridFragment {
    public static final String[] PROJECTION = {"_id", "artist", "hasLocal", "artworkUrl", "ArtistMetajamId"};
    private PlayCardClusterMetadata.CardMetadata mTileMetadata;

    @Override // com.google.android.music.ui.common.MediaListGridFragment, com.google.android.music.ui.common.GridFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        if (!isInitialized()) {
            this.mTileMetadata = PlayCardClusterMetadata.CARD_SMALL_2x1;
            init(new AllArtistsList(), PROJECTION, true);
        }
        super.onActivityCreated(savedInstanceState);
    }

    @Override // com.google.android.music.ui.common.MediaListGridFragment
    protected MediaListCursorAdapter newLoaderCursorAdapter() {
        return new ArtistsAdapter(this);
    }

    @Override // com.google.android.music.ui.common.MediaListGridFragment
    protected MediaListCursorAdapter newAsyncCursorAdapter(Cursor c) {
        return new ArtistsAdapter(this, c);
    }

    @Override // com.google.android.music.ui.common.MediaListGridFragment
    protected boolean getSupportsFastScroll() {
        return true;
    }

    @Override // com.google.android.music.ui.common.GridFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ListView listView = getListView();
        listView.setFastScrollEnabled(getSupportsFastScroll());
        View inflateSpacer = MusicPlayHeaderListLayout.BaseConfigurator.inflateSpacer(LayoutInflater.from(getActivity()), getListView(), ViewUtils.getTabbedPhllSpacerHeight(getActivity()));
        inflateSpacer.setBackgroundColor(getResources().getColor(R.color.transparent));
        listView.addHeaderView(inflateSpacer);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.content_padding_lr);
        listView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        listView.setScrollBarStyle(50331648);
        listView.setFastScrollAlwaysVisible(true);
    }

    @Override // com.google.android.music.ui.common.MediaListGridFragment, com.google.android.music.ui.common.GridFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    /* loaded from: classes2.dex */
    final class ArtistsAdapter extends MediaListCardAdapter {
        private ArtistsAdapter(ArtistsGridViewFragment fragment) {
            super(fragment, ArtistsGridViewFragment.this.mTileMetadata.getLayoutId());
        }

        private ArtistsAdapter(ArtistsGridViewFragment fragment, Cursor cursor) {
            super(fragment, ArtistsGridViewFragment.this.mTileMetadata.getLayoutId(), cursor);
        }

        @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
        public View newView(Context context, Cursor cursor, ViewGroup parent) {
            View newView = super.newView(context, cursor, parent);
            if (newView instanceof PlayCardView) {
                ((PlayCardView) newView).setThumbnailAspectRatio(ArtistsGridViewFragment.this.mTileMetadata.getThumbnailAspectRatio());
            }
            return newView;
        }

        @Override // com.google.android.music.ui.common.MediaListCursorAdapter
        protected void bindViewToMediaListItem(View view, Context context, Cursor cursor, long itemId) {
            Document document = new Document();
            long j = cursor.getLong(0);
            String string = cursor.getString(1);
            boolean z = cursor.getInt(2) != 0;
            document.setId(j);
            document.setArtistId(j);
            document.setTitle(string);
            document.setArtistName(string);
            document.setType(Document.Type.ARTIST);
            document.setHasLocal(z);
            if (!cursor.isNull(4)) {
                document.setArtistMetajamId(cursor.getString(4));
            }
            if (!cursor.isNull(3)) {
                document.setArtUrl(cursor.getString(3));
            }
            if (view instanceof PlayCardView) {
                ((PlayCardView) view).bind(document, ArtistsGridViewFragment.this.mCardsContextMenuDelegate);
            }
            document.setCollectionId("my_library_artists");
            document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.MY_LIBRARY);
            document.setPosition(cursor.getPosition());
            getImpressionLoggingHelper().logCardImpression(document);
            view.setTag(document);
        }

        @Override // com.google.android.music.ui.common.MediaListCursorAdapter
        protected void bindViewToLoadingItem(View view, Context context) {
            if (view instanceof PlayCardView) {
                ((PlayCardView) view).bindLoading();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.GridFragment
    public void initEmptyScreen() {
        super.initEmptyScreen();
        EmptyScreen emptyScreen = getEmptyScreen();
        emptyScreen.setTopPadding(ViewUtils.getTabbedPhllSpacerHeight(getContext()));
        if (getPreferences().isDownloadedOnlyMode()) {
            emptyScreen.configureDownloadOnlyModeScreen();
        } else if (getPreferences().isEligibleForSubscription()) {
            emptyScreen.configureSubscribeScreen(R.string.empty_screen_woodstock_artists_subtext);
        } else {
            emptyScreen.configureImageView(R.drawable.ic_grey_artist_48px);
            emptyScreen.configureTextView(R.string.empty_screen_artists_text);
            emptyScreen.configureSubTextView(R.string.empty_screen_artists_subtext);
            emptyScreen.configureButtonView(R.string.empty_screen_search_button, new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.ArtistsGridViewFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ArtistsGridViewFragment.this.getBaseActivity().openSearchToolbar();
                }
            });
        }
    }
}
