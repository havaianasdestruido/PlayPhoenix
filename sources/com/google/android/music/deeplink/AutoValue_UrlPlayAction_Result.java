package com.google.android.music.deeplink;

import com.google.android.music.deeplink.UrlPlayAction;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;

/* loaded from: classes.dex */
final class AutoValue_UrlPlayAction_Result extends UrlPlayAction.Result {
    private final MixDescriptor mixDescriptor;
    private final boolean playWhenReady;
    private final SongList songList;

    private AutoValue_UrlPlayAction_Result(SongList songList, MixDescriptor mixDescriptor, boolean playWhenReady) {
        this.songList = songList;
        this.mixDescriptor = mixDescriptor;
        this.playWhenReady = playWhenReady;
    }

    @Override // com.google.android.music.deeplink.UrlPlayAction.Result
    public SongList getSongList() {
        return this.songList;
    }

    @Override // com.google.android.music.deeplink.UrlPlayAction.Result
    public MixDescriptor getMixDescriptor() {
        return this.mixDescriptor;
    }

    @Override // com.google.android.music.deeplink.UrlPlayAction.Result
    public boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    public String toString() {
        String valueOf = String.valueOf(this.songList);
        String valueOf2 = String.valueOf(this.mixDescriptor);
        boolean z = this.playWhenReady;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 54 + String.valueOf(valueOf2).length());
        sb.append("Result{songList=");
        sb.append(valueOf);
        sb.append(", mixDescriptor=");
        sb.append(valueOf2);
        sb.append(", playWhenReady=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof UrlPlayAction.Result) {
            UrlPlayAction.Result result = (UrlPlayAction.Result) o;
            SongList songList = this.songList;
            if (songList != null ? songList.equals(result.getSongList()) : result.getSongList() == null) {
                MixDescriptor mixDescriptor = this.mixDescriptor;
                if (mixDescriptor != null ? mixDescriptor.equals(result.getMixDescriptor()) : result.getMixDescriptor() == null) {
                    if (this.playWhenReady == result.getPlayWhenReady()) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        SongList songList = this.songList;
        int hashCode = ((songList == null ? 0 : songList.hashCode()) ^ 1000003) * 1000003;
        MixDescriptor mixDescriptor = this.mixDescriptor;
        return ((hashCode ^ (mixDescriptor != null ? mixDescriptor.hashCode() : 0)) * 1000003) ^ (this.playWhenReady ? 1231 : 1237);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Builder extends UrlPlayAction.Result.Builder {
        private MixDescriptor mixDescriptor;
        private Boolean playWhenReady;
        private SongList songList;

        @Override // com.google.android.music.deeplink.UrlPlayAction.Result.Builder
        public UrlPlayAction.Result.Builder setSongList(SongList songList) {
            this.songList = songList;
            return this;
        }

        @Override // com.google.android.music.deeplink.UrlPlayAction.Result.Builder
        public UrlPlayAction.Result.Builder setMixDescriptor(MixDescriptor mixDescriptor) {
            this.mixDescriptor = mixDescriptor;
            return this;
        }

        @Override // com.google.android.music.deeplink.UrlPlayAction.Result.Builder
        public UrlPlayAction.Result.Builder setPlayWhenReady(boolean playWhenReady) {
            this.playWhenReady = Boolean.valueOf(playWhenReady);
            return this;
        }

        @Override // com.google.android.music.deeplink.UrlPlayAction.Result.Builder
        public UrlPlayAction.Result build() {
            String concat = this.playWhenReady == null ? String.valueOf("").concat(" playWhenReady") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_UrlPlayAction_Result(this.songList, this.mixDescriptor, this.playWhenReady.booleanValue());
        }
    }
}
