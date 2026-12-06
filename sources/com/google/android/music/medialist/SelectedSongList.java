package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.document.Document;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;

/* loaded from: classes2.dex */
public class SelectedSongList extends SongList {
    public static final Parcelable.Creator<SelectedSongList> CREATOR = newParcelableCreator(SelectedSongList.class);
    private final ContainerDescriptor mContainerDescriptor;
    private final long[] mMusicIds;

    public SelectedSongList(ContainerDescriptor descriptor, long[] musicIds) {
        super(0, false, true);
        this.mMusicIds = musicIds;
        this.mContainerDescriptor = descriptor;
    }

    public SelectedSongList(Parcel in) {
        super(in);
        this.mMusicIds = in.createLongArray();
        this.mContainerDescriptor = (ContainerDescriptor) in.readParcelable(ContainerDescriptor.class.getClassLoader());
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return this.mContainerDescriptor;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mContainerDescriptor.toString(), encodeArg(this.mMusicIds)};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLongArray(this.mMusicIds);
        dest.writeParcelable(this.mContainerDescriptor, 0);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mContainerDescriptor.getName();
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        return "";
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AudioContract.getSelectedAudioUri(this.mMusicIds);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsAppendToPlaylist() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public int appendToPlaylist(Context context, long playlistId) {
        return MusicContent.Playlists.appendItemsToPlayList(context.getContentResolver(), playlistId, this.mMusicIds, getDupeAction());
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMultipleEntries() {
        return this.mMusicIds.length > 1;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        String valueOf = String.valueOf(getClass().getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "Document creation is not supported for ".concat(valueOf) : new String("Document creation is not supported for "));
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return null;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
