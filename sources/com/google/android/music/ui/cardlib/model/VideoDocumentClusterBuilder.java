package com.google.android.music.ui.cardlib.model;

import android.database.Cursor;
import android.text.TextUtils;
import com.google.android.music.document.Document;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class VideoDocumentClusterBuilder {
    public static final String[] SONG_COLUMNS = {"_id", "Nid", "title", "artist", "Vid", "VThumbnailUrl"};

    public static ArrayList<Document> buildVideoDocumentList(Cursor cursor, boolean showArtist) {
        ArrayList<Document> arrayList = new ArrayList<>(cursor.getCount());
        cursor.moveToPosition(-1);
        while (cursor.moveToNext()) {
            Document videoDocument = getVideoDocument(cursor, showArtist);
            if (!TextUtils.isEmpty(videoDocument.getVideoId()) && !TextUtils.isEmpty(videoDocument.getVideoThumbnailUrl())) {
                arrayList.add(videoDocument);
            }
        }
        return arrayList;
    }

    public static Document getVideoDocument(Cursor cursor, boolean showArtist) {
        Document document = new Document();
        document.setType(Document.Type.VIDEO);
        Document populateDocumentFromSongCursor = populateDocumentFromSongCursor(document, cursor);
        if (showArtist) {
            populateDocumentFromSongCursor.setSubTitle(populateDocumentFromSongCursor.getArtistName());
        }
        return populateDocumentFromSongCursor;
    }

    private static Document populateDocumentFromSongCursor(Document doc, Cursor cursor) {
        doc.setId(cursor.getLong(0));
        if (!cursor.isNull(1)) {
            doc.setTrackMetajamId(cursor.getString(1));
        }
        doc.setTitle(cursor.getString(2));
        doc.setArtistName(cursor.getString(3));
        if (!cursor.isNull(4)) {
            doc.setVideoId(cursor.getString(4));
        }
        if (!cursor.isNull(5)) {
            doc.setVideoThumbnailUrl(cursor.getString(5));
        }
        return doc;
    }
}
