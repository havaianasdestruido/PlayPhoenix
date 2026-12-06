package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.keepon.KeepOnException;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class NautilusRadioStationSongList extends NautilusSongList {
    public static final Parcelable.Creator<NautilusRadioStationSongList> CREATOR = newParcelableCreator(NautilusRadioStationSongList.class);
    private final String mArtUrl;
    private final String mDescription;
    private final String mName;
    private final String mRadioBylineText;
    private final String mRadioContentCategory;
    private final String mRadioStationSeedId;
    private final int mRadioStationSeedType;

    public NautilusRadioStationSongList(String radioStationSeedId, int radioStationSeedType, String name, String description, String artUrl, String radioBylineText, String radioContentCategory) {
        this.mRadioStationSeedId = radioStationSeedId;
        this.mRadioStationSeedType = radioStationSeedType;
        this.mName = name;
        this.mDescription = description;
        this.mArtUrl = artUrl;
        this.mRadioBylineText = radioBylineText;
        this.mRadioContentCategory = radioContentCategory;
    }

    public NautilusRadioStationSongList(Parcel in) {
        super(in);
        this.mRadioStationSeedId = in.readString();
        this.mRadioStationSeedType = in.readInt();
        this.mName = in.readString();
        this.mDescription = in.readString();
        this.mArtUrl = in.readString();
        this.mRadioBylineText = in.readString();
        this.mRadioContentCategory = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mRadioStationSeedId);
        dest.writeInt(this.mRadioStationSeedType);
        dest.writeString(this.mName);
        dest.writeString(this.mDescription);
        dest.writeString(this.mArtUrl);
        dest.writeString(this.mRadioBylineText);
        dest.writeString(this.mRadioContentCategory);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mRadioStationSeedId, String.valueOf(this.mRadioStationSeedType), this.mName, this.mDescription, this.mArtUrl, this.mRadioBylineText};
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        throw new UnsupportedOperationException("NautilusRadioStationSonglist.getContainerDescriptor not supported");
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        throw new UnsupportedOperationException("not supported");
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mRadioStationSeedId;
    }

    @Override // com.google.android.music.medialist.NautilusSongList
    public boolean isAnyPersistentNautilusInLibrary(Context context) {
        return false;
    }

    public int getRadioStationSeedType() {
        return this.mRadioStationSeedType;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return this.mName;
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
    public KeepOnManager.Item getKeepOnManagerItem(Context context) throws KeepOnException {
        MusicUtils.assertNotMainThread();
        long radioStationId = getRadioStationId(context);
        if (radioStationId == -1) {
            throw new KeepOnException("Unable to lookup local radio id");
        }
        return KeepOnManager.Item.newBuilder().setType(3).setId(radioStationId).build();
    }

    public long getRadioStationId(Context context) {
        return MusicContent.RadioStations.getRadioIdIfAvailable(context, this.mRadioStationSeedId, this.mRadioStationSeedType);
    }

    @Override // com.google.android.music.medialist.NautilusSongList, com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        return DocumentFactory.makeRadioStationDocument(context, ProjectionUtils.generateFakeNumericIdForServerContent(), null, this.mRadioStationSeedId, this.mRadioStationSeedType, this.mName, this.mDescription, this.mArtUrl, null, null, true);
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.Type.RADIO, getRadioStationId(context), getNautilusId(), String.valueOf(getRadioStationSeedType()));
    }

    @Override // com.google.android.music.medialist.NautilusSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return true;
    }

    @Override // com.google.android.music.medialist.NautilusSongList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return MixDescriptor.forRemoteSeed(this.mRadioStationSeedId, MusicContent.RadioStations.getMixDescriptorSeedType(this.mRadioStationSeedType), this.mName, this.mArtUrl, false, null);
    }
}
