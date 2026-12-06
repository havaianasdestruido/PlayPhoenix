package com.google.android.music.browse;

import com.google.android.music.browse.MediaClusterMappingInfo;

/* loaded from: classes.dex */
final class AutoValue_MediaClusterMappingInfo extends MediaClusterMappingInfo {
    private final int endIndex;
    private final int startIndex;
    private final String title;

    private AutoValue_MediaClusterMappingInfo(String title, int startIndex, int endIndex) {
        this.title = title;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    @Override // com.google.android.music.browse.MediaClusterMappingInfo
    public String getTitle() {
        return this.title;
    }

    @Override // com.google.android.music.browse.MediaClusterMappingInfo
    public int getStartIndex() {
        return this.startIndex;
    }

    @Override // com.google.android.music.browse.MediaClusterMappingInfo
    public int getEndIndex() {
        return this.endIndex;
    }

    public String toString() {
        String str = this.title;
        int i = this.startIndex;
        int i2 = this.endIndex;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 77);
        sb.append("MediaClusterMappingInfo{title=");
        sb.append(str);
        sb.append(", startIndex=");
        sb.append(i);
        sb.append(", endIndex=");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MediaClusterMappingInfo) {
            MediaClusterMappingInfo mediaClusterMappingInfo = (MediaClusterMappingInfo) o;
            return this.title.equals(mediaClusterMappingInfo.getTitle()) && this.startIndex == mediaClusterMappingInfo.getStartIndex() && this.endIndex == mediaClusterMappingInfo.getEndIndex();
        }
        return false;
    }

    public int hashCode() {
        return ((((this.title.hashCode() ^ 1000003) * 1000003) ^ this.startIndex) * 1000003) ^ this.endIndex;
    }

    /* loaded from: classes.dex */
    static final class Builder extends MediaClusterMappingInfo.Builder {
        private Integer endIndex;
        private Integer startIndex;
        private String title;

        @Override // com.google.android.music.browse.MediaClusterMappingInfo.Builder
        public MediaClusterMappingInfo.Builder setTitle(String title) {
            if (title == null) {
                throw new NullPointerException("Null title");
            }
            this.title = title;
            return this;
        }

        @Override // com.google.android.music.browse.MediaClusterMappingInfo.Builder
        public MediaClusterMappingInfo.Builder setStartIndex(int startIndex) {
            this.startIndex = Integer.valueOf(startIndex);
            return this;
        }

        @Override // com.google.android.music.browse.MediaClusterMappingInfo.Builder
        public MediaClusterMappingInfo.Builder setEndIndex(int endIndex) {
            this.endIndex = Integer.valueOf(endIndex);
            return this;
        }

        @Override // com.google.android.music.browse.MediaClusterMappingInfo.Builder
        MediaClusterMappingInfo autoBuild() {
            String concat = this.title == null ? String.valueOf("").concat(" title") : "";
            if (this.startIndex == null) {
                concat = String.valueOf(concat).concat(" startIndex");
            }
            if (this.endIndex == null) {
                concat = String.valueOf(concat).concat(" endIndex");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_MediaClusterMappingInfo(this.title, this.startIndex.intValue(), this.endIndex.intValue());
        }
    }
}
