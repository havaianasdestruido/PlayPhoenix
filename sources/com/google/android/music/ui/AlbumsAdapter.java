package com.google.android.music.ui;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.music.document.Document;
import com.google.android.music.ui.cardlib.layout.PlayCardClusterMetadata;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.common.AlbumGridFragment;

/* loaded from: classes2.dex */
public class AlbumsAdapter extends FakeNthCardMediaListCardAdapter {
    protected PlayCardView.ContextMenuDelegate mCardsContextMenuDelegate;
    private boolean mIsTablet;
    private static String TAG = "AlbumsAdapter";
    public static final String[] PROJECTION = {"_id", "album_name", "album_artist", "album_artist_id", "hasLocal", "artworkUrl", "StoreAlbumId", "ArtistMetajamId"};
    static final PlayCardClusterMetadata.CardMetadata sTileMetadata = PlayCardClusterMetadata.CARD_SMALL;

    public AlbumsAdapter(MusicFragment fragment, PlayCardView.ContextMenuDelegate cardsContextMenuDelegate) {
        super(fragment, sTileMetadata.getLayoutId(), sTileMetadata.getLayoutId(), 0);
        this.mCardsContextMenuDelegate = cardsContextMenuDelegate;
        init();
    }

    public AlbumsAdapter(AlbumGridFragment fragment, Cursor cursor, PlayCardView.ContextMenuDelegate cardsContextMenuDelegate) {
        super(fragment, sTileMetadata.getLayoutId(), sTileMetadata.getLayoutId(), 0, cursor);
        this.mCardsContextMenuDelegate = cardsContextMenuDelegate;
        init();
    }

    protected void init() {
        setDisableFake(true);
        this.mIsTablet = UIStateManager.getInstance(getContext()).getPrefs().isTabletMusicExperience();
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        View newView = super.newView(context, cursor, parent);
        if (newView instanceof PlayCardView) {
            ((PlayCardView) newView).setThumbnailAspectRatio(sTileMetadata.getThumbnailAspectRatio());
        }
        return newView;
    }

    @Override // com.google.android.music.ui.FakeNthCardMediaListCardAdapter
    public View getFakeView(int position, View convertView, ViewGroup parent) {
        Log.wtf(TAG, "Subclass must override this method to support fake view");
        return new FrameLayout(convertView.getContext());
    }

    @Override // com.google.android.music.ui.common.MediaListCursorAdapter
    protected void bindViewToMediaListItem(View view, Context context, Cursor cursor, long itemId) {
        Document document = new Document();
        long j = cursor.getLong(0);
        document.setId(j);
        document.setAlbumId(j);
        String string = cursor.getString(1);
        String string2 = cursor.getString(2);
        long j2 = cursor.getLong(3);
        String string3 = cursor.isNull(5) ? null : cursor.getString(5);
        String string4 = cursor.isNull(6) ? null : cursor.getString(6);
        String string5 = cursor.isNull(7) ? null : cursor.getString(7);
        boolean z = cursor.getInt(4) != 0;
        document.setTitle(string);
        document.setSubTitle(string2);
        document.setAlbumName(string);
        document.setArtistId(j2);
        document.setArtistName(string2);
        document.setArtUrl(string3);
        document.setType(Document.Type.ALBUM);
        document.setAlbumMetajamId(string4);
        document.setArtistMetajamId(string5);
        document.setHasLocal(z);
        document.setCollectionId("my_library_albums");
        document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.MY_LIBRARY);
        document.setPosition(cursor.getPosition());
        if (view instanceof PlayCardView) {
            ((PlayCardView) view).bind(document, this.mCardsContextMenuDelegate);
        }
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
