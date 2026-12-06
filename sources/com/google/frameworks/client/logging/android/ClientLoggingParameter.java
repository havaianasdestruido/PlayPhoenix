package com.google.frameworks.client.logging.android;

/* loaded from: classes2.dex */
public final class ClientLoggingParameter {
    public final UserDataContentType contentType;
    private final Object value;

    /* loaded from: classes2.dex */
    public enum UserDataContentType {
        NO_USER_DATA,
        SERVER_KNOWN_USER_DATA,
        NON_TEXTUAL_INTERACTION_USER_DATA,
        CONFIRMED_UPLOAD_SAFE_USER_DATA,
        NEW_COLLECTION_USER_DATA
    }

    public ClientLoggingParameter(UserDataContentType contentType, Object value) {
        this.contentType = contentType;
        this.value = value;
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
