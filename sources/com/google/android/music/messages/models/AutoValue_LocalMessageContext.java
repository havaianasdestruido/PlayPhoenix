package com.google.android.music.messages.models;

import android.content.Context;
import com.google.android.music.messages.models.LocalMessageContext;

/* loaded from: classes2.dex */
final class AutoValue_LocalMessageContext extends LocalMessageContext {
    private final Context context;
    private final boolean isDownloadedOnlyMode;
    private final boolean isFreeNautilusTrialAvailable;
    private final boolean isNautilusEnabled;
    private final boolean isOnline;
    private final boolean isWoodstockUser;
    private final MessageSlot messageSlot;

    private AutoValue_LocalMessageContext(Context context, boolean isOnline, boolean isDownloadedOnlyMode, MessageSlot messageSlot, boolean isNautilusEnabled, boolean isFreeNautilusTrialAvailable, boolean isWoodstockUser) {
        this.context = context;
        this.isOnline = isOnline;
        this.isDownloadedOnlyMode = isDownloadedOnlyMode;
        this.messageSlot = messageSlot;
        this.isNautilusEnabled = isNautilusEnabled;
        this.isFreeNautilusTrialAvailable = isFreeNautilusTrialAvailable;
        this.isWoodstockUser = isWoodstockUser;
    }

    @Override // com.google.android.music.messages.models.LocalMessageContext
    public Context getContext() {
        return this.context;
    }

    @Override // com.google.android.music.messages.models.LocalMessageContext
    public boolean getIsOnline() {
        return this.isOnline;
    }

    @Override // com.google.android.music.messages.models.LocalMessageContext
    public boolean getIsDownloadedOnlyMode() {
        return this.isDownloadedOnlyMode;
    }

    @Override // com.google.android.music.messages.models.LocalMessageContext
    public MessageSlot getMessageSlot() {
        return this.messageSlot;
    }

    @Override // com.google.android.music.messages.models.LocalMessageContext
    public boolean getIsNautilusEnabled() {
        return this.isNautilusEnabled;
    }

    @Override // com.google.android.music.messages.models.LocalMessageContext
    public boolean getIsFreeNautilusTrialAvailable() {
        return this.isFreeNautilusTrialAvailable;
    }

    @Override // com.google.android.music.messages.models.LocalMessageContext
    public boolean getIsWoodstockUser() {
        return this.isWoodstockUser;
    }

    public String toString() {
        String valueOf = String.valueOf(this.context);
        boolean z = this.isOnline;
        boolean z2 = this.isDownloadedOnlyMode;
        String valueOf2 = String.valueOf(this.messageSlot);
        boolean z3 = this.isNautilusEnabled;
        boolean z4 = this.isFreeNautilusTrialAvailable;
        boolean z5 = this.isWoodstockUser;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 171 + String.valueOf(valueOf2).length());
        sb.append("LocalMessageContext{context=");
        sb.append(valueOf);
        sb.append(", isOnline=");
        sb.append(z);
        sb.append(", isDownloadedOnlyMode=");
        sb.append(z2);
        sb.append(", messageSlot=");
        sb.append(valueOf2);
        sb.append(", isNautilusEnabled=");
        sb.append(z3);
        sb.append(", isFreeNautilusTrialAvailable=");
        sb.append(z4);
        sb.append(", isWoodstockUser=");
        sb.append(z5);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof LocalMessageContext) {
            LocalMessageContext localMessageContext = (LocalMessageContext) o;
            return this.context.equals(localMessageContext.getContext()) && this.isOnline == localMessageContext.getIsOnline() && this.isDownloadedOnlyMode == localMessageContext.getIsDownloadedOnlyMode() && this.messageSlot.equals(localMessageContext.getMessageSlot()) && this.isNautilusEnabled == localMessageContext.getIsNautilusEnabled() && this.isFreeNautilusTrialAvailable == localMessageContext.getIsFreeNautilusTrialAvailable() && this.isWoodstockUser == localMessageContext.getIsWoodstockUser();
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((this.context.hashCode() ^ 1000003) * 1000003) ^ (this.isOnline ? 1231 : 1237)) * 1000003) ^ (this.isDownloadedOnlyMode ? 1231 : 1237)) * 1000003) ^ this.messageSlot.hashCode()) * 1000003) ^ (this.isNautilusEnabled ? 1231 : 1237)) * 1000003) ^ (this.isFreeNautilusTrialAvailable ? 1231 : 1237)) * 1000003) ^ (this.isWoodstockUser ? 1231 : 1237);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends LocalMessageContext.Builder {
        private Context context;
        private Boolean isDownloadedOnlyMode;
        private Boolean isFreeNautilusTrialAvailable;
        private Boolean isNautilusEnabled;
        private Boolean isOnline;
        private Boolean isWoodstockUser;
        private MessageSlot messageSlot;

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext.Builder setContext(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext.Builder setIsOnline(boolean isOnline) {
            this.isOnline = Boolean.valueOf(isOnline);
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext.Builder setIsDownloadedOnlyMode(boolean isDownloadedOnlyMode) {
            this.isDownloadedOnlyMode = Boolean.valueOf(isDownloadedOnlyMode);
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext.Builder setMessageSlot(MessageSlot messageSlot) {
            if (messageSlot == null) {
                throw new NullPointerException("Null messageSlot");
            }
            this.messageSlot = messageSlot;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext.Builder setIsNautilusEnabled(boolean isNautilusEnabled) {
            this.isNautilusEnabled = Boolean.valueOf(isNautilusEnabled);
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext.Builder setIsFreeNautilusTrialAvailable(boolean isFreeNautilusTrialAvailable) {
            this.isFreeNautilusTrialAvailable = Boolean.valueOf(isFreeNautilusTrialAvailable);
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext.Builder setIsWoodstockUser(boolean isWoodstockUser) {
            this.isWoodstockUser = Boolean.valueOf(isWoodstockUser);
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessageContext.Builder
        public LocalMessageContext build() {
            String concat = this.context == null ? String.valueOf("").concat(" context") : "";
            if (this.isOnline == null) {
                concat = String.valueOf(concat).concat(" isOnline");
            }
            if (this.isDownloadedOnlyMode == null) {
                concat = String.valueOf(concat).concat(" isDownloadedOnlyMode");
            }
            if (this.messageSlot == null) {
                concat = String.valueOf(concat).concat(" messageSlot");
            }
            if (this.isNautilusEnabled == null) {
                concat = String.valueOf(concat).concat(" isNautilusEnabled");
            }
            if (this.isFreeNautilusTrialAvailable == null) {
                concat = String.valueOf(concat).concat(" isFreeNautilusTrialAvailable");
            }
            if (this.isWoodstockUser == null) {
                concat = String.valueOf(concat).concat(" isWoodstockUser");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_LocalMessageContext(this.context, this.isOnline.booleanValue(), this.isDownloadedOnlyMode.booleanValue(), this.messageSlot, this.isNautilusEnabled.booleanValue(), this.isFreeNautilusTrialAvailable.booleanValue(), this.isWoodstockUser.booleanValue());
        }
    }
}
