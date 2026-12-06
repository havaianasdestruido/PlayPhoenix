package com.google.android.music.medialist;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.keepon.KeepOnException;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.projection.TrackListProjection;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.TagNormalizer;

/* loaded from: classes2.dex */
public abstract class SongList extends MediaList {
    public static final Parcelable.Creator<SongList> CREATOR = newParcelableCreator(SongList.class);
    protected static final int DEFAULT_POSITION_SEARCH_RADIUS = 250;
    private static final String TAG = "SongList";
    protected int mDupeAction;
    protected boolean mLockerOnly;
    protected int mSortOrder;

    public abstract String getCanonicalId(Context context, TagNormalizer tagNormalizer);

    public abstract ContainerDescriptor getContainerDescriptor(Context context);

    public abstract MixDescriptor getMixDescriptor(Context context);

    public abstract boolean isRadioStation();

    public abstract Document makeDocument(Context context);

    public SongList(int sortOrder, ContentIdentifier.Domain domain, boolean shouldFilter, boolean includeExternal) {
        super(domain, shouldFilter, includeExternal);
        this.mSortOrder = sortOrder;
    }

    public SongList(int sortOrder, boolean shouldFilter, boolean includeExternal) {
        super(ContentIdentifier.Domain.DEFAULT, shouldFilter, includeExternal);
        this.mSortOrder = sortOrder;
    }

    public SongList(Parcel in) {
        super(in);
        this.mSortOrder = in.readInt();
        this.mDupeAction = in.readInt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeInt(this.mSortOrder);
        dest.writeInt(this.mDupeAction);
    }

    public boolean hasUniqueAudioId() {
        return true;
    }

    public boolean hasStablePrimaryIds() {
        return true;
    }

    public void setSortOrder(int order) {
        this.mSortOrder = order;
    }

    public int getSortOrder() {
        return this.mSortOrder;
    }

    public void setDupeAction(int dupeAction) {
        this.mDupeAction = dupeAction;
    }

    public int getDupeAction() {
        return this.mDupeAction;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getSortParam() {
        switch (this.mSortOrder) {
            case 1:
                return "name";
            case 2:
                return "album";
            case 3:
                return "artist";
            case 4:
                return "date";
            case 5:
                return "ratingTimestamp";
            case 6:
                return "cacheDate";
            default:
                return null;
        }
    }

    public boolean shouldEnqueueItemsIndividually() {
        return false;
    }

    public boolean supportsAppendToPlaylist() {
        return false;
    }

    public int appendToPlaylist(Context context, long playlistId) {
        throw new UnsupportedOperationException("appending to playlist not supported by base SongList");
    }

    public boolean hasMultipleEntries() {
        return true;
    }

    public void refreshMetaData(Context context) {
        throw new UnsupportedOperationException(String.valueOf(getClass().getName()).concat(" has no metadata"));
    }

    public boolean hasMetaData() {
        return false;
    }

    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        throw new UnsupportedOperationException(String.valueOf(getClass().getName()).concat(" has no metadata"));
    }

    public void unregisterMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().unregisterContentObserver(observer);
    }

    public boolean supportsOfflineCaching(Context context) {
        return false;
    }

    public boolean isOfflineCachingAvailableForUser(Context context) {
        return supportsOfflineCaching(context);
    }

    public boolean supportsVideoCluster() {
        return false;
    }

    public boolean containsRemoteItems(Context context) {
        return false;
    }

    public boolean containsPlayableItems(Context context) {
        return true;
    }

    public KeepOnManager.Item getKeepOnManagerItem(Context context) throws KeepOnException {
        throw new UnsupportedOperationException(String.format("%s does not support getKeepOnManagerItem()", getClass().getSuperclass()));
    }

    public int getSuggestedPositionSearchRadius() {
        return DEFAULT_POSITION_SEARCH_RADIUS;
    }

    public String getAvatar() {
        return null;
    }

    public String getAvatar(Context context) {
        return null;
    }

    public boolean shouldShowTrackNumbers() {
        return false;
    }

    public String[] getProjection() {
        return new TrackListProjection().getAsArray();
    }

    public void setLockerOnly(boolean lockerOnly) {
        this.mLockerOnly = lockerOnly;
    }

    public boolean isLockerOnly() {
        return this.mLockerOnly;
    }
}
