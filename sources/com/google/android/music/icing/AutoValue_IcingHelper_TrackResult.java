package com.google.android.music.icing;

import com.google.android.music.icing.IcingHelper;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_IcingHelper_TrackResult extends IcingHelper.TrackResult {
    private final long albumId;
    private final boolean hasRemote;
    private final long id;
    private final long songId;
    private final String title;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_IcingHelper_TrackResult(long id, boolean hasRemote, String title, long albumId, long songId) {
        this.id = id;
        this.hasRemote = hasRemote;
        if (title == null) {
            throw new NullPointerException("Null title");
        }
        this.title = title;
        this.albumId = albumId;
        this.songId = songId;
    }

    @Override // com.google.android.music.icing.IcingHelper.TrackResult
    public long getId() {
        return this.id;
    }

    @Override // com.google.android.music.icing.IcingHelper.TrackResult
    public boolean getHasRemote() {
        return this.hasRemote;
    }

    @Override // com.google.android.music.icing.IcingHelper.TrackResult
    public String getTitle() {
        return this.title;
    }

    @Override // com.google.android.music.icing.IcingHelper.TrackResult
    public long getAlbumId() {
        return this.albumId;
    }

    @Override // com.google.android.music.icing.IcingHelper.TrackResult
    public long getSongId() {
        return this.songId;
    }

    public String toString() {
        long j = this.id;
        boolean z = this.hasRemote;
        String str = this.title;
        long j2 = this.albumId;
        long j3 = this.songId;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 120);
        sb.append("TrackResult{id=");
        sb.append(j);
        sb.append(", hasRemote=");
        sb.append(z);
        sb.append(", title=");
        sb.append(str);
        sb.append(", albumId=");
        sb.append(j2);
        sb.append(", songId=");
        sb.append(j3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IcingHelper.TrackResult) {
            IcingHelper.TrackResult trackResult = (IcingHelper.TrackResult) o;
            return this.id == trackResult.getId() && this.hasRemote == trackResult.getHasRemote() && this.title.equals(trackResult.getTitle()) && this.albumId == trackResult.getAlbumId() && this.songId == trackResult.getSongId();
        }
        return false;
    }

    public int hashCode() {
        long j = this.id;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        int i2 = this.hasRemote ? 1231 : 1237;
        long j2 = this.albumId;
        long j3 = this.songId;
        return ((int) (j3 ^ (j3 >>> 32))) ^ ((((((i ^ i2) * 1000003) ^ this.title.hashCode()) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }
}
