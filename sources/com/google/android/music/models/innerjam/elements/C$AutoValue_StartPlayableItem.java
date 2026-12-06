package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.StartPlayableItem;
import com.google.android.music.models.innerjam.identifiers.PlayableItemId;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_StartPlayableItem  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_StartPlayableItem extends StartPlayableItem {
    private final PlayableItemId itemId;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_StartPlayableItem(PlayableItemId itemId) {
        if (itemId == null) {
            throw new NullPointerException("Null itemId");
        }
        this.itemId = itemId;
    }

    @Override // com.google.android.music.models.innerjam.elements.StartPlayableItem
    public PlayableItemId getItemId() {
        return this.itemId;
    }

    public String toString() {
        String valueOf = String.valueOf(this.itemId);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
        sb.append("StartPlayableItem{itemId=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof StartPlayableItem) {
            return this.itemId.equals(((StartPlayableItem) o).getItemId());
        }
        return false;
    }

    public int hashCode() {
        return this.itemId.hashCode() ^ 1000003;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_StartPlayableItem$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends StartPlayableItem.Builder {
        private PlayableItemId itemId;

        @Override // com.google.android.music.models.innerjam.elements.StartPlayableItem.Builder
        public StartPlayableItem.Builder setItemId(PlayableItemId itemId) {
            if (itemId == null) {
                throw new NullPointerException("Null itemId");
            }
            this.itemId = itemId;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.StartPlayableItem.Builder
        public StartPlayableItem build() {
            String concat = this.itemId == null ? String.valueOf("").concat(" itemId") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_StartPlayableItem(this.itemId);
        }
    }
}
