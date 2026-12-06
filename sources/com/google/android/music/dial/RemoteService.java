package com.google.android.music.dial;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class RemoteService implements Parcelable {
    public static final Parcelable.Creator<RemoteService> CREATOR = new Parcelable.Creator<RemoteService>() { // from class: com.google.android.music.dial.RemoteService.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteService createFromParcel(Parcel source) {
            return new Builder().setServiceType(source.readString()).setServiceId(source.readString()).setControlUrl(source.readString()).setEventSubUrl(source.readString()).setScpdUrl(source.readString()).build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RemoteService[] newArray(int size) {
            return new RemoteService[size];
        }
    };
    private final String mControlUrl;
    private final String mEventSubUrl;
    private final String mScpdUrl;
    private final String mServiceId;
    private final String mServiceType;

    /* loaded from: classes.dex */
    public static class Builder {
        private String mControlUrl;
        private String mEventSubUrl;
        private String mScpdUrl;
        private String mServiceId;
        private String mServiceType;

        public RemoteService build() {
            return new RemoteService(this);
        }

        public Builder setServiceType(String serviceType) {
            this.mServiceType = serviceType;
            return this;
        }

        public Builder setServiceId(String serviceId) {
            this.mServiceId = serviceId;
            return this;
        }

        public Builder setControlUrl(String controlUrl) {
            this.mControlUrl = controlUrl;
            return this;
        }

        public Builder setEventSubUrl(String eventSubUrl) {
            this.mEventSubUrl = eventSubUrl;
            return this;
        }

        public Builder setScpdUrl(String scpdUrl) {
            this.mScpdUrl = scpdUrl;
            return this;
        }
    }

    private RemoteService(Builder builder) {
        this.mServiceType = builder.mServiceType;
        this.mServiceId = builder.mServiceId;
        this.mControlUrl = builder.mControlUrl;
        this.mEventSubUrl = builder.mEventSubUrl;
        this.mScpdUrl = builder.mScpdUrl;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mServiceType);
        dest.writeString(this.mServiceId);
        dest.writeString(this.mControlUrl);
        dest.writeString(this.mEventSubUrl);
        dest.writeString(this.mScpdUrl);
    }

    public int hashCode() {
        String str = this.mControlUrl;
        int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.mEventSubUrl;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mScpdUrl;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mServiceId;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mServiceType;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RemoteService remoteService = (RemoteService) obj;
        String str = this.mControlUrl;
        if (str == null) {
            if (remoteService.mControlUrl != null) {
                return false;
            }
        } else if (!str.equals(remoteService.mControlUrl)) {
            return false;
        }
        String str2 = this.mEventSubUrl;
        if (str2 == null) {
            if (remoteService.mEventSubUrl != null) {
                return false;
            }
        } else if (!str2.equals(remoteService.mEventSubUrl)) {
            return false;
        }
        String str3 = this.mScpdUrl;
        if (str3 == null) {
            if (remoteService.mScpdUrl != null) {
                return false;
            }
        } else if (!str3.equals(remoteService.mScpdUrl)) {
            return false;
        }
        String str4 = this.mServiceId;
        if (str4 == null) {
            if (remoteService.mServiceId != null) {
                return false;
            }
        } else if (!str4.equals(remoteService.mServiceId)) {
            return false;
        }
        String str5 = this.mServiceType;
        if (str5 == null) {
            if (remoteService.mServiceType != null) {
                return false;
            }
        } else if (!str5.equals(remoteService.mServiceType)) {
            return false;
        }
        return true;
    }
}
