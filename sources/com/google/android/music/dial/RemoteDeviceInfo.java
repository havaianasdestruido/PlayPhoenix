package com.google.android.music.dial;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class RemoteDeviceInfo implements Parcelable {
    public static final Parcelable.Creator<RemoteDeviceInfo> CREATOR = new Parcelable.Creator<RemoteDeviceInfo>() { // from class: com.google.android.music.dial.RemoteDeviceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteDeviceInfo createFromParcel(Parcel source) {
            Builder householdId = new Builder().setDeviceId(source.readString()).setUniqueDeviceName(source.readString()).setDeviceType(source.readString()).setFriendlyName(source.readString()).setManufacturer(source.readString()).setManufacturerUrl((Uri) source.readParcelable(Uri.class.getClassLoader())).setModelDescription(source.readString()).setModelName(source.readString()).setModelNumber(source.readString()).setSerialNumber(source.readString()).setApplicationUrl((Uri) source.readParcelable(Uri.class.getClassLoader())).setGroupId(source.readString()).setGroupName(source.readString()).setIsGroupCoordinator(source.readInt() == 1).setHouseholdId(source.readString());
            ArrayList newArrayList = Lists.newArrayList();
            source.readList(newArrayList, RemoteService.class.getClassLoader());
            householdId.setRemoteServices(newArrayList);
            return householdId.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteDeviceInfo[] newArray(int size) {
            return new RemoteDeviceInfo[size];
        }
    };
    private final Uri mApplicationUrl;
    private final String mDeviceId;
    private final String mDeviceType;
    private final String mFriendlyName;
    private final String mGroupId;
    private final String mGroupName;
    private final String mHouseholdId;
    private final boolean mIsGroupCoordinator;
    private final String mManufacturer;
    private final Uri mManufacturerUrl;
    private final String mModelDescription;
    private final String mModelName;
    private final String mModelNumber;
    private final List<RemoteService> mRemoteServices;
    private final String mSerialNumber;
    private final String mUniqueDeviceName;

    /* loaded from: classes.dex */
    public static class Builder {
        private Uri mApplicationUrl;
        private String mDeviceId;
        private String mDeviceType;
        private String mFriendlyName;
        private String mGroupId;
        private String mGroupName;
        private String mHouseholdId;
        private boolean mIsGroupCoordinator;
        private String mManufacturer;
        private Uri mManufacturerUrl;
        private String mModelDescription;
        private String mModelName;
        private String mModelNumber;
        private List<RemoteService> mRemoteServices;
        private String mSerialNumber;
        private String mUniqueDeviceName;

        public RemoteDeviceInfo build() {
            return new RemoteDeviceInfo(this);
        }

        public Builder() {
            this.mRemoteServices = Lists.newArrayList();
        }

        public Builder(RemoteDeviceInfo rdi) {
            this.mRemoteServices = Lists.newArrayList();
            this.mDeviceId = rdi.getDeviceId();
            this.mUniqueDeviceName = rdi.getUniqueDeviceName();
            this.mDeviceType = rdi.getDeviceType();
            this.mFriendlyName = rdi.getFriendlyName();
            this.mManufacturer = rdi.getManufacturer();
            this.mManufacturerUrl = rdi.getManufacturerUrl();
            this.mModelDescription = rdi.getModelDescription();
            this.mModelName = rdi.getModelName();
            this.mModelNumber = rdi.getModelNumber();
            this.mSerialNumber = rdi.getSerialNumber();
            this.mApplicationUrl = rdi.getApplicationUrl();
            this.mRemoteServices = rdi.getRemoteServices();
            this.mGroupId = rdi.getGroupId();
            this.mGroupName = rdi.getGroupName();
            this.mIsGroupCoordinator = rdi.getIsGroupCoordinator();
            this.mHouseholdId = rdi.getHouseholdId();
        }

        public Builder setDeviceId(String deviceId) {
            this.mDeviceId = deviceId;
            return this;
        }

        public Builder setUniqueDeviceName(String uniqueDeviceName) {
            this.mUniqueDeviceName = uniqueDeviceName;
            return this;
        }

        public Builder setDeviceType(String deviceType) {
            this.mDeviceType = deviceType;
            return this;
        }

        public Builder setFriendlyName(String friendlyName) {
            this.mFriendlyName = friendlyName;
            return this;
        }

        public Builder setManufacturer(String manufacturer) {
            this.mManufacturer = manufacturer;
            return this;
        }

        public Builder setManufacturerUrl(Uri manufacturerUrl) {
            this.mManufacturerUrl = manufacturerUrl;
            return this;
        }

        public Builder setModelDescription(String modelDescription) {
            this.mModelDescription = modelDescription;
            return this;
        }

        public Builder setModelName(String modelName) {
            this.mModelName = modelName;
            return this;
        }

        public Builder setModelNumber(String modelNumber) {
            this.mModelNumber = modelNumber;
            return this;
        }

        public Builder setSerialNumber(String serialNumber) {
            this.mSerialNumber = serialNumber;
            return this;
        }

        public Builder setApplicationUrl(Uri applicationUrl) {
            this.mApplicationUrl = applicationUrl;
            return this;
        }

        public Builder setRemoteServices(List<RemoteService> remoteServices) {
            this.mRemoteServices = remoteServices;
            return this;
        }

        public Builder addRemoteService(RemoteService remoteService) {
            this.mRemoteServices.add(remoteService);
            return this;
        }

        public Builder setGroupId(String groupId) {
            this.mGroupId = groupId;
            return this;
        }

        public Builder setGroupName(String groupName) {
            this.mGroupName = groupName;
            return this;
        }

        public Builder setIsGroupCoordinator(boolean value) {
            this.mIsGroupCoordinator = value;
            return this;
        }

        public Builder setHouseholdId(String id) {
            this.mHouseholdId = id;
            return this;
        }

        public Uri getApplicationUrl() {
            return this.mApplicationUrl;
        }
    }

    private RemoteDeviceInfo(Builder builder) {
        this.mDeviceId = builder.mDeviceId;
        this.mUniqueDeviceName = builder.mUniqueDeviceName;
        this.mDeviceType = builder.mDeviceType;
        this.mFriendlyName = builder.mFriendlyName;
        this.mManufacturer = builder.mManufacturer;
        this.mManufacturerUrl = builder.mManufacturerUrl;
        this.mModelDescription = builder.mModelDescription;
        this.mModelName = builder.mModelName;
        this.mModelNumber = builder.mModelNumber;
        this.mSerialNumber = builder.mSerialNumber;
        this.mApplicationUrl = builder.mApplicationUrl;
        this.mRemoteServices = builder.mRemoteServices;
        this.mGroupId = builder.mGroupId;
        this.mGroupName = builder.mGroupName;
        this.mIsGroupCoordinator = builder.mIsGroupCoordinator;
        this.mHouseholdId = builder.mHouseholdId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mDeviceId);
        dest.writeString(this.mUniqueDeviceName);
        dest.writeString(this.mDeviceType);
        dest.writeString(this.mFriendlyName);
        dest.writeString(this.mManufacturer);
        dest.writeParcelable(this.mManufacturerUrl, flags);
        dest.writeString(this.mModelDescription);
        dest.writeString(this.mModelName);
        dest.writeString(this.mModelNumber);
        dest.writeString(this.mSerialNumber);
        dest.writeParcelable(this.mApplicationUrl, flags);
        dest.writeList(this.mRemoteServices);
        dest.writeString(this.mGroupId);
        dest.writeString(this.mGroupName);
        dest.writeInt(this.mIsGroupCoordinator ? 1 : 0);
        dest.writeString(this.mHouseholdId);
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getUniqueDeviceName() {
        return this.mUniqueDeviceName;
    }

    public String getDeviceType() {
        return this.mDeviceType;
    }

    public String getFriendlyName() {
        return this.mFriendlyName;
    }

    public String getManufacturer() {
        return this.mManufacturer;
    }

    public Uri getManufacturerUrl() {
        return this.mManufacturerUrl;
    }

    public String getModelDescription() {
        return this.mModelDescription;
    }

    public String getModelName() {
        return this.mModelName;
    }

    public String getModelNumber() {
        return this.mModelNumber;
    }

    public Uri getApplicationUrl() {
        return this.mApplicationUrl;
    }

    public String getSerialNumber() {
        return this.mSerialNumber;
    }

    public List<RemoteService> getRemoteServices() {
        return this.mRemoteServices;
    }

    public String getGroupId() {
        return this.mGroupId;
    }

    public String getGroupName() {
        return this.mGroupName;
    }

    public boolean getIsGroupCoordinator() {
        return this.mIsGroupCoordinator;
    }

    public String getHouseholdId() {
        return this.mHouseholdId;
    }

    public String getName() {
        return TextUtils.isEmpty(this.mGroupName) ? this.mFriendlyName : this.mGroupName;
    }

    public String toString() {
        return String.format("n:%s d:%s a:%s g:%s h:%s", emptyIfNullString(getName()), emptyIfNullString(getDeviceId()), emptyIfNullString(getAuthorityFromApplicationUrl()), emptyIfNullString(getGroupId()), emptyIfNullString(getHouseholdId()));
    }

    public String toShortString() {
        return String.format("n:%s a:%s", emptyIfNullString(getName()), emptyIfNullString(getAuthorityFromApplicationUrl()));
    }

    private String emptyIfNullString(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    private String getAuthorityFromApplicationUrl() {
        Uri uri = this.mApplicationUrl;
        if (uri != null) {
            return uri.getAuthority();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RemoteDeviceInfo)) {
            return false;
        }
        RemoteDeviceInfo remoteDeviceInfo = (RemoteDeviceInfo) obj;
        if (this.mIsGroupCoordinator != remoteDeviceInfo.mIsGroupCoordinator) {
            return false;
        }
        Uri uri = this.mApplicationUrl;
        if (uri == null ? remoteDeviceInfo.mApplicationUrl != null : !uri.equals(remoteDeviceInfo.mApplicationUrl)) {
            return false;
        }
        String str = this.mDeviceId;
        if (str == null ? remoteDeviceInfo.mDeviceId != null : !str.equals(remoteDeviceInfo.mDeviceId)) {
            return false;
        }
        String str2 = this.mGroupId;
        if (str2 == null ? remoteDeviceInfo.mGroupId != null : !str2.equals(remoteDeviceInfo.mGroupId)) {
            return false;
        }
        String str3 = this.mGroupName;
        if (str3 == null ? remoteDeviceInfo.mGroupName != null : !str3.equals(remoteDeviceInfo.mGroupName)) {
            return false;
        }
        String str4 = this.mHouseholdId;
        String str5 = remoteDeviceInfo.mHouseholdId;
        if (str4 == null ? str5 == null : str4.equals(str5)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.mDeviceId;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Uri uri = this.mApplicationUrl;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str2 = this.mGroupId;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mGroupName;
        int hashCode4 = (((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.mIsGroupCoordinator ? 1 : 0)) * 31;
        String str4 = this.mHouseholdId;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
