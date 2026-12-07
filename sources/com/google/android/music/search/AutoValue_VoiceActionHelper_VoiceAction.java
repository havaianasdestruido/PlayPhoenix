package com.google.android.music.search;

import android.content.Intent;
import com.google.android.music.search.VoiceActionHelper;

/* loaded from: classes2.dex */
final class AutoValue_VoiceActionHelper_VoiceAction extends VoiceActionHelper.VoiceAction {
    private final Boolean closeActivity;
    private final Intent intent;
    private final VoiceQueryNavigation navigation;

    private AutoValue_VoiceActionHelper_VoiceAction(Intent intent, Boolean closeActivity, VoiceQueryNavigation navigation) {
        this.intent = intent;
        this.closeActivity = closeActivity;
        this.navigation = navigation;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceAction
    public Intent intent() {
        return this.intent;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceAction
    public Boolean closeActivity() {
        return this.closeActivity;
    }

    @Override // com.google.android.music.search.VoiceActionHelper.VoiceAction
    public VoiceQueryNavigation navigation() {
        return this.navigation;
    }

    public String toString() {
        String valueOf = String.valueOf(this.intent);
        String valueOf2 = String.valueOf(this.closeActivity);
        String valueOf3 = String.valueOf(this.navigation);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("VoiceAction{intent=");
        sb.append(valueOf);
        sb.append(", closeActivity=");
        sb.append(valueOf2);
        sb.append(", navigation=");
        sb.append(valueOf3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof VoiceActionHelper.VoiceAction) {
            VoiceActionHelper.VoiceAction voiceAction = (VoiceActionHelper.VoiceAction) o;
            if (this.intent.equals(voiceAction.intent()) && this.closeActivity.equals(voiceAction.closeActivity())) {
                VoiceQueryNavigation voiceQueryNavigation = this.navigation;
                if (voiceQueryNavigation == null) {
                    if (voiceAction.navigation() == null) {
                        return true;
                    }
                } else if (voiceQueryNavigation.equals(voiceAction.navigation())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.intent.hashCode() ^ 1000003) * 1000003) ^ this.closeActivity.hashCode()) * 1000003;
        VoiceQueryNavigation voiceQueryNavigation = this.navigation;
        return hashCode ^ (voiceQueryNavigation == null ? 0 : voiceQueryNavigation.hashCode());
    }

    /* loaded from: classes2.dex */
    static final class Builder extends VoiceActionHelper.VoiceAction.Builder {
        private Boolean closeActivity;
        private Intent intent;
        private VoiceQueryNavigation navigation;

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceAction.Builder
        public VoiceActionHelper.VoiceAction.Builder intent(Intent intent) {
            if (intent == null) {
                throw new NullPointerException("Null intent");
            }
            this.intent = intent;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceAction.Builder
        public VoiceActionHelper.VoiceAction.Builder closeActivity(Boolean closeActivity) {
            if (closeActivity == null) {
                throw new NullPointerException("Null closeActivity");
            }
            this.closeActivity = closeActivity;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceAction.Builder
        public VoiceActionHelper.VoiceAction.Builder navigation(VoiceQueryNavigation navigation) {
            this.navigation = navigation;
            return this;
        }

        @Override // com.google.android.music.search.VoiceActionHelper.VoiceAction.Builder
        public VoiceActionHelper.VoiceAction build() {
            String concat = this.intent == null ? String.valueOf("").concat(" intent") : "";
            if (this.closeActivity == null) {
                concat = String.valueOf(concat).concat(" closeActivity");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_VoiceActionHelper_VoiceAction(this.intent, this.closeActivity, this.navigation);
        }
    }
}
