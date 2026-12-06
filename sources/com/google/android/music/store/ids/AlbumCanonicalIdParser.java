package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class AlbumCanonicalIdParser extends CanonicalIdParser {
    public AlbumCanonicalIdParser(Context context, MusicPreferences musicPreferences) {
        super(context, musicPreferences);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdParser
    public SongList getSongList(Uri canonicalId, boolean shouldFilter) {
        String lastPathSegment = canonicalId.getLastPathSegment();
        if ("metajamAlbum".equals(lastPathSegment)) {
            String metajamId = getMetajamId(canonicalId);
            if (metajamId == null) {
                return null;
            }
            return new NautilusAlbumSongList(metajamId);
        } else if ("album".equals(lastPathSegment)) {
            return new AlbumSongList(getLocalId(canonicalId), shouldFilter);
        } else {
            return null;
        }
    }
}
