package com.google.android.music.cache;

import com.google.android.music.cache.Entry;

/* loaded from: classes.dex */
final class AutoValue_Entry<T> extends Entry<T> {
    private final int accountId;
    private final int buildVersion;
    private final long creationTime;
    private final long expirationMilliseconds;
    private final String key;
    private final T value;

    private AutoValue_Entry(String key, T value, int accountId, int buildVersion, long creationTime, long expirationMilliseconds) {
        this.key = key;
        this.value = value;
        this.accountId = accountId;
        this.buildVersion = buildVersion;
        this.creationTime = creationTime;
        this.expirationMilliseconds = expirationMilliseconds;
    }

    @Override // com.google.android.music.cache.Entry
    public String key() {
        return this.key;
    }

    @Override // com.google.android.music.cache.Entry
    public T value() {
        return this.value;
    }

    @Override // com.google.android.music.cache.Entry
    public int accountId() {
        return this.accountId;
    }

    @Override // com.google.android.music.cache.Entry
    public int buildVersion() {
        return this.buildVersion;
    }

    @Override // com.google.android.music.cache.Entry
    public long creationTime() {
        return this.creationTime;
    }

    @Override // com.google.android.music.cache.Entry
    public long expirationMilliseconds() {
        return this.expirationMilliseconds;
    }

    public String toString() {
        String str = this.key;
        String valueOf = String.valueOf(this.value);
        int i = this.accountId;
        int i2 = this.buildVersion;
        long j = this.creationTime;
        long j2 = this.expirationMilliseconds;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 148 + String.valueOf(valueOf).length());
        sb.append("Entry{key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(valueOf);
        sb.append(", accountId=");
        sb.append(i);
        sb.append(", buildVersion=");
        sb.append(i2);
        sb.append(", creationTime=");
        sb.append(j);
        sb.append(", expirationMilliseconds=");
        sb.append(j2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Entry) {
            Entry entry = (Entry) o;
            return this.key.equals(entry.key()) && this.value.equals(entry.value()) && this.accountId == entry.accountId() && this.buildVersion == entry.buildVersion() && this.creationTime == entry.creationTime() && this.expirationMilliseconds == entry.expirationMilliseconds();
        }
        return false;
    }

    public int hashCode() {
        long j = this.creationTime;
        long j2 = this.expirationMilliseconds;
        return ((((((((((this.key.hashCode() ^ 1000003) * 1000003) ^ this.value.hashCode()) * 1000003) ^ this.accountId) * 1000003) ^ this.buildVersion) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    /* loaded from: classes.dex */
    static final class Builder<T> extends Entry.Builder<T> {
        private Integer accountId;
        private Integer buildVersion;
        private Long creationTime;
        private Long expirationMilliseconds;
        private String key;
        private T value;

        @Override // com.google.android.music.cache.Entry.Builder
        public Entry.Builder<T> key(String key) {
            if (key == null) {
                throw new NullPointerException("Null key");
            }
            this.key = key;
            return this;
        }

        @Override // com.google.android.music.cache.Entry.Builder
        public Entry.Builder<T> value(T value) {
            if (value == null) {
                throw new NullPointerException("Null value");
            }
            this.value = value;
            return this;
        }

        @Override // com.google.android.music.cache.Entry.Builder
        public Entry.Builder<T> accountId(int accountId) {
            this.accountId = Integer.valueOf(accountId);
            return this;
        }

        @Override // com.google.android.music.cache.Entry.Builder
        public Entry.Builder<T> buildVersion(int buildVersion) {
            this.buildVersion = Integer.valueOf(buildVersion);
            return this;
        }

        @Override // com.google.android.music.cache.Entry.Builder
        public Entry.Builder<T> creationTime(long creationTime) {
            this.creationTime = Long.valueOf(creationTime);
            return this;
        }

        @Override // com.google.android.music.cache.Entry.Builder
        public Entry.Builder<T> expirationMilliseconds(long expirationMilliseconds) {
            this.expirationMilliseconds = Long.valueOf(expirationMilliseconds);
            return this;
        }

        @Override // com.google.android.music.cache.Entry.Builder
        public Entry<T> build() {
            String concat = this.key == null ? String.valueOf("").concat(" key") : "";
            if (this.value == null) {
                concat = String.valueOf(concat).concat(" value");
            }
            if (this.accountId == null) {
                concat = String.valueOf(concat).concat(" accountId");
            }
            if (this.buildVersion == null) {
                concat = String.valueOf(concat).concat(" buildVersion");
            }
            if (this.creationTime == null) {
                concat = String.valueOf(concat).concat(" creationTime");
            }
            if (this.expirationMilliseconds == null) {
                concat = String.valueOf(concat).concat(" expirationMilliseconds");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_Entry(this.key, this.value, this.accountId.intValue(), this.buildVersion.intValue(), this.creationTime.longValue(), this.expirationMilliseconds.longValue());
        }
    }
}
