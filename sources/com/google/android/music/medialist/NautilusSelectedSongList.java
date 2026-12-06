package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.document.Document;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.TagNormalizer;

/* loaded from: classes2.dex */
public class NautilusSelectedSongList extends NautilusSongList {
    public static final Parcelable.Creator<NautilusSelectedSongList> CREATOR = newParcelableCreator(NautilusSelectedSongList.class);
    private ContainerDescriptor mContainerDescriptor;
    protected final String[] mMetajamIds;

    public NautilusSelectedSongList(ContainerDescriptor containerDescriptor, String[] metajamIds) {
        this.mMetajamIds = metajamIds;
        this.mContainerDescriptor = containerDescriptor;
    }

    public NautilusSelectedSongList(Parcel in) {
        super(in);
        this.mMetajamIds = in.createStringArray();
        this.mContainerDescriptor = (ContainerDescriptor) in.readParcelable(ContainerDescriptor.class.getClassLoader());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeStringArray(this.mMetajamIds);
        dest.writeParcelable(this.mContainerDescriptor, 0);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mContainerDescriptor.toString(), encodeArg(this.mMetajamIds)};
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AudioContract.getNautilusSelectedAudioUri(this.mMetajamIds);
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return null;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return this.mContainerDescriptor;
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

    @Override // com.google.android.music.medialist.NautilusSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.NautilusSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
