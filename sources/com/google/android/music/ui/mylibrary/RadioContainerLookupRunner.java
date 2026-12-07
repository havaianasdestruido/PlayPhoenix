package com.google.android.music.ui.mylibrary;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.cardlib.RadioContainerMetadata;
import com.google.android.music.ui.cardlib.model.RadioContainerDocumentBuilder;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RadioContainerLookupRunner implements AsyncRunner {
    private final Context mAppContext;
    private String mArtLocation;
    private final BaseActivity mBaseActivity;
    private final String mDisplayRadioSeedId;
    private final int mDisplayRadioSeedType;
    private final Document mDocument;
    private final boolean mFromLink;
    private float mHeaderAspectRatio;
    private OnLookupFinishedListener mListener;
    private final int mMixTypeOrdinal;
    private final MusicPreferences mMusicPreferences;
    private String mName;
    private final long mRadioLocalId;
    private final String mRemoteSeedId;
    private final Result mResult;
    private final SongList mSuggestedMixSongList;

    /* loaded from: classes2.dex */
    public interface OnLookupFinishedListener {
        void onLookupFinished(Result result);
    }

    public RadioContainerLookupRunner(BaseActivity baseActivity, OnLookupFinishedListener listener, float aspectRatio, Bundle args) {
        this.mBaseActivity = baseActivity;
        this.mAppContext = baseActivity.getApplicationContext();
        this.mListener = listener;
        this.mHeaderAspectRatio = aspectRatio;
        this.mRemoteSeedId = args.getString("seedRemoteId");
        this.mRadioLocalId = args.getLong("radioLocalId", -1L);
        this.mName = args.getString("name");
        this.mArtLocation = args.getString("artLocation");
        this.mMixTypeOrdinal = args.getInt("mixType", -1);
        this.mDisplayRadioSeedId = args.getString("displayRadioSeedId");
        this.mDisplayRadioSeedType = args.getInt("displayRadioSeedType", -1);
        this.mDocument = (Document) IntentUtils.getParcelable(args, "radioDocument");
        this.mSuggestedMixSongList = (SongList) IntentUtils.getParcelable(args, "suggestedMixSonglist");
        this.mFromLink = args.getBoolean("fromLink");
        this.mResult = new Result(this.mDocument);
        this.mMusicPreferences = Factory.getMusicPreferences(this.mAppContext);
    }

    @Override // com.google.android.music.utils.async.AsyncRunner
    public void backgroundTask() {
        getData();
        this.mResult.containerMetadata.albumQuiltAspectRatio = this.mHeaderAspectRatio;
        if (TextUtils.isEmpty(this.mName)) {
            this.mName = this.mResult.containerMetadata.primaryTitle;
        }
        if (!TextUtils.isEmpty(this.mResult.containerMetadata.stationImageUrl)) {
            this.mArtLocation = this.mResult.containerMetadata.stationImageUrl;
        }
        createDocument();
        if (!this.mMusicPreferences.isDownloadedOnlyMode()) {
            initClusters(this.mAppContext);
        }
    }

    private void getData() {
        String str;
        MixDescriptor.Type type;
        if (this.mMixTypeOrdinal == MixDescriptor.Type.RADIO.ordinal()) {
            str = this.mDisplayRadioSeedId;
            type = MusicContent.RadioStations.getMixDescriptorSeedType(this.mDisplayRadioSeedType);
        } else {
            str = this.mRemoteSeedId;
            type = MixDescriptor.Type.values()[this.mMixTypeOrdinal];
        }
        if (MusicContent.RadioStations.isLockerTrackStation(type, str)) {
            str = MusicContent.RadioStations.getTrackMetajamIdFromLockerId(this.mAppContext, str);
            this.mResult.document.setRadioTrackSeedMetajamId(str);
        }
        if (!TextUtils.isEmpty(str) && this.mMusicPreferences.isNautilusOrWoodstockUser() && !this.mMusicPreferences.isDownloadedOnlyMode()) {
            getContainerMetadataForStation(this.mAppContext, str, type, this.mResult.containerMetadata);
        } else if (this.mSuggestedMixSongList != null) {
            this.mArtLocation = AudioContract.getArtForTrack(this.mAppContext, this.mRemoteSeedId);
            this.mResult.containerMetadata.primaryTitle = this.mName;
            this.mResult.containerMetadata.stationImageUrl = this.mArtLocation;
            this.mResult.containerMetadata.id = ProjectionUtils.generateFakeNumericIdForServerContent();
            this.mResult.containerMetadata.isEmpty = false;
        } else if (this.mFromLink && !this.mMusicPreferences.isNautilusOrWoodstockUser()) {
            this.mResult.containerMetadata.isEmpty = true;
        } else {
            this.mResult.containerMetadata.isEmpty = false;
            this.mResult.containerMetadata.stationImageUrl = this.mArtLocation;
            this.mResult.containerMetadata.id = ProjectionUtils.generateFakeNumericIdForServerContent();
            if (this.mDocument != null) {
                this.mResult.containerMetadata.backgroundImageWideUrl = this.mDocument.getCompositeWideArtUrl();
                this.mResult.containerMetadata.backgroundImageSquareUrl = this.mDocument.getCompositeSquareArtUrl();
                this.mResult.containerMetadata.profileImageUrl = this.mDocument.getProfilePhotoUrl();
            }
        }
        if (TextUtils.isEmpty(this.mResult.containerMetadata.description)) {
            if (this.mMixTypeOrdinal == MixDescriptor.Type.RADIO.ordinal()) {
                setDefaultDescription(MusicContent.RadioStations.getMixDescriptorSeedType(this.mDisplayRadioSeedType));
            } else {
                setDefaultDescription(MixDescriptor.Type.values()[this.mMixTypeOrdinal]);
            }
        }
        if (TextUtils.isEmpty(this.mResult.containerMetadata.primaryTitle)) {
            this.mResult.containerMetadata.primaryTitle = this.mName;
        }
        if (TextUtils.isEmpty(this.mResult.containerMetadata.stationImageUrl)) {
            this.mResult.containerMetadata.stationImageUrl = this.mArtLocation;
        }
    }

    private void initClusters(Context appContext) {
        String str;
        MixDescriptor.Type type;
        if (!this.mMusicPreferences.isNautilusOrWoodstockUser()) {
            return;
        }
        if (this.mResult.clusterTypes.isEmpty() || this.mResult.clusterTitles.isEmpty()) {
            if (this.mMixTypeOrdinal == MixDescriptor.Type.RADIO.ordinal()) {
                str = this.mDisplayRadioSeedId;
                type = MusicContent.RadioStations.getMixDescriptorSeedType(this.mDisplayRadioSeedType);
            } else {
                str = this.mRemoteSeedId;
                type = MixDescriptor.Type.values()[this.mMixTypeOrdinal];
            }
            if (MusicContent.RadioStations.isLockerTrackStation(type, str)) {
                str = this.mResult.document.getRadioTrackSeedMetajamId();
            }
            if (!TextUtils.isEmpty(str)) {
                getRadioPageClusterTypesAndTitles(appContext, str, type, this.mResult.clusterTypes, this.mResult.clusterTitles);
            }
        }
    }

    private void setDefaultDescription(MixDescriptor.Type type) {
        String string;
        Resources resources = this.mAppContext.getResources();
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$mix$MixDescriptor$Type[type.ordinal()]) {
            case 1:
                string = resources.getString(R.string.default_album_radio_description, this.mName);
                break;
            case 2:
                string = resources.getString(R.string.default_track_radio_description, this.mName);
                break;
            case 3:
                string = resources.getString(R.string.default_artist_radio_description, this.mName);
                break;
            case 4:
                string = resources.getString(R.string.default_genre_radio_description, this.mName);
                break;
            case 5:
                string = resources.getString(R.string.default_playlist_radio_description, this.mName);
                break;
            case 6:
                string = null;
                break;
            case 7:
                throw new IllegalStateException("Shouldn't be called with local radio seed type");
            default:
                String valueOf = String.valueOf(type);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                sb.append("Unexpected seed type: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
        }
        this.mResult.containerMetadata.description = string;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.mylibrary.RadioContainerLookupRunner$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$mix$MixDescriptor$Type;

        static {
            int[] iArr = new int[MixDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$mix$MixDescriptor$Type = iArr;
            try {
                iArr[MixDescriptor.Type.ALBUM_SEED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.TRACK_SEED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.ARTIST_SEED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.GENRE_SEED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.PLAYLIST_SEED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.CURATED_SEED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.RADIO.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.LUCKY_RADIO.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.ARTIST_SHUFFLE_SEED.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
        }
    }

    private void createDocument() {
        this.mResult.document.setTitle(this.mName);
        this.mResult.document.setType(Document.Type.RADIO);
        this.mResult.document.setArtUrl(this.mArtLocation);
        this.mResult.document.setCompositeWideArtUrl(this.mResult.containerMetadata.backgroundImageWideUrl);
        this.mResult.document.setCompositeSquareArtUrl(this.mResult.containerMetadata.backgroundImageSquareUrl);
        this.mResult.document.setArtistName(this.mResult.containerMetadata.secondaryTitle);
        if (this.mMixTypeOrdinal == MixDescriptor.Type.RADIO.ordinal()) {
            this.mResult.document.setId(this.mRadioLocalId);
            this.mResult.document.setRadioSeedId(this.mDisplayRadioSeedId);
            this.mResult.document.setRadioSeedType(this.mDisplayRadioSeedType);
            return;
        }
        this.mResult.document.setId(this.mResult.containerMetadata.id);
        this.mResult.document.setRadioSeedId(this.mRemoteSeedId);
        this.mResult.document.setRadioSeedType(getRadioPageSeedTypeDbValue(MixDescriptor.Type.values()[this.mMixTypeOrdinal]));
    }

    private static int getRadioPageSeedTypeDbValue(MixDescriptor.Type mixDescriptorType) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$mix$MixDescriptor$Type[mixDescriptorType.ordinal()]) {
            case 1:
                return 3;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 8;
            case 6:
                return 9;
            default:
                String valueOf = String.valueOf(mixDescriptorType);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
                sb.append("Unhandled mix descriptor type: ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.utils.async.AsyncRunner
    public void taskCompleted() {
        if (!MusicUtils.isContextValid(this.mBaseActivity)) {
            return;
        }
        writeToResult();
        OnLookupFinishedListener onLookupFinishedListener = this.mListener;
        if (onLookupFinishedListener != null) {
            onLookupFinishedListener.onLookupFinished(this.mResult);
        }
    }

    private void writeToResult() {
        this.mResult.mName = this.mName;
        this.mResult.mArtLocation = this.mArtLocation;
    }

    /* loaded from: classes2.dex */
    public static class Result {
        public final Document document;
        private String mArtLocation;
        private String mName;
        public final RadioContainerMetadata containerMetadata = new RadioContainerMetadata();
        public final List<MusicContent.RadioStations.ContainerPageClusterType> clusterTypes = new ArrayList();
        public final List<String> clusterTitles = new ArrayList();

        public Result(Document document) {
            this.document = document == null ? new Document() : document;
        }

        public String getName() {
            return this.mName;
        }

        public String getArtLocation() {
            return this.mArtLocation;
        }
    }

    public static RadioContainerMetadata getContainerMetadataForStation(Context context, String seedId, MixDescriptor.Type seedType, RadioContainerMetadata metadata) {
        ColumnIndexableCursor columnIndexableCursor;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        if (metadata == null) {
            metadata = new RadioContainerMetadata();
        }
        String[] strArr = null;
        try {
            columnIndexableCursor = MusicUtils.query(context, MusicContent.RadioStations.getRadioStationAnnotationUri(seedId, seedType), RadioContainerDocumentBuilder.PROFILE_CURSOR_COLUMNS, null, null, null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst()) {
                        metadata.isEmpty = false;
                        metadata.id = columnIndexableCursor.isNull(0) ? -1L : columnIndexableCursor.getLong(0);
                        if (columnIndexableCursor.isNull(1)) {
                            string = null;
                        } else {
                            string = columnIndexableCursor.getString(1);
                        }
                        metadata.primaryTitle = string;
                        if (columnIndexableCursor.isNull(2)) {
                            string2 = null;
                        } else {
                            string2 = columnIndexableCursor.getString(2);
                        }
                        metadata.stationImageUrl = string2;
                        if (columnIndexableCursor.isNull(3)) {
                            string3 = null;
                        } else {
                            string3 = columnIndexableCursor.getString(3);
                        }
                        metadata.backgroundImageSquareUrl = string3;
                        if (columnIndexableCursor.isNull(4)) {
                            string4 = null;
                        } else {
                            string4 = columnIndexableCursor.getString(4);
                        }
                        metadata.backgroundImageWideUrl = string4;
                        if (columnIndexableCursor.isNull(5)) {
                            string5 = null;
                        } else {
                            string5 = columnIndexableCursor.getString(5);
                        }
                        metadata.backgroundColor = string5;
                        if (columnIndexableCursor.isNull(6)) {
                            string6 = null;
                        } else {
                            string6 = columnIndexableCursor.getString(6);
                        }
                        metadata.description = string6;
                        if (columnIndexableCursor.isNull(7)) {
                            string7 = null;
                        } else {
                            string7 = columnIndexableCursor.getString(7);
                        }
                        metadata.secondaryTitle = string7;
                        if (!columnIndexableCursor.isNull(8)) {
                            string8 = columnIndexableCursor.getString(8);
                        } else {
                            string8 = null;
                        }
                        metadata.profileImageUrl = string8;
                        if (!columnIndexableCursor.isNull(9)) {
                            strArr = MusicUtils.decodeStringArray(columnIndexableCursor.getString(9));
                        }
                        metadata.headerArtImageUrls = strArr;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return metadata;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return null;
    }

    public static void getRadioPageClusterTypesAndTitles(Context context, String seedId, MixDescriptor.Type seedType, List<MusicContent.RadioStations.ContainerPageClusterType> clusterTypes, List<String> clusterTitles) {
        MusicContent.RadioStations.ContainerPageClusterType fromRemoteValue;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = MusicUtils.query(context, MusicContent.RadioStations.getRadioStationAnnotationClustersUri(seedId, seedType), RadioContainerDocumentBuilder.CLUSTER_CURSOR_COLUMNS, null, null, null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                columnIndexableCursor.moveToPosition(-1);
                while (columnIndexableCursor.moveToNext()) {
                    if (!columnIndexableCursor.isNull(0) && isSupportedClusterType(columnIndexableCursor.getInt(0))) {
                        if (!columnIndexableCursor.isNull(0) && (fromRemoteValue = MusicContent.RadioStations.ContainerPageClusterType.fromRemoteValue(columnIndexableCursor.getInt(0))) != null) {
                            clusterTypes.add(fromRemoteValue);
                        }
                        if (!columnIndexableCursor.isNull(1)) {
                            clusterTitles.add(columnIndexableCursor.getString(1));
                        }
                    }
                }
            }
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private static boolean isSupportedClusterType(int clusterType) {
        for (MusicContent.RadioStations.ContainerPageClusterType containerPageClusterType : MusicContent.RadioStations.ContainerPageClusterType.values()) {
            if (clusterType == containerPageClusterType.getValue()) {
                return true;
            }
        }
        return false;
    }
}
