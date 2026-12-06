package com.google.android.music.awareness;

import com.google.android.gms.awareness.fence.AwarenessFence;

/* loaded from: classes.dex */
final class AutoValue_AwarenessModuleFenceSpecification extends AwarenessModuleFenceSpecification {
    private final AwarenessFence fence;
    private final String name;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_AwarenessModuleFenceSpecification(String name, AwarenessFence fence) {
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        if (fence == null) {
            throw new NullPointerException("Null fence");
        }
        this.fence = fence;
    }

    @Override // com.google.android.music.awareness.AwarenessModuleFenceSpecification
    public String name() {
        return this.name;
    }

    @Override // com.google.android.music.awareness.AwarenessModuleFenceSpecification
    public AwarenessFence fence() {
        return this.fence;
    }

    public String toString() {
        String str = this.name;
        String valueOf = String.valueOf(this.fence);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48 + String.valueOf(valueOf).length());
        sb.append("AwarenessModuleFenceSpecification{name=");
        sb.append(str);
        sb.append(", fence=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AwarenessModuleFenceSpecification) {
            AwarenessModuleFenceSpecification awarenessModuleFenceSpecification = (AwarenessModuleFenceSpecification) o;
            return this.name.equals(awarenessModuleFenceSpecification.name()) && this.fence.equals(awarenessModuleFenceSpecification.fence());
        }
        return false;
    }

    public int hashCode() {
        return ((this.name.hashCode() ^ 1000003) * 1000003) ^ this.fence.hashCode();
    }
}
