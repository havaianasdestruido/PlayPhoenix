package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.Factory;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class ArtistCanonicalIdParser extends CanonicalIdParser {
    NetworkPolicyMonitor mNetworkPolicyMonitor;

    public ArtistCanonicalIdParser(Context context, MusicPreferences musicPreferences) {
        super(context, musicPreferences);
        this.mNetworkPolicyMonitor = Factory.getNetworkPolicyMonitor(this.mContext);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdParser
    public SongList getSongList(Uri canonicalId, boolean shouldFilter) {
        String lastPathSegment = canonicalId.getLastPathSegment();
        if (this.mNetworkPolicyMonitor.isStreamingAvailable()) {
            if ("metajamArtist".equals(lastPathSegment)) {
                String metajamId = getMetajamId(canonicalId);
                if (metajamId == null) {
                    return null;
                }
                return getNautilusArtistSongList(metajamId);
            } else if ("artist".equals(lastPathSegment)) {
                return getArtistSongList(getLocalId(canonicalId), shouldFilter);
            }
        } else if ("metajamArtist".equals(lastPathSegment) || "artist".equals(lastPathSegment)) {
            return getArtistSongList(getLocalId(canonicalId), shouldFilter);
        }
        return null;
    }

    private SongList getArtistSongList(long artistId, boolean shouldFilter) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(ArtistContract.getArtistsUri(artistId), new String[]{"_id", "ArtistMetajamId", "artist"}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (!performSafeQuery.moveToNext()) {
                return null;
            }
            return new ArtistSongList(artistId, performSafeQuery.getString("artist"), 0, shouldFilter);
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }

    private SongList getNautilusArtistSongList(String metajamId) {
        ColumnIndexableCursor performSafeQuery = performSafeQuery(ArtistContract.getNautilusArtistsUri(metajamId), new String[]{"_id", "ArtistMetajamId", "artist"}, true);
        if (performSafeQuery == null) {
            return null;
        }
        try {
            if (!performSafeQuery.moveToNext()) {
                return null;
            }
            return new NautilusArtistSongList(metajamId, performSafeQuery.getString("artist"));
        } finally {
            IOUtils.safeClose(performSafeQuery);
        }
    }
}
