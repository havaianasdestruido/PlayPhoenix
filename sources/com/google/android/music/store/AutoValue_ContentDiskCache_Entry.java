package com.google.android.music.store;

import com.google.android.music.store.ContentDiskCache;

/* loaded from: classes2.dex */
final class AutoValue_ContentDiskCache_Entry<T> extends ContentDiskCache.Entry<T> {
    private final long expirationTimeMillis;
    private final T object;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ContentDiskCache_Entry(T object, long expirationTimeMillis) {
        if (object == null) {
            throw new NullPointerException("Null object");
        }
        this.object = object;
        this.expirationTimeMillis = expirationTimeMillis;
    }

    @Override // com.google.android.music.store.ContentDiskCache.Entry
    public T getObject() {
        return this.object;
    }

    @Override // com.google.android.music.store.ContentDiskCache.Entry
    public long getExpirationTimeMillis() {
        return this.expirationTimeMillis;
    }

    public String toString() {
        String valueOf = String.valueOf(this.object);
        long j = this.expirationTimeMillis;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57);
        sb.append("Entry{object=");
        sb.append(valueOf);
        sb.append(", expirationTimeMillis=");
        sb.append(j);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ContentDiskCache.Entry) {
            ContentDiskCache.Entry entry = (ContentDiskCache.Entry) o;
            return this.object.equals(entry.getObject()) && this.expirationTimeMillis == entry.getExpirationTimeMillis();
        }
        return false;
    }

    public int hashCode() {
        long j = this.expirationTimeMillis;
        return ((this.object.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }
}
