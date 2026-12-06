package com.google.android.music.store;

import com.google.android.music.store.Store;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_Store_SeedSourceInfo extends Store.SeedSourceInfo {
    private final String seedSourceId;
    private final int seedSourceType;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_Store_SeedSourceInfo(String seedSourceId, int seedSourceType) {
        if (seedSourceId == null) {
            throw new NullPointerException("Null seedSourceId");
        }
        this.seedSourceId = seedSourceId;
        this.seedSourceType = seedSourceType;
    }

    @Override // com.google.android.music.store.Store.SeedSourceInfo
    public String getSeedSourceId() {
        return this.seedSourceId;
    }

    @Override // com.google.android.music.store.Store.SeedSourceInfo
    public int getSeedSourceType() {
        return this.seedSourceType;
    }

    public String toString() {
        String str = this.seedSourceId;
        int i = this.seedSourceType;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 57);
        sb.append("SeedSourceInfo{seedSourceId=");
        sb.append(str);
        sb.append(", seedSourceType=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Store.SeedSourceInfo) {
            Store.SeedSourceInfo seedSourceInfo = (Store.SeedSourceInfo) o;
            return this.seedSourceId.equals(seedSourceInfo.getSeedSourceId()) && this.seedSourceType == seedSourceInfo.getSeedSourceType();
        }
        return false;
    }

    public int hashCode() {
        return ((this.seedSourceId.hashCode() ^ 1000003) * 1000003) ^ this.seedSourceType;
    }
}
