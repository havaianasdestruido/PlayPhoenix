package com.google.android.music.document;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.SharedStrings;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.medialist.GenreSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.NautilusRadioStationSongList;
import com.google.android.music.medialist.NautilusSingleSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.PodcastPodlistEpisodeList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.RadioStationSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SinglePodcastEpisodeList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.MainstageContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Objects;
import com.google.common.base.Optional;

/* loaded from: classes.dex */
public class Document implements Parcelable {
    public static final Parcelable.Creator<Document> CREATOR = new Parcelable.Creator<Document>() { // from class: com.google.android.music.document.Document.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Document createFromParcel(Parcel in) {
            Document document = new Document();
            document.mArtUrl = in.readString();
            document.mTitle = in.readString();
            document.mSubTitle = in.readString();
            document.mDescription = in.readString();
            document.mReason1 = in.readString();
            document.mExplicitType = ExplicitType.fromContentType(in.readInt());
            document.mId = in.readLong();
            document.mSongStoreId = in.readString();
            document.mAlbumId = in.readLong();
            document.mPodcastEpisodeId = in.readString();
            document.mPodcastSeriesId = in.readString();
            document.mPodcastSeriesTitle = in.readString();
            document.mAlbumName = in.readString();
            document.mArtistId = in.readLong();
            document.mArtistName = in.readString();
            document.mType = Type.fromOrdinal(in.readInt());
            document.mPlaylistName = in.readString();
            document.mPlaylistType = in.readInt();
            document.mPlaylistMemberId = in.readLong();
            document.mPlaylistShareToken = in.readString();
            document.mPlaylistOwnerName = in.readString();
            document.mProfilePhotoUrl = in.readString();
            document.mPlaylistSharedState = in.readInt();
            document.mGenreId = in.readString();
            document.mParentGenreId = in.readString();
            document.mSubgenreCount = in.readInt();
            document.mHasLocal = in.readInt() == 1;
            document.mIsNautilus = in.readInt() == 1;
            document.mTrackMetajamId = in.readString();
            document.mAlbumMetajamId = in.readString();
            document.mArtistMetajamId = in.readString();
            document.mCanAddtoLibrary = in.readInt() == 1;
            document.mCanRemoveFromLibrary = in.readInt() == 1;
            document.mHasPlayableContent = in.readInt() == 1;
            document.mDuration = in.readLong();
            document.mPlayPositionMillis = in.readLong();
            document.mPublicationTimestamp = in.readLong();
            document.mQueueItemId = in.readLong();
            document.mQueueItemState = in.readInt();
            document.mQueueItemContainerId = in.readLong();
            document.mQueueItemContainerType = in.readInt();
            document.mQueueItemContainerName = in.readString();
            document.mIsFromSearch = in.readInt() == 1;
            document.mSearchString = in.readString();
            document.mPosition = in.readInt();
            document.mRadioSeedType = in.readInt();
            document.mRadioSeedId = in.readString();
            document.mRadioBylineText = in.readString();
            document.mRadioContentCategory = in.readString();
            document.mRadioTrackSeedMetajamId = in.readString();
            document.mMainstageReason = in.readInt();
            document.mRadioRemoteId = in.readString();
            document.mSourceAccount = in.readInt();
            document.mVideoId = in.readString();
            document.mVideoThumbnailUrl = in.readString();
            document.mPlaylistEditorArtwork = in.readString();
            document.mRadioHighlightColor = in.readString();
            document.mSituationId = in.readString();
            document.mIsTopLevelSituation = in.readInt() == 1;
            document.mHasSubSituations = in.readInt() == 1;
            document.mSituationWideArtUrl = in.readString();
            document.mCategoryId = in.readString();
            document.mDontModifyRadioDisplayTitle = in.readInt() == 1;
            document.mCanDismiss = in.readInt() == 1;
            document.mAdapterPosition = in.readInt();
            document.mCompositeWideArtUrl = in.readString();
            document.mCompositeSquareArtUrl = in.readString();
            document.mNavBarSection = getNavBarSectionFromParcel(in);
            document.mCollectionId = in.readString();
            document.mCollectionPos = in.readInt();
            document.mIsFromSoundSearch = in.readInt() == 1;
            document.mAvailableForPurchase = in.readInt() == 1;
            document.mAvailableForSubscription = in.readInt() == 1;
            document.mPodcastPodlistId = in.readString();
            document.mSituationContainsPodlists = in.readInt() == 1;
            document.mSearchEntryContext = in.readString();
            document.mTrackNumber = in.readInt();
            document.mRemoteSearchResult = in.readInt() == 1;
            return document;
        }

