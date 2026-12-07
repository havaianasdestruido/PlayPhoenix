package com.google.android.music.ui;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.net.NetworkPolicyMonitor;

/* loaded from: classes2.dex */
class AllTracksListAdapter extends TrackListAdapter {
    public AllTracksListAdapter(MusicFragment musicFragment, int layout, MediaList medialist, NetworkPolicyMonitor networkPolicyMonitor) {
        super(musicFragment, layout, medialist, networkPolicyMonitor);
    }

    public AllTracksListAdapter(MusicFragment musicFragment, int layout, MediaList mediaList, Cursor cursor, NetworkPolicyMonitor networkPolicyMonitor) {
        super(musicFragment, layout, mediaList, cursor, networkPolicyMonitor);
    }

    @Override // com.google.android.music.ui.PlayableObjectListAdapter
    public Document getDocument(int position) {
        Document document = super.getDocument(position);
        document.setCollectionId("my_library_songs");
        document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.MY_LIBRARY);
        document.setPosition(position);
        return document;
    }

    @Override // com.google.android.music.ui.TrackListAdapter, com.google.android.music.ui.common.MediaListCursorAdapter
    public void bindViewToMediaListItem(View view, Context context, Cursor cursor, long itemId) {
        super.bindViewToMediaListItem(view, context, cursor, itemId);
        getImpressionLoggingHelper().logCardImpression(getDocument(cursor.getPosition()));
    }
}
