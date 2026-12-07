package com.google.android.music.ui.mylibrary;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.AllGenreList;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.HomeActivity;
import com.google.android.music.ui.MusicPlayHeaderListLayout;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.common.MediaListCardAdapter;
import com.google.android.music.ui.common.MediaListCursorAdapter;
import com.google.android.music.ui.common.MediaListGridFragment;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class GenreAlbumGridViewFragment extends MediaListGridFragment {
    public static final String[] PROJECTION = {"_id", "name", "hasLocal"};
    private PlayCardClusterMetadata.CardMetadata mTileMetadata;

    @Override // com.google.android.music.ui.common.MediaListGridFragment, com.google.android.music.ui.common.GridFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        if (!isInitialized()) {
            this.mTileMetadata = PlayCardClusterMetadata.CARD_SMALL_2x1;
            init(new AllGenreList(), PROJECTION, false);
        }
        super.onActivityCreated(savedInstanceState);
    }

    @Override // com.google.android.music.ui.common.MediaListGridFragment
    protected MediaListCursorAdapter newLoaderCursorAdapter() {
        return new GenresAdapter(this);
    }

    @Override // com.google.android.music.ui.common.MediaListGridFragment
    protected MediaListCursorAdapter newAsyncCursorAdapter(Cursor c) {
        return new GenresAdapter(this, c);
    }

    @Override // com.google.android.music.ui.common.GridFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ListView listView = getListView();
        listView.setFastScrollEnabled(getSupportsFastScroll());
        listView.setScrollBarStyle(50331648);
        listView.setFastScrollAlwaysVisible(true);
        View inflateSpacer = MusicPlayHeaderListLayout.BaseConfigurator.inflateSpacer(LayoutInflater.from(getActivity()), listView, ViewUtils.getTabbedPhllSpacerHeight(getActivity()));
        inflateSpacer.setBackgroundColor(getResources().getColor(R.color.transparent));
        listView.addHeaderView(inflateSpacer);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.content_padding_lr);
        listView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
    }

    @Override // com.google.android.music.ui.common.MediaListGridFragment
    protected boolean getSupportsFastScroll() {
        return true;
    }

    /* loaded from: classes2.dex */
    private final class GenresAdapter extends MediaListCardAdapter {
        private GenresAdapter(GenreAlbumGridViewFragment fragment) {
            super(fragment, GenreAlbumGridViewFragment.this.mTileMetadata.getLayoutId());
            registerDataSetObserver(new DataSetObserver() { // from class: com.google.android.music.ui.mylibrary.GenreAlbumGridViewFragment.GenresAdapter.1
                @Override // android.database.DataSetObserver
                public void onChanged() {
                    GenreAlbumGridViewFragment.this.initEmptyScreen();
                }
            });
        }

        private GenresAdapter(GenreAlbumGridViewFragment fragment, Cursor cursor) {
            super(fragment, GenreAlbumGridViewFragment.this.mTileMetadata.getLayoutId(), cursor);
        }

        @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
        public View newView(Context context, Cursor cursor, ViewGroup parent) {
            View newView = super.newView(context, cursor, parent);
            if (newView instanceof PlayCardView) {
                ((PlayCardView) newView).setThumbnailAspectRatio(GenreAlbumGridViewFragment.this.mTileMetadata.getThumbnailAspectRatio());
            }
            return newView;
        }

        @Override // com.google.android.music.ui.common.MediaListCursorAdapter
        protected void bindViewToMediaListItem(View view, Context context, Cursor cursor, long itemId) {
            Document document = new Document();
            document.setId(cursor.getLong(0));
            String string = cursor.getString(1);
            boolean z = cursor.getInt(2) != 0;
            document.setTitle(string);
            document.setType(Document.Type.GENRE);
            document.setHasLocal(z);
            if (view instanceof PlayCardView) {
                ((PlayCardView) view).bind(document, GenreAlbumGridViewFragment.this.mCardsContextMenuDelegate);
            }
            document.setCollectionId("my_library_genres");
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
            emptyScreen.configureSubscribeScreen(R.string.empty_screen_woodstock_genre_subtext);
        } else {
            emptyScreen.configureImageView(R.drawable.ic_grey_genre_48px);
            emptyScreen.configureTextView(R.string.empty_screen_genre_text);
            emptyScreen.configureSubTextView(R.string.empty_screen_genre_subtext);
            if (Feature.get().isBrowseStationEnabled()) {
                emptyScreen.configureButtonView(R.string.empty_screen_browse_genre_button, new View.OnClickListener() { // from class: com.google.android.music.ui.mylibrary.GenreAlbumGridViewFragment.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AppNavigation.showHomeScreen((BaseActivity) GenreAlbumGridViewFragment.this.getActivity(), HomeActivity.Screen.BROWSE_STATIONS, false);
                    }
                });
            }
        }
    }
}
