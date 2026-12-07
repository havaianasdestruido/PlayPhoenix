package com.google.android.music.ui.explore;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.database.Cursor;
import com.google.android.music.Factory;
import com.google.android.music.document.Document;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.mylibrary.AlbumsRecyclerAdapter;

/* loaded from: classes2.dex */
public class NewReleasesRecyclerAdapter extends AlbumsRecyclerAdapter {
    public NewReleasesRecyclerAdapter(Context context, String title, PlayCardView.ContextMenuDelegate menuDelegate) {
        super(context, title, menuDelegate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.mylibrary.AlbumsRecyclerAdapter, com.google.android.music.ui.common.MediaListRecyclerAdapter
    public Document getDocument(Cursor cursor, int position) {
        Document document = super.getDocument(cursor, position);
        document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.NEW_RELEASES);
        document.setCollectionId("new_releases_album");
        document.setPosition(position);
        Factory.getMusicEventLogger(getContext()).logCardImpressionAsync(document);
        return document;
    }
}
