package com.google.android.music.cache;

import com.google.android.music.cache.ReadPolicy;

/* loaded from: classes.dex */
final class AutoValue_ReadPolicy extends ReadPolicy {
    private final boolean allowExpired;
    private final boolean allowFromOtherAccounts;
    private final boolean allowFromOtherBuilds;

    private AutoValue_ReadPolicy(boolean allowExpired, boolean allowFromOtherBuilds, boolean allowFromOtherAccounts) {
        this.allowExpired = allowExpired;
        this.allowFromOtherBuilds = allowFromOtherBuilds;
        this.allowFromOtherAccounts = allowFromOtherAccounts;
    }

    @Override // com.google.android.music.cache.ReadPolicy
    public boolean allowExpired() {
        return this.allowExpired;
    }

    @Override // com.google.android.music.cache.ReadPolicy
    public boolean allowFromOtherBuilds() {
        return this.allowFromOtherBuilds;
    }

    @Override // com.google.android.music.cache.ReadPolicy
    public boolean allowFromOtherAccounts() {
        return this.allowFromOtherAccounts;
    }

    public String toString() {
        boolean z = this.allowExpired;
        boolean z2 = this.allowFromOtherBuilds;
        boolean z3 = this.allowFromOtherAccounts;
        StringBuilder sb = new StringBuilder(88);
        sb.append("ReadPolicy{allowExpired=");
        sb.append(z);
        sb.append(", allowFromOtherBuilds=");
        sb.append(z2);
        sb.append(", allowFromOtherAccounts=");
        sb.append(z3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ReadPolicy) {
            ReadPolicy readPolicy = (ReadPolicy) o;
            return this.allowExpired == readPolicy.allowExpired() && this.allowFromOtherBuilds == readPolicy.allowFromOtherBuilds() && this.allowFromOtherAccounts == readPolicy.allowFromOtherAccounts();
        }
        return false;
    }

    public int hashCode() {
        return (((((this.allowExpired ? 1231 : 1237) ^ 1000003) * 1000003) ^ (this.allowFromOtherBuilds ? 1231 : 1237)) * 1000003) ^ (this.allowFromOtherAccounts ? 1231 : 1237);
    }

    /* loaded from: classes.dex */
    static final class Builder extends ReadPolicy.Builder {
        private Boolean allowExpired;
        private Boolean allowFromOtherAccounts;
        private Boolean allowFromOtherBuilds;

        @Override // com.google.android.music.cache.ReadPolicy.Builder
        public ReadPolicy.Builder allowExpired(boolean allowExpired) {
            this.allowExpired = Boolean.valueOf(allowExpired);
            return this;
        }

        @Override // com.google.android.music.cache.ReadPolicy.Builder
        public ReadPolicy.Builder allowFromOtherBuilds(boolean allowFromOtherBuilds) {
            this.allowFromOtherBuilds = Boolean.valueOf(allowFromOtherBuilds);
            return this;
        }

        @Override // com.google.android.music.cache.ReadPolicy.Builder
        public ReadPolicy.Builder allowFromOtherAccounts(boolean allowFromOtherAccounts) {
            this.allowFromOtherAccounts = Boolean.valueOf(allowFromOtherAccounts);
            return this;
        }

        @Override // com.google.android.music.cache.ReadPolicy.Builder
        public ReadPolicy build() {
            String concat = this.allowExpired == null ? String.valueOf("").concat(" allowExpired") : "";
            if (this.allowFromOtherBuilds == null) {
                concat = String.valueOf(concat).concat(" allowFromOtherBuilds");
            }
            if (this.allowFromOtherAccounts == null) {
                concat = String.valueOf(concat).concat(" allowFromOtherAccounts");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ReadPolicy(this.allowExpired.booleanValue(), this.allowFromOtherBuilds.booleanValue(), this.allowFromOtherAccounts.booleanValue());
        }
    }
}
