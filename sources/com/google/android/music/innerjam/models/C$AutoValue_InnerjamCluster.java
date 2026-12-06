package com.google.android.music.innerjam.models;

import com.google.android.music.innerjam.models.InnerjamCluster;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamCluster  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_InnerjamCluster extends InnerjamCluster {
    private final int clusterDisplayType;
    private final List<InnerjamDocument> documentList;
    private final List<InnerjamItem> itemList;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_InnerjamCluster(List<InnerjamItem> itemList, List<InnerjamDocument> documentList, int clusterDisplayType) {
        if (itemList == null) {
            throw new NullPointerException("Null itemList");
        }
        this.itemList = itemList;
        this.documentList = documentList;
        this.clusterDisplayType = clusterDisplayType;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamCluster
    public List<InnerjamItem> getItemList() {
        return this.itemList;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamCluster
    public List<InnerjamDocument> getDocumentList() {
        return this.documentList;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamCluster
    public int getClusterDisplayType() {
        return this.clusterDisplayType;
    }

    public String toString() {
        String valueOf = String.valueOf(this.itemList);
        String valueOf2 = String.valueOf(this.documentList);
        int i = this.clusterDisplayType;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 73 + String.valueOf(valueOf2).length());
        sb.append("InnerjamCluster{itemList=");
        sb.append(valueOf);
        sb.append(", documentList=");
        sb.append(valueOf2);
        sb.append(", clusterDisplayType=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        List<InnerjamDocument> list;
        if (o == this) {
            return true;
        }
        if (o instanceof InnerjamCluster) {
            InnerjamCluster innerjamCluster = (InnerjamCluster) o;
            return this.itemList.equals(innerjamCluster.getItemList()) && ((list = this.documentList) != null ? list.equals(innerjamCluster.getDocumentList()) : innerjamCluster.getDocumentList() == null) && this.clusterDisplayType == innerjamCluster.getClusterDisplayType();
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.itemList.hashCode() ^ 1000003) * 1000003;
        List<InnerjamDocument> list = this.documentList;
        return ((hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003) ^ this.clusterDisplayType;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamCluster
    public InnerjamCluster.Builder toBuilder() {
        return new Builder(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.innerjam.models.$AutoValue_InnerjamCluster$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends InnerjamCluster.Builder {
        private Integer clusterDisplayType;
        private List<InnerjamDocument> documentList;
        private List<InnerjamItem> itemList;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder() {
        }

        private Builder(InnerjamCluster source) {
            this.itemList = source.getItemList();
            this.documentList = source.getDocumentList();
            this.clusterDisplayType = Integer.valueOf(source.getClusterDisplayType());
        }

        @Override // com.google.android.music.innerjam.models.InnerjamCluster.Builder
        public InnerjamCluster.Builder setItemList(List<InnerjamItem> itemList) {
            if (itemList == null) {
                throw new NullPointerException("Null itemList");
            }
            this.itemList = itemList;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamCluster.Builder
        public InnerjamCluster.Builder setDocumentList(List<InnerjamDocument> documentList) {
            this.documentList = documentList;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamCluster.Builder
        public InnerjamCluster.Builder setClusterDisplayType(int clusterDisplayType) {
            this.clusterDisplayType = Integer.valueOf(clusterDisplayType);
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamCluster.Builder
        InnerjamCluster autoBuild() {
            String concat = this.itemList == null ? String.valueOf("").concat(" itemList") : "";
            if (this.clusterDisplayType == null) {
                concat = String.valueOf(concat).concat(" clusterDisplayType");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_InnerjamCluster(this.itemList, this.documentList, this.clusterDisplayType.intValue());
        }
    }
}
