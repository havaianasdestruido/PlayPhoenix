package com.google.android.music.playback;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.store.ContainerDescriptor;

/* loaded from: classes2.dex */
public class TrackInfo implements Parcelable {
    public static final Parcelable.Creator<TrackInfo> CREATOR = new Parcelable.Creator<TrackInfo>() { // from class: com.google.android.music.playback.TrackInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackInfo createFromParcel(Parcel p) {
            return new TrackInfo(p);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackInfo[] newArray(int size) {
            return new TrackInfo[size];
        }
    };
    private final long mAlbumId;
    private final String mAlbumName;
    private final String mArtistName;
    private final ContainerDescriptor mContainerDescriptor;
    private final long mDuration;
    private final String mExternalAlbumArtUrl;
    private final String mGenre;
    private final boolean mIsAudioAd;
    private final int mPreviewPlayType;
    private final int mRating;
    private final ContentIdentifier mSongId;
    private final boolean mSupportRating;
    private String mTrackMetajamId;
    private final String mTrackName;
    private final String mVideoId;
    private final String mVideoThumbnailUrl;

    private TrackInfo(Parcel p) {
        this.mSongId = (ContentIdentifier) p.readParcelable(ContentIdentifier.class.getClassLoader());
        this.mTrackName = p.readString();
        this.mArtistName = p.readString();
        this.mAlbumName = p.readString();
        this.mAlbumId = p.readLong();
        this.mDuration = p.readLong();
        this.mExternalAlbumArtUrl = p.readString();
        this.mSupportRating = p.readInt() == 1;
        this.mRating = p.readInt();
        this.mPreviewPlayType = p.readInt();
        this.mContainerDescriptor = (ContainerDescriptor) p.readParcelable(ContainerDescriptor.class.getClassLoader());
        this.mVideoId = p.readString();
        this.mTrackMetajamId = p.readString();
        this.mVideoThumbnailUrl = p.readString();
        this.mIsAudioAd = p.readInt() == 1;
        this.mGenre = p.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mSongId, flags);
        dest.writeString(this.mTrackName);
        dest.writeString(this.mArtistName);
        dest.writeString(this.mAlbumName);
        dest.writeLong(this.mAlbumId);
        dest.writeLong(this.mDuration);
        dest.writeString(this.mExternalAlbumArtUrl);
        dest.writeInt(this.mSupportRating ? 1 : 0);
        dest.writeInt(this.mRating);
        dest.writeInt(this.mPreviewPlayType);
        dest.writeParcelable(this.mContainerDescriptor, flags);
        dest.writeString(this.mVideoId);
        dest.writeString(this.mTrackMetajamId);
        dest.writeString(this.mVideoThumbnailUrl);
        dest.writeInt(this.mIsAudioAd ? 1 : 0);
        dest.writeString(this.mGenre);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[mSongId=" + this.mSongId + " mTrackName=\"" + this.mTrackName + "\" mArtistName=\"" + this.mArtistName + "\" mAlbumName=\"" + this.mAlbumName + "\" mAlbumId=" + this.mAlbumId + " mDuration=" + this.mDuration + " mExternalAlbumArtUrl" + this.mExternalAlbumArtUrl + " mSupportRating=" + this.mSupportRating + " mRating=" + this.mRating + " mPreviewPlayType=" + this.mPreviewPlayType + " mContainerDescriptor=" + this.mContainerDescriptor + " mVideoId=" + this.mVideoId + " mTrackMetajamId=" + this.mTrackMetajamId + " mVideoThumbnailUrl=" + this.mVideoThumbnailUrl + " mIsAudioAd=" + this.mIsAudioAd + " mGenre=" + this.mGenre + "]";
    }
}