        private PlayMusicLogClient.PlaylogMusicClientExtension.Section getNavBarSectionFromParcel(Parcel in) {
            return PlayMusicLogClient.PlaylogMusicClientExtension.Section.forNumber(in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Document[] newArray(int size) {
            return new Document[size];
        }
    };
    private int mAdapterPosition;
    private long mAlbumId;
    private String mAlbumMetajamId;
    private String mAlbumName;
    private String mArtUrl;
    private long mArtistId;
    private String mArtistMetajamId;
    private String mArtistName;
    private boolean mAvailableForPurchase;
    private boolean mAvailableForSubscription;
    private boolean mCanAddtoLibrary;
    private boolean mCanDismiss;
    private boolean mCanRemoveFromLibrary;
    private String mCategoryId;
    private String mCollectionId;
    private int mCollectionPos;
    private String mCompositeSquareArtUrl;
    private String mCompositeWideArtUrl;
    private String mDescription;
    private boolean mDontModifyRadioDisplayTitle;
    private long mDuration;
    private ExplicitType mExplicitType;
    private String mGenreId;
    private boolean mHasLocal;
    private boolean mHasPlayableContent;
    private boolean mHasSubSituations;
    private long mId;
    private boolean mIsFromSearch;
    private boolean mIsFromSoundSearch;
    private boolean mIsNautilus;
    private boolean mIsTopLevelSituation;
    private int mMainstageReason;
    private PlayMusicLogClient.PlaylogMusicClientExtension.Section mNavBarSection;
    private String mParentGenreId;
    private long mPlayPositionMillis;
    private String mPlaylistEditorArtwork;
    private long mPlaylistMemberId;
    private String mPlaylistName;
    private String mPlaylistOwnerName;
    private String mPlaylistShareToken;
    private int mPlaylistSharedState;
    private int mPlaylistType;
    private String mPodcastEpisodeId;
    private String mPodcastPodlistId;
    private String mPodcastSeriesId;
    private String mPodcastSeriesTitle;
    private int mPosition;
    private String mProfilePhotoUrl;
    private long mPublicationTimestamp;
    private long mQueueItemContainerId;
    private String mQueueItemContainerName;
    private int mQueueItemContainerType;
    private long mQueueItemId;
    private int mQueueItemState;
    private String mRadioBylineText;
    private String mRadioContentCategory;
    private String mRadioHighlightColor;
    private String mRadioRemoteId;
    private String mRadioSeedId;
    private int mRadioSeedType;
    private String mRadioTrackSeedMetajamId;
    private String mReason1;
    private boolean mRemoteSearchResult;
    private String mSearchEntryContext;
    private String mSearchString;
    private boolean mShowDefaultSubtitle;
    private boolean mShowDescription;
    private boolean mSituationContainsPodlists;
    private String mSituationId;
    private String mSituationWideArtUrl;
    private String mSongStoreId;
    private int mSourceAccount;
    private String mSubTitle;
    private int mSubgenreCount;
    private String mTitle;
    private String mTrackMetajamId;
    private int mTrackNumber;
    protected Type mType;
    private String mVideoId;
    private String mVideoThumbnailUrl;

    /* loaded from: classes.dex */
    public enum Type {
        UNKNOWN,
        ARTIST,
        GENRE,
        ALBUM,
        PLAYLIST,
        RADIO,
        TRACK,
        NAUTILUS_GENRE,
        ALL_SONGS_ARTIST,
        ALL_SONGS_GENRE,
        VIDEO,
        SITUATION,
        PODCAST_SERIES,
        PODCAST_EPISODE,
        BROWSE_CATEGORY,
        PODCAST_PODLIST,
        HERO_VIEW,
        MBS_BROWSABLE_CARD;

        public static Type fromOrdinal(int typeIndex) {
            return values()[typeIndex];
        }
    }

    public Document() {
        this.mExplicitType = ExplicitType.UNKNOWN;
        this.mId = -1L;
        this.mPlaylistMemberId = -1L;
        this.mAlbumId = -1L;
        this.mArtistId = -1L;
        this.mType = Type.UNKNOWN;
        this.mPlaylistType = -1;
        this.mPlaylistSharedState = 1;
        this.mHasPlayableContent = true;
        this.mQueueItemId = -1L;
        this.mQueueItemContainerId = -1L;
        this.mPosition = -1;
        this.mAdapterPosition = -1;
        this.mMainstageReason = -1;
        this.mSourceAccount = MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_INTEGER.intValue();
        this.mNavBarSection = PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION;
        this.mCollectionPos = -1;
        this.mAvailableForSubscription = true;
        this.mAvailableForPurchase = true;
    }

    public Document(Document other) {
        this.mExplicitType = ExplicitType.UNKNOWN;
        this.mId = -1L;
        this.mPlaylistMemberId = -1L;
        this.mAlbumId = -1L;
        this.mArtistId = -1L;
        this.mType = Type.UNKNOWN;
        this.mPlaylistType = -1;
        this.mPlaylistSharedState = 1;
        this.mHasPlayableContent = true;
        this.mQueueItemId = -1L;
        this.mQueueItemContainerId = -1L;
        this.mPosition = -1;
        this.mAdapterPosition = -1;
        this.mMainstageReason = -1;
        this.mSourceAccount = MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_INTEGER.intValue();
        this.mNavBarSection = PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION;
        this.mCollectionPos = -1;
        this.mAvailableForSubscription = true;
        this.mAvailableForPurchase = true;
        this.mArtUrl = other.mArtUrl;
        this.mTitle = other.mTitle;
        this.mSubTitle = other.mSubTitle;
        this.mDescription = other.mDescription;
        this.mReason1 = other.mReason1;
        this.mExplicitType = other.mExplicitType;
        this.mId = other.mId;
        this.mSongStoreId = other.mSongStoreId;
        this.mAlbumId = other.mAlbumId;
        this.mPodcastEpisodeId = other.mPodcastEpisodeId;
        this.mPodcastSeriesId = other.mPodcastSeriesId;
        this.mPodcastSeriesTitle = other.mPodcastSeriesTitle;
        this.mAlbumName = other.mAlbumName;
        this.mArtistId = other.mArtistId;
        this.mArtistName = other.mArtistName;
        this.mType = other.mType;
        this.mPlaylistName = other.mPlaylistName;
        this.mPlaylistType = other.mPlaylistType;
        this.mPlaylistMemberId = other.mPlaylistMemberId;
        this.mPlaylistShareToken = other.mPlaylistShareToken;
        this.mPlaylistOwnerName = other.mPlaylistOwnerName;
        this.mProfilePhotoUrl = other.mProfilePhotoUrl;
        this.mPlaylistSharedState = other.mPlaylistSharedState;
        this.mGenreId = other.mGenreId;
        this.mParentGenreId = other.mParentGenreId;
        this.mSubgenreCount = other.mSubgenreCount;
        this.mHasLocal = other.mHasLocal;
        this.mIsNautilus = other.mIsNautilus;
        this.mTrackMetajamId = other.mTrackMetajamId;
        this.mAlbumMetajamId = other.mAlbumMetajamId;
        this.mArtistMetajamId = other.mArtistMetajamId;
        this.mCanAddtoLibrary = other.mCanAddtoLibrary;
        this.mCanRemoveFromLibrary = other.mCanRemoveFromLibrary;
        this.mHasPlayableContent = other.mHasPlayableContent;
        this.mDuration = other.mDuration;
        this.mPlayPositionMillis = other.mPlayPositionMillis;
        this.mPublicationTimestamp = other.mPublicationTimestamp;
        this.mQueueItemId = other.mQueueItemId;
        this.mQueueItemState = other.mQueueItemState;
        this.mQueueItemContainerId = other.mQueueItemContainerId;
        this.mQueueItemContainerType = other.mQueueItemContainerType;
        this.mQueueItemContainerName = other.mQueueItemContainerName;
        this.mIsFromSearch = other.mIsFromSearch;
        this.mSearchString = other.mSearchString;
        this.mPosition = other.mPosition;
        this.mRadioSeedType = other.mRadioSeedType;
        this.mRadioSeedId = other.mRadioSeedId;
        this.mRadioBylineText = other.mRadioBylineText;
        this.mRadioContentCategory = other.mRadioContentCategory;
        this.mRadioTrackSeedMetajamId = other.mRadioTrackSeedMetajamId;
        this.mMainstageReason = other.mMainstageReason;
        this.mRadioRemoteId = other.mRadioRemoteId;
        this.mSourceAccount = other.mSourceAccount;
        this.mVideoId = other.mVideoId;
        this.mVideoThumbnailUrl = other.mVideoThumbnailUrl;
        this.mPlaylistEditorArtwork = other.mPlaylistEditorArtwork;
        this.mRadioHighlightColor = other.mRadioHighlightColor;
        this.mSituationId = other.mSituationId;
        this.mIsTopLevelSituation = other.mIsTopLevelSituation;
        this.mHasSubSituations = other.mHasSubSituations;
        this.mSituationWideArtUrl = other.mSituationWideArtUrl;
        this.mCategoryId = other.mCategoryId;
        this.mDontModifyRadioDisplayTitle = other.mDontModifyRadioDisplayTitle;
        this.mCanDismiss = other.mCanDismiss;
        this.mAdapterPosition = other.mAdapterPosition;
        this.mCompositeWideArtUrl = other.mCompositeWideArtUrl;
        this.mCompositeSquareArtUrl = other.mCompositeSquareArtUrl;
        this.mNavBarSection = other.mNavBarSection;
        this.mCollectionId = other.mCollectionId;
        this.mCollectionPos = other.mCollectionPos;
        this.mIsFromSoundSearch = other.mIsFromSoundSearch;
        this.mAvailableForPurchase = other.mAvailableForPurchase;
        this.mAvailableForSubscription = other.mAvailableForSubscription;
        this.mPodcastPodlistId = other.mPodcastPodlistId;
        this.mSituationContainsPodlists = other.mSituationContainsPodlists;
        this.mSearchEntryContext = other.mSearchEntryContext;
        this.mRemoteSearchResult = other.mRemoteSearchResult;
    }

    public void setCanDismiss(boolean canDismiss) {
        this.mCanDismiss = canDismiss;
    }

    public boolean getCanDismiss() {
        return this.mCanDismiss;
    }

    public long getId() {
        return this.mId;
    }

    public void setId(long id) {
        this.mId = id;
    }

    public void setShowDefaultSubtitle(boolean showDefaultSubtitle) {
        this.mShowDefaultSubtitle = showDefaultSubtitle;
    }

    public void setShowDescription(boolean showDescription) {
        this.mShowDescription = showDescription;
    }

    public boolean getShowDescription() {
        return this.mShowDescription;
    }

    public long getIdInParent() {
        return this.mPlaylistMemberId;
    }

    public void setIdInParent(long id) {
        this.mPlaylistMemberId = id;
    }

    public String getSongStoreId() {
        return this.mSongStoreId;
    }

    public void setSongStoreId(String storeId) {
        this.mSongStoreId = storeId;
    }

    public long getAlbumId() {
        return this.mAlbumId;
    }

    public void setAlbumId(long albumId) {
        this.mAlbumId = albumId;
    }

    public String getAlbumName() {
        return MusicUtils.isUnknown(this.mAlbumName) ? SharedStrings.getString(R.string.unknown_album_name) : this.mAlbumName;
    }

    public void setAlbumName(String albumName) {
        this.mAlbumName = albumName;
    }

    public long getArtistId() {
        return this.mArtistId;
    }

    public void setArtistId(long artistId) {
        this.mArtistId = artistId;
    }

    public String getArtistName() {
        return MusicUtils.isUnknown(this.mArtistName) ? SharedStrings.getString(R.string.unknown_artist_name) : this.mArtistName;
    }

    public boolean hasKnownArtistName() {
        return !MusicUtils.isUnknown(this.mArtistName);
    }

    public String getPodcastSeriesId() {
        return this.mPodcastSeriesId;
    }

    public void setArtistName(String artistName) {
        this.mArtistName = artistName;
    }

    public void setPodcastSeriesId(String seriesId) {
        this.mPodcastSeriesId = seriesId;
    }

    public String getPodcastEpisodeId() {
        return this.mPodcastEpisodeId;
    }

    public void setPodcastEpisodeId(String podcastEpisodeId) {
        this.mPodcastEpisodeId = podcastEpisodeId;
    }

    public String getPodcastSeriesTitle() {
        return this.mPodcastSeriesTitle;
    }

    public void setPodcastSeriesTitle(String podcastSeriesTitle) {
        this.mPodcastSeriesTitle = podcastSeriesTitle;
    }

    public String getArtUrl() {
        return this.mArtUrl;
    }

    public void setArtUrl(String artUrl) {
        this.mArtUrl = artUrl;
    }

    public String getProfilePhotoUrl() {
        return this.mProfilePhotoUrl;
    }

    public void setProfilePhotoUrl(String ownerProfilePhotoUrl) {
        this.mProfilePhotoUrl = decodeAndStripIfNeeded(ownerProfilePhotoUrl);
    }

    private String decodeAndStripIfNeeded(String remoteUrl) {
        if (TextUtils.isEmpty(remoteUrl)) {
            return remoteUrl;
        }
        String[] decodeStringArray = MusicUtils.decodeStringArray(remoteUrl);
        if (decodeStringArray == null || decodeStringArray.length == 0) {
            return null;
        }
        if (decodeStringArray.length != 1) {
            Log.w("Document", String.format("decodeAndStripIfNeeded: res.length=%s remoteUrl=%s", Integer.valueOf(decodeStringArray.length), remoteUrl));
        }
        return decodeStringArray[decodeStringArray.length - 1];
    }

    public Type getType() {
        return this.mType;
    }

    public void setType(Type type) {
        this.mType = type;
    }

    public String getTitle() {
        if (MusicUtils.isUnknown(this.mTitle)) {
            if (this.mType == Type.ALBUM) {
                return SharedStrings.getString(R.string.unknown_album_name);
            }
            if (this.mType == Type.ARTIST) {
                return SharedStrings.getString(R.string.unknown_artist_name);
            }
        }
        return this.mTitle;
    }

    public String getDisplayTitle(Context context) {
        String title = getTitle();
        if (showModifiedRadioTitle(title)) {
            return context.getString(Factory.getMusicPreferences(context).displayRadioAsInstantMix() ? R.string.instant_mix_default_name : R.string.radio_title, title);
        }
        return title;
    }

    private boolean showModifiedRadioTitle(String title) {
        if (this.mDontModifyRadioDisplayTitle || TextUtils.isEmpty(title)) {
            return false;
        }
        int i = AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[getType().ordinal()];
        if (i != 1) {
            return i == 2 && getPlaylistType() == 50;
        }
        int radioSeedType = getRadioSeedType();
        return (radioSeedType == 9 || radioSeedType == 6) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.document.Document$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Type.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.ALBUM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.TRACK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.PODCAST_EPISODE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.PODCAST_SERIES.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.PODCAST_PODLIST.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.ALL_SONGS_ARTIST.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.VIDEO.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.SITUATION.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.NAUTILUS_GENRE.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.ALL_SONGS_GENRE.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Type.UNKNOWN.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
        }
    }

