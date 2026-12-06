package com.google.android.music.config.serializers;

/* loaded from: classes.dex */
public class BooleanConfigSerializer implements ConfigSerializer<Boolean> {
    public String toString(Boolean value) throws ConfigSerializationException {
        if (value == null) {
            return null;
        }
        if (value.booleanValue()) {
            return "true";
        }
        return "false";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.config.serializers.ConfigSerializer
    public Boolean fromString(String value) throws ConfigSerializationException {
        if (value == null) {
            return null;
        }
        if ("true".equals(value)) {
            return true;
        }
        if ("false".equals(value)) {
            return false;
        }
        throw new ConfigSerializationException(String.format("Invalid value for boolean: '%s'", value));
    }
}
