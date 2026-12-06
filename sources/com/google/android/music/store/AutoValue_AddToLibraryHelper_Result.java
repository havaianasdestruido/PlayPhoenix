package com.google.android.music.store;

import com.google.android.music.store.AddToLibraryHelper;

/* loaded from: classes2.dex */
final class AutoValue_AddToLibraryHelper_Result extends AddToLibraryHelper.Result {
    private final String errorMessage;
    private final String informationalMessage;
    private final boolean operationWasSuccessful;

    private AutoValue_AddToLibraryHelper_Result(boolean operationWasSuccessful, String errorMessage, String informationalMessage) {
        this.operationWasSuccessful = operationWasSuccessful;
        this.errorMessage = errorMessage;
        this.informationalMessage = informationalMessage;
    }

    @Override // com.google.android.music.store.AddToLibraryHelper.Result
    public boolean getOperationWasSuccessful() {
        return this.operationWasSuccessful;
    }

    @Override // com.google.android.music.store.AddToLibraryHelper.Result
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // com.google.android.music.store.AddToLibraryHelper.Result
    public String getInformationalMessage() {
        return this.informationalMessage;
    }

    public String toString() {
        boolean z = this.operationWasSuccessful;
        String str = this.errorMessage;
        String str2 = this.informationalMessage;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 74 + String.valueOf(str2).length());
        sb.append("Result{operationWasSuccessful=");
        sb.append(z);
        sb.append(", errorMessage=");
        sb.append(str);
        sb.append(", informationalMessage=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        if (o == this) {
            return true;
        }
        if (o instanceof AddToLibraryHelper.Result) {
            AddToLibraryHelper.Result result = (AddToLibraryHelper.Result) o;
            if (this.operationWasSuccessful == result.getOperationWasSuccessful() && ((str = this.errorMessage) != null ? str.equals(result.getErrorMessage()) : result.getErrorMessage() == null)) {
                String str2 = this.informationalMessage;
                if (str2 == null) {
                    if (result.getInformationalMessage() == null) {
                        return true;
                    }
                } else if (str2.equals(result.getInformationalMessage())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i = ((this.operationWasSuccessful ? 1231 : 1237) ^ 1000003) * 1000003;
        String str = this.errorMessage;
        int hashCode = (i ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.informationalMessage;
        return hashCode ^ (str2 != null ? str2.hashCode() : 0);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends AddToLibraryHelper.Result.Builder {
        private String errorMessage;
        private String informationalMessage;
        private Boolean operationWasSuccessful;

        @Override // com.google.android.music.store.AddToLibraryHelper.Result.Builder
        public AddToLibraryHelper.Result.Builder setOperationWasSuccessful(boolean operationWasSuccessful) {
            this.operationWasSuccessful = Boolean.valueOf(operationWasSuccessful);
            return this;
        }

        @Override // com.google.android.music.store.AddToLibraryHelper.Result.Builder
        public AddToLibraryHelper.Result.Builder setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        @Override // com.google.android.music.store.AddToLibraryHelper.Result.Builder
        public AddToLibraryHelper.Result.Builder setInformationalMessage(String informationalMessage) {
            this.informationalMessage = informationalMessage;
            return this;
        }

        @Override // com.google.android.music.store.AddToLibraryHelper.Result.Builder
        public AddToLibraryHelper.Result build() {
            String concat = this.operationWasSuccessful == null ? String.valueOf("").concat(" operationWasSuccessful") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_AddToLibraryHelper_Result(this.operationWasSuccessful.booleanValue(), this.errorMessage, this.informationalMessage);
        }
    }
}
