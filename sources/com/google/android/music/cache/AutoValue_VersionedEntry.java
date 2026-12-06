package com.google.android.music.cache;

import com.google.android.music.cache.VersionedEntry;

/* loaded from: classes.dex */
final class AutoValue_VersionedEntry<T> extends VersionedEntry<T> {
    private final Entry<T> entry;
    private final String version;

    private AutoValue_VersionedEntry(Entry<T> entry, String version) {
        this.entry = entry;
        this.version = version;
    }

    @Override // com.google.android.music.cache.VersionedEntry
    public Entry<T> entry() {
        return this.entry;
    }

    @Override // com.google.android.music.cache.VersionedEntry
    public String version() {
        return this.version;
    }

    public String toString() {
        String valueOf = String.valueOf(this.entry);
        String str = this.version;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32 + String.valueOf(str).length());
        sb.append("VersionedEntry{entry=");
        sb.append(valueOf);
        sb.append(", version=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof VersionedEntry) {
            VersionedEntry versionedEntry = (VersionedEntry) o;
            return this.entry.equals(versionedEntry.entry()) && this.version.equals(versionedEntry.version());
        }
        return false;
    }

    public int hashCode() {
        return ((this.entry.hashCode() ^ 1000003) * 1000003) ^ this.version.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Builder<T> extends VersionedEntry.Builder<T> {
        private Entry<T> entry;
        private String version;

        @Override // com.google.android.music.cache.VersionedEntry.Builder
        public VersionedEntry.Builder<T> entry(Entry<T> entry) {
            if (entry == null) {
                throw new NullPointerException("Null entry");
            }
            this.entry = entry;
            return this;
        }

        @Override // com.google.android.music.cache.VersionedEntry.Builder
        public VersionedEntry.Builder<T> version(String version) {
            if (version == null) {
                throw new NullPointerException("Null version");
            }
            this.version = version;
            return this;
        }

        @Override // com.google.android.music.cache.VersionedEntry.Builder
        public VersionedEntry<T> build() {
            String concat = this.entry == null ? String.valueOf("").concat(" entry") : "";
            if (this.version == null) {
                concat = String.valueOf(concat).concat(" version");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_VersionedEntry(this.entry, this.version);
        }
    }
}
