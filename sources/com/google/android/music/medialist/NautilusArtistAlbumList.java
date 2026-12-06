package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class NautilusArtistAlbumList extends NautilusAlbumList {
    public static final Parcelable.Creator<NautilusArtistAlbumList> CREATOR = newParcelableCreator(NautilusArtistAlbumList.class);
    private String mArtistName;
    private final String mNautilusArtistId;

    public NautilusArtistAlbumList(String nautilusArtistId, String artistName) {
        if (TextUtils.isEmpty(nautilusArtistId)) {
            String valueOf = String.valueOf(nautilusArtistId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid artist id: ".concat(valueOf) : new String("Invalid artist id: "));
        }
        this.mNautilusArtistId = nautilusArtistId;
        this.mArtistName = artistName;
    }

    public NautilusArtistAlbumList(Parcel in) {
        super(in);
        this.mNautilusArtistId = in.readString();
        this.mArtistName = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mNautilusArtistId);
        dest.writeString(this.mArtistName);
    }

    public NautilusArtistAlbumList(String nautilusArtistId) {
        this(nautilusArtistId, null);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mNautilusArtistId, this.mArtistName};
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return ArtistContract.getAlbumsByNautilusArtistsUri(this.mNautilusArtistId);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        if (TextUtils.isEmpty(this.mArtistName)) {
            ColumnIndexableCursor query = MusicUtils.query(context, ArtistContract.getNautilusArtistsUri(this.mNautilusArtistId), new String[]{"artist"}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        this.mArtistName = query.getString(0);
                    }
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            if (TextUtils.isEmpty(this.mArtistName)) {
                this.mArtistName = context.getString(R.string.unknown_artist_name);
            }
        }
        return this.mArtistName;
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mNautilusArtistId;
    }
}
