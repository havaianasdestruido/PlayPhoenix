package com.google.android.music.icing;

import com.google.android.music.icing.IcingHelper;

/* loaded from: classes2.dex */
final class AutoValue_IcingHelper_PlaylistResult extends IcingHelper.PlaylistResult {
    private final String artUrl;
    private final long id;
    private final String name;
    private final int type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_IcingHelper_PlaylistResult(long id, String name, int type, String artUrl) {
        this.id = id;
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        this.type = type;
        this.artUrl = artUrl;
    }

    @Override // com.google.android.music.icing.IcingHelper.PlaylistResult
    public long getId() {
        return this.id;
    }

    @Override // com.google.android.music.icing.IcingHelper.PlaylistResult
    public String getName() {
        return this.name;
    }

    @Override // com.google.android.music.icing.IcingHelper.PlaylistResult
    public int getType() {
        return this.type;
    }

    @Override // com.google.android.music.icing.IcingHelper.PlaylistResult
    public String getArtUrl() {
        return this.artUrl;
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        int i = this.type;
        String str2 = this.artUrl;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 73 + String.valueOf(str2).length());
        sb.append("PlaylistResult{id=");
        sb.append(j);
        sb.append(", name=");
        sb.append(str);
        sb.append(", type=");
        sb.append(i);
        sb.append(", artUrl=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IcingHelper.PlaylistResult) {
            IcingHelper.PlaylistResult playlistResult = (IcingHelper.PlaylistResult) o;
            if (this.id == playlistResult.getId() && this.name.equals(playlistResult.getName()) && this.type == playlistResult.getType()) {
                String str = this.artUrl;
                if (str == null) {
                    if (playlistResult.getArtUrl() == null) {
                        return true;
                    }
                } else if (str.equals(playlistResult.getArtUrl())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.id;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.name.hashCode()) * 1000003) ^ this.type) * 1000003;
        String str = this.artUrl;
        return (str == null ? 0 : str.hashCode()) ^ hashCode;
    }
}
