package com.google.android.music.store.ids;

import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.ids.PlayableItemCanonicalIdConverter;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
final class AutoValue_PlayableItemCanonicalIdConverter_PlayableItemContainerId extends PlayableItemCanonicalIdConverter.PlayableItemContainerId {
    private final ContainerDescriptor.Type containerType;
    private final String id;
    private final Optional<String> radioSeedType;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_PlayableItemCanonicalIdConverter_PlayableItemContainerId(String id, ContainerDescriptor.Type containerType, Optional<String> radioSeedType) {
        if (id == null) {
            throw new NullPointerException("Null id");
        }
        this.id = id;
        if (containerType == null) {
            throw new NullPointerException("Null containerType");
        }
        this.containerType = containerType;
        if (radioSeedType == null) {
            throw new NullPointerException("Null radioSeedType");
        }
        this.radioSeedType = radioSeedType;
    }

    @Override // com.google.android.music.store.ids.PlayableItemCanonicalIdConverter.PlayableItemContainerId
    public String getId() {
        return this.id;
    }

    @Override // com.google.android.music.store.ids.PlayableItemCanonicalIdConverter.PlayableItemContainerId
    public ContainerDescriptor.Type getContainerType() {
        return this.containerType;
    }

    @Override // com.google.android.music.store.ids.PlayableItemCanonicalIdConverter.PlayableItemContainerId
    public Optional<String> getRadioSeedType() {
        return this.radioSeedType;
    }

    public String toString() {
        String str = this.id;
        String valueOf = String.valueOf(this.containerType);
        String valueOf2 = String.valueOf(this.radioSeedType);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 60 + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length());
        sb.append("PlayableItemContainerId{id=");
        sb.append(str);
        sb.append(", containerType=");
        sb.append(valueOf);
        sb.append(", radioSeedType=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PlayableItemCanonicalIdConverter.PlayableItemContainerId) {
            PlayableItemCanonicalIdConverter.PlayableItemContainerId playableItemContainerId = (PlayableItemCanonicalIdConverter.PlayableItemContainerId) o;
            return this.id.equals(playableItemContainerId.getId()) && this.containerType.equals(playableItemContainerId.getContainerType()) && this.radioSeedType.equals(playableItemContainerId.getRadioSeedType());
        }
        return false;
    }

    public int hashCode() {
        return ((((this.id.hashCode() ^ 1000003) * 1000003) ^ this.containerType.hashCode()) * 1000003) ^ this.radioSeedType.hashCode();
    }
}
