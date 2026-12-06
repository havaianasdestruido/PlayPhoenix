package com.google.android.music.ui;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class AlbumTransitionInfo extends TransitionInfo implements Parcelable {
    public static final Parcelable.Creator<AlbumTransitionInfo> CREATOR = new Parcelable.Creator<AlbumTransitionInfo>() { // from class: com.google.android.music.ui.AlbumTransitionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumTransitionInfo createFromParcel(Parcel in) {
            return new AlbumTransitionInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumTransitionInfo[] newArray(int size) {
            return new AlbumTransitionInfo[size];
        }
    };
    Bitmap mAvatarBitmap;
    int mBackgroundColor;
    Rect mMetaBounds;
    int mMetaColor;
    Rect mOverflowBounds;
    Rect mPadding;
    Rect mReasonBounds;
    Rect mSubTitleBounds;
    Rect mTitleBounds;
    int mTransitionContentLayout;

    public AlbumTransitionInfo() {
        super(0);
        setSharedElementName("card");
    }

    public int getTransitionContentLayout() {
        return this.mTransitionContentLayout;
    }

    public void setTransitionContentLayout(int transitionContentLayout) {
        this.mTransitionContentLayout = transitionContentLayout;
    }

    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public void setBackgroundColor(int color) {
        this.mBackgroundColor = color;
    }

    public int getMetaColor() {
        return this.mMetaColor;
    }

    public void setMetaColor(int metaColor) {
        this.mMetaColor = metaColor;
    }

    public Rect getSharedElementPadding() {
        return this.mPadding;
    }

    public void setSharedElementPadding(Rect padding) {
        this.mPadding = padding;
    }

    public Rect getMetaBounds() {
        return this.mMetaBounds;
    }

    public void setMetaBounds(Rect metaBounds) {
        this.mMetaBounds = metaBounds;
    }

    public Rect getTitleBounds() {
        return this.mTitleBounds;
    }

    public void setTitleBounds(Rect titleBounds) {
        this.mTitleBounds = titleBounds;
    }

    public Rect getSubTitleBounds() {
        return this.mSubTitleBounds;
    }

    public void setSubTitleBounds(Rect subTitleBounds) {
        this.mSubTitleBounds = subTitleBounds;
    }

    public Rect getOverflowBounds() {
        return this.mOverflowBounds;
    }

    public void setOverflowBounds(Rect overflowBounds) {
        this.mOverflowBounds = overflowBounds;
    }

    public Rect getReasonBounds() {
        return this.mReasonBounds;
    }

    public void setReasonBounds(Rect reasonBounds) {
        this.mReasonBounds = reasonBounds;
    }

    public Bitmap getAvatarBitmap() {
        return this.mAvatarBitmap;
    }

    public void setAvatarBitmap(Bitmap avatarBitmap) {
        this.mAvatarBitmap = avatarBitmap;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.music.ui.TransitionInfo, android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.mTransitionContentLayout);
        out.writeInt(this.mBackgroundColor);
        out.writeInt(this.mMetaColor);
        out.writeParcelable(this.mPadding, 0);
        out.writeParcelable(this.mMetaBounds, 0);
        out.writeParcelable(this.mTitleBounds, 0);
        out.writeParcelable(this.mSubTitleBounds, 0);
        out.writeParcelable(this.mOverflowBounds, 0);
        out.writeParcelable(this.mReasonBounds, 0);
        out.writeParcelable(this.mAvatarBitmap, 0);
    }

    private AlbumTransitionInfo(Parcel in) {
        super(in);
        this.mTransitionContentLayout = in.readInt();
        this.mBackgroundColor = in.readInt();
        this.mMetaColor = in.readInt();
        this.mPadding = (Rect) in.readParcelable(Rect.class.getClassLoader());
        this.mMetaBounds = (Rect) in.readParcelable(Rect.class.getClassLoader());
        this.mTitleBounds = (Rect) in.readParcelable(Rect.class.getClassLoader());
        this.mSubTitleBounds = (Rect) in.readParcelable(Rect.class.getClassLoader());
        this.mOverflowBounds = (Rect) in.readParcelable(Rect.class.getClassLoader());
        this.mReasonBounds = (Rect) in.readParcelable(Rect.class.getClassLoader());
        this.mAvatarBitmap = (Bitmap) in.readParcelable(Bitmap.class.getClassLoader());
    }
}
