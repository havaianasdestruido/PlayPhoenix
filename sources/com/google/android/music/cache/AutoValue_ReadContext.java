package com.google.android.music.cache;

/* loaded from: classes.dex */
final class AutoValue_ReadContext extends ReadContext {
    private final int accountId;
    private final int buildVersion;
    private final long time;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ReadContext(int accountId, int buildVersion, long time) {
        this.accountId = accountId;
        this.buildVersion = buildVersion;
        this.time = time;
    }

    @Override // com.google.android.music.cache.ReadContext
    public int accountId() {
        return this.accountId;
    }

    @Override // com.google.android.music.cache.ReadContext
    public int buildVersion() {
        return this.buildVersion;
    }

    @Override // com.google.android.music.cache.ReadContext
    public long time() {
        return this.time;
    }

    public String toString() {
        int i = this.accountId;
        int i2 = this.buildVersion;
        long j = this.time;
        StringBuilder sb = new StringBuilder(87);
        sb.append("ReadContext{accountId=");
        sb.append(i);
        sb.append(", buildVersion=");
        sb.append(i2);
        sb.append(", time=");
        sb.append(j);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ReadContext) {
            ReadContext readContext = (ReadContext) o;
            return this.accountId == readContext.accountId() && this.buildVersion == readContext.buildVersion() && this.time == readContext.time();
        }
        return false;
    }

    public int hashCode() {
        long j = this.time;
        return ((((this.accountId ^ 1000003) * 1000003) ^ this.buildVersion) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }
}
