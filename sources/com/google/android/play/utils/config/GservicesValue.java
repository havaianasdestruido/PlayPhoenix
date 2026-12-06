package com.google.android.play.utils.config;

import android.content.ContentResolver;
import android.content.Context;
import com.google.android.gsf.GoogleSettingsContract;
import com.google.android.gsf.Gservices;

/* loaded from: classes2.dex */
public abstract class GservicesValue<T> {
    private static volatile GservicesReader sGservicesReader = null;
    private final String mKey;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public interface GservicesReader {
        Boolean getBoolean(String key, Boolean defaultValue);

        Float getFloat(String key, Float defaultValue);

        Integer getInt(String key, Integer defaultValue);

        Long getLong(String key, Long defaultValue);

        String getPartnerString(String key, String defaultValue);

        String getString(String key, String defaultValue);
    }

    protected abstract T retrieve();

    public static void init(Context context, String[] prefixesToCache) {
        sGservicesReader = new GservicesReaderImpl(context.getContentResolver(), prefixesToCache);
    }

    private GservicesValue(String key) {
        this.mKey = key;
    }

    public final T get() {
        return retrieve();
    }

    public final String getKey() {
        return this.mKey;
    }

    public String toString() {
        String key = getKey();
        String valueOf = String.valueOf(get());
        StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 1 + String.valueOf(valueOf).length());
        sb.append(key);
        sb.append(":");
        sb.append(valueOf);
        return sb.toString();
    }

    public static GservicesValue<Boolean> value(final String key, final Boolean defaultValue) {
        return new GservicesValue<Boolean>(key) { // from class: com.google.android.play.utils.config.GservicesValue.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Boolean retrieve() {
                return GservicesValue.sGservicesReader.getBoolean(key, defaultValue);
            }
        };
    }

    public static GservicesValue<Long> value(final String key, final Long defaultValue) {
        return new GservicesValue<Long>(key) { // from class: com.google.android.play.utils.config.GservicesValue.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Long retrieve() {
                return GservicesValue.sGservicesReader.getLong(key, defaultValue);
            }
        };
    }

    public static GservicesValue<Integer> value(final String key, final Integer defaultValue) {
        return new GservicesValue<Integer>(key) { // from class: com.google.android.play.utils.config.GservicesValue.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Integer retrieve() {
                return GservicesValue.sGservicesReader.getInt(key, defaultValue);
            }
        };
    }

    public static GservicesValue<Float> value(final String key, final Float defaultValue) {
        return new GservicesValue<Float>(key) { // from class: com.google.android.play.utils.config.GservicesValue.4
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.play.utils.config.GservicesValue
            public Float retrieve() {
                return GservicesValue.sGservicesReader.getFloat(key, defaultValue);
            }
        };
    }

    public static GservicesValue<String> value(final String key, final String defaultValue) {
        return new GservicesValue<String>(key) { // from class: com.google.android.play.utils.config.GservicesValue.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.play.utils.config.GservicesValue
            public String retrieve() {
                return GservicesValue.sGservicesReader.getString(key, defaultValue);
            }
        };
    }

    public static GservicesValue<String> partnerSetting(final String key, final String defaultValue) {
        return new GservicesValue<String>(key) { // from class: com.google.android.play.utils.config.GservicesValue.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.play.utils.config.GservicesValue
            public String retrieve() {
                return GservicesValue.sGservicesReader.getPartnerString(key, defaultValue);
            }
        };
    }

    /* loaded from: classes2.dex */
    private static class GservicesReaderImpl implements GservicesReader {
        private final ContentResolver mContentResolver;

        public GservicesReaderImpl(ContentResolver contentResolver, String[] prefixesToCache) {
            this.mContentResolver = contentResolver;
            Gservices.bulkCacheByPrefix(contentResolver, prefixesToCache);
        }

        @Override // com.google.android.play.utils.config.GservicesValue.GservicesReader
        public Boolean getBoolean(String key, Boolean defaultValue) {
            return Boolean.valueOf(Gservices.getBoolean(this.mContentResolver, key, defaultValue.booleanValue()));
        }

        @Override // com.google.android.play.utils.config.GservicesValue.GservicesReader
        public Integer getInt(String key, Integer defaultValue) {
            return Integer.valueOf(Gservices.getInt(this.mContentResolver, key, defaultValue.intValue()));
        }

        @Override // com.google.android.play.utils.config.GservicesValue.GservicesReader
        public Float getFloat(String key, Float defaultValue) {
            String string = Gservices.getString(this.mContentResolver, key, null);
            if (string != null) {
                try {
                    return Float.valueOf(Float.parseFloat(string));
                } catch (NumberFormatException e) {
                }
            }
            return defaultValue;
        }

        @Override // com.google.android.play.utils.config.GservicesValue.GservicesReader
        public Long getLong(String key, Long defaultValue) {
            return Long.valueOf(Gservices.getLong(this.mContentResolver, key, defaultValue.longValue()));
        }

        @Override // com.google.android.play.utils.config.GservicesValue.GservicesReader
        public String getString(String key, String defaultValue) {
            return Gservices.getString(this.mContentResolver, key, defaultValue);
        }

        @Override // com.google.android.play.utils.config.GservicesValue.GservicesReader
        public String getPartnerString(String key, String defaultValue) {
            return GoogleSettingsContract.Partner.getString(this.mContentResolver, key, defaultValue);
        }
    }
}
