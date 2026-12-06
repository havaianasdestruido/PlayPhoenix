package com.google.android.music.deeplink;

import android.content.Context;
import com.google.android.music.deeplink.UrlPlayAction;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.preferences.MusicPreferences;

/* loaded from: classes.dex */
final class AutoValue_UrlPlayAction_Input extends UrlPlayAction.Input {
    private final Context context;
    private final MusicPreferences musicPreferences;
    private final OpenMetajamItemCallback openMetajamItemCallback;
    private final boolean playWhenReady;

    private AutoValue_UrlPlayAction_Input(Context context, MusicPreferences musicPreferences, OpenMetajamItemCallback openMetajamItemCallback, boolean playWhenReady) {
        this.context = context;
        this.musicPreferences = musicPreferences;
        this.openMetajamItemCallback = openMetajamItemCallback;
        this.playWhenReady = playWhenReady;
    }

    @Override // com.google.android.music.deeplink.UrlPlayAction.Input
    public Context getContext() {
        return this.context;
    }

    @Override // com.google.android.music.deeplink.UrlPlayAction.Input
    public MusicPreferences getMusicPreferences() {
        return this.musicPreferences;
    }

    @Override // com.google.android.music.deeplink.UrlPlayAction.Input
    public OpenMetajamItemCallback getOpenMetajamItemCallback() {
        return this.openMetajamItemCallback;
    }

    @Override // com.google.android.music.deeplink.UrlPlayAction.Input
    public boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    public String toString() {
        String valueOf = String.valueOf(this.context);
        String valueOf2 = String.valueOf(this.musicPreferences);
        String valueOf3 = String.valueOf(this.openMetajamItemCallback);
        boolean z = this.playWhenReady;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("Input{context=");
        sb.append(valueOf);
        sb.append(", musicPreferences=");
        sb.append(valueOf2);
        sb.append(", openMetajamItemCallback=");
        sb.append(valueOf3);
        sb.append(", playWhenReady=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof UrlPlayAction.Input) {
            UrlPlayAction.Input input = (UrlPlayAction.Input) o;
            return this.context.equals(input.getContext()) && this.musicPreferences.equals(input.getMusicPreferences()) && this.openMetajamItemCallback.equals(input.getOpenMetajamItemCallback()) && this.playWhenReady == input.getPlayWhenReady();
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.context.hashCode() ^ 1000003) * 1000003) ^ this.musicPreferences.hashCode()) * 1000003) ^ this.openMetajamItemCallback.hashCode()) * 1000003) ^ (this.playWhenReady ? 1231 : 1237);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Builder extends UrlPlayAction.Input.Builder {
        private Context context;
        private MusicPreferences musicPreferences;
        private OpenMetajamItemCallback openMetajamItemCallback;
        private Boolean playWhenReady;

        @Override // com.google.android.music.deeplink.UrlPlayAction.Input.Builder
        public UrlPlayAction.Input.Builder setContext(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.google.android.music.deeplink.UrlPlayAction.Input.Builder
        public UrlPlayAction.Input.Builder setMusicPreferences(MusicPreferences musicPreferences) {
            if (musicPreferences == null) {
                throw new NullPointerException("Null musicPreferences");
            }
            this.musicPreferences = musicPreferences;
            return this;
        }

        @Override // com.google.android.music.deeplink.UrlPlayAction.Input.Builder
        public UrlPlayAction.Input.Builder setOpenMetajamItemCallback(OpenMetajamItemCallback openMetajamItemCallback) {
            if (openMetajamItemCallback == null) {
                throw new NullPointerException("Null openMetajamItemCallback");
            }
            this.openMetajamItemCallback = openMetajamItemCallback;
            return this;
        }

        @Override // com.google.android.music.deeplink.UrlPlayAction.Input.Builder
        public UrlPlayAction.Input.Builder setPlayWhenReady(boolean playWhenReady) {
            this.playWhenReady = Boolean.valueOf(playWhenReady);
            return this;
        }

        @Override // com.google.android.music.deeplink.UrlPlayAction.Input.Builder
        public UrlPlayAction.Input build() {
            String concat = this.context == null ? String.valueOf("").concat(" context") : "";
            if (this.musicPreferences == null) {
                concat = String.valueOf(concat).concat(" musicPreferences");
            }
            if (this.openMetajamItemCallback == null) {
                concat = String.valueOf(concat).concat(" openMetajamItemCallback");
            }
            if (this.playWhenReady == null) {
                concat = String.valueOf(concat).concat(" playWhenReady");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_UrlPlayAction_Input(this.context, this.musicPreferences, this.openMetajamItemCallback, this.playWhenReady.booleanValue());
        }
    }
}
