package com.google.android.music.activitymanagement;

import com.google.android.music.activitymanagement.KeepOnManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.activitymanagement.$AutoValue_KeepOnManager_ItemState  reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C$AutoValue_KeepOnManager_ItemState extends KeepOnManager.ItemState {
    private final float downloadFraction;
    private final boolean isAutoPinned;
    private final boolean isPinned;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_KeepOnManager_ItemState(boolean isPinned, boolean isAutoPinned, float downloadFraction) {
        this.isPinned = isPinned;
        this.isAutoPinned = isAutoPinned;
        this.downloadFraction = downloadFraction;
    }

    @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState
    public boolean getIsPinned() {
        return this.isPinned;
    }

    @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState
    public boolean getIsAutoPinned() {
        return this.isAutoPinned;
    }

    @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState
    public float getDownloadFraction() {
        return this.downloadFraction;
    }

    public String toString() {
        boolean z = this.isPinned;
        boolean z2 = this.isAutoPinned;
        float f = this.downloadFraction;
        StringBuilder sb = new StringBuilder(79);
        sb.append("ItemState{isPinned=");
        sb.append(z);
        sb.append(", isAutoPinned=");
        sb.append(z2);
        sb.append(", downloadFraction=");
        sb.append(f);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof KeepOnManager.ItemState) {
            KeepOnManager.ItemState itemState = (KeepOnManager.ItemState) o;
            return this.isPinned == itemState.getIsPinned() && this.isAutoPinned == itemState.getIsAutoPinned() && Float.floatToIntBits(this.downloadFraction) == Float.floatToIntBits(itemState.getDownloadFraction());
        }
        return false;
    }

    public int hashCode() {
        return (((((this.isPinned ? 1231 : 1237) ^ 1000003) * 1000003) ^ (this.isAutoPinned ? 1231 : 1237)) * 1000003) ^ Float.floatToIntBits(this.downloadFraction);
    }

    @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState
    public KeepOnManager.ItemState.Builder toBuilder() {
        return new Builder(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.activitymanagement.$AutoValue_KeepOnManager_ItemState$Builder */
    /* loaded from: classes.dex */
    public static class Builder extends KeepOnManager.ItemState.Builder {
        private Float downloadFraction;
        private Boolean isAutoPinned;
        private Boolean isPinned;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder() {
        }

        private Builder(KeepOnManager.ItemState source) {
            this.isPinned = Boolean.valueOf(source.getIsPinned());
            this.isAutoPinned = Boolean.valueOf(source.getIsAutoPinned());
            this.downloadFraction = Float.valueOf(source.getDownloadFraction());
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState.Builder
        public KeepOnManager.ItemState.Builder setIsPinned(boolean isPinned) {
            this.isPinned = Boolean.valueOf(isPinned);
            return this;
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState.Builder
        public KeepOnManager.ItemState.Builder setIsAutoPinned(boolean isAutoPinned) {
            this.isAutoPinned = Boolean.valueOf(isAutoPinned);
            return this;
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState.Builder
        public KeepOnManager.ItemState.Builder setDownloadFraction(float downloadFraction) {
            this.downloadFraction = Float.valueOf(downloadFraction);
            return this;
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemState.Builder
        public KeepOnManager.ItemState build() {
            String concat = this.isPinned == null ? String.valueOf("").concat(" isPinned") : "";
            if (this.isAutoPinned == null) {
                concat = String.valueOf(concat).concat(" isAutoPinned");
            }
            if (this.downloadFraction == null) {
                concat = String.valueOf(concat).concat(" downloadFraction");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_KeepOnManager_ItemState(this.isPinned.booleanValue(), this.isAutoPinned.booleanValue(), this.downloadFraction.floatValue());
        }
    }
}
