package com.google.android.music.provider.contracts.adapters;

import com.google.android.music.provider.framework.types.ProtoLiteEnumTypeAdapter;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;

/* loaded from: classes2.dex */
public class ClientTypeProtoLiteEnumConverter implements ProtoLiteEnumTypeAdapter.EnumConverter<ClientContextV1Proto.ClientType> {
    @Override // com.google.android.music.provider.framework.types.ProtoLiteEnumTypeAdapter.EnumConverter
    public int toInteger(ClientContextV1Proto.ClientType value) {
        return value.getNumber();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.provider.framework.types.ProtoLiteEnumTypeAdapter.EnumConverter
    public ClientContextV1Proto.ClientType fromInteger(int integerValue) {
        return ClientContextV1Proto.ClientType.forNumber(integerValue);
    }
}
