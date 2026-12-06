package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class NautilusArtistSongList extends NautilusSongList {
    public static final Parcelable.Creator<NautilusArtistSongList> CREATOR = newParcelableCreator(NautilusArtistSongList.class);
    private static final long UNKNOWN_ID = -1;
    private String mArtistArtUrl;
    private final String mArtistName;
    private final long mId;
    private final String mNautilusArtistId;

    public NautilusArtistSongList(String nautilusArtistId, String name) {
        this.mId = -1L;
        this.mNautilusArtistId = nautilusArtistId;
        this.mArtistName = name;
    }

    public NautilusArtistSongList(long id, String nautilusArtistId, String name) {
        Preconditions.checkState(id != -1, "Cannot pass in an unknown ID");
        this.mId = id;
        this.mNautilusArtistId = nautilusArtistId;
        this.mArtistName = name;
    }

    public NautilusArtistSongList(Parcel in) {
        super(in);
        this.mId = in.readLong();
        this.mNautilusArtistId = in.readString();
        this.mArtistName = in.readString();
        this.mArtistArtUrl = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLong(this.mId);
        dest.writeString(this.mNautilusArtistId);
        dest.writeString(this.mArtistName);
        dest.writeString(this.mArtistArtUrl);
    }

    @Override // com.google.android.music.medialist.MediaList
    public long getArtistId(Context context) {
        return this.mId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mNautilusArtistId, this.mArtistName};
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return ArtistContract.getAudioByNautilusArtistUri(this.mNautilusArtistId, null);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mArtistName;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        return context.getResources().getString(R.string.songs_all);
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public String getAlbumArtUrl(Context context) {
        if (this.mArtistArtUrl == null) {
            this.mArtistArtUrl = MusicUtils.getNautilusArtistArtUrl(context, this.mNautilusArtistId);
        }
        return this.mArtistArtUrl;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean hasDifferentTrackArtists(Context context) {
        return false;
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mNautilusArtistId;
    }

    @Override // com.google.android.music.medialist.NautilusSongList
    public boolean isAllInLibrary(Context context) {
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newNautilusArtistDescriptor(getArtistId(context), getNautilusId(), getName(context));
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        MusicUtils.assertNotMainThread();
        return DocumentFactory.makeAllSongsArtistDocument(getArtistId(context), this.mNautilusArtistId, this.mArtistName, getAlbumArtUrl(context), true);
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.Type.NAUTILUS_ARTIST, getArtistId(context), getNautilusId(), null);
    }

    @Override // com.google.android.music.medialist.NautilusSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.NautilusSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
