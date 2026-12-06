package com.google.android.music.sync.google.model;

import android.content.Context;
import android.support.v4.util.Pair;
import android.util.Log;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.SkipEvent;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.RadioStation;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.utils.FifeImageUrlUtil;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Strings;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SyncableRadioStation extends GenericJson implements MusicQueueableSyncEntity {
    public static final int ARTWORK_TYPE_VALUE_RADIO = 2;
    public static final int ARTWORK_TYPE_VALUE_SEED = 1;
    public static final int ARTWORK_TYPE_VALUE_UNKNOWN = 0;
    @Key("adTargeting")
    public AdTargetingJson mAdTargeting;
    @Key("compositeArtRefs")
    public List<ImageRefJson> mArtComposites;
    @Key("byline")
    public String mByline;
    @Key("clientId")
    public String mClientId;
    @Key("contentTypes")
    public List<Integer> mContentTypes;
    @Key("description")
    public String mDescription;
    @Key("imageType")
    public int mImageType;
    @Key("imageUrl")
    public String mImageUrl;
    @Key("imageUrls")
    public List<ImageRefJson> mImageUrls;
    @Key("name")
    public String mName;
    private RadioStation mRadioStation;
    @Key("id")
    public String mRemoteId;
    @Key("seed")
    public RadioSeed mSeed;
    @Key("sessionToken")
    public String mSessionToken;
    @Key("skipEventHistory")
    public List<SkipEvent> mSkipEventHistory;
    @Key("lastModifiedTimestamp")
    public long mLastModifiedTimestamp = -1;
    @Key("recentTimestamp")
    public long mRecentTimestampMicrosec = -1;
    @Key("tracks")
    public List<Track> mTracks = new ArrayList();
    @Key("deleted")
    public boolean mIsDeleted = false;
    @Key("inLibrary")
    public boolean mIsInLibrary = false;
    private long mLocalId = -1;

    /* loaded from: classes.dex */
    public static class AdTargetingJson extends GenericJson {
        @Key("keyword")
        public List<String> mKeywords;
    }

    public static ImageRefJson getArtistRadioImageRefJson(List<ImageRefJson> imageUrlList) {
        List<ImageRefJson> findImages = ImageRefJson.findImages(imageUrlList, 1);
        ImageRefJson imageRefJson = null;
        if (findImages != null) {
            Iterator<ImageRefJson> it = findImages.iterator();
            while (it.hasNext()) {
                imageRefJson = it.next();
                if (!imageRefJson.mAutogen) {
                    return imageRefJson;
                }
            }
        }
        List<ImageRefJson> findImages2 = ImageRefJson.findImages(imageUrlList, 2);
        if (findImages2 != null) {
            Iterator<ImageRefJson> it2 = findImages2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ImageRefJson next = it2.next();
                if (imageRefJson == null) {
                    imageRefJson = next;
                }
                if (!next.mAutogen) {
                    imageRefJson = next;
                    break;
                }
            }
        }
        if (imageRefJson != null && imageRefJson.mAspectRatio == 2) {
            try {
                imageRefJson.mUrl = FifeImageUrlUtil.setImageUrlSmartCropping(imageRefJson.mUrl);
            } catch (FifeImageUrlUtil.InvalidUrlException e) {
                String valueOf = String.valueOf(imageRefJson.mUrl);
                Log.e("MusicSyncAdapter", valueOf.length() != 0 ? "Failed to set smart crop on url: ".concat(valueOf) : new String("Failed to set smart crop on url: "));
            }
            return imageRefJson;
        } else if (imageRefJson == null && !imageUrlList.isEmpty()) {
            return imageUrlList.get(0);
        } else {
            return imageRefJson;
        }
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        return "; localid:" + this.mLocalId + "; remoteId:" + this.mRemoteId + "; clientId:" + this.mClientId + "; mtime:" + this.mLastModifiedTimestamp + "; rtime:" + this.mRecentTimestampMicrosec + "; name:" + this.mName + "; description:" + this.mDescription + "; seed: " + this.mSeed + "; imageUrl: " + this.mImageUrl + "; imageType: " + this.mImageType + "; isDeleted: " + this.mIsDeleted + "; isInLibrary: " + this.mIsInLibrary + "; adTargeting: " + this.mAdTargeting;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public long getLocalId() {
        return this.mLocalId;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public String getRemoteId() {
        return this.mRemoteId;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setRemoteId(String remoteId) {
        this.mRemoteId = remoteId;
    }

    public long getLastModifiedTimestamp() {
        return this.mLastModifiedTimestamp;
    }

    public void setLastModifiedTimestamp(long time) {
        this.mLastModifiedTimestamp = time;
    }

    public long getCreationTimestamp() {
        throw new UnsupportedOperationException("Creation timestamp not supported");
    }

    public void setCreationTimestamp(long time) {
        throw new UnsupportedOperationException("Creation timestamp not supported");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isDeleted() {
        return this.mIsDeleted;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void setIsDeleted(boolean isDeleted) {
        this.mIsDeleted = isDeleted;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String syncableRadioStation = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(syncableRadioStation).length() + 53);
            sb.append("Unable to serialize a radio station entry as JSON: ");
            sb.append(syncableRadioStation);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize radio station for upstream sync.", e);
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getUrl(Context context, String id) {
        throw new UnsupportedOperationException("No implemented");
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrl(Context context) {
        throw new UnsupportedOperationException("No implemented");
    }

    public boolean isInLibrary() {
        return this.mIsInLibrary;
    }

    public void setIsInLibrary(boolean isInLibrary) {
        this.mIsInLibrary = isInLibrary;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getFeedUrlAsPost(Context context) {
        return MusicUrl.forRadioGetStations(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public MusicUrl getBatchMutationUrl(Context context) {
        return MusicUrl.forRadioEditStations(context);
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamInsert() throws InvalidDataException {
        if (Strings.isNullOrEmpty(this.mName) || !this.mSeed.isValidForUpstreamInsert()) {
            throw new InvalidDataException("Invalid radio station for upstream insert.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamUpdate() throws InvalidDataException {
        if (Strings.isNullOrEmpty(this.mName) || Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("Invalid radio station for upstream update.");
        }
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public void validateForUpstreamDelete() throws InvalidDataException {
        if (Strings.isNullOrEmpty(this.mRemoteId)) {
            throw new InvalidDataException("Invalid radio station for upstream delete.");
        }
    }

    public RadioStation getEncapsulatedRadioStation() {
        return this.mRadioStation;
    }

    public void setImageUrls(List<ImageRefJson> list) {
        this.mImageUrls = list;
    }

    public void setImageUrls(String[] urls) {
        ArrayList arrayList = new ArrayList(urls.length);
        for (String str : urls) {
            ImageRefJson imageRefJson = new ImageRefJson();
            imageRefJson.mUrl = str;
            arrayList.add(imageRefJson);
        }
        this.mImageUrls = arrayList;
    }

    public static SyncableRadioStation parseForTombstone(RadioStation radioStation) {
        SyncableRadioStation syncableRadioStation = new SyncableRadioStation();
        syncableRadioStation.mRadioStation = radioStation;
        syncableRadioStation.mRemoteId = radioStation.getSourceId();
        try {
            syncableRadioStation.mLastModifiedTimestamp = Long.parseLong(radioStation.getSourceVersion());
        } catch (NumberFormatException e) {
            syncableRadioStation.mLastModifiedTimestamp = 0L;
        }
        syncableRadioStation.mIsDeleted = true;
        syncableRadioStation.mLocalId = radioStation.getId();
        return syncableRadioStation;
    }

    public static SyncableRadioStation parse(RadioStation radioStation) {
        SyncableRadioStation syncableRadioStation = new SyncableRadioStation();
        syncableRadioStation.mRadioStation = radioStation;
        syncableRadioStation.mRemoteId = radioStation.getSourceId();
        syncableRadioStation.mClientId = radioStation.getClientId();
        try {
            syncableRadioStation.mLastModifiedTimestamp = Long.parseLong(radioStation.getSourceVersion());
        } catch (NumberFormatException e) {
            syncableRadioStation.mLastModifiedTimestamp = 0L;
        }
        syncableRadioStation.mRecentTimestampMicrosec = radioStation.getRecentTimestampMicrosec();
        syncableRadioStation.mName = radioStation.getName();
        syncableRadioStation.mDescription = radioStation.getDescription();
        syncableRadioStation.mSeed = RadioSeed.createRadioSeed(radioStation.getSeedSourceId(), radioStation.getSeedSourceType());
        String[] decodeStringArray = MusicUtils.decodeStringArray(radioStation.getArtworkLocation());
        if (decodeStringArray == null) {
            syncableRadioStation.mImageUrl = null;
            syncableRadioStation.mImageUrls = null;
        } else {
            syncableRadioStation.setImageUrls(decodeStringArray);
        }
        syncableRadioStation.mImageType = convertClientArtworkToServerArtworkType(radioStation.getArtworkType());
        syncableRadioStation.mLocalId = radioStation.getId();
        syncableRadioStation.mIsInLibrary = radioStation.getIsInLibrary();
        syncableRadioStation.mByline = radioStation.getBylineText();
        if (radioStation.getContentCategory().isPresent()) {
            AdTargetingJson adTargetingJson = new AdTargetingJson();
            adTargetingJson.mKeywords = new ArrayList(1);
            adTargetingJson.mKeywords.add(radioStation.getContentCategory().get());
            syncableRadioStation.mAdTargeting = adTargetingJson;
        }
        return syncableRadioStation;
    }

    public RadioStation formatAsRadioStation(RadioStation radioStation) {
        List<ImageRefJson> list;
        if (radioStation == null) {
            radioStation = new RadioStation();
        }
        radioStation.setSourceId(this.mRemoteId);
        radioStation.setClientId(this.mClientId);
        radioStation.setSourceVersion(Long.toString(this.mLastModifiedTimestamp));
        radioStation.setRecentTimestampMicrosec(this.mRecentTimestampMicrosec);
        radioStation.setName(this.mName);
        radioStation.setDescription(this.mDescription);
        Pair<String, Integer> sourceIdAndType = this.mSeed.getSourceIdAndType();
        radioStation.setSeedSourceId(sourceIdAndType.first);
        radioStation.setSeedSourceType(sourceIdAndType.second.intValue());
        List<ImageRefJson> list2 = this.mImageUrls;
        if (list2 != null && !list2.isEmpty()) {
            if (sourceIdAndType.second.intValue() == 4) {
                list = Collections.singletonList(getArtistRadioImageRefJson(this.mImageUrls));
            } else {
                list = this.mImageUrls;
            }
            int size = list.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = list.get(i).mUrl;
            }
            radioStation.setArtworkLocation(MusicUtils.encodeStringArray(strArr));
        } else {
            radioStation.setArtworkLocation(this.mImageUrl);
        }
        radioStation.setArtworkType(convertServerArtworkToClientArtworkType(this.mImageType));
        radioStation.setIsInLibrary(this.mIsInLibrary);
        ImageRefJson findImage = ImageRefJson.findImage(this.mArtComposites, 1);
        radioStation.setArtCompositeSquare(findImage == null ? null : findImage.mUrl);
        ImageRefJson findImage2 = ImageRefJson.findImage(this.mArtComposites, 2);
        if (findImage2 == null) {
            findImage2 = ImageRefJson.findImage(this.mArtComposites, 4);
        }
        radioStation.setArtCompositeWide(findImage2 != null ? findImage2.mUrl : null);
        radioStation.setBylineText(this.mByline);
        AdTargetingJson adTargetingJson = this.mAdTargeting;
        if (adTargetingJson != null && adTargetingJson.mKeywords != null) {
            radioStation.setContentCategory(this.mAdTargeting.mKeywords.get(0));
        }
        return radioStation;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isInsert() {
        return !this.mIsDeleted && this.mRemoteId == null;
    }

    @Override // com.google.android.music.sync.google.model.MusicQueueableSyncEntity
    public boolean isUpdate() {
        return (this.mIsDeleted || this.mRemoteId == null) ? false : true;
    }

    private static int convertClientArtworkToServerArtworkType(int clientArtworkType) {
        if (clientArtworkType != 0) {
            if (clientArtworkType != 1) {
                if (clientArtworkType == 2) {
                    return 2;
                }
                StringBuilder sb = new StringBuilder(39);
                sb.append("Not a syncable artworkType: ");
                sb.append(clientArtworkType);
                throw new IllegalArgumentException(sb.toString());
            }
            return 1;
        }
        return 0;
    }

    public static int convertServerArtworkToClientArtworkType(int serverArtworkType) {
        if (serverArtworkType != 0) {
            if (serverArtworkType != 1) {
                if (serverArtworkType == 2) {
                    return 2;
                }
                StringBuilder sb = new StringBuilder(40);
                sb.append("Invalid server artwork type: ");
                sb.append(serverArtworkType);
                throw new IllegalArgumentException(sb.toString());
            }
            return 1;
        }
        return 0;
    }
}
