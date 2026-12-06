package com.google.android.music.config.serializers;

/* loaded from: classes.dex */
public class IntegerConfigSerializer implements ConfigSerializer<Integer> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.config.serializers.ConfigSerializer
    public Integer fromString(String value) throws ConfigSerializationException {
        if (value == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(value));
        } catch (NumberFormatException e) {
            throw new ConfigSerializationException(String.format("Invalid value for integer: '%s'", value), e);
        }
    }
}
