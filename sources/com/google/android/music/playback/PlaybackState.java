package com.google.android.music.playback;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.SongList;

/* loaded from: classes2.dex */
public class PlaybackState implements Parcelable {
    public static final Parcelable.Creator<PlaybackState> CREATOR = new Parcelable.Creator<PlaybackState>() { // from class: com.google.android.music.playback.PlaybackState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlaybackState createFromParcel(Parcel p) {
            return new PlaybackState(p);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlaybackState[] newArray(int size) {
            return new PlaybackState[size];
        }
    };
    private final long mElapsedTrackTimeMillis;
    private final int mErrorType;
    private final boolean mHasSoundAds;
    private final boolean mHasValidPlaylist;
    private final boolean mIsCurrentSongLoaded;
    private final boolean mIsInErrorState;
    private final boolean mIsInfiniteMixMode;
    private final boolean mIsLocalDevicePlayback;
    private final boolean mIsPlaying;
    private final boolean mIsPlaylistLoading;
    private final boolean mIsPreparing;
    private final boolean mIsQueueEnabled;
    private final boolean mIsSkipLimitReached;
    private final boolean mIsStreaming;
    private final SongList mMediaList;
    private final int mQueuePosition;
    private final int mQueueSize;
    private final int mRepeatMode;
    private final int mShuffleMode;
    private final String[] mSoundAdsSet;
    private final ContainerStartContext mStartContext;

