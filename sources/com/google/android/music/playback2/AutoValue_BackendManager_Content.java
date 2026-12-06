package com.google.android.music.playback2;

import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.playback2.BackendManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_BackendManager_Content extends BackendManager.Content {
    private final ContentIdentifier contentId;
    private final boolean isContentProtected;
    private final int localCopyType;
    private final boolean shouldStream;
    private final int status;
    private final String url;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_BackendManager_Content(ContentIdentifier contentId, String url, boolean shouldStream, int localCopyType, boolean isContentProtected, int status) {
        if (contentId == null) {
            throw new NullPointerException("Null contentId");
        }
        this.contentId = contentId;
        this.url = url;
        this.shouldStream = shouldStream;
        this.localCopyType = localCopyType;
        this.isContentProtected = isContentProtected;
        this.status = status;
    }

    @Override // com.google.android.music.playback2.BackendManager.Content
    public ContentIdentifier contentId() {
        return this.contentId;
    }

    @Override // com.google.android.music.playback2.BackendManager.Content
    public String url() {
        return this.url;
    }

    @Override // com.google.android.music.playback2.BackendManager.Content
    public boolean shouldStream() {
        return this.shouldStream;
    }

    @Override // com.google.android.music.playback2.BackendManager.Content
    public int localCopyType() {
        return this.localCopyType;
    }

    @Override // com.google.android.music.playback2.BackendManager.Content
    public boolean isContentProtected() {
        return this.isContentProtected;
    }

    @Override // com.google.android.music.playback2.BackendManager.Content
    public int status() {
        return this.status;
    }

    public String toString() {
        String valueOf = String.valueOf(this.contentId);
        String str = this.url;
        boolean z = this.shouldStream;
        int i = this.localCopyType;
        boolean z2 = this.isContentProtected;
        int i2 = this.status;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 118 + String.valueOf(str).length());
        sb.append("Content{contentId=");
        sb.append(valueOf);
        sb.append(", url=");
        sb.append(str);
        sb.append(", shouldStream=");
        sb.append(z);
        sb.append(", localCopyType=");
        sb.append(i);
        sb.append(", isContentProtected=");
        sb.append(z2);
        sb.append(", status=");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        if (o == this) {
            return true;
        }
        if (o instanceof BackendManager.Content) {
            BackendManager.Content content = (BackendManager.Content) o;
            return this.contentId.equals(content.contentId()) && ((str = this.url) != null ? str.equals(content.url()) : content.url() == null) && this.shouldStream == content.shouldStream() && this.localCopyType == content.localCopyType() && this.isContentProtected == content.isContentProtected() && this.status == content.status();
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.contentId.hashCode() ^ 1000003) * 1000003;
        String str = this.url;
        return ((((((((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ (this.shouldStream ? 1231 : 1237)) * 1000003) ^ this.localCopyType) * 1000003) ^ (this.isContentProtected ? 1231 : 1237)) * 1000003) ^ this.status;
    }
}
