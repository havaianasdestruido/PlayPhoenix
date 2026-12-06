package com.google.android.music.ui;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public abstract class TransitionInfo implements Parcelable {
    private String mSharedElementName;
    private int mTransitionType;

    public TransitionInfo(int type) {
        this.mTransitionType = -1;
        setTransitionType(type);
    }

    public int getTransitionType() {
        return this.mTransitionType;
    }

    public void setTransitionType(int type) {
        this.mTransitionType = type;
    }

    public String getSharedElementName() {
        return this.mSharedElementName;
    }

    public void setSharedElementName(String sharedElementName) {
        this.mSharedElementName = sharedElementName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mTransitionType);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TransitionInfo(Parcel in) {
        this.mTransitionType = -1;
        this.mTransitionType = in.readInt();
    }
}
