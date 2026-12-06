package com.google.android.libraries.storage.protostore.serializers;

import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.MessageLite;

/* loaded from: classes.dex */
final class AutoValue_ProtoSerializer<T extends MessageLite> extends ProtoSerializer<T> {
    private final T defaultValue;
    private final ExtensionRegistryLite extensionRegistryLite;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ProtoSerializer(T t, ExtensionRegistryLite extensionRegistryLite) {
        if (t == null) {
            throw new NullPointerException("Null defaultValue");
        }
        this.defaultValue = t;
        if (extensionRegistryLite == null) {
            throw new NullPointerException("Null extensionRegistryLite");
        }
        this.extensionRegistryLite = extensionRegistryLite;
    }

    @Override // com.google.android.libraries.storage.protostore.serializers.ProtoSerializer, com.google.android.libraries.storage.protostore.Serializer
    public T defaultValue() {
        return this.defaultValue;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProtoSerializer) {
            ProtoSerializer protoSerializer = (ProtoSerializer) obj;
            return this.defaultValue.equals(protoSerializer.defaultValue()) && this.extensionRegistryLite.equals(protoSerializer.extensionRegistryLite());
        }
        return false;
    }

    @Override // com.google.android.libraries.storage.protostore.serializers.ProtoSerializer
    public ExtensionRegistryLite extensionRegistryLite() {
        return this.extensionRegistryLite;
    }

    public int hashCode() {
        return ((this.defaultValue.hashCode() ^ 1000003) * 1000003) ^ this.extensionRegistryLite.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.defaultValue);
        String valueOf2 = String.valueOf(this.extensionRegistryLite);
        return new StringBuilder(String.valueOf(valueOf).length() + 54 + String.valueOf(valueOf2).length()).append("ProtoSerializer{defaultValue=").append(valueOf).append(", extensionRegistryLite=").append(valueOf2).append("}").toString();
    }
}
