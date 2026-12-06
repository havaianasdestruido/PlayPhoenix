package com.google.android.music.cache;

import com.google.android.music.cache.AutoValue_ReadPolicy;

/* loaded from: classes.dex */
public abstract class ReadPolicy {
    public static final ReadPolicy ALLOW_EXPIRED_READ_POLICY = newBuilder().allowExpired(true).build();

    /* loaded from: classes.dex */
    public static abstract class Builder {
        public abstract Builder allowExpired(boolean allowExpired);

        public abstract Builder allowFromOtherAccounts(boolean allowFromOtherAccounts);

        public abstract Builder allowFromOtherBuilds(boolean allowFromOtherBuilds);

        public abstract ReadPolicy build();
    }

    public abstract boolean allowExpired();

    public abstract boolean allowFromOtherAccounts();

    public abstract boolean allowFromOtherBuilds();

    public static Builder newBuilder() {
        return new AutoValue_ReadPolicy.Builder().allowExpired(false).allowFromOtherBuilds(false).allowFromOtherAccounts(false);
    }

    public static ReadPolicy getMostRestrictivePolicy() {
        return newBuilder().build();
    }

    public boolean isReadAllowed(ReadContext readContext, Entry entry) {
        if (allowExpired() || entry.expirationMilliseconds() == -1 || readContext.time() <= entry.creationTime() + entry.expirationMilliseconds()) {
            if (allowFromOtherAccounts() || readContext.accountId() == entry.accountId()) {
                return allowFromOtherBuilds() || readContext.buildVersion() == entry.buildVersion();
            }
            return false;
        }
        return false;
    }
}
