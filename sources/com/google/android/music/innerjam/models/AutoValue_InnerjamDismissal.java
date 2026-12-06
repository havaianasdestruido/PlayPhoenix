package com.google.android.music.innerjam.models;

import com.google.android.music.innerjam.models.InnerjamDismissal;
import com.google.android.music.store.InnerjamDismissalType;

/* loaded from: classes2.dex */
final class AutoValue_InnerjamDismissal extends InnerjamDismissal {
    private final String dismissalId;
    private final Long dismissalTimestamp;
    private final String dismissalToken;
    private final InnerjamDismissalType dismissalType;
    private final Long id;
    private final String logToken;

    private AutoValue_InnerjamDismissal(Long id, InnerjamDismissalType dismissalType, String dismissalId, Long dismissalTimestamp, String logToken, String dismissalToken) {
        this.id = id;
        this.dismissalType = dismissalType;
        this.dismissalId = dismissalId;
        this.dismissalTimestamp = dismissalTimestamp;
        this.logToken = logToken;
        this.dismissalToken = dismissalToken;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDismissal
    public Long id() {
        return this.id;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDismissal
    public InnerjamDismissalType dismissalType() {
        return this.dismissalType;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDismissal
    public String dismissalId() {
        return this.dismissalId;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDismissal
    public Long dismissalTimestamp() {
        return this.dismissalTimestamp;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDismissal
    public String logToken() {
        return this.logToken;
    }

    @Override // com.google.android.music.innerjam.models.InnerjamDismissal
    public String dismissalToken() {
        return this.dismissalToken;
    }

    public String toString() {
        String valueOf = String.valueOf(this.id);
        String valueOf2 = String.valueOf(this.dismissalType);
        String str = this.dismissalId;
        String valueOf3 = String.valueOf(this.dismissalTimestamp);
        String str2 = this.logToken;
        String str3 = this.dismissalToken;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 101 + String.valueOf(valueOf2).length() + String.valueOf(str).length() + String.valueOf(valueOf3).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("InnerjamDismissal{id=");
        sb.append(valueOf);
        sb.append(", dismissalType=");
        sb.append(valueOf2);
        sb.append(", dismissalId=");
        sb.append(str);
        sb.append(", dismissalTimestamp=");
        sb.append(valueOf3);
        sb.append(", logToken=");
        sb.append(str2);
        sb.append(", dismissalToken=");
        sb.append(str3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof InnerjamDismissal) {
            InnerjamDismissal innerjamDismissal = (InnerjamDismissal) o;
            Long l = this.id;
            if (l != null ? l.equals(innerjamDismissal.id()) : innerjamDismissal.id() == null) {
                if (this.dismissalType.equals(innerjamDismissal.dismissalType()) && this.dismissalId.equals(innerjamDismissal.dismissalId()) && this.dismissalTimestamp.equals(innerjamDismissal.dismissalTimestamp()) && this.logToken.equals(innerjamDismissal.logToken())) {
                    String str = this.dismissalToken;
                    if (str == null) {
                        if (innerjamDismissal.dismissalToken() == null) {
                            return true;
                        }
                    } else if (str.equals(innerjamDismissal.dismissalToken())) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        Long l = this.id;
        int hashCode = ((((((((((l == null ? 0 : l.hashCode()) ^ 1000003) * 1000003) ^ this.dismissalType.hashCode()) * 1000003) ^ this.dismissalId.hashCode()) * 1000003) ^ this.dismissalTimestamp.hashCode()) * 1000003) ^ this.logToken.hashCode()) * 1000003;
        String str = this.dismissalToken;
        return hashCode ^ (str != null ? str.hashCode() : 0);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends InnerjamDismissal.Builder {
        private String dismissalId;
        private Long dismissalTimestamp;
        private String dismissalToken;
        private InnerjamDismissalType dismissalType;
        private Long id;
        private String logToken;

        @Override // com.google.android.music.innerjam.models.InnerjamDismissal.Builder
        public InnerjamDismissal.Builder id(Long id) {
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDismissal.Builder
        public InnerjamDismissal.Builder dismissalType(InnerjamDismissalType dismissalType) {
            if (dismissalType == null) {
                throw new NullPointerException("Null dismissalType");
            }
            this.dismissalType = dismissalType;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDismissal.Builder
        public InnerjamDismissal.Builder dismissalId(String dismissalId) {
            if (dismissalId == null) {
                throw new NullPointerException("Null dismissalId");
            }
            this.dismissalId = dismissalId;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDismissal.Builder
        public InnerjamDismissal.Builder dismissalTimestamp(Long dismissalTimestamp) {
            if (dismissalTimestamp == null) {
                throw new NullPointerException("Null dismissalTimestamp");
            }
            this.dismissalTimestamp = dismissalTimestamp;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDismissal.Builder
        public InnerjamDismissal.Builder logToken(String logToken) {
            if (logToken == null) {
                throw new NullPointerException("Null logToken");
            }
            this.logToken = logToken;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDismissal.Builder
        public InnerjamDismissal.Builder dismissalToken(String dismissalToken) {
            this.dismissalToken = dismissalToken;
            return this;
        }

        @Override // com.google.android.music.innerjam.models.InnerjamDismissal.Builder
        public InnerjamDismissal build() {
            String concat = this.dismissalType == null ? String.valueOf("").concat(" dismissalType") : "";
            if (this.dismissalId == null) {
                concat = String.valueOf(concat).concat(" dismissalId");
            }
            if (this.dismissalTimestamp == null) {
                concat = String.valueOf(concat).concat(" dismissalTimestamp");
            }
            if (this.logToken == null) {
                concat = String.valueOf(concat).concat(" logToken");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_InnerjamDismissal(this.id, this.dismissalType, this.dismissalId, this.dismissalTimestamp, this.logToken, this.dismissalToken);
        }
    }
}
