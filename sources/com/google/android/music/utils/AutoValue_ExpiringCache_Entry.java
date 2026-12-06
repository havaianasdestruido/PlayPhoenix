package com.google.android.music.utils;

import com.google.android.music.utils.ExpiringCache;

/* loaded from: classes2.dex */
final class AutoValue_ExpiringCache_Entry<T> extends ExpiringCache.Entry<T> {
    private final boolean allowStale;
    private final long getExpirationTimeInElapsedRealtimeMilliseconds;
    private final T getObject;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ExpiringCache_Entry(T getObject, long getExpirationTimeInElapsedRealtimeMilliseconds, boolean allowStale) {
        if (getObject == null) {
            throw new NullPointerException("Null getObject");
        }
        this.getObject = getObject;
        this.getExpirationTimeInElapsedRealtimeMilliseconds = getExpirationTimeInElapsedRealtimeMilliseconds;
        this.allowStale = allowStale;
    }

    @Override // com.google.android.music.utils.ExpiringCache.Entry
    public T getObject() {
        return this.getObject;
    }

    @Override // com.google.android.music.utils.ExpiringCache.Entry
    public long getExpirationTimeInElapsedRealtimeMilliseconds() {
        return this.getExpirationTimeInElapsedRealtimeMilliseconds;
    }

    @Override // com.google.android.music.utils.ExpiringCache.Entry
    public boolean allowStale() {
        return this.allowStale;
    }

    public String toString() {
        String valueOf = String.valueOf(this.getObject);
        long j = this.getExpirationTimeInElapsedRealtimeMilliseconds;
        boolean z = this.allowStale;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 104);
        sb.append("Entry{getObject=");
        sb.append(valueOf);
        sb.append(", getExpirationTimeInElapsedRealtimeMilliseconds=");
        sb.append(j);
        sb.append(", allowStale=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ExpiringCache.Entry) {
            ExpiringCache.Entry entry = (ExpiringCache.Entry) o;
            return this.getObject.equals(entry.getObject()) && this.getExpirationTimeInElapsedRealtimeMilliseconds == entry.getExpirationTimeInElapsedRealtimeMilliseconds() && this.allowStale == entry.allowStale();
        }
        return false;
    }

    public int hashCode() {
        long j = this.getExpirationTimeInElapsedRealtimeMilliseconds;
        return ((((this.getObject.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ (this.allowStale ? 1231 : 1237);
    }
}
