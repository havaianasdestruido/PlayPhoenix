package com.google.android.music.keepon.models;

import com.google.android.music.keepon.models.KeepOnToggleResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_KeepOnToggleResult_Error extends KeepOnToggleResult.Error {
    private final int errorCode;
    private final String errorMessage;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_KeepOnToggleResult_Error(int errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult.Error
    public int errorCode() {
        return this.errorCode;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult.Error
    public String errorMessage() {
        return this.errorMessage;
    }

    public String toString() {
        int i = this.errorCode;
        String str = this.errorMessage;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 43);
        sb.append("Error{errorCode=");
        sb.append(i);
        sb.append(", errorMessage=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof KeepOnToggleResult.Error) {
            KeepOnToggleResult.Error error = (KeepOnToggleResult.Error) o;
            if (this.errorCode == error.errorCode()) {
                String str = this.errorMessage;
                if (str == null) {
                    if (error.errorMessage() == null) {
                        return true;
                    }
                } else if (str.equals(error.errorMessage())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i = (this.errorCode ^ 1000003) * 1000003;
        String str = this.errorMessage;
        return i ^ (str == null ? 0 : str.hashCode());
    }
}
