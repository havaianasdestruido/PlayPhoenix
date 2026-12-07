package com.google.android.music.medialist;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.music.document.Document;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.projection.Projection;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.provider.contracts.PodcastSeriesContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.ParcelUtils;
import com.google.android.music.utils.StringUtils;

/* loaded from: classes2.dex */
public class PodcastSeriesEpisodeList extends PodcastEpisodeList {
    public static final Parcelable.Creator<PodcastSeriesEpisodeList> CREATOR = newParcelableCreator(PodcastSeriesEpisodeList.class);
    private String mArt;
    private String mAuthor;
    private boolean mAutodownload;
    private String mDescription;
    private ExplicitType mExplicitType;
    private boolean mHasData;
    private boolean mHasMoreEpisodes;
    private String mName;
    private boolean mNotify;
    private boolean mQueried;
    private final String mSeriesId;
    private String mSortType;
    private boolean mSubscribed;
    private int mTotalNumEpisodes;

    public PodcastSeriesEpisodeList(String seriesId) {
        super(1);
        this.mQueried = false;
        this.mHasData = false;
        this.mName = "";
        this.mAuthor = "";
        this.mDescription = "";
        this.mArt = "";
        this.mSubscribed = false;
        this.mHasMoreEpisodes = false;
        this.mAutodownload = false;
        this.mNotify = false;
        this.mSortType = "reverseChronological";
        this.mExplicitType = ExplicitType.UNKNOWN;
        this.mSeriesId = StringUtils.returnStringIfNotEmpty(seriesId);
    }

    public PodcastSeriesEpisodeList(Parcel in) {
        super(in);
        this.mQueried = false;
        this.mHasData = false;
        this.mName = "";
        this.mAuthor = "";
        this.mDescription = "";
        this.mArt = "";
        this.mSubscribed = false;
        this.mHasMoreEpisodes = false;
        this.mAutodownload = false;
        this.mNotify = false;
        this.mSortType = "reverseChronological";
        this.mExplicitType = ExplicitType.UNKNOWN;
        this.mSeriesId = in.readString();
        this.mQueried = ParcelUtils.readBoolean(in);
        this.mHasData = ParcelUtils.readBoolean(in);
        this.mName = in.readString();
        this.mAuthor = in.readString();
        this.mDescription = in.readString();
        this.mArt = in.readString();
        this.mSubscribed = ParcelUtils.readBoolean(in);
        this.mHasMoreEpisodes = ParcelUtils.readBoolean(in);
        this.mTotalNumEpisodes = in.readInt();
        this.mAutodownload = ParcelUtils.readBoolean(in);
        this.mNotify = ParcelUtils.readBoolean(in);
        this.mSortType = in.readString();
        this.mExplicitType = (ExplicitType) in.readSerializable();
    }

