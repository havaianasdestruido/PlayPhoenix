package com.google.android.music.browse;

import com.google.android.music.browse.MediaIdUtil;
import com.google.android.music.document.Document;

/* loaded from: classes.dex */
final class AutoValue_MediaIdUtil_RecentMediaItem extends MediaIdUtil.RecentMediaItem {
    private final String artUri;
    private final Document document;
    private final MediaId mediaId;
    private final int mediaType;
    private final String name;
    private final String subtitle;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_MediaIdUtil_RecentMediaItem(MediaId mediaId, Document document, String name, String subtitle, String artUri, int mediaType) {
        if (mediaId == null) {
            throw new NullPointerException("Null mediaId");
        }
        this.mediaId = mediaId;
        if (document == null) {
            throw new NullPointerException("Null document");
        }
        this.document = document;
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        if (subtitle == null) {
            throw new NullPointerException("Null subtitle");
        }
        this.subtitle = subtitle;
        this.artUri = artUri;
        this.mediaType = mediaType;
    }

    @Override // com.google.android.music.browse.MediaIdUtil.RecentMediaItem
    public MediaId mediaId() {
        return this.mediaId;
    }

    @Override // com.google.android.music.browse.MediaIdUtil.RecentMediaItem
    public Document document() {
        return this.document;
    }

    @Override // com.google.android.music.browse.MediaIdUtil.RecentMediaItem
    public String name() {
        return this.name;
    }

    @Override // com.google.android.music.browse.MediaIdUtil.RecentMediaItem
    public String subtitle() {
        return this.subtitle;
    }

    @Override // com.google.android.music.browse.MediaIdUtil.RecentMediaItem
    public String artUri() {
        return this.artUri;
    }

    @Override // com.google.android.music.browse.MediaIdUtil.RecentMediaItem
    public int mediaType() {
        return this.mediaType;
    }

    public String toString() {
        String valueOf = String.valueOf(this.mediaId);
        String valueOf2 = String.valueOf(this.document);
        String str = this.name;
        String str2 = this.subtitle;
        String str3 = this.artUri;
        int i = this.mediaType;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 86 + String.valueOf(valueOf2).length() + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("RecentMediaItem{mediaId=");
        sb.append(valueOf);
        sb.append(", document=");
        sb.append(valueOf2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", artUri=");
        sb.append(str3);
        sb.append(", mediaType=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        if (o == this) {
            return true;
        }
        if (o instanceof MediaIdUtil.RecentMediaItem) {
            MediaIdUtil.RecentMediaItem recentMediaItem = (MediaIdUtil.RecentMediaItem) o;
            return this.mediaId.equals(recentMediaItem.mediaId()) && this.document.equals(recentMediaItem.document()) && this.name.equals(recentMediaItem.name()) && this.subtitle.equals(recentMediaItem.subtitle()) && ((str = this.artUri) != null ? str.equals(recentMediaItem.artUri()) : recentMediaItem.artUri() == null) && this.mediaType == recentMediaItem.mediaType();
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((this.mediaId.hashCode() ^ 1000003) * 1000003) ^ this.document.hashCode()) * 1000003) ^ this.name.hashCode()) * 1000003) ^ this.subtitle.hashCode()) * 1000003;
        String str = this.artUri;
        return ((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.mediaType;
    }
}
