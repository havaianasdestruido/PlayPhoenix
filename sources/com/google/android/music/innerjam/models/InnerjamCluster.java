package com.google.android.music.innerjam.models;

import android.os.Parcelable;
import com.google.android.music.innerjam.models.C$AutoValue_InnerjamCluster;
import com.google.android.music.models.ValidationException;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class InnerjamCluster implements Parcelable {
    public abstract int getClusterDisplayType();

    public abstract List<InnerjamDocument> getDocumentList();

    public abstract List<InnerjamItem> getItemList();

    public abstract Builder toBuilder();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract InnerjamCluster autoBuild();

        public abstract Builder setClusterDisplayType(int clusterDisplayType);

        public abstract Builder setDocumentList(List<InnerjamDocument> documentList);

        public abstract Builder setItemList(List<InnerjamItem> itemList);

        public InnerjamCluster build() {
            InnerjamCluster autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    void validate() throws ValidationException {
        if (getItemList().size() == 0) {
            throw new ValidationException("Item list cannot be empty");
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_InnerjamCluster.Builder();
    }
}
