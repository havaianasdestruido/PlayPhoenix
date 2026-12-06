package com.google.android.music.keepon.models;

import com.google.android.music.keepon.models.KeepOnToggleResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_KeepOnToggleResult extends KeepOnToggleResult {
    private final KeepOnToggleResult.Error error;
    private final KeepOnToggleResult.Success success;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_KeepOnToggleResult(KeepOnToggleResult.Success success, KeepOnToggleResult.Error error) {
        this.success = success;
        this.error = error;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult
    public KeepOnToggleResult.Success success() {
        return this.success;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult
    public KeepOnToggleResult.Error error() {
        return this.error;
    }

    public String toString() {
        String valueOf = String.valueOf(this.success);
        String valueOf2 = String.valueOf(this.error);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36 + String.valueOf(valueOf2).length());
        sb.append("KeepOnToggleResult{success=");
        sb.append(valueOf);
        sb.append(", error=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof KeepOnToggleResult) {
            KeepOnToggleResult keepOnToggleResult = (KeepOnToggleResult) o;
            KeepOnToggleResult.Success success = this.success;
            if (success != null ? success.equals(keepOnToggleResult.success()) : keepOnToggleResult.success() == null) {
                KeepOnToggleResult.Error error = this.error;
                if (error == null) {
                    if (keepOnToggleResult.error() == null) {
                        return true;
                    }
                } else if (error.equals(keepOnToggleResult.error())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        KeepOnToggleResult.Success success = this.success;
        int hashCode = ((success == null ? 0 : success.hashCode()) ^ 1000003) * 1000003;
        KeepOnToggleResult.Error error = this.error;
        return hashCode ^ (error != null ? error.hashCode() : 0);
    }
}
