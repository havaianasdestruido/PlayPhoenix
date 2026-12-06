package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.keepon.KeepOnException;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.ParcelUtils;
import com.google.android.music.utils.StringUtils;

/* loaded from: classes2.dex */
public class NautilusAlbumSongList extends NautilusSongList {
    public static final Parcelable.Creator<NautilusAlbumSongList> CREATOR = newParcelableCreator(NautilusAlbumSongList.class);
    private String mAlbumArtUrl;
    private String mAlbumName;
    private int mAlbumYear;
    private String mArtistMetajamId;
    private String mArtistName;
    private String mDescription;
    private MediaList.DescriptionAttribution mDescriptionAttribution;
    private ExplicitType mExplicitType;
    private long mLocalAlbumId;
    private boolean mMetadataPulled;
    private final String mNautilusAlbumId;

    public NautilusAlbumSongList(String nautilusAlbumId) {
        this.mAlbumYear = 0;
        this.mLocalAlbumId = -1L;
        this.mExplicitType = ExplicitType.UNKNOWN;
        this.mMetadataPulled = false;
        this.mNautilusAlbumId = nautilusAlbumId;
    }

    public NautilusAlbumSongList(String nautilusAlbumId, String artistMetajamId, String albumName, String artistName, String description, String artUrl, ExplicitType explicitType) {
        this.mAlbumYear = 0;
        this.mLocalAlbumId = -1L;
        this.mExplicitType = ExplicitType.UNKNOWN;
        this.mMetadataPulled = false;
        this.mNautilusAlbumId = StringUtils.returnStringIfNotEmpty(nautilusAlbumId);
        this.mArtistMetajamId = StringUtils.returnStringIfNotEmpty(artistMetajamId);
        this.mAlbumName = StringUtils.returnStringIfNotEmpty(albumName);
        this.mArtistName = StringUtils.returnStringIfNotEmpty(artistName);
        this.mDescription = StringUtils.returnStringIfNotEmpty(description);
        this.mAlbumArtUrl = StringUtils.returnStringIfNotEmpty(artUrl);
        this.mExplicitType = explicitType == null ? ExplicitType.UNKNOWN : explicitType;
    }

