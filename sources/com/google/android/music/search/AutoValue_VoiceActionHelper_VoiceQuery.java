package com.google.android.music.search;

import android.os.Bundle;
import com.google.android.music.search.VoiceActionHelper;

/* loaded from: classes2.dex */
final class AutoValue_VoiceActionHelper_VoiceQuery extends VoiceActionHelper.VoiceQuery {
    private final Bundle extras;
    private final Integer mode;
    private final VoiceQueryNavigation navigation;
    private final String query;
    private final VoiceActionHelper.SearchCallback searchCallback;

    private AutoValue_VoiceActionHelper_VoiceQuery(String query, Bundle extras, Integer mode, VoiceActionHelper.SearchCallback searchCallback, VoiceQueryNavigation navigation) {
        this.query = query;
        this.extras = extras;
        this.mode = mode;
        this.searchCallback = searchCallback;
        this.navigation = navigation;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery
    public String query() {
        return this.query;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery
    public Bundle extras() {
        return this.extras;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery
    public Integer mode() {
        return this.mode;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery
    public VoiceActionHelper.SearchCallback searchCallback() {
        return this.searchCallback;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery
    public VoiceQueryNavigation navigation() {
        return this.navigation;
    }

    public String toString() {
        String str = this.query;
        String valueOf = String.valueOf(this.extras);
        String valueOf2 = String.valueOf(this.mode);
        String valueOf3 = String.valueOf(this.searchCallback);
        String valueOf4 = String.valueOf(this.navigation);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 64 + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
        sb.append("VoiceQuery{query=");
        sb.append(str);
        sb.append(", extras=");
        sb.append(valueOf);
        sb.append(", mode=");
        sb.append(valueOf2);
        sb.append(", searchCallback=");
        sb.append(valueOf3);
        sb.append(", navigation=");
        sb.append(valueOf4);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        Bundle bundle;
        if (o == this) {
            return true;
        }
        if (o instanceof VoiceActionHelper.VoiceQuery) {
            VoiceActionHelper.VoiceQuery voiceQuery = (VoiceActionHelper.VoiceQuery) o;
            if (this.query.equals(voiceQuery.query()) && ((bundle = this.extras) != null ? bundle.equals(voiceQuery.extras()) : voiceQuery.extras() == null) && this.mode.equals(voiceQuery.mode()) && this.searchCallback.equals(voiceQuery.searchCallback())) {
                VoiceQueryNavigation voiceQueryNavigation = this.navigation;
                if (voiceQueryNavigation == null) {
                    if (voiceQuery.navigation() == null) {
                        return true;
                    }
                } else if (voiceQueryNavigation.equals(voiceQuery.navigation())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.query.hashCode() ^ 1000003) * 1000003;
        Bundle bundle = this.extras;
        int hashCode2 = (((((hashCode ^ (bundle == null ? 0 : bundle.hashCode())) * 1000003) ^ this.mode.hashCode()) * 1000003) ^ this.searchCallback.hashCode()) * 1000003;
        VoiceQueryNavigation voiceQueryNavigation = this.navigation;
        return hashCode2 ^ (voiceQueryNavigation != null ? voiceQueryNavigation.hashCode() : 0);
    }

    /* loaded from: classes2.dex */
    static final class Builder extends VoiceActionHelper.VoiceQuery.Builder {
        private Bundle extras;
        private Integer mode;
        private VoiceQueryNavigation navigation;
        private String query;
        private VoiceActionHelper.SearchCallback searchCallback;

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery.Builder
        public VoiceActionHelper.VoiceQuery.Builder query(String query) {
            if (query == null) {
                throw new NullPointerException("Null query");
            }
            this.query = query;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery.Builder
        public VoiceActionHelper.VoiceQuery.Builder extras(Bundle extras) {
            this.extras = extras;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery.Builder
        public VoiceActionHelper.VoiceQuery.Builder mode(Integer mode) {
            if (mode == null) {
                throw new NullPointerException("Null mode");
            }
            this.mode = mode;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery.Builder
        public VoiceActionHelper.VoiceQuery.Builder searchCallback(VoiceActionHelper.SearchCallback searchCallback) {
            if (searchCallback == null) {
                throw new NullPointerException("Null searchCallback");
            }
            this.searchCallback = searchCallback;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery.Builder
        public VoiceActionHelper.VoiceQuery.Builder navigation(VoiceQueryNavigation navigation) {
            this.navigation = navigation;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceQuery.Builder
        public VoiceActionHelper.VoiceQuery build() {
            String concat = this.query == null ? String.valueOf("").concat(" query") : "";
            if (this.mode == null) {
                concat = String.valueOf(concat).concat(" mode");
            }
            if (this.searchCallback == null) {
                concat = String.valueOf(concat).concat(" searchCallback");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_VoiceActionHelper_VoiceQuery(this.query, this.extras, this.mode, this.searchCallback, this.navigation);
        }
    }
}
