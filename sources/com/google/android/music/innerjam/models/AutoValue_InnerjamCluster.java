package com.google.android.music.innerjam.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InnerjamCluster extends C$AutoValue_InnerjamCluster {
    public static final Parcelable.Creator<AutoValue_InnerjamCluster> CREATOR = new Parcelable.Creator<AutoValue_InnerjamCluster>() { // from class: com.google.android.music.innerjam.models.AutoValue_InnerjamCluster.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamCluster createFromParcel(Parcel in) {
            return new AutoValue_InnerjamCluster(in.readArrayList(InnerjamCluster.class.getClassLoader()), in.readArrayList(InnerjamCluster.class.getClassLoader()), in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamCluster[] newArray(int size) {
            return new AutoValue_InnerjamCluster[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InnerjamCluster(List<InnerjamItem> itemList, List<InnerjamDocument> documentList, int clusterDisplayType) {
        super(itemList, documentList, clusterDisplayType);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeList(getItemList());
        dest.writeList(getDocumentList());
        dest.writeInt(getClusterDisplayType());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
