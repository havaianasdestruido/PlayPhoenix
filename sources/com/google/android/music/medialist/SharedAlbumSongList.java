package com.google.android.music.medialist;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.DebugUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class SharedAlbumSongList extends SharedSongList {
    private static final String TAG = "SharedAlbumSongList";
    private String mAlbumArtUrl;
    private SongDataList mSongs;
    private String mStoreUrl;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_LIST);
    private static final boolean LOG_PROJ = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    public static final Parcelable.Creator<SharedAlbumSongList> CREATOR = newParcelableCreator(SharedAlbumSongList.class);

    public SharedAlbumSongList(String albumArtUrl, String storeUrl, SongDataList songs) {
        super(ContentIdentifier.Domain.SHARED);
        this.mAlbumArtUrl = albumArtUrl;
        this.mStoreUrl = storeUrl;
        this.mSongs = songs;
    }

    public SharedAlbumSongList(Parcel in) {
        super(in);
        this.mAlbumArtUrl = in.readString();
        this.mStoreUrl = in.readString();
        this.mSongs = SongDataList.parseFromJson(in.readString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mAlbumArtUrl);
        dest.writeString(this.mStoreUrl);
        dest.writeString(SongDataList.toJson(this.mSongs));
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Cursor getSongCursor(Context context, ContentIdentifier songId, String[] proj) {
        ArrayList<Object> createRow;
        if (songId == null || this.mSongs == null) {
            return null;
        }
        String[] strArr = new String[proj.length];
        if (LOG_PROJ) {
            logProjection(proj);
        }
        for (int i = 0; i < proj.length; i++) {
            strArr[i] = proj[i];
        }
        SongData songData = this.mSongs.mList.get((int) songId.getId());
        if (songData == null || (createRow = createRow(songId.getId(), proj, songData)) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        matrixCursor.addRow(createRow);
        return createMediaCursor(context, matrixCursor);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Cursor createSyncCursor(Context context, String[] proj) {
        if (this.mSongs == null || proj == null) {
            return null;
        }
        String[] strArr = new String[proj.length];
        if (LOG_PROJ) {
            logProjection(proj);
        }
        for (int i = 0; i < proj.length; i++) {
            strArr[i] = proj[i];
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        for (int i2 = 0; i2 < this.mSongs.mList.size(); i2++) {
            ArrayList<Object> createRow = createRow(i2, strArr, this.mSongs.mList.get(i2));
            if (createRow != null) {
                matrixCursor.addRow(createRow);
            } else {
                Log.w(TAG, "Failed to create row");
            }
        }
        return matrixCursor;
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public String getAlbumArtUrl(Context context) {
        return this.mAlbumArtUrl;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mAlbumArtUrl, this.mStoreUrl, SongDataList.toJson(this.mSongs)};
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        SongDataList songDataList = this.mSongs;
        if (songDataList == null || songDataList.mList == null || this.mSongs.mList.size() == 0) {
            return null;
        }
        return this.mSongs.mList.get(0).mAlbum;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        SongDataList songDataList = this.mSongs;
        if (songDataList == null || songDataList.mList == null || this.mSongs.mList.size() == 0) {
            return null;
        }
        return this.mSongs.mList.get(0).mArtist;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean hasDifferentTrackArtists(Context context) {
        Iterator<SongData> it = this.mSongs.mList.iterator();
        String str = null;
        while (it.hasNext()) {
            String str2 = it.next().mArtist;
            if (str != null && !str.equals(str2)) {
                return true;
            }
            str = str2;
        }
        return false;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getStoreUrl() {
        return this.mStoreUrl;
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return null;
    }

    @Override // com.google.android.music.medialist.SharedSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.SharedSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
