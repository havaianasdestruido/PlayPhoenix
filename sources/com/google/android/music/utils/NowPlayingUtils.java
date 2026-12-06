package com.google.android.music.utils;

import com.google.android.music.document.Document;

/* loaded from: classes2.dex */
public class NowPlayingUtils {
    public static Document createNowPlayingArtDocument(String trackMetajamId, long albumId, String artUrl) {
        Document document = new Document();
        document.setArtUrl(artUrl);
        if (MetajamIdUtils.isPodcastEpisode(trackMetajamId)) {
            document.setType(Document.Type.PODCAST_EPISODE);
            document.setPodcastEpisodeId(trackMetajamId);
        } else {
            document.setType(Document.Type.ALBUM);
            document.setId(albumId);
        }
        return document;
    }
}
