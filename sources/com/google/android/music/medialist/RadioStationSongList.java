package com.google.android.music.medialist;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.util.Pair;
import android.util.Log;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class RadioStationSongList extends SongList {
    public static final Parcelable.Creator<RadioStationSongList> CREATOR = newParcelableCreator(RadioStationSongList.class);
    private static final String TAG = "RadioSongList";
    private final String mArtUrl;
    private final String mDescription;
    private final String mName;
    private final String mRadioBylineText;
    private final String mRadioContentCategory;
    private final long mRadioStationId;
    private final String mRemoteId;

    public RadioStationSongList(long radioStationId, String remoteId, String name, String description, String artUrl, String radioBylineText, String radioContentCategory) {
        super(0, false, true);
        if (radioStationId <= 0) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Radio station id:");
            sb.append(radioStationId);
            throw new IllegalArgumentException(sb.toString());
        }
        this.mRadioStationId = radioStationId;
        this.mRemoteId = remoteId;
        this.mName = name;
        this.mDescription = description;
        this.mArtUrl = artUrl;
        this.mRadioBylineText = radioBylineText;
        this.mRadioContentCategory = radioContentCategory;
    }

    public RadioStationSongList(Parcel in) {
        super(in);
        this.mRadioStationId = in.readLong();
        this.mName = in.readString();
        this.mDescription = in.readString();
        this.mArtUrl = in.readString();
        this.mRemoteId = in.readString();
        this.mRadioBylineText = in.readString();
        this.mRadioContentCategory = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLong(this.mRadioStationId);
        dest.writeString(this.mName);
        dest.writeString(this.mDescription);
        dest.writeString(this.mArtUrl);
        dest.writeString(this.mRemoteId);
        dest.writeString(this.mRadioBylineText);
        dest.writeString(this.mRadioContentCategory);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        long j = this.mRadioStationId;
        StringBuilder sb = new StringBuilder(20);
        sb.append(j);
        return new String[]{sb.toString(), this.mRemoteId, this.mName, this.mDescription, this.mArtUrl, this.mRadioBylineText, this.mRadioContentCategory};
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mName;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newRadioDescriptor(this.mRadioStationId, this.mRemoteId, getName(context));
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getArtUrl() {
        return this.mArtUrl;
    }

    public String getRadioBylineText() {
        return this.mRadioBylineText;
    }

    public Optional<String> getRadioContentCategory() {
        return Optional.fromNullable(this.mRadioContentCategory);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        throw new UnsupportedOperationException("RadioStationSongList does not support getContentUri() yet");
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMetaData() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public void refreshMetaData(Context context) {
    }

    @Override // com.google.android.music.medialist.SongList
    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().registerContentObserver(MusicContent.RadioStations.getRadioStationUri(this.mRadioStationId), true, observer);
    }

    public long getId() {
        return this.mRadioStationId;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsOfflineCaching(Context context) {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean isOfflineCachingAvailableForUser(Context context) {
        Object obj = new Object();
        try {
            if (MusicPreferences.getMusicPreferences(context, obj).isNautilusEnabled()) {
                return true;
            }
            MusicPreferences.releaseMusicPreferences(obj);
            return ConfigUtils.isAcceptedUser() && !ConfigUtils.isWoodstockUser();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public KeepOnManager.Item getKeepOnManagerItem(Context context) {
        return KeepOnManager.Item.newBuilder().setType(3).setId(this.mRadioStationId).build();
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        return DocumentFactory.makeRadioStationDocument(context, this.mRadioStationId, this.mRemoteId, null, 0, this.mName, this.mDescription, this.mArtUrl, null, null, false);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasUniqueAudioId() {
        return false;
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean supportsRemoveFromLibrary() {
        return true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public void removeFromLibrary(Context context) {
        MusicContent.RadioStations.removeRadioFromLibrary(context.getContentResolver(), getId());
    }

    public boolean isInLibrary(Context context) {
        ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.RadioStations.getRadioStationUri(this.mRadioStationId), new String[]{"radio_is_in_library"}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return MusicContent.RadioStations.isRadioInLibrary(query.getInt(0));
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        long j = this.mRadioStationId;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Unknown radio station id: ");
        sb.append(j);
        Log.e(TAG, sb.toString());
        return false;
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.Type.RADIO, getId(), null, null);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        Pair<String, Integer> radioPageSeed = MusicContent.RadioStations.getRadioPageSeed(context, getId());
        return MixDescriptor.builder().setLocalRadioId(getId()).setRemoteSeedId(radioPageSeed.first).setType(MusicContent.RadioStations.getMixDescriptorSeedType(radioPageSeed.second.intValue())).setName(this.mName).setArtLocation(this.mArtUrl).build();
    }
}
