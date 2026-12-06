package com.google.android.music.medialist;

import android.content.Context;
import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public abstract class NautilusSongList extends ExternalSongList implements NautilusMediaList {
    protected static final String TAG = "NautilusSongList";
    private long[] mLocalIds;

    public NautilusSongList() {
        super(ContentIdentifier.Domain.NAUTILUS, false);
    }

    public NautilusSongList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        return true;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    public boolean isAllInLibrary(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, getFullContentUri(context), new String[]{"_id"}, null, null, null);
        if (query != null) {
            do {
                try {
                    if (!query.moveToNext()) {
                        return true;
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            } while (!ProjectionUtils.isFauxNautilusId(query.getLong(0)));
            return false;
        }
        return false;
    }

    public boolean isAnyPersistentNautilusInLibrary(Context context) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public boolean isAddToStoreSupported() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsAppendToPlaylist() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public int appendToPlaylist(Context context, long playlistId) {
        long[] addToStore = addToStore(context, false);
        this.mLocalIds = addToStore;
        if (addToStore == null || addToStore.length <= 0) {
            return 0;
        }
        SelectedSongList selectedSongList = new SelectedSongList(ContainerDescriptor.newUnknownContainerDescriptor(), this.mLocalIds);
        selectedSongList.setDupeAction(getDupeAction());
        return selectedSongList.appendToPlaylist(context, playlistId);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMultipleEntries() {
        return this.mLocalIds.length > 1;
    }
}
