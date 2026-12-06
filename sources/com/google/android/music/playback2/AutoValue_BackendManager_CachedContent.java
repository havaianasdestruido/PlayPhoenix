package com.google.android.music.playback2;

import com.google.android.music.playback2.BackendManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_BackendManager_CachedContent extends BackendManager.CachedContent {
    private final boolean isContentProtected;
    private final boolean shouldStream;
    private final String url;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_BackendManager_CachedContent(boolean shouldStream, boolean isContentProtected, String url) {
        this.shouldStream = shouldStream;
        this.isContentProtected = isContentProtected;
        this.url = url;
    }

    @Override // com.google.android.music.playback2.BackendManager.CachedContent
    public boolean shouldStream() {
        return this.shouldStream;
    }

    @Override // com.google.android.music.playback2.BackendManager.CachedContent
    public boolean isContentProtected() {
        return this.isContentProtected;
    }

    @Override // com.google.android.music.playback2.BackendManager.CachedContent
    public String url() {
        return this.url;
    }

    public String toString() {
        boolean z = this.shouldStream;
        boolean z2 = this.isContentProtected;
        String str = this.url;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 65);
        sb.append("CachedContent{shouldStream=");
        sb.append(z);
        sb.append(", isContentProtected=");
        sb.append(z2);
        sb.append(", url=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof BackendManager.CachedContent) {
            BackendManager.CachedContent cachedContent = (BackendManager.CachedContent) o;
            if (this.shouldStream == cachedContent.shouldStream() && this.isContentProtected == cachedContent.isContentProtected()) {
                String str = this.url;
                if (str == null) {
                    if (cachedContent.url() == null) {
                        return true;
                    }
                } else if (str.equals(cachedContent.url())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i = ((((this.shouldStream ? 1231 : 1237) ^ 1000003) * 1000003) ^ (this.isContentProtected ? 1231 : 1237)) * 1000003;
        String str = this.url;
        return i ^ (str == null ? 0 : str.hashCode());
    }
}
