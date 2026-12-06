package com.google.android.music.medialist;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.utils.DebugUtils;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class SharedSongList extends ExternalSongList {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_LIST);
    protected static final String TAG = "SharedSongList";

    public SharedSongList(ContentIdentifier.Domain domain) {
        super(domain);
    }

    public SharedSongList(Parcel in) {
        super(in);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ArrayList<Object> createRow(long id, String[] cursorCols, SongData song) {
        ArrayList<Object> arrayList = new ArrayList<>(cursorCols.length);
        for (String str : cursorCols) {
            if (str.equals("_id") || str.equals("audio_id")) {
                arrayList.add(Long.valueOf(id));
            } else if (str.equals("artist")) {
                arrayList.add(song.mArtist);
            } else if (str.equals("album")) {
                arrayList.add(song.mAlbum);
            } else if (str.equals("title")) {
                arrayList.add(song.mTitle);
            } else if (str.equals("album_id")) {
                arrayList.add(Long.valueOf(song.mAlbumId));
            } else if (str.equals("AlbumArtistId")) {
                arrayList.add(Long.valueOf(song.mAlbumArtistId));
            } else if (str.equals("AlbumArtist")) {
                arrayList.add(song.mAlbumArtist);
            } else if (str.equals("artistSort")) {
                arrayList.add(song.mArtistSort);
            } else if (str.equals("is_podcast")) {
                arrayList.add("0");
            } else if (str.equals("bookmark")) {
                arrayList.add("0");
            } else if (str.equals("duration")) {
                arrayList.add(Long.valueOf(song.mDuration));
            } else if (str.equals("hasRemote")) {
                arrayList.add(Integer.valueOf(song.mHasRemote));
            } else if (str.equals("hasLocal")) {
                arrayList.add(Integer.valueOf(song.mHasLocal));
            } else if (str.equals("Rating")) {
                arrayList.add(Integer.valueOf(song.mRating));
            } else if (str.equals("RatingTimestampMicrosec")) {
                arrayList.add("0");
            } else if (str.equals("SourceId")) {
                arrayList.add(song.mSourceId);
            } else if (str.equals("year")) {
                arrayList.add("0");
            } else if (str.equals("Genre")) {
                arrayList.add("");
            } else if (str.equals("StoreId")) {
                arrayList.add(null);
            } else if (str.equals("SongId")) {
                arrayList.add("0");
            } else if (str.equals("SourceAccount")) {
                arrayList.add("0");
            } else if (str.equals("Domain")) {
                arrayList.add(Integer.valueOf(getDomain().ordinal()));
            } else if (str.equals("domainParam")) {
                arrayList.add(song.mDomainParam);
            } else if (str.equals("Size")) {
                arrayList.add("0");
            } else if (str.equals("Nid")) {
                arrayList.add(null);
            } else if (str.equals("StoreAlbumId")) {
                arrayList.add(null);
            } else if (str.equals("ArtistMetajamId")) {
                arrayList.add(null);
            } else if (str.equals("artist_id")) {
                arrayList.add(null);
            } else if (str.equals("ArtistArtLocation")) {
                arrayList.add(null);
            } else {
                String valueOf = String.valueOf(str);
                Log.w(TAG, valueOf.length() != 0 ? "Nulling out projection: ".concat(valueOf) : new String("Nulling out projection: "));
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void logProjection(String[] proj) {
        if (proj == null) {
            return;
        }
        for (int i = 0; i < proj.length; i++) {
            String str = proj[i];
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 19);
            sb.append("proj[");
            sb.append(i);
            sb.append("]: ");
            sb.append(str);
            Log.d(TAG, sb.toString());
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        throw new UnsupportedOperationException("getContainerDescriptor() is not supported for external shared lists");
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        String valueOf = String.valueOf(getClass().getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "Document creation is not supported for ".concat(valueOf) : new String("Document creation is not supported for "));
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return LOGV;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
