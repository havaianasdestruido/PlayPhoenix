package com.google.android.music.medialist;

import android.util.Log;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.store.MusicFile;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SongData extends GenericJson {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_LIST);
    @Key("album")
    public String mAlbum;
    @Key("albumArtist")
    public String mAlbumArtist;
    @Key("albumArtistId")
    public long mAlbumArtistId;
    @Key("albumId")
    public long mAlbumId;
    @Key("artist")
    public String mArtist;
    @Key("artistSort")
    public String mArtistSort;
    @Key("domainParam")
    public String mDomainParam;
    @Key("duration")
    public long mDuration;
    @Key("hasLocal")
    public int mHasLocal;
    @Key("hasRemote")
    public int mHasRemote;
    @Key("rating")
    public int mRating;
    @Key("sourceId")
    public String mSourceId;
    @Key("title")
    public String mTitle;

    public MusicFile formatAsMusicFile(MusicFile file) {
        if (file == null) {
            file = new MusicFile();
        }
        file.reset();
        file.setTrackArtist(this.mArtist);
        file.setAlbumName(this.mAlbum);
        file.setTitle(this.mTitle);
        file.setAlbumArtist(this.mAlbumArtist);
        file.setDurationInMilliSec(this.mDuration);
        file.setDomain(ContentIdentifier.Domain.SHARED);
        return file;
    }

    public static SongData parseFromJson(String s) {
        try {
            return (SongData) LegacyJsonUtils.parseFromJsonString(SongData.class, s);
        } catch (IOException e) {
            if (LOGV) {
                String valueOf = String.valueOf(s);
                Log.d("SongData", valueOf.length() != 0 ? "Failed to parse song s=".concat(valueOf) : new String("Failed to parse song s="), e);
                return null;
            }
            return null;
        }
    }

    public static String toJson(SongData song) {
        return LegacyJsonUtils.toJsonString(song);
    }
}