    @Override // com.google.android.music.medialist.PodcastEpisodeList, com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(this.mSeriesId);
        ParcelUtils.writeBoolean(dest, this.mQueried);
        ParcelUtils.writeBoolean(dest, this.mHasData);
        dest.writeString(this.mName);
        dest.writeString(this.mAuthor);
        dest.writeString(this.mDescription);
        dest.writeString(this.mArt);
        ParcelUtils.writeBoolean(dest, this.mSubscribed);
        ParcelUtils.writeBoolean(dest, this.mHasMoreEpisodes);
        dest.writeInt(this.mTotalNumEpisodes);
        ParcelUtils.writeBoolean(dest, this.mAutodownload);
        ParcelUtils.writeBoolean(dest, this.mNotify);
        dest.writeString(this.mSortType);
        dest.writeSerializable(this.mExplicitType);
    }

    private void getData(Context context) {
        if (this.mQueried) {
            return;
        }
        MetadataProjection metadataProjection = new MetadataProjection();
        metadataProjection.mapCursorIndicesToDefault();
        ColumnIndexableCursor query = MusicUtils.query(context, PodcastSeriesContract.getSeriesUri(this.mSeriesId), metadataProjection.getAsArray(), null, null, null);
        if (query != null) {
            if (query.moveToFirst()) {
                this.mName = metadataProjection.getNullableString(query, MetadataProjection.Fields.TITLE);
                this.mAuthor = metadataProjection.getNullableString(query, MetadataProjection.Fields.AUTHOR);
                this.mDescription = metadataProjection.getNullableString(query, MetadataProjection.Fields.DESCRIPTION);
                this.mArt = metadataProjection.getNullableString(query, MetadataProjection.Fields.ART);
                this.mExplicitType = ExplicitType.fromContentType(metadataProjection.getNullableInt(query, MetadataProjection.Fields.EXPLICIT_TYPE, 0));
                this.mSubscribed = metadataProjection.getNullableBoolean(query, MetadataProjection.Fields.SUBSCRIBED, false);
                this.mHasMoreEpisodes = !TextUtils.isEmpty(metadataProjection.getNullableString(query, MetadataProjection.Fields.CONTINUATION_TOKEN));
                this.mTotalNumEpisodes = metadataProjection.getNullableInt(query, MetadataProjection.Fields.TOTAL_NUM_EPISODES, 0);
                this.mAutodownload = metadataProjection.getNullableBoolean(query, MetadataProjection.Fields.AUTODOWNLOAD, false);
                this.mNotify = metadataProjection.getNullableBoolean(query, MetadataProjection.Fields.NOTIFY, false);
                this.mSortType = metadataProjection.getNullableString(query, MetadataProjection.Fields.SORT_TYPE);
                this.mHasData = true;
            }
            query.close();
        }
        this.mQueried = true;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        getData(context);
        return this.mName;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        getData(context);
        return this.mAuthor;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getDescription(Context context) {
        getData(context);
        return this.mDescription;
    }

    public String getArt(Context context) {
        getData(context);
        return this.mArt;
    }

    public boolean isSubscribed(Context context) {
        getData(context);
        return this.mSubscribed;
    }

    public boolean hasMoreEpisodes(Context context) {
        getData(context);
        return this.mHasMoreEpisodes;
    }

    public int getTotalNumEpisodes(Context context) {
        getData(context);
        return this.mTotalNumEpisodes;
    }

    public boolean getAutodownload(Context context) {
        getData(context);
        return this.mAutodownload;
    }

    public boolean getNotify(Context context) {
        getData(context);
        return this.mNotify;
    }

    public ExplicitType getExplicitType(Context context) {
        getData(context);
        return this.mExplicitType;
    }

    public String getSortType(Context context) {
        getData(context);
        return this.mSortType;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{this.mSeriesId};
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return PodcastEpisodeContract.getEpisodesBySeriesUri(this.mSeriesId);
    }

    public Uri getSeriesSubscribeUri(boolean download, boolean notify, String sortType) {
        return PodcastSeriesContract.getSubscribeUri(this.mSeriesId, download, notify, sortType);
    }

    public Uri getSeriesUnsubscribeUri() {
        return PodcastSeriesContract.getUnsubscribeUri(this.mSeriesId);
    }

    public Uri getSeriesUpdateUri(boolean download, boolean notify, String sortType) {
        return PodcastSeriesContract.getSubscribeUri(this.mSeriesId, download, notify, sortType);
    }

    @Override // com.google.android.music.medialist.NautilusMediaList
    public String getNautilusId() {
        return this.mSeriesId;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return ContainerDescriptor.newSeriesDescriptor(this.mSeriesId, getName(context));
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

    public boolean getDataIfNeeded(Context context) {
        if (!this.mHasData) {
            this.mQueried = false;
            getData(context);
        }
        return this.mHasData;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean shouldEnqueueItemsIndividually() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().registerContentObserver(PodcastSeriesContract.getSeriesUri(this.mSeriesId), false, observer);
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        getData(context);
        Document document = new Document();
        document.setType(Document.Type.PODCAST_SERIES);
        document.setPodcastSeriesId(this.mSeriesId);
        document.setTitle(this.mName);
        document.setSubTitle(this.mAuthor);
        document.setProfilePhotoUrl(this.mArt);
        document.setDescription(this.mDescription);
        document.setExplicitType(this.mExplicitType);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MetadataProjection extends Projection<MetadataProjection.Fields> {

        /* loaded from: classes2.dex */
        public enum Fields implements Projection.MappedField {
            TITLE("series_title"),
            AUTHOR("series_author"),
            DESCRIPTION("series_description"),
            ART("series_art"),
            EXPLICIT_TYPE("series_explicit_type"),
            SUBSCRIBED("series_subscribed"),
            CONTINUATION_TOKEN("series_continuation_token"),
            TOTAL_NUM_EPISODES("series_total_num_episodes"),
            AUTODOWNLOAD("series_autodownload"),
            NOTIFY("series_notify"),
            SORT_TYPE("series_sort_type");
            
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