    public void setTitle(String title) {
        this.mTitle = title;
    }

    public String getSubTitle() {
        if (MusicUtils.isUnknown(this.mSubTitle) && this.mShowDefaultSubtitle && this.mType == Type.ALBUM) {
            return SharedStrings.getString(R.string.unknown_artist_name);
        }
        return this.mSubTitle;
    }

    public void setSubTitle(String subTitle) {
        this.mSubTitle = subTitle;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public void setDuration(long duration) {
        this.mDuration = duration;
    }

    public long getPlayPositionMillis() {
        return this.mPlayPositionMillis;
    }

    public void setPlayPositionMillis(long playPositionMillis) {
        this.mPlayPositionMillis = playPositionMillis;
    }

    public long getPublicationTimestamp() {
        return this.mPublicationTimestamp;
    }

    public void setPublicationTimestamp(long publicationTimestamp) {
        this.mPublicationTimestamp = publicationTimestamp;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public void setDescription(String description) {
        this.mDescription = description;
    }

    public String getReason1() {
        return this.mReason1;
    }

    public void setReason1(String reason1) {
        this.mReason1 = reason1;
    }

    public ExplicitType getExplicitType() {
        return this.mExplicitType;
    }

    public void setExplicitType(ExplicitType explicitType) {
        this.mExplicitType = explicitType;
    }

    public String getPlaylistName() {
        return this.mPlaylistName;
    }

    public void setPlaylistName(String playlistName) {
        this.mPlaylistName = playlistName;
    }

    public int getPlaylistType() {
        return this.mPlaylistType;
    }

    public void setPlaylistType(int playlistType) {
        this.mPlaylistType = playlistType;
    }

    public boolean isNautilus() {
        return this.mIsNautilus || ProjectionUtils.isFauxNautilusId(this.mId);
    }

    public void setIsNautilus(boolean isNautilus) {
        this.mIsNautilus = isNautilus;
    }

    public String getTrackMetajamId() {
        return this.mTrackMetajamId;
    }

    public void setTrackMetajamId(String trackMetajamId) {
        this.mTrackMetajamId = trackMetajamId;
    }

    public String getAlbumMetajamId() {
        return MetajamIdUtils.IdType.ALBUM.prependIdPrefixIfAbsent(this.mAlbumMetajamId);
    }

    public void setAlbumMetajamId(String albumMetajamId) {
        this.mAlbumMetajamId = albumMetajamId;
    }

    public String getArtistMetajamId() {
        if (this.mType == Type.RADIO && isArtistRadioSeedType()) {
            return this.mRadioSeedId;
        }
        return MetajamIdUtils.IdType.ARTIST.prependIdPrefixIfAbsent(this.mArtistMetajamId);
    }

    public void setArtistMetajamId(String artistMetajamId) {
        this.mArtistMetajamId = artistMetajamId;
    }

    public void setPlaylistShareToken(String sharedToken) {
        this.mPlaylistShareToken = sharedToken;
    }

    public String getPlaylistShareToken() {
        return this.mPlaylistShareToken;
    }

    public void setPlaylistOwnerName(String ownerName) {
        this.mPlaylistOwnerName = ownerName;
    }

    public String getPlaylistOwnerName() {
        return this.mPlaylistOwnerName;
    }

    public void setGenreId(String genreId) {
        this.mGenreId = genreId;
    }

    public String getGenreId() {
        return this.mGenreId;
    }

    public void setParentGenreId(String parentGenreId) {
        this.mParentGenreId = parentGenreId;
    }

    public void setSubgenreCount(int subgenreCount) {
        this.mSubgenreCount = subgenreCount;
    }

    public String getRadioSeedId() {
        return this.mRadioSeedId;
    }

    public void setRadioSeedId(String radioSeedId) {
        this.mRadioSeedId = radioSeedId;
    }

    public String getRadioTrackSeedMetajamId() {
        return this.mRadioTrackSeedMetajamId;
    }

    public void setRadioTrackSeedMetajamId(String radioTrackSeedLockerId) {
        this.mRadioTrackSeedMetajamId = radioTrackSeedLockerId;
    }

    public String getRadioBylineText() {
        return this.mRadioBylineText;
    }

    public void setRadioBylineText(String radioBylineText) {
        this.mRadioBylineText = radioBylineText;
    }

    public Optional<String> getRadioContentCategory() {
        return Optional.fromNullable(this.mRadioContentCategory);
    }

    public void setRadioContentCategory(String radioContentCategory) {
        this.mRadioContentCategory = radioContentCategory;
    }

    public int getRadioSeedType() {
        return this.mRadioSeedType;
    }

    public boolean isArtistRadioSeedType() {
        return this.mRadioSeedType == 4;
    }

    public void setRadioSeedType(int radioSeedType) {
        this.mRadioSeedType = radioSeedType;
    }

    public void setHasLocal(boolean hasLocal) {
        this.mHasLocal = hasLocal;
    }

    public boolean getHasLocal() {
        return this.mHasLocal;
    }

    public boolean isOwned(MusicPreferences musicPreferences) {
        int i = AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[getType().ordinal()];
        if (i != 3 && i != 4) {
            return i == 5 || i == 6 || i == 7;
        } else if (isNautilus()) {
            return musicPreferences.isNautilusEnabled();
        } else {
            return true;
        }
    }

    public boolean isUnavailableSoundSearchResult(MusicPreferences musicPreferences) {
        return isFromSoundSearch() && isOwned(musicPreferences) && !isAvailableForSubscription() && ProjectionUtils.isFauxNautilusId(this.mId);
    }

    public boolean canAddToLibrary() {
        return this.mCanAddtoLibrary;
    }

    public void setCanAddToLibrary(boolean addToLibrary) {
        this.mCanAddtoLibrary = addToLibrary;
    }

    public boolean canRemoveFromLibrary() {
        return this.mCanRemoveFromLibrary;
    }

    public void setCanRemoveFromLibrary(boolean canRemoveFromLibrary) {
        this.mCanRemoveFromLibrary = canRemoveFromLibrary;
    }

    public boolean hasPlayableContent() {
        return this.mHasPlayableContent;
    }

    public void setHasPlayableContent(boolean hasPlayableContent) {
        this.mHasPlayableContent = hasPlayableContent;
    }

    public boolean shouldShowContextMenu(MusicPreferences musicPreferences) {
        if (this.mType == Type.PLAYLIST && this.mPlaylistType == 50 && !isOnMainstage()) {
            return false;
        }
        if (isFromSoundSearch()) {
            return !isUnavailableSoundSearchResult(musicPreferences);
        }
        if (isNautilus() && musicPreferences.isNonWoodstockUserAndEligibleForSubscription()) {
            return false;
        }
        return this.mType == Type.ARTIST ? this.mArtistId != 0 && musicPreferences.hasStreamingAccount() : (isImFeelingLuckyRadio() || this.mType == Type.NAUTILUS_GENRE || this.mType == Type.SITUATION || this.mType == Type.ALL_SONGS_ARTIST || this.mType == Type.ALL_SONGS_GENRE || this.mType == Type.VIDEO) ? false : true;
    }

    public boolean shouldShowAvatar() {
        int i = AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[this.mType.ordinal()];
        return (i == 1 || i == 8) ? false : true;
    }

    public void setQueueItemId(long id) {
        this.mQueueItemId = id;
    }

    public long getQueueItemId() {
        return this.mQueueItemId;
    }

    public void setQueueItemState(int state) {
        this.mQueueItemState = state;
    }

    public void setQueueItemContainerId(long id) {
        this.mQueueItemContainerId = id;
    }

    public void setQueueItemContainerType(int type) {
        this.mQueueItemContainerType = type;
    }

    public void setQueueItemContainerName(String name) {
        this.mQueueItemContainerName = name;
    }

    public void setIsFromSearch(boolean value) {
        this.mIsFromSearch = value;
    }

    public void setIsFromSoundSearch(boolean value) {
        this.mIsFromSoundSearch = value;
    }

    public boolean isFromSoundSearch() {
        return this.mIsFromSoundSearch;
    }

    public boolean isFromSearch() {
        return this.mIsFromSearch;
    }

    public void setSearchString(String value) {
        this.mSearchString = value;
    }

    public String getSearchString() {
        return this.mSearchString;
    }

    public void setPosition(int position) {
        this.mPosition = position;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public void setMainstageReason(int mainstageReason) {
        MainstageContract.throwIfInvalidReason(mainstageReason);
        this.mMainstageReason = mainstageReason;
    }

    public int getMainstageReason() {
        return this.mMainstageReason;
    }

    public void setRadioRemoteId(String remoteId) {
        this.mRadioRemoteId = remoteId;
    }

    public String getRadioRemoteId() {
        return this.mRadioRemoteId;
    }

    public void setSourceAccount(int sourceAccount) {
        this.mSourceAccount = sourceAccount;
    }

    public int getSourceAccount() {
        return this.mSourceAccount;
    }

    public void setVideoId(String videoId) {
        this.mVideoId = videoId;
    }

    public String getVideoId() {
        return this.mVideoId;
    }

    public void setVideoThumbnailUrl(String thumbnailUrl) {
        this.mVideoThumbnailUrl = thumbnailUrl;
    }

    public String getVideoThumbnailUrl() {
        return this.mVideoThumbnailUrl;
    }

    public void setPlaylistEditorArtwork(String playlistEditorArtwork) {
        this.mPlaylistEditorArtwork = playlistEditorArtwork;
    }

    public void setRadioHighlightColor(String radioHighlightColor) {
        this.mRadioHighlightColor = radioHighlightColor;
    }

    public String getRadioHighlightColor() {
        return this.mRadioHighlightColor;
    }

    public void setSituationId(String situationId) {
        this.mSituationId = situationId;
    }

    public String getSituationId() {
        return this.mSituationId;
    }

    public boolean isTopLevelSituation() {
        return this.mIsTopLevelSituation;
    }

    public void setIsTopLevelSituation(boolean isTopLevelSituation) {
        this.mIsTopLevelSituation = isTopLevelSituation;
    }

    public void setHasSubSituations(boolean hasSubSituations) {
        this.mHasSubSituations = hasSubSituations;
    }

    public String getSituationWideArtUrl() {
        return this.mSituationWideArtUrl;
    }

    public void setSituationWideArtUrl(String situationWideArtUrl) {
        this.mSituationWideArtUrl = situationWideArtUrl;
    }

    public void setCategoryId(String id) {
        this.mCategoryId = id;
    }

    public String getCategoryId() {
        return this.mCategoryId;
    }

    public void setDontModifyRadioDisplayTitle(boolean dontModifyRadioDisplayTitle) {
        this.mDontModifyRadioDisplayTitle = dontModifyRadioDisplayTitle;
    }

    public int getAdapterPosition() {
        return this.mAdapterPosition;
    }

    public void setAdapterPosition(int position) {
        this.mAdapterPosition = position;
    }

    public String getCompositeWideArtUrl() {
        return this.mCompositeWideArtUrl;
    }

    public void setCompositeWideArtUrl(String compositeWideArtUrl) {
        this.mCompositeWideArtUrl = compositeWideArtUrl;
    }

    public String getCompositeSquareArtUrl() {
        return this.mCompositeSquareArtUrl;
    }

    public void setCompositeSquareArtUrl(String compositeSquareArtUrl) {
        this.mCompositeSquareArtUrl = compositeSquareArtUrl;
    }

    public PlayMusicLogClient.PlaylogMusicClientExtension.Section getNavBarSection() {
        return this.mNavBarSection;
    }

    public void setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section navBarSection) {
        this.mNavBarSection = navBarSection;
    }

    public String getCollectionId() {
        return this.mCollectionId;
    }

    public void setCollectionId(String collectionId) {
        this.mCollectionId = collectionId;
    }

    public int getCollectionPos() {
        return this.mCollectionPos;
    }

    public void setCollectionPos(int collectionPos) {
        this.mCollectionPos = collectionPos;
    }

    public void setAvailableForPurchase(boolean availableForPurchase) {
        this.mAvailableForPurchase = availableForPurchase;
    }

    public boolean isAvailableForPurchase() {
        return this.mAvailableForPurchase;
    }

    public void setAvailableForSubscription(boolean availableForSubscription) {
        this.mAvailableForSubscription = availableForSubscription;
    }

    public boolean isAvailableForSubscription() {
        return this.mAvailableForSubscription;
    }

    public String getPodcastPodlistId() {
        return this.mPodcastPodlistId;
    }

    public void setPodcastPodlistId(String podcastPodlistId) {
        this.mPodcastPodlistId = podcastPodlistId;
    }

    public boolean isRemoteSearchResult() {
        return this.mRemoteSearchResult;
    }

    public void setRemoteSearchResult(boolean mRemoteSearchResult) {
        this.mRemoteSearchResult = mRemoteSearchResult;
    }

    public void setSituationContainsPodlists(boolean situationContainsPodlists) {
        this.mSituationContainsPodlists = situationContainsPodlists;
    }

    public boolean isSituationContainsPodlists() {
        return this.mSituationContainsPodlists;
    }

    public void setSearchEntryContext(String searchEntryContext) {
        this.mSearchEntryContext = searchEntryContext;
    }

    public String getSearchEntryContext() {
        return this.mSearchEntryContext;
    }

    public void setTrackNumber(int trackNumber) {
        this.mTrackNumber = trackNumber;
    }

    public int getTrackNumber() {
        return this.mTrackNumber;
    }

    public String toString() {
        return "[mArtUrl=" + this.mArtUrl + ", mTitle=" + this.mTitle + ", mSubTitle=" + this.mSubTitle + ", mDescription=" + this.mDescription + ", mReason1=" + this.mReason1 + ", mExplicitType=" + this.mExplicitType + ", mDuration=" + this.mDuration + ", mPlayPositionMillis=" + this.mPlayPositionMillis + ", mPublicationTimestamp=" + this.mPublicationTimestamp + ", mId=" + this.mId + ", mAlbumId=" + this.mAlbumId + ", mPodcastEpisodeId=" + this.mPodcastEpisodeId + ", mPodcastSeriesId=" + this.mPodcastSeriesId + ", mPodcastSeriesTitle=" + this.mPodcastSeriesTitle + ", mAlbumName=" + this.mAlbumName + ", mArtistId=" + this.mArtistId + ", mArtistName=" + this.mArtistName + ", mType=" + this.mType + ", mIsNautilus=" + this.mIsNautilus + ", mTrackMetajamId=" + this.mTrackMetajamId + ", mAlbumMetajamId=" + this.mAlbumMetajamId + ", mArtistMetajamId=" + this.mArtistMetajamId + ", mPlaylistName=" + this.mPlaylistName + ", mPlaylistType=" + this.mPlaylistType + ", mPlaylistShareToken=" + this.mPlaylistShareToken + ", mPlaylistOwnerName=" + this.mPlaylistOwnerName + ", mProfilePhotoUrl=" + this.mProfilePhotoUrl + ", mPlaylistSharedState=" + this.mPlaylistSharedState + ", mPlaylistMemberId=" + this.mPlaylistMemberId + ", mSongStoreId=" + this.mSongStoreId + ", mGenreId=" + this.mGenreId + ", mParentGenreId=" + this.mParentGenreId + ", mSubgenreCount=" + this.mSubgenreCount + ", mHasLocal=" + this.mHasLocal + ", mCanAddtoLibrary=" + this.mCanAddtoLibrary + ", mQueueItemId=" + this.mQueueItemId + ", mQueueItemState=" + this.mQueueItemState + ", mQueueItemContainerId=" + this.mQueueItemContainerId + ", mQueueItemContainerType=" + this.mQueueItemContainerType + ", mQueueItemContainerName=" + this.mQueueItemContainerName + ", mIsFromSearch=" + this.mIsFromSearch + ", mSearchString=" + this.mSearchString + ", mPosition=" + this.mPosition + ", mAdapterPosition=" + this.mAdapterPosition + ", mRadioSourceType=" + this.mRadioSeedType + ", mRadioSourceId=" + this.mRadioSeedId + ", mRadioBylineText=" + this.mRadioBylineText + ", mRadioContentCategory=" + this.mRadioContentCategory + ", mRadioTrackSeedMetajamId=" + this.mRadioTrackSeedMetajamId + ", mMainstageReason=" + this.mMainstageReason + ", mRadioRemoteId=" + this.mRadioRemoteId + ", mSourceAccount=" + this.mSourceAccount + ", mVideoId=" + this.mVideoId + ", mVideoThumbnailUrl=" + this.mVideoThumbnailUrl + ", mPlaylistEditorArtwork=" + this.mPlaylistEditorArtwork + ", mRadioHighlightColor=" + this.mRadioHighlightColor + ", mSituationId=" + this.mSituationId + ", mIsTopLevelSituation=" + this.mIsTopLevelSituation + ", mHasSubSituations=" + this.mHasSubSituations + ", mSituationWideArtUrl=" + this.mSituationWideArtUrl + ", mCategoryId=" + this.mCategoryId + ", mDontModifyRadioDisplayTitle=" + this.mDontModifyRadioDisplayTitle + ", mCanDismiss=" + this.mCanDismiss + ", mCompositeWideArtUrl=" + this.mCompositeWideArtUrl + ", mCompositeSquareArtUrl=" + this.mCompositeSquareArtUrl + ", mNavBarSection=" + this.mNavBarSection.getNumber() + ", mCollectionId=" + this.mCollectionId + ", mCollectionPos=" + this.mCollectionPos + ", mIsFromSoundSearch=" + this.mIsFromSoundSearch + ", mAvailableForPurchase=" + this.mAvailableForPurchase + ", mAvailableForSubscription=" + this.mAvailableForSubscription + ", mPodcastPodlistId=" + this.mPodcastPodlistId + ", mSituationContainsPodlists=" + this.mSituationContainsPodlists + ", mSearchEntryContext=" + this.mSearchEntryContext + ", mRemoteSearchResult=" + this.mRemoteSearchResult + "]";
    }

    public SongList getSongList(Context context) {
        return getSongList(context, false);
    }

    public SongList getSongList(Context context, boolean filter) {
        if (getType() == Type.ALBUM) {
            if (isNautilus()) {
                return new NautilusAlbumSongList(this.mAlbumMetajamId, this.mArtistMetajamId, this.mAlbumName, this.mArtistName, this.mDescription, this.mArtUrl, this.mExplicitType);
            }
            return new AlbumSongList(this.mAlbumId, this.mArtistId, this.mAlbumName, this.mArtistName, filter);
        } else if (getType() == Type.ARTIST) {
            if (isNautilus()) {
                return new NautilusArtistSongList(this.mArtistMetajamId, this.mArtistName);
            }
            return new ArtistSongList(this.mArtistId, this.mArtistName, 0, filter);
        } else if (getType() == Type.PLAYLIST) {
            return makeSongListForPlayList(context);
        } else {
            if (getType() == Type.TRACK) {
                if (isFromSearch()) {
                    if (isNautilus()) {
                        return new NautilusSingleSongList(ContainerDescriptor.newSearchResultsDescriptor(this.mTrackMetajamId, this.mSearchString), this.mTrackMetajamId, this.mTitle);
                    }
                    return new SingleSongList(ContainerDescriptor.newSearchResultsDescriptor(this.mId, this.mSearchString), this.mId, this.mTitle);
                } else if (isNautilus()) {
                    return new NautilusSingleSongList(ContainerDescriptor.newNautilusSingleSongDescriptor(this.mTrackMetajamId, this.mTitle), this.mTrackMetajamId, this.mTitle);
                } else {
                    return new SingleSongList(ContainerDescriptor.newSingleSongDescriptor(this.mId, this.mTitle), this.mId, this.mTitle);
                }
            } else if (getType() == Type.GENRE) {
                return new GenreSongList(this.mId, this.mTitle, 0);
            } else {
                if (getType() == Type.RADIO) {
                    if (getId() < 0) {
                        if (isNautilus()) {
                            return new NautilusRadioStationSongList(this.mRadioSeedId, this.mRadioSeedType, this.mTitle, this.mDescription, this.mArtUrl, this.mRadioBylineText, this.mRadioContentCategory);
                        }
                        return null;
                    }
                    return new RadioStationSongList(this.mId, this.mRadioRemoteId, this.mTitle, this.mDescription, this.mArtUrl, this.mRadioBylineText, this.mRadioContentCategory);
                } else if (getType() == Type.ALL_SONGS_ARTIST) {
                    return new ArtistSongList(this.mArtistId, this.mArtistName, 0, filter);
                } else {
                    if (getType() == Type.ALL_SONGS_GENRE) {
                        return new GenreSongList(this.mId, this.mTitle, 0);
                    }
                    if (getType() == Type.PODCAST_SERIES) {
                        return new PodcastSeriesEpisodeList(this.mPodcastSeriesId);
                    }
                    if (getType() == Type.PODCAST_EPISODE) {
                        return new SinglePodcastEpisodeList(this.mPodcastEpisodeId, this.mPodcastSeriesId, this.mTitle);
                    }
                    if (getType() == Type.PODCAST_PODLIST) {
                        return new PodcastPodlistEpisodeList(this.mPodcastPodlistId);
                    }
                    String valueOf = String.valueOf(getType());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
                    sb.append("getSongList, unexpected document type: ");
                    sb.append(valueOf);
                    Log.e("Document", sb.toString());
                    return null;
                }
            }
        }
    }

    private SongList makeSongListForPlayList(Context context) {
        int i = this.mPlaylistType;
        if (i != 0 && i != 1 && i != 50) {
            if (i == 51 || i == 70) {
                return new SharedWithMeSongList(this.mId, this.mPlaylistShareToken, this.mPlaylistName, this.mDescription, this.mPlaylistOwnerName, this.mArtUrl, this.mProfilePhotoUrl);
            }
            if (i != 71 && i != 80) {
                if (i == 100) {
                    return AutoPlaylistSongList.getAutoPlaylist(getId(), true, Factory.getMusicPreferences(context));
                }
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unexpected playlist type: ");
                sb.append(i);
                Log.wtf("Document", sb.toString());
                return null;
            }
        }
        return new PlaylistSongList(getId(), this.mPlaylistName, this.mPlaylistType, this.mDescription, this.mPlaylistOwnerName, this.mPlaylistShareToken, this.mArtUrl, this.mProfilePhotoUrl, true);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mArtUrl);
        dest.writeString(this.mTitle);
        dest.writeString(this.mSubTitle);
        dest.writeString(this.mDescription);
        dest.writeString(this.mReason1);
        dest.writeInt(this.mExplicitType.getContentType());
        dest.writeLong(this.mId);
        dest.writeString(this.mSongStoreId);
        dest.writeLong(this.mAlbumId);
        dest.writeString(this.mPodcastEpisodeId);
        dest.writeString(this.mPodcastSeriesId);
        dest.writeString(this.mPodcastSeriesTitle);
        dest.writeString(this.mAlbumName);
        dest.writeLong(this.mArtistId);
        dest.writeString(this.mArtistName);
        dest.writeInt(this.mType.ordinal());
        dest.writeString(this.mPlaylistName);
        dest.writeInt(this.mPlaylistType);
        dest.writeLong(this.mPlaylistMemberId);
        dest.writeString(this.mPlaylistShareToken);
        dest.writeString(this.mPlaylistOwnerName);
        dest.writeString(this.mProfilePhotoUrl);
        dest.writeInt(this.mPlaylistSharedState);
        dest.writeString(this.mGenreId);
        dest.writeString(this.mParentGenreId);
        dest.writeInt(this.mSubgenreCount);
        dest.writeInt(this.mHasLocal ? 1 : 0);
        dest.writeInt(this.mIsNautilus ? 1 : 0);
        dest.writeString(this.mTrackMetajamId);
        dest.writeString(this.mAlbumMetajamId);
        dest.writeString(this.mArtistMetajamId);
        dest.writeInt(this.mCanAddtoLibrary ? 1 : 0);
        dest.writeInt(this.mCanRemoveFromLibrary ? 1 : 0);
        dest.writeInt(this.mHasPlayableContent ? 1 : 0);
        dest.writeLong(this.mDuration);
        dest.writeLong(this.mPlayPositionMillis);
        dest.writeLong(this.mPublicationTimestamp);
        dest.writeLong(this.mQueueItemId);
        dest.writeInt(this.mQueueItemState);
        dest.writeLong(this.mQueueItemContainerId);
        dest.writeInt(this.mQueueItemContainerType);
        dest.writeString(this.mQueueItemContainerName);
        dest.writeInt(this.mIsFromSearch ? 1 : 0);
        dest.writeString(this.mSearchString);
        dest.writeInt(this.mPosition);
        dest.writeInt(this.mRadioSeedType);
        dest.writeString(this.mRadioSeedId);
        dest.writeString(this.mRadioBylineText);
        dest.writeString(this.mRadioContentCategory);
        dest.writeString(this.mRadioTrackSeedMetajamId);
        dest.writeInt(this.mMainstageReason);
        dest.writeString(this.mRadioRemoteId);
        dest.writeInt(this.mSourceAccount);
        dest.writeString(this.mVideoId);
        dest.writeString(this.mVideoThumbnailUrl);
        dest.writeString(this.mPlaylistEditorArtwork);
        dest.writeString(this.mRadioHighlightColor);
        dest.writeString(this.mSituationId);
        dest.writeInt(this.mIsTopLevelSituation ? 1 : 0);
        dest.writeInt(this.mHasSubSituations ? 1 : 0);
        dest.writeString(this.mSituationWideArtUrl);
        dest.writeString(this.mCategoryId);
        dest.writeInt(this.mDontModifyRadioDisplayTitle ? 1 : 0);
        dest.writeInt(this.mCanDismiss ? 1 : 0);
        dest.writeInt(this.mAdapterPosition);
        dest.writeString(this.mCompositeWideArtUrl);
        dest.writeString(this.mCompositeSquareArtUrl);
        dest.writeInt(this.mNavBarSection.getNumber());
        dest.writeString(this.mCollectionId);
        dest.writeInt(this.mCollectionPos);
        dest.writeInt(this.mIsFromSoundSearch ? 1 : 0);
        dest.writeInt(this.mAvailableForPurchase ? 1 : 0);
        dest.writeInt(this.mAvailableForSubscription ? 1 : 0);
        dest.writeString(this.mPodcastPodlistId);
        dest.writeInt(this.mSituationContainsPodlists ? 1 : 0);
        dest.writeString(this.mSearchEntryContext);
        dest.writeInt(this.mTrackNumber);
        dest.writeInt(this.mRemoteSearchResult ? 1 : 0);
    }

    public int hashCode() {
        long j = this.mAlbumId;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        String str = this.mAlbumMetajamId;
        int hashCode = str == null ? 0 : str.hashCode();
        long j2 = this.mArtistId;
        int i2 = (((i + hashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.mArtistMetajamId;
        int hashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mGenreId;
        int hashCode3 = str3 == null ? 0 : str3.hashCode();
        long j3 = this.mId;
        int i3 = (((hashCode2 + hashCode3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str4 = this.mParentGenreId;
        int hashCode4 = str4 == null ? 0 : str4.hashCode();
        long j4 = this.mPlaylistMemberId;
        int i4 = (((i3 + hashCode4) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str5 = this.mPlaylistShareToken;
        int hashCode5 = str5 == null ? 0 : str5.hashCode();
        long j5 = this.mQueueItemId;
        int i5 = (((((i4 + hashCode5) * 31) + this.mPlaylistType) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31;
        String str6 = this.mRadioRemoteId;
        int hashCode6 = (i5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mRadioSeedId;
        int hashCode7 = (((hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.mRadioSeedType) * 31;
        String str8 = this.mSongStoreId;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mTrackMetajamId;
        int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Type type = this.mType;
        int hashCode10 = (hashCode9 + (type == null ? 0 : type.hashCode())) * 31;
        String str10 = this.mSituationId;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.mCategoryId;
        int hashCode12 = (hashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.mArtUrl;
        int hashCode13 = (hashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.mPodcastEpisodeId;
        int hashCode14 = (hashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.mPodcastSeriesId;
        int hashCode15 = (hashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.mPodcastPodlistId;
        int hashCode16 = (hashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.mProfilePhotoUrl;
        return hashCode16 + (str16 != null ? str16.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Document document = (Document) obj;
        if (this.mAlbumId != document.mAlbumId) {
            return false;
        }
        String str = this.mAlbumMetajamId;
        if (str == null) {
            if (document.mAlbumMetajamId != null) {
                return false;
            }
        } else if (!str.equals(document.mAlbumMetajamId)) {
            return false;
        }
        if (this.mArtistId != document.mArtistId) {
            return false;
        }
        String str2 = this.mArtistMetajamId;
        if (str2 == null) {
            if (document.mArtistMetajamId != null) {
                return false;
            }
        } else if (!str2.equals(document.mArtistMetajamId)) {
            return false;
        }
        String str3 = this.mGenreId;
        if (str3 == null) {
            if (document.mGenreId != null) {
                return false;
            }
        } else if (!str3.equals(document.mGenreId)) {
            return false;
        }
        if (this.mId != document.mId) {
            return false;
        }
        String str4 = this.mParentGenreId;
        if (str4 == null) {
            if (document.mParentGenreId != null) {
                return false;
            }
        } else if (!str4.equals(document.mParentGenreId)) {
            return false;
        }
        if (this.mPlaylistMemberId != document.mPlaylistMemberId) {
            return false;
        }
        String str5 = this.mPlaylistShareToken;
        if (str5 == null) {
            if (document.mPlaylistShareToken != null) {
                return false;
            }
        } else if (!str5.equals(document.mPlaylistShareToken)) {
            return false;
        }
        if (this.mPlaylistType != document.mPlaylistType || this.mQueueItemId != document.mQueueItemId) {
            return false;
        }
        String str6 = this.mRadioRemoteId;
        if (str6 == null) {
            if (document.mRadioRemoteId != null) {
                return false;
            }
        } else if (!str6.equals(document.mRadioRemoteId)) {
            return false;
        }
        String str7 = this.mRadioSeedId;
        if (str7 == null) {
            if (document.mRadioSeedId != null) {
                return false;
            }
        } else if (!str7.equals(document.mRadioSeedId)) {
            return false;
        }
        if (this.mRadioSeedType != document.mRadioSeedType) {
            return false;
        }
        String str8 = this.mSongStoreId;
        if (str8 == null) {
            if (document.mSongStoreId != null) {
                return false;
            }
        } else if (!str8.equals(document.mSongStoreId)) {
            return false;
        }
        String str9 = this.mTrackMetajamId;
        if (str9 == null) {
            if (document.mTrackMetajamId != null) {
                return false;
            }
        } else if (!str9.equals(document.mTrackMetajamId)) {
            return false;
        }
        if (this.mType != document.mType) {
            return false;
        }
        String str10 = this.mSituationId;
        if (str10 == null) {
            if (document.mSituationId != null) {
                return false;
            }
        } else if (!str10.equals(document.mSituationId)) {
            return false;
        }
        String str11 = this.mCategoryId;
        if (str11 == null) {
            if (document.mCategoryId != null) {
                return false;
            }
        } else if (!str11.equals(document.mCategoryId)) {
            return false;
        }
        String str12 = this.mArtUrl;
        if (str12 == null) {
            if (document.mArtUrl != null) {
                return false;
            }
        } else if (!str12.equals(document.mArtUrl)) {
            return false;
        }
        String str13 = this.mPodcastEpisodeId;
        if (str13 == null) {
            if (document.mPodcastEpisodeId != null) {
                return false;
            }
        } else if (!str13.equals(document.mPodcastEpisodeId)) {
            return false;
        }
        String str14 = this.mPodcastSeriesId;
        if (str14 == null) {
            if (document.mPodcastSeriesId != null) {
                return false;
            }
        } else if (!str14.equals(document.mPodcastSeriesId)) {
            return false;
        }
        String str15 = this.mPodcastPodlistId;
        if (str15 == null) {
            if (document.mPodcastPodlistId != null) {
                return false;
            }
        } else if (!str15.equals(document.mPodcastPodlistId)) {
            return false;
        }
        String str16 = this.mProfilePhotoUrl;
        if (str16 == null) {
            if (document.mProfilePhotoUrl != null) {
                return false;
            }
        } else if (!str16.equals(document.mProfilePhotoUrl)) {
            return false;
        }
        return true;
    }

    public boolean idEquals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Document document = (Document) o;
        if (getId() != document.getId() || !document.getType().equals(getType())) {
            return false;
        }
        switch (AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[getType().ordinal()]) {
            case 1:
                return Objects.equal(getRadioSeedId(), document.getRadioSeedId());
            case 2:
                return Objects.equal(getPlaylistShareToken(), document.getPlaylistShareToken());
            case 3:
                return Objects.equal(getAlbumMetajamId(), document.getAlbumMetajamId()) && getAlbumId() == document.getAlbumId();
            case 4:
                return Objects.equal(getTrackMetajamId(), document.getTrackMetajamId());
            case 5:
                return Objects.equal(getPodcastEpisodeId(), document.getPodcastEpisodeId());
            case 6:
                return Objects.equal(getPodcastSeriesId(), document.getPodcastSeriesId());
            case 7:
                return Objects.equal(getPodcastPodlistId(), document.getPodcastPodlistId());
            case 8:
            case 9:
                return Objects.equal(getArtistMetajamId(), document.getArtistMetajamId()) && getArtistId() == document.getArtistId();
            case 10:
                return Objects.equal(getVideoId(), document.getVideoId());
            case 11:
                return Objects.equal(getSituationId(), document.getSituationId());
            case 12:
            case 13:
                return Objects.equal(getGenreId(), document.getGenreId());
            case 14:
                return false;
            default:
                return true;
        }
    }

    public static Document getImFeelingLuckyDocument(Context context, boolean showSubtitle, boolean showReason, boolean reasonIsSubtitle, boolean preventTransparent) {
        int i;
        String string;
        String str;
        String str2;
        int i2;
        Document document = new Document();
        Resources resources = context.getResources();
        document.setType(Type.RADIO);
        document.setRadioSeedType(6);
        MusicPreferences musicPreferences = Factory.getMusicPreferences(context);
        boolean displayRadioAsInstantMix = musicPreferences.displayRadioAsInstantMix();
        boolean canStartImFeelingLucky = MusicUtils.canStartImFeelingLucky(context);
        boolean z = (musicPreferences.hasStreamingAccount() && musicPreferences.isMusicServiceUser()) ? false : true;
        if (!canStartImFeelingLucky) {
            string = resources.getString(R.string.shuffle_all);
        } else {
            if (displayRadioAsInstantMix) {
                i = R.string.container_title_instant_mix;
            } else {
                i = R.string.container_title_radio_station;
            }
            string = resources.getString(i, resources.getString(R.string.container_title_ifl));
        }
        document.setTitle(string);
        String str3 = null;
        if (!showSubtitle) {
            str = null;
        } else if (canStartImFeelingLucky) {
            if (displayRadioAsInstantMix) {
                i2 = R.string.mainstage_instant_mix_description;
            } else {
                i2 = R.string.mainstage_radio_description;
            }
            str = resources.getString(i2);
        } else {
            str = "";
        }
        if (!showReason) {
            str2 = null;
        } else if (canStartImFeelingLucky) {
            str2 = resources.getString(R.string.radio_im_feeling_lucky_reason1_online);
        } else if (z) {
            str2 = resources.getString(R.string.radio_im_feeling_lucky_reason2_offline_sideloaded);
        } else {
            str2 = resources.getString(R.string.radio_im_feeling_lucky_reason2_offline_downloaded);
        }
        if (!reasonIsSubtitle) {
            str3 = str2;
            str2 = str;
        }
        if (str2 != null) {
            document.setSubTitle(str2);
        }
        if (str3 != null) {
            document.setReason1(str3);
        }
        if (preventTransparent) {
            document.mHasLocal = true;
        }
        return document;
    }

    public static boolean isRadioSupportedForPlaylistType(Context context, int playlistType) {
        return Gservices.getBoolean(context.getContentResolver(), "music_enable_playlist_radio", true) && (playlistType == 0 || playlistType == 71 || playlistType == 70);
    }

    public boolean isOnMainstage() {
        return getMainstageReason() > -1;
    }

    public void dismissFromMainstage(ContentResolver cr) {
        int i = AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[getType().ordinal()];
        if (i == 1) {
            MainstageContract.dismissRadioStation(cr, getPosition(), getMainstageReason(), getRadioRemoteId(), getRadioSeedId(), getRadioSeedType());
        } else if (i == 2) {
            MainstageContract.dismissList(cr, getPosition(), getMainstageReason(), getId(), getPlaylistShareToken());
        } else if (i == 3) {
            MainstageContract.dismissAlbum(cr, getPosition(), getMainstageReason(), getAlbumName(), getArtistName(), getAlbumId(), getAlbumMetajamId());
        } else if (i == 6) {
            MainstageContract.dismissPodcastSeries(cr, getPosition(), getMainstageReason(), getPodcastSeriesId());
        } else if (i == 7) {
            MainstageContract.dismissPodcastPodlist(cr, getPosition(), getMainstageReason(), getPodcastPodlistId());
        } else {
            String valueOf = String.valueOf(getType());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
            sb.append("Dismissing and unsupported doc type: ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public boolean isRadioSharable(Context context) {
        return getType() == Type.RADIO && getRadioSeedType() != 5 && !(getRadioSeedType() == 1 && TextUtils.isEmpty(getRadioTrackSeedMetajamId())) && Factory.getMusicPreferences(context).isNautilusOrWoodstockUser();
    }

    public boolean isImFeelingLuckyRadio() {
        return this.mType == Type.RADIO && this.mRadioSeedType == 6;
    }
}
