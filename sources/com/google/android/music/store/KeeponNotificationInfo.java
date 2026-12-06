package com.google.android.music.store;

import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.common.base.Objects;

/* loaded from: classes2.dex */
public class KeeponNotificationInfo {
    private boolean mHasError;
    private boolean mIsSingleContainer;
    private KeepOnManager.Item mItem;
    private String mSingleContainerArtistName;
    private String mSingleContainerName;

    public KeeponNotificationInfo() {
        reset();
    }

    private void reset() {
        this.mHasError = true;
        this.mIsSingleContainer = false;
        this.mItem = null;
        this.mSingleContainerName = null;
        this.mSingleContainerArtistName = null;
    }

    public void setSingleContainerInfo(final KeepOnManager.Item item, final String name, final String artistName) {
        reset();
        this.mIsSingleContainer = true;
        this.mItem = item;
        this.mSingleContainerName = name;
        this.mSingleContainerArtistName = artistName;
        this.mHasError = false;
    }

    public void setMultipleContainerInfo() {
        reset();
        this.mIsSingleContainer = false;
        this.mHasError = false;
    }

    public void setError() {
        reset();
        this.mHasError = true;
    }

    public boolean hasError() {
        return this.mHasError;
    }

    public boolean isSingleContainer() {
        if (hasError()) {
            throw new IllegalStateException("Error populating this object, isSingle field is not valid.");
        }
        return this.mIsSingleContainer;
    }

    public String getName() {
        if (hasError()) {
            throw new IllegalStateException("Error populating this object, name field is not valid.");
        }
        if (!isSingleContainer()) {
            throw new IllegalStateException("Multiple containers are being downloaded, single container metadata is not valid.");
        }
        return this.mSingleContainerName;
    }

    public String getArtistName() {
        if (hasError()) {
            throw new IllegalStateException("Error populating this object, artist name field is not valid.");
        }
        if (!isSingleContainer()) {
            throw new IllegalStateException("Multiple containers are being downloaded, single container metadata is not valid.");
        }
        return this.mSingleContainerArtistName;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        boolean z = this.mHasError;
        StringBuilder sb2 = new StringBuilder(15);
        sb2.append(" hasError=");
        sb2.append(z);
        sb.append(sb2.toString());
        boolean z2 = this.mIsSingleContainer;
        StringBuilder sb3 = new StringBuilder(24);
        sb3.append(" isSingleContainer=");
        sb3.append(z2);
        sb.append(sb3.toString());
        String valueOf = String.valueOf(this.mItem);
        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf).length() + 6);
        sb4.append(" item=");
        sb4.append(valueOf);
        sb.append(sb4.toString());
        String valueOf2 = String.valueOf(this.mSingleContainerName);
        sb.append(valueOf2.length() != 0 ? " containerName=".concat(valueOf2) : new String(" containerName="));
        String valueOf3 = String.valueOf(this.mSingleContainerArtistName);
        sb.append(valueOf3.length() != 0 ? " containerArtistName=".concat(valueOf3) : new String(" containerArtistName="));
        sb.append(" ]");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        KeeponNotificationInfo keeponNotificationInfo = (KeeponNotificationInfo) o;
        return this.mHasError == keeponNotificationInfo.mHasError && this.mIsSingleContainer == keeponNotificationInfo.mIsSingleContainer && Objects.equal(this.mItem, keeponNotificationInfo.mItem) && Objects.equal(this.mSingleContainerName, keeponNotificationInfo.mSingleContainerName) && Objects.equal(this.mSingleContainerArtistName, keeponNotificationInfo.mSingleContainerArtistName);
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.mHasError), Boolean.valueOf(this.mIsSingleContainer), this.mItem, this.mSingleContainerName, this.mSingleContainerArtistName);
    }
}
