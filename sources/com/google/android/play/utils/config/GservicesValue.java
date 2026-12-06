package com.google.android.play.utils.config;

/* loaded from: classes.dex */
public abstract class GservicesValue<T> {
    private static volatile GservicesReader sGservicesReader = null;
    private final String mKey;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface GservicesReader {
        Boolean getBoolean(String str, Boolean bool);

        Float getFloat(String str, Float f);

        Integer getInt(String str, Integer num);

        Long getLong(String str, Long l);

        String getPartnerString(String str, String str2);

        String getString(String str, String str2);
    }

    private GservicesValue(String str) {
        this.mKey = str;
    }

    public static GservicesValue<String> partnerSetting(final String str, final String str2) {
        return new GservicesValue<String>(str) { // from class: com.google.android.play.utils.config.GservicesValue.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.play.utils.config.GservicesValue
            public String retrieve() {
                return GservicesValue.sGservicesReader.getPartnerString(str, str2);
            }
        };
    }

    public static GservicesValue<Boolean> value(final String str, final Boolean bool) {
        return new GservicesValue<Boolean>(str) { // from class: com.google.android.play.utils.config.GservicesValue.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Boolean retrieve() {
                return GservicesValue.sGservicesReader.getBoolean(str, bool);
            }
        };
    }

    public static GservicesValue<Float> value(final String str, final Float f) {
        return new GservicesValue<Float>(str) { // from class: com.google.android.play.utils.config.GservicesValue.4
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Float retrieve() {
                return GservicesValue.sGservicesReader.getFloat(str, f);
            }
        };
    }

    public static GservicesValue<Integer> value(final String str, final Integer num) {
        return new GservicesValue<Integer>(str) { // from class: com.google.android.play.utils.config.GservicesValue.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Integer retrieve() {
                return GservicesValue.sGservicesReader.getInt(str, num);
            }
        };
    }

    public static GservicesValue<Long> value(final String str, final Long l) {
        return new GservicesValue<Long>(str) { // from class: com.google.android.play.utils.config.GservicesValue.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Long retrieve() {
                return GservicesValue.sGservicesReader.getLong(str, l);
            }
        };
    }

    public static GservicesValue<String> value(final String str, final String str2) {
        return new GservicesValue<String>(str) { // from class: com.google.android.play.utils.config.GservicesValue.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.play.utils.config.GservicesValue
            public String retrieve() {
                return GservicesValue.sGservicesReader.getString(str, str2);
            }
        };
    }

    public final T get() {
        return retrieve();
    }

    public final String getKey() {
        return this.mKey;
    }

    protected abstract T retrieve();

    public String toString() {
        String key = getKey();
        String valueOf = String.valueOf(get());
        return new StringBuilder(String.valueOf(key).length() + 1 + String.valueOf(valueOf).length()).append(key).append(":").append(valueOf).toString();
    }
}
