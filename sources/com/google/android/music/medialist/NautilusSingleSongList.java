package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.music.document.Document;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class NautilusSingleSongList extends NautilusSongList {
    public static final Parcelable.Creator<NautilusSingleSongList> CREATOR = newParcelableCreator(NautilusSingleSongList.class);
    private final ContainerDescriptor mContainerDescriptor;
    private final String mNautilusTrackId;
    private final String mTrackTitle;

    public NautilusSingleSongList(ContainerDescriptor containerDescriptor, String nautilusTrackId, String trackTitle) {
        if (TextUtils.isEmpty(nautilusTrackId)) {
            String valueOf = String.valueOf(nautilusTrackId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid nautilus track id: ".concat(valueOf) : new String("Invalid nautilus track id: "));
        }
        this.mNautilusTrackId = nautilusTrackId;
        this.mTrackTitle = trackTitle;
        this.mContainerDescriptor = containerDescriptor;
    }

    public NautilusSingleSongList(Parcel in) {
        super(in);
        this.mNautilusTrackId = in.readString();
        this.mTrackTitle = in.readString();
        this.mContainerDescriptor = (ContainerDescriptor) in.readParcelable(ContainerDescriptor.class.getClassLoader());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mNautilusTrackId);
        dest.writeString(this.mTrackTitle);
        dest.writeParcelable(this.mContainerDescriptor, 0);
    }

    @Override // com.google.android.music.medialist.NautilusSongList
    public boolean isAllInLibrary(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, AudioContract.getTrackUriByMetajamId(this.mNautilusTrackId), new String[]{"_id"}, null, null, null, false, false);
        if (query != null) {
            try {
                return query.getCount() != 0;
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return false;
    }

    @Override // com.google.android.music.medialist.NautilusSongList
    public boolean isAnyPersistentNautilusInLibrary(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, getContentUri(context).buildUpon().appendQueryParameter("onlyInDb", "true").build(), new String[]{"isAllPersistentNautilus"}, null, null, null, false, false);
        if (query != null) {
            do {
                try {
                    if (query.moveToNext()) {
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            } while (query.getInt(0) == 0);
            return true;
        }
        return false;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AudioContract.getNautilusAudioUri(this.mNautilusTrackId);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mContainerDescriptor.toString(), this.mNautilusTrackId, this.mTrackTitle};
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mNautilusTrackId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mTrackTitle;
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
