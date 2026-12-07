package com.google.android.music.messages.models;

import com.google.android.music.messages.models.LocalMessage;

/* loaded from: classes2.dex */
final class AutoValue_LocalMessage extends LocalMessage {
    private final LocalMessage.Action action;
    private final Integer actionButtonLoggingId;
    private final String actionString;
    private final String contentString;
    private final LocalMessage.Action dismissAction;
    private final String dismissString;
    private final String id;
    private final String loggingId;
    private final boolean shouldOverrideFrequencyCap;
    private final String titleString;

    private AutoValue_LocalMessage(String id, String loggingId, String titleString, String contentString, String dismissString, boolean shouldOverrideFrequencyCap, String actionString, LocalMessage.Action dismissAction, LocalMessage.Action action, Integer actionButtonLoggingId) {
        this.id = id;
        this.loggingId = loggingId;
        this.titleString = titleString;
        this.contentString = contentString;
        this.dismissString = dismissString;
        this.shouldOverrideFrequencyCap = shouldOverrideFrequencyCap;
        this.actionString = actionString;
        this.dismissAction = dismissAction;
        this.action = action;
        this.actionButtonLoggingId = actionButtonLoggingId;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public String id() {
        return this.id;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public String loggingId() {
        return this.loggingId;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public String titleString() {
        return this.titleString;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public String contentString() {
        return this.contentString;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public String dismissString() {
        return this.dismissString;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public boolean shouldOverrideFrequencyCap() {
        return this.shouldOverrideFrequencyCap;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public String actionString() {
        return this.actionString;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public LocalMessage.Action dismissAction() {
        return this.dismissAction;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public LocalMessage.Action action() {
        return this.action;
    }

    @Override // com.google.android.music.messages.models.LocalMessage
    public Integer actionButtonLoggingId() {
        return this.actionButtonLoggingId;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.loggingId;
        String str3 = this.titleString;
        String str4 = this.contentString;
        String str5 = this.dismissString;
        boolean z = this.shouldOverrideFrequencyCap;
        String str6 = this.actionString;
        String valueOf = String.valueOf(this.dismissAction);
        String valueOf2 = String.valueOf(this.action);
        String valueOf3 = String.valueOf(this.actionButtonLoggingId);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 173 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("LocalMessage{id=");
        sb.append(str);
        sb.append(", loggingId=");
        sb.append(str2);
        sb.append(", titleString=");
        sb.append(str3);
        sb.append(", contentString=");
        sb.append(str4);
        sb.append(", dismissString=");
        sb.append(str5);
        sb.append(", shouldOverrideFrequencyCap=");
        sb.append(z);
        sb.append(", actionString=");
        sb.append(str6);
        sb.append(", dismissAction=");
        sb.append(valueOf);
        sb.append(", action=");
        sb.append(valueOf2);
        sb.append(", actionButtonLoggingId=");
        sb.append(valueOf3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        LocalMessage.Action action;
        LocalMessage.Action action2;
        if (o == this) {
            return true;
        }
        if (o instanceof LocalMessage) {
            LocalMessage localMessage = (LocalMessage) o;
            if (this.id.equals(localMessage.id()) && this.loggingId.equals(localMessage.loggingId()) && this.titleString.equals(localMessage.titleString()) && this.contentString.equals(localMessage.contentString()) && this.dismissString.equals(localMessage.dismissString()) && this.shouldOverrideFrequencyCap == localMessage.shouldOverrideFrequencyCap() && ((str = this.actionString) != null ? str.equals(localMessage.actionString()) : localMessage.actionString() == null) && ((action = this.dismissAction) != null ? action.equals(localMessage.dismissAction()) : localMessage.dismissAction() == null) && ((action2 = this.action) != null ? action2.equals(localMessage.action()) : localMessage.action() == null)) {
                Integer num = this.actionButtonLoggingId;
                if (num == null) {
                    if (localMessage.actionButtonLoggingId() == null) {
                        return true;
                    }
                } else if (num.equals(localMessage.actionButtonLoggingId())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((((this.id.hashCode() ^ 1000003) * 1000003) ^ this.loggingId.hashCode()) * 1000003) ^ this.titleString.hashCode()) * 1000003) ^ this.contentString.hashCode()) * 1000003) ^ this.dismissString.hashCode()) * 1000003) ^ (this.shouldOverrideFrequencyCap ? 1231 : 1237)) * 1000003;
        String str = this.actionString;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        LocalMessage.Action action = this.dismissAction;
        int hashCode3 = (hashCode2 ^ (action == null ? 0 : action.hashCode())) * 1000003;
        LocalMessage.Action action2 = this.action;
        int hashCode4 = (hashCode3 ^ (action2 == null ? 0 : action2.hashCode())) * 1000003;
        Integer num = this.actionButtonLoggingId;
        return hashCode4 ^ (num != null ? num.hashCode() : 0);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends LocalMessage.Builder {
        private LocalMessage.Action action;
        private Integer actionButtonLoggingId;
        private String actionString;
        private String contentString;
        private LocalMessage.Action dismissAction;
        private String dismissString;
        private String id;
        private String loggingId;
        private Boolean shouldOverrideFrequencyCap;
        private String titleString;

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder id(String id) {
            if (id == null) {
                throw new NullPointerException("Null id");
            }
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder loggingId(String loggingId) {
            if (loggingId == null) {
                throw new NullPointerException("Null loggingId");
            }
            this.loggingId = loggingId;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder titleString(String titleString) {
            if (titleString == null) {
                throw new NullPointerException("Null titleString");
            }
            this.titleString = titleString;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder contentString(String contentString) {
            if (contentString == null) {
                throw new NullPointerException("Null contentString");
            }
            this.contentString = contentString;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder dismissString(String dismissString) {
            if (dismissString == null) {
                throw new NullPointerException("Null dismissString");
            }
            this.dismissString = dismissString;
            return this;
        }

   public      public LocalMessage.Builder shouldOverrideFrequencyCap(boolean shouldOverrideFrequencyCap) {
            this.shouldOverrideFrequencyCap = Boolean.valueOf(shouldOverrideFrequencyCap);
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder actionString(String actionString) {
            this.actionString = actionString;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder dismissAction(LocalMessage.Action dismissAction) {
            this.dismissAction = dismissAction;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder action(LocalMessage.Action action) {
            this.action = action;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        public LocalMessage.Builder actionButtonLoggingId(Integer actionButtonLoggingId) {
            this.actionButtonLoggingId = actionButtonLoggingId;
            return this;
        }

        @Override // com.google.android.music.messages.models.LocalMessage.Builder
        LocalMessage autoBuild() {
            String concat = this.id == null ? String.valueOf("").concat(" id") : "";
            if (this.loggingId == null) {
                concat = String.valueOf(concat).concat(" loggingId");
            }
            if (this.titleString == null) {
                concat = String.valueOf(concat).concat(" titleString");
            }
            if (this.contentString == null) {
                concat = String.valueOf(concat).concat(" contentString");
            }
            if (this.dismissString == null) {
                concat = String.valueOf(concat).concat(" dismissString");
            }
            if (this.shouldOverrideFrequencyCap == null) {
                concat = String.valueOf(concat).concat(" shouldOverrideFrequencyCap");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_LocalMessage(this.id, this.loggingId, this.titleString, this.contentString, this.dismissString, this.shouldOverrideFrequencyCap.booleanValue(), this.actionString, this.dismissAction, this.action, this.actionButtonLoggingId);
        }
    }
}
