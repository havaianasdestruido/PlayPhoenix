package com.google.android.music.models.innerjam.elements;

/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_StartFeedback  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_StartFeedback extends StartFeedback {
    private final String categoryTag;
    private final String defaultDescription;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_StartFeedback(String categoryTag, String defaultDescription) {
        if (categoryTag == null) {
            throw new NullPointerException("Null categoryTag");
        }
        this.categoryTag = categoryTag;
        if (defaultDescription == null) {
            throw new NullPointerException("Null defaultDescription");
        }
        this.defaultDescription = defaultDescription;
    }

    @Override // com.google.android.music.models.innerjam.elements.StartFeedback
    public String getCategoryTag() {
        return this.categoryTag;
    }

    @Override // com.google.android.music.models.innerjam.elements.StartFeedback
    public String getDefaultDescription() {
        return this.defaultDescription;
    }

    public String toString() {
        String str = this.categoryTag;
        String str2 = this.defaultDescription;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48 + String.valueOf(str2).length());
        sb.append("StartFeedback{categoryTag=");
        sb.append(str);
        sb.append(", defaultDescription=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof StartFeedback) {
            StartFeedback startFeedback = (StartFeedback) o;
            return this.categoryTag.equals(startFeedback.getCategoryTag()) && this.defaultDescription.equals(startFeedback.getDefaultDescription());
        }
        return false;
    }

    public int hashCode() {
        return ((this.categoryTag.hashCode() ^ 1000003) * 1000003) ^ this.defaultDescription.hashCode();
    }
}
