package com.google.android.music.provider.framework.parameters;

import com.google.android.music.provider.framework.types.BooleanTypeAdapter;
import com.google.android.music.provider.framework.types.IntegerTypeAdapter;
import com.google.android.music.provider.framework.types.ProtoLiteEnumTypeAdapter;
import com.google.android.music.provider.framework.types.ProtoLiteTypeAdapter;
import com.google.android.music.provider.framework.types.StringTypeAdapter;
import com.google.protobuf.MessageLite;

/* loaded from: classes2.dex */
public class Parameters {
    public static Parameter<Boolean> newRequiredBoolean(String name) {
        return Parameter.create(name, true, new BooleanTypeAdapter());
    }

    public static Parameter<Integer> newRequiredInteger(String name) {
        return Parameter.create(name, true, new IntegerTypeAdapter());
    }

    public static Parameter<String> newRequiredString(String name) {
        return Parameter.create(name, true, new StringTypeAdapter());
    }

    public static <T> Parameter<T> newRequiredProtoLiteEnum(String name, ProtoLiteEnumTypeAdapter.EnumConverter<T> enumConverter) {
        return Parameter.create(name, true, new ProtoLiteEnumTypeAdapter(enumConverter));
    }

    public static <T extends MessageLite> Parameter<T> newRequiredProtoLite(String name, T defaultInstance) {
        return Parameter.create(name, true, new ProtoLiteTypeAdapter(defaultInstance));
    }
}
