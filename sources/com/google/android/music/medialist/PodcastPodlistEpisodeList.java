package com.google.android.music.medialist;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.document.Document;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.projection.Projection;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.provider.contracts.PodcastPodlistContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.ParcelUtils;

/* loaded from: classes2.dex */
public class PodcastPodlistEpisodeList extends PodcastEpisodeList {
    public static final Parcelable.Creator<PodcastPodlistEpisodeList> CREATOR = newParcelableCreator(PodcastPodlistEpisodeList.class);
    private String mAvatar;
    private String mDescription;
    private boolean mHasValidMetadata;
    private final String mPodlistMetajamId;
    private boolean mQueried;
    private String mSubtitle;
    private String mTitle;

    public PodcastPodlistEpisodeList(String podlistMetajamId) {
        super(2);
        this.mQueried = false;
        this.mPodlistMetajamId = podlistMetajamId;
    }

    public PodcastPodlistEpisodeList(Parcel in) {
        super(in);
        this.mQueried = false;
        this.mPodlistMetajamId = in.readString();
        this.mTitle = in.readString();
        this.mDescription = in.readString();
        this.mSubtitle = in.readString();
        this.mAvatar = in.readString();
        this.mQueried = ParcelUtils.readBoolean(in);
        this.mHasValidMetadata = ParcelUtils.readBoolean(in);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.PodcastEpisodeList, com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mPodlistMetajamId);
        dest.writeString(this.mTitle);
        dest.writeString(this.mDescription);
        dest.writeString(this.mSubtitle);
        dest.writeString(this.mAvatar);
        ParcelUtils.writeBoolean(dest, this.mQueried);
        ParcelUtils.writeBoolean(dest, this.mHasValidMetadata);
    }

    private void getData(Context context) {
        if (this.mQueried) {
            return;
        }
        this.mHasValidMetadata = false;
        MetadataProjection metadataProjection = new MetadataProjection();
        metadataProjection.mapCursorIndicesToDefault();
        ColumnIndexableCursor query = MusicUtils.query(context, PodcastPodlistContract.getPodlistUri(this.mPodlistMetajamId), metadataProjection.getAsArray(), null, null, null);
        if (query != null) {
            if (query.moveToFirst()) {
                this.mTitle = metadataProjection.getNullableString(query, MetadataProjection.Fields.TITLE);
                this.mSubtitle = metadataProjection.getNullableString(query, MetadataProjection.Fields.CREATOR_NAME);
                this.mDescription = metadataProjection.getNullableString(query, MetadataProjection.Fields.DESCRIPTION);
                this.mAvatar = metadataProjection.getNullableString(query, MetadataProjection.Fields.CREATOR_IMAGE);
                this.mHasValidMetadata = true;
            }
            query.close();
        }
        this.mQueried = true;
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mPodlistMetajamId;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        getData(context);
        return this.mTitle;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        getData(context);
        return this.mSubtitle;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getDescription(Context context) {
        getData(context);
        return this.mDescription;
    }

    @Override // com.google.android.music.medialist.SongList
    public String getAvatar(Context context) {
        getData(context);
        return this.mAvatar;
    }

    public boolean hasValidMetadata(Context context) {
        getData(context);
        return this.mHasValidMetadata;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        getData(context);
        Document document = new Document();
        document.setType(Document.Type.PODCAST_PODLIST);
        document.setPodcastPodlistId(this.mPodlistMetajamId);
        document.setTitle(this.mTitle);
        document.setSubTitle(this.mSubtitle);
        document.setProfilePhotoUrl(this.mAvatar);
        document.setDescription(this.mDescription);
        return document;
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return null;
    }

    @Override // com.google.android.music.medialist.PodcastEpisodeList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.PodcastEpisodeList, com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mPodlistMetajamId};
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        getData(context);
        return ContainerDescriptor.newPodlistDescriptor(this.mPodlistMetajamId, this.mTitle);
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return PodcastEpisodeContract.getEpisodesByPodlistUri(this.mPodlistMetajamId);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMetaData() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public void refreshMetaData(Context context) {
        this.mQueried = false;
        getData(context);
    }

    @Override // com.google.android.music.medialist.SongList
    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().registerContentObserver(PodcastPodlistContract.getPodlistUri(this.mPodlistMetajamId), false, observer);
    }

    /* loaded from: classes2.dex */
    public static class MetadataProjection extends Projection<MetadataProjection.Fields> {

        /* loaded from: classes2.dex */
        public enum Fields implements Projection.MappedField {
            TITLE("podlist_title"),
            DESCRIPTION("podlist_description"),
            CREATOR_NAME("podlist_creator_name"),
            CREATOR_IMAGE("podlist_creator_image");
            
            private final String mMappedField;

            @Override // com.google.android.music.projection.Projection.MappedField
            public String getMappedField() {
                return this.mMappedField;
            }

            Fields(String mappedField) {
                this.mMappedField = mappedField;
            }
        }

        public MetadataProjection() {
            super(Fields.class);
        }
    }
}
