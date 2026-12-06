package com.google.android.music.ui.cardlib;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.store.ExplicitType;

/* loaded from: classes2.dex */
public class ContainerMetadata implements Parcelable {
    public static final Parcelable.Creator<ContainerMetadata> CREATOR = new Parcelable.Creator<ContainerMetadata>() { // from class: com.google.android.music.ui.cardlib.ContainerMetadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContainerMetadata createFromParcel(Parcel in) {
            return new ContainerMetadata(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContainerMetadata[] newArray(int size) {
            return new ContainerMetadata[size];
        }
    };
    public ContainerMetadataType containerMetadataType;
    public String description;
    public String descriptionAttrLicenseTitle;
    public String descriptionAttrLicenseUrl;
    public String descriptionAttrSourceTitle;
    public String descriptionAttrSourceUrl;
    public ExplicitType explicitType;
    public boolean hasMoreContent;
    public boolean isSubscribed;
    public String primaryTitle;
    public String profileImageUrl;
    public String secondaryTitle;
    public int totalNumItems;

    /* loaded from: classes2.dex */
    public enum ContainerMetadataType {
        TRACK_CONTAINER,
        RADIO
    }

    public ContainerMetadata() {
        this.totalNumItems = -1;
        this.explicitType = ExplicitType.UNKNOWN;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        out.writeString(this.primaryTitle);
        out.writeString(this.secondaryTitle);
        out.writeString(this.profileImageUrl);
        out.writeString(this.description);
        out.writeString(this.descriptionAttrSourceTitle);
        out.writeString(this.descriptionAttrSourceUrl);
        out.writeString(this.descriptionAttrLicenseTitle);
        out.writeString(this.descriptionAttrLicenseUrl);
        out.writeInt(this.isSubscribed ? 1 : 0);
        out.writeInt(this.hasMoreContent ? 1 : 0);
        out.writeInt(this.totalNumItems);
        out.writeInt(this.explicitType.getContentType());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ContainerMetadata(Parcel in) {
        this.totalNumItems = -1;
        this.explicitType = ExplicitType.UNKNOWN;
        this.primaryTitle = in.readString();
        this.secondaryTitle = in.readString();
        this.profileImageUrl = in.readString();
        this.description = in.readString();
        this.descriptionAttrSourceTitle = in.readString();
        this.descriptionAttrSourceUrl = in.readString();
        this.descriptionAttrLicenseTitle = in.readString();
        this.descriptionAttrLicenseUrl = in.readString();
        this.isSubscribed = in.readInt() == 1;
        this.hasMoreContent = in.readInt() == 1;
        this.totalNumItems = in.readInt();
        this.explicitType = ExplicitType.fromContentType(in.readInt());
    }
}
