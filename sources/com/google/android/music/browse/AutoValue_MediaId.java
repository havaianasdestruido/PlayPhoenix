package com.google.android.music.browse;

import android.net.Uri;

/* loaded from: classes.dex */
final class AutoValue_MediaId extends MediaId {
    private final Uri albumsUri;
    private final String extData;
    private final String extId;
    private final long localId;
    private final String metajamId;
    private final String name;
    private final int queuePosition;
    private final Uri tracksUri;
    private final int type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_MediaId(int type, long localId, int queuePosition, String name, String metajamId, String extId, String extData, Uri tracksUri, Uri albumsUri) {
        this.type = type;
        this.localId = localId;
        this.queuePosition = queuePosition;
        this.name = name;
        this.metajamId = metajamId;
        this.extId = extId;
        this.extData = extData;
        this.tracksUri = tracksUri;
        this.albumsUri = albumsUri;
    }

    @Override // com.google.android.music.browse.MediaId
    public int getType() {
        return this.type;
    }

    @Override // com.google.android.music.browse.MediaId
    public long getLocalId() {
        return this.localId;
    }

    @Override // com.google.android.music.browse.MediaId
    public int getQueuePosition() {
        return this.queuePosition;
    }

    @Override // com.google.android.music.browse.MediaId
    public String getName() {
        return this.name;
    }

    @Override // com.google.android.music.browse.MediaId
    public String getMetajamId() {
        return this.metajamId;
    }

    @Override // com.google.android.music.browse.MediaId
    public String getExtId() {
        return this.extId;
    }

    @Override // com.google.android.music.browse.MediaId
    public String getExtData() {
        return this.extData;
    }

    @Override // com.google.android.music.browse.MediaId
    public Uri getTracksUri() {
        return this.tracksUri;
    }

    @Override // com.google.android.music.browse.MediaId
    public Uri getAlbumsUri() {
        return this.albumsUri;
    }

    public String toString() {
        int i = this.type;
        long j = this.localId;
        int i2 = this.queuePosition;
        String str = this.name;
        String str2 = this.metajamId;
        String str3 = this.extId;
        String str4 = this.extData;
        String valueOf = String.valueOf(this.tracksUri);
        String valueOf2 = String.valueOf(this.albumsUri);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 143 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length());
        sb.append("MediaId{type=");
        sb.append(i);
        sb.append(", localId=");
        sb.append(j);
        sb.append(", queuePosition=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", metajamId=");
        sb.append(str2);
        sb.append(", extId=");
        sb.append(str3);
        sb.append(", extData=");
        sb.append(str4);
        sb.append(", tracksUri=");
        sb.append(valueOf);
        sb.append(", albumsUri=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        if (o == this) {
            return true;
        }
        if (o instanceof MediaId) {
            MediaId mediaId = (MediaId) o;
            if (this.type == mediaId.getType() && this.localId == mediaId.getLocalId() && this.queuePosition == mediaId.getQueuePosition() && ((str = this.name) != null ? str.equals(mediaId.getName()) : mediaId.getName() == null) && ((str2 = this.metajamId) != null ? str2.equals(mediaId.getMetajamId()) : mediaId.getMetajamId() == null) && ((str3 = this.extId) != null ? str3.equals(mediaId.getExtId()) : mediaId.getExtId() == null) && ((str4 = this.extData) != null ? str4.equals(mediaId.getExtData()) : mediaId.getExtData() == null) && ((uri = this.tracksUri) != null ? uri.equals(mediaId.getTracksUri()) : mediaId.getTracksUri() == null)) {
                Uri uri2 = this.albumsUri;
                if (uri2 == null) {
                    if (mediaId.getAlbumsUri() == null) {
                        return true;
                    }
                } else if (uri2.equals(mediaId.getAlbumsUri())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.localId;
        int i = (((((this.type ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.queuePosition) * 1000003;
        String str = this.name;
        int hashCode = (i ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.metajamId;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.extId;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.extData;
        int hashCode4 = (hashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        Uri uri = this.tracksUri;
        int hashCode5 = (hashCode4 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        Uri uri2 = this.albumsUri;
        return hashCode5 ^ (uri2 != null ? uri2.hashCode() : 0);
    }
}
