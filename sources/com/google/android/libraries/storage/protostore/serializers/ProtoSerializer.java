package com.google.android.libraries.storage.protostore.serializers;

import com.google.android.libraries.storage.protostore.Serializer;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.MessageLite;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public abstract class ProtoSerializer<T extends MessageLite> implements Serializer<T> {
    public static <T extends MessageLite> ProtoSerializer<T> create(T t, ExtensionRegistryLite extensionRegistryLite) {
        return new AutoValue_ProtoSerializer(t, extensionRegistryLite);
    }

    @Override // com.google.android.libraries.storage.protostore.Serializer
    public abstract T defaultValue();

    @Override // com.google.android.libraries.storage.protostore.Serializer
    public /* bridge */ /* synthetic */ Object defaultValue() {
        throw null;
    }

    public abstract ExtensionRegistryLite extensionRegistryLite();

    @Override // com.google.android.libraries.storage.protostore.Serializer
    public T readFrom(InputStream inputStream) {
        return (T) defaultValue().getParserForType().parseFrom(inputStream, extensionRegistryLite());
    }

    public void writeTo(T t, OutputStream outputStream) {
        t.writeTo(outputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.storage.protostore.Serializer
    public /* bridge */ /* synthetic */ void writeTo(Object obj, OutputStream outputStream) {
        writeTo((ProtoSerializer<T>) ((MessageLite) obj), outputStream);
    }
}
