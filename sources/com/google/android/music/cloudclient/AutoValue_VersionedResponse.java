package com.google.android.music.cloudclient;

/* loaded from: classes.dex */
final class AutoValue_VersionedResponse<T> extends VersionedResponse<T> {
    private final long fetchTime;
    private final boolean isExpired;
    private final T response;
    private final String version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_VersionedResponse(T response, String version, long fetchTime, boolean isExpired) {
        if (response == null) {
            throw new NullPointerException("Null response");
        }
        this.response = response;
        if (version == null) {
            throw new NullPointerException("Null version");
        }
        this.version = version;
        this.fetchTime = fetchTime;
        this.isExpired = isExpired;
    }

    @Override // com.google.android.music.cloudclient.VersionedResponse
    public T response() {
        return this.response;
    }

    @Override // com.google.android.music.cloudclient.VersionedResponse
    public String version() {
        return this.version;
    }

    @Override // com.google.android.music.cloudclient.VersionedResponse
    public long fetchTime() {
        return this.fetchTime;
    }

    @Override // com.google.android.music.cloudclient.VersionedResponse
    public boolean isExpired() {
        return this.isExpired;
    }

    public String toString() {
        String valueOf = String.valueOf(this.response);
        String str = this.version;
        long j = this.fetchTime;
        boolean z = this.isExpired;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 87 + String.valueOf(str).length());
        sb.append("VersionedResponse{response=");
        sb.append(valueOf);
        sb.append(", version=");
        sb.append(str);
        sb.append(", fetchTime=");
        sb.append(j);
        sb.append(", isExpired=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof VersionedResponse) {
            VersionedResponse versionedResponse = (VersionedResponse) o;
            return this.response.equals(versionedResponse.response()) && this.version.equals(versionedResponse.version()) && this.fetchTime == versionedResponse.fetchTime() && this.isExpired == versionedResponse.isExpired();
        }
        return false;
    }

    public int hashCode() {
        long j = this.fetchTime;
        return ((((((this.response.hashCode() ^ 1000003) * 1000003) ^ this.version.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ (this.isExpired ? 1231 : 1237);
    }
}