    public NautilusAlbumSongList(Parcel in) {
        super(in);
        this.mAlbumYear = 0;
        this.mLocalAlbumId = -1L;
        this.mExplicitType = ExplicitType.UNKNOWN;
        this.mMetadataPulled = false;
        this.mNautilusAlbumId = in.readString();
        this.mAlbumName = in.readString();
        this.mArtistName = in.readString();
        this.mAlbumArtUrl = in.readString();
        this.mDescription = in.readString();
        this.mDescriptionAttribution = (MediaList.DescriptionAttribution) in.readParcelable(MediaList.DescriptionAttribution.class.getClassLoader());
        this.mAlbumYear = in.readInt();
        this.mLocalAlbumId = in.readLong();
        this.mArtistMetajamId = in.readString();
        this.mExplicitType = (ExplicitType) in.readSerializable();
        this.mMetadataPulled = ParcelUtils.readBoolean(in);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mNautilusAlbumId);
        dest.writeString(this.mAlbumName);
        dest.writeString(this.mArtistName);
        dest.writeString(this.mAlbumArtUrl);
        dest.writeString(this.mDescription);
        dest.writeParcelable(this.mDescriptionAttribution, 0);
        dest.writeInt(this.mAlbumYear);
        dest.writeLong(this.mLocalAlbumId);
        dest.writeString(this.mArtistMetajamId);
        dest.writeSerializable(this.mExplicitType);
        ParcelUtils.writeBoolean(dest, this.mMetadataPulled);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mNautilusAlbumId, this.mArtistMetajamId, this.mAlbumName, this.mArtistName, this.mDescription, this.mAlbumArtUrl, this.mExplicitType.name()};
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return AlbumContract.getAudioInNautilusAlbumUri(this.mNautilusAlbumId);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        if (this.mAlbumName == null) {
            getNames(context);
        }
        return this.mAlbumName;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        return getAlbumArtist(context);
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public String getAlbumArtUrl(Context context) {
        if (this.mAlbumArtUrl == null) {
            getNames(context);
        }
        return this.mAlbumArtUrl;
    }

    public String getArtistMetajamId(Context context) {
        if (this.mArtistMetajamId == null) {
            getNames(context);
        }
        return this.mArtistMetajamId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public long getAlbumId(Context context) {
        if (this.mLocalAlbumId == -1) {
            String str = this.mAlbumName;
            String str2 = this.mArtistName;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                Object obj = new Object();
                try {
                    if (MusicPreferences.getMusicPreferences(context, obj).isNautilusEnabled()) {
                        ColumnIndexableCursor query = MusicUtils.query(context, getContentUri(context), new String[]{"album", "AlbumArtist"}, null, null, null);
                        if (query != null) {
                            try {
                                if (query.moveToFirst() && !query.isNull(0) && !query.isNull(1)) {
                                    str = query.getString(0);
                                    str2 = query.getString(1);
                                }
                            } catch (Throwable th) {
                                IOUtils.safeClose(query);
                                throw th;
                            }
                        }
                        IOUtils.safeClose(query);
                        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                            return -1L;
                        }
                    } else {
                        str = getName(context);
                        str2 = getAlbumArtist(context);
                    }
                } finally {
                    MusicPreferences.releaseMusicPreferences(obj);
                }
            }
            this.mLocalAlbumId = NautilusContentProviderHelper.generateLocalIdForNautilusAlbum(TagNormalizer.getDefaultInstance(), str, str2);
        }
        return this.mLocalAlbumId;
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mNautilusAlbumId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getDescription(Context context) {
        if (this.mDescription == null) {
            getNames(context);
        }
        return this.mDescription;
    }

    @Override // com.google.android.music.medialist.MediaList
    public MediaList.DescriptionAttribution getDescriptionAttribution(Context context) {
        if (this.mDescriptionAttribution == null) {
            getNames(context);
        }
        return this.mDescriptionAttribution;
    }

    public String getAlbumArtist(Context context) {
        if (this.mArtistName == null) {
            getNames(context);
        }
        return this.mArtistName;
    }

    public int getAlbumYear(Context context) {
        if (this.mAlbumYear == 0) {
            getNames(context);
        }
        return this.mAlbumYear;
    }

    public ExplicitType getExplicitType() {
        return this.mExplicitType;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean hasDifferentTrackArtists(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getNautilusAlbumsUri(this.mNautilusAlbumId), new String[]{"HasDifferentTrackArtists"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return query.getInt(0) == 1;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        String valueOf = String.valueOf(this.mNautilusAlbumId);
        Log.e("NautilusSongList", valueOf.length() != 0 ? "Unknown album id: ".concat(valueOf) : new String("Unknown album id: "));
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsVideoCluster() {
        return true;
    }

    private void getNames(Context context) {
        String str;
        String str2;
        String str3;
        if (this.mMetadataPulled) {
            return;
        }
        ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getNautilusAlbumsUri(this.mNautilusAlbumId), new String[]{"album_name", "album_artist", "album_art", "album_year", "ArtistMetajamId", "album_description", "album_description_attr_source_title", "album_description_attr_source_url", "album_description_attr_license_title", "album_description_attr_license_url", "AlbumExplicitType"}, null, null, null);
        if (query != null) {
            if (query.moveToFirst()) {
                if (!query.isNull(0)) {
                    this.mAlbumName = query.getString(0);
                }
                if (!query.isNull(1)) {
                    this.mArtistName = query.getString(1);
                }
                if (!query.isNull(2)) {
                    this.mAlbumArtUrl = query.getString(2);
                }
                if (!query.isNull(3)) {
                    this.mAlbumYear = query.getInt(3);
                }
                if (!query.isNull(4)) {
                    this.mArtistMetajamId = query.getString(4);
                }
                if (!query.isNull(5)) {
                    this.mDescription = query.getString(5);
                }
                if (query.isNull(6)) {
                    str = null;
                } else {
                    str = query.getString(6);
                }
                if (query.isNull(7)) {
                    str2 = null;
                } else {
                    str2 = query.getString(7);
                }
                if (query.isNull(8)) {
                    str3 = null;
                } else {
                    str3 = query.getString(8);
                }
                String string = query.isNull(9) ? null : query.getString(9);
                if (!query.isNull(10)) {
                    this.mExplicitType = ExplicitType.fromContentType(query.getInt(10));
                }
                this.mDescriptionAttribution = new MediaList.DescriptionAttribution(str, str2, str3, string);
            }
            query.close();
        }
        if (MusicUtils.isUnknown(this.mAlbumName)) {
            this.mAlbumName = context.getString(R.string.unknown_album_name);
        }
        if (MusicUtils.isUnknown(this.mArtistName)) {
            this.mArtistName = context.getString(R.string.unknown_artist_name);
        }
        this.mMetadataPulled = true;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean shouldShowTrackNumbers() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        MusicUtils.assertNotMainThread();
        getNames(context);
        return DocumentFactory.makeAlbumDocument(ProjectionUtils.generateFakeNumericIdForServerContent(), this.mNautilusAlbumId, this.mAlbumName, this.mArtistName, this.mArtistMetajamId, this.mAlbumArtUrl, true);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsOfflineCaching(Context context) {
        Object obj = new Object();
        try {
            return !MusicPreferences.getMusicPreferences(context, obj).isWoodstockEnabled();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public KeepOnManager.Item getKeepOnManagerItem(Context context) throws KeepOnException {
        MusicUtils.assertNotMainThread();
        long albumId = getAlbumId(context);
        if (albumId == -1) {
            throw new KeepOnException("Unable to retrieve local album id");
        }
        return KeepOnManager.Item.newBuilder().setType(0).setId(albumId).build();
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newNautilusAlbumDescriptor(getAlbumId(context), getNautilusId(), getName(context));
    }

    @Override // com.google.android.music.medialist.NautilusSongList
    public boolean isAnyPersistentNautilusInLibrary(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, AlbumContract.getNautilusAlbumsUri(this.mNautilusAlbumId).buildUpon().appendQueryParameter("onlyInDb", "true").build(), new String[]{"hasPersistNautilus"}, null, null, null, false, false);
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

    @Override // com.google.android.music.medialist.MediaList
    public boolean supportsRemoveFromLibrary() {
        return true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public void removeFromLibrary(Context context) {
        MusicContent.deletePersistentNautilusContentFromAlbum(context, getAlbumId(context));
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.Type.NAUTILUS_ALBUM, getAlbumId(context), getNautilusId(), null);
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
