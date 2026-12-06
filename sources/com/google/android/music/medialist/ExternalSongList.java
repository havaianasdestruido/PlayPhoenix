package com.google.android.music.medialist;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.MusicFile;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public abstract class ExternalSongList extends SongList {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_LIST);
    private static final String TAG = "ExternalSongList";

    public ExternalSongList(ContentIdentifier.Domain domain) {
        this(domain, true);
    }

    public ExternalSongList(ContentIdentifier.Domain domain, boolean includeExternal) {
        super(0, domain, LOGV, includeExternal);
        if (domain == null) {
            throw null;
        }
        if (domain == ContentIdentifier.Domain.DEFAULT) {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean isRewindingSongsAllowed() {
        return LOGV;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean isAlbumInfoExpandableInMediaPlayback() {
        return LOGV;
    }

    public ExternalSongList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return LOGV;
    }

    @Override // com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    @Override // com.google.android.music.medialist.MediaList
    public Cursor getSongCursor(Context context, ContentIdentifier songId, String[] cols) {
        return getCursor(context, cols);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return null;
    }

    public String getAlbumArtUrl(Context context) {
        return null;
    }

    public int getItemCount() {
        throw new UnsupportedOperationException();
    }

    public MusicFile getMusicFile(int position, MusicFile file) {
        throw new UnsupportedOperationException();
    }

    public boolean isAddToStoreSupported() {
        return LOGV;
    }

    public long[] addToStore(Context context, boolean addToLibrary) {
        if (isAddToStoreSupported()) {
            return MusicContent.addExternalSongsToStore(context, getContentUri(context), addToLibrary);
        }
        String valueOf = String.valueOf(toString());
        Log.w(TAG, valueOf.length() != 0 ? "addToDatabase called on a song list that doesn't support the operation: ".concat(valueOf) : new String("addToDatabase called on a song list that doesn't support the operation: "));
        return null;
    }
}