    PlaybackState(Parcel p) {
        this.mQueuePosition = p.readInt();
        this.mQueueSize = p.readInt();
        this.mIsPlaying = p.readInt() == 1;
        this.mIsCurrentSongLoaded = p.readInt() == 1;
        this.mMediaList = (SongList) p.readParcelable(MediaList.class.getClassLoader());
        this.mElapsedTrackTimeMillis = p.readLong();
        this.mShuffleMode = p.readInt();
        this.mRepeatMode = p.readInt();
        this.mIsPreparing = p.readInt() == 1;
        this.mIsStreaming = p.readInt() == 1;
        this.mIsInErrorState = p.readInt() == 1;
        this.mErrorType = p.readInt();
        this.mHasValidPlaylist = p.readInt() == 1;
        this.mIsPlaylistLoading = p.readInt() == 1;
        this.mIsLocalDevicePlayback = p.readInt() == 1;
        this.mIsInfiniteMixMode = p.readInt() == 1;
        this.mIsSkipLimitReached = p.readInt() == 1;
        boolean z = p.readInt() == 1;
        this.mHasSoundAds = z;
        if (this.mIsInfiniteMixMode && z) {
            Object[] readArray = p.readArray(String.class.getClassLoader());
            this.mSoundAdsSet = new String[readArray.length];
            int length = readArray.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                this.mSoundAdsSet[i2] = (String) readArray[i];
                i++;
                i2++;
            }
        } else {
            this.mSoundAdsSet = null;
        }
        this.mIsQueueEnabled = p.readInt() == 1;
        this.mStartContext = (ContainerStartContext) p.readParcelable(ContainerStartContext.class.getClassLoader());
    }

    public String toString() {
        StringBuilder sb;
        boolean z;
        String str;
        if (this.mIsInfiniteMixMode && this.mSoundAdsSet != null) {
            sb = new StringBuilder();
            String[] strArr = this.mSoundAdsSet;
            int length = strArr.length;
            int i = 0;
            for (String str2 : strArr) {
                sb.append(str2);
                if (i < length - 1) {
                    sb.append(",");
                }
                i++;
            }
        } else {
            sb = null;
        }
        int i2 = this.mQueuePosition;
        int i3 = this.mQueueSize;
        boolean z2 = this.mIsPlaying;
        boolean z3 = this.mIsCurrentSongLoaded;
        String valueOf = String.valueOf(this.mMediaList);
        long j = this.mElapsedTrackTimeMillis;
        int i4 = this.mShuffleMode;
        int i5 = this.mRepeatMode;
        boolean z4 = this.mIsPreparing;
        boolean z5 = this.mIsStreaming;
        boolean z6 = this.mIsInErrorState;
        int i6 = this.mErrorType;
        boolean z7 = this.mHasValidPlaylist;
        boolean z8 = this.mIsPlaylistLoading;
        boolean z9 = this.mIsLocalDevicePlayback;
        boolean z10 = this.mIsInfiniteMixMode;
        boolean z11 = this.mIsSkipLimitReached;
        boolean z12 = this.mIsQueueEnabled;
        if (sb != null) {
            z = z12;
            String valueOf2 = String.valueOf(sb.toString());
            str = valueOf2.length() != 0 ? ", mSoundAdsSet=".concat(valueOf2) : new String(", mSoundAdsSet=");
        } else {
            z = z12;
            str = "";
        }
        String valueOf3 = String.valueOf(this.mStartContext);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 482 + String.valueOf(str).length() + String.valueOf(valueOf3).length());
        sb2.append("PlaybackState [mQueuePosition=");
        sb2.append(i2);
        sb2.append(", mQueueSize=");
        sb2.append(i3);
        sb2.append(", mIsPlaying=");
        sb2.append(z2);
        sb2.append(", mIsCurrentSongLoaded=");
        sb2.append(z3);
        sb2.append(", mMediaList=");
        sb2.append(valueOf);
        sb2.append(", mElapsedTrackTimeMillis=");
        sb2.append(j);
        sb2.append(", mShuffleMode=");
        sb2.append(i4);
        sb2.append(", mRepeatMode=");
        sb2.append(i5);
        sb2.append(", mIsPreparing=");
        sb2.append(z4);
        sb2.append(", mIsStreaming=");
        sb2.append(z5);
        sb2.append(", mIsInErrorState=");
        sb2.append(z6);
        sb2.append(", mErrorType=");
        sb2.append(i6);
        sb2.append(", mHasValidPlaylist=");
        sb2.append(z7);
        sb2.append(", mIsPlaylistLoading=");
        sb2.append(z8);
        sb2.append(", mIsLocalDevicePlayback=");
        sb2.append(z9);
        sb2.append(", mIsInfiniteMixMode=");
        sb2.append(z10);
        sb2.append(", mIsSkipLimitReached=");
        sb2.append(z11);
        sb2.append(", mIsQueueEnabled=");
        sb2.append(z);
        sb2.append(str);
        sb2.append(", mStartContext=");
        sb2.append(valueOf3);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mQueuePosition);
        dest.writeInt(this.mQueueSize);
        dest.writeInt(this.mIsPlaying ? 1 : 0);
        dest.writeInt(this.mIsCurrentSongLoaded ? 1 : 0);
        dest.writeParcelable(this.mMediaList, flags);
        dest.writeLong(this.mElapsedTrackTimeMillis);
        dest.writeInt(this.mShuffleMode);
        dest.writeInt(this.mRepeatMode);
        dest.writeInt(this.mIsPreparing ? 1 : 0);
        dest.writeInt(this.mIsStreaming ? 1 : 0);
        dest.writeInt(this.mIsInErrorState ? 1 : 0);
        dest.writeInt(this.mErrorType);
        dest.writeInt(this.mHasValidPlaylist ? 1 : 0);
        dest.writeInt(this.mIsPlaylistLoading ? 1 : 0);
        dest.writeInt(this.mIsLocalDevicePlayback ? 1 : 0);
        dest.writeInt(this.mIsInfiniteMixMode ? 1 : 0);
        dest.writeInt(this.mIsSkipLimitReached ? 1 : 0);
        dest.writeInt(this.mHasSoundAds ? 1 : 0);
        if (this.mIsInfiniteMixMode && this.mHasSoundAds) {
            dest.writeArray(this.mSoundAdsSet);
        }
        dest.writeInt(this.mIsQueueEnabled ? 1 : 0);
        dest.writeParcelable(this.mStartContext, 0);
    }
}
