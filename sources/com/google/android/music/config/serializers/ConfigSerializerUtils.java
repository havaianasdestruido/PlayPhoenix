package com.google.android.music.config.serializers;

import com.google.android.music.log.Log;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public class ConfigSerializerUtils {
    public static <T> T parse(String serializedValue, ConfigSerializer<T> configSerializer, T defaultValue) {
        T fromString = null;
        Preconditions.checkNotNull(defaultValue);
        try {
            fromString = configSerializer.fromString(serializedValue);
        } catch (ConfigSerializationException e) {
            Log.e("ConfigSerializerUtils", "Unable to deserialize value", e);
        }
        if (fromString != null) {
            return fromString;
        }
        return defaultValue;
    }

    public static <T> T parseNullable(String serializedValue, ConfigSerializer<T> configSerializer) {
        try {
            return configSerializer.fromString(serializedValue);
        } catch (ConfigSerializationException e) {
            Log.e("ConfigSerializerUtils", "Unable to deserialize value", e);
            return null;
        }
    }
}
