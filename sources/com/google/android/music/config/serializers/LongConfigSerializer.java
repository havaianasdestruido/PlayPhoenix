package com.google.android.music.config.serializers;

/* loaded from: classes.dex */
public class LongConfigSerializer implements ConfigSerializer<Long> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.config.serializers.ConfigSerializer
    public Long fromString(String value) throws ConfigSerializationException {
        if (value == null) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(value));
        } catch (NumberFormatException e) {
            throw new ConfigSerializationException(String.format("Invalid value for long: '%s'", value), e);
        }
    }
}
