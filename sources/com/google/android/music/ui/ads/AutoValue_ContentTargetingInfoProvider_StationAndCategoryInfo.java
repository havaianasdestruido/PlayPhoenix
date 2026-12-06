package com.google.android.music.ui.ads;

import com.google.android.music.ui.ads.ContentTargetingInfoProvider;

/* loaded from: classes2.dex */
final class AutoValue_ContentTargetingInfoProvider_StationAndCategoryInfo extends ContentTargetingInfoProvider.StationAndCategoryInfo {
    private final String contentCategory;
    private final String stationId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ContentTargetingInfoProvider_StationAndCategoryInfo(String stationId, String contentCategory) {
        this.stationId = stationId;
        this.contentCategory = contentCategory;
    }

    @Override // com.google.android.music.ui.ads.ContentTargetingInfoProvider.StationAndCategoryInfo
    public String getStationId() {
        return this.stationId;
    }

    @Override // com.google.android.music.ui.ads.ContentTargetingInfoProvider.StationAndCategoryInfo
    public String getContentCategory() {
        return this.contentCategory;
    }

    public String toString() {
        String str = this.stationId;
        String str2 = this.contentCategory;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 52 + String.valueOf(str2).length());
        sb.append("StationAndCategoryInfo{stationId=");
        sb.append(str);
        sb.append(", contentCategory=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ContentTargetingInfoProvider.StationAndCategoryInfo) {
            ContentTargetingInfoProvider.StationAndCategoryInfo stationAndCategoryInfo = (ContentTargetingInfoProvider.StationAndCategoryInfo) o;
            String str = this.stationId;
            if (str != null ? str.equals(stationAndCategoryInfo.getStationId()) : stationAndCategoryInfo.getStationId() == null) {
                String str2 = this.contentCategory;
                if (str2 == null) {
                    if (stationAndCategoryInfo.getContentCategory() == null) {
                        return true;
                    }
                } else if (str2.equals(stationAndCategoryInfo.getContentCategory())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        String str = this.stationId;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.contentCategory;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }
}
