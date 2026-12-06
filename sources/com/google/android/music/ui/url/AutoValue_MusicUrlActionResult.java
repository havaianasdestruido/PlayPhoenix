package com.google.android.music.ui.url;

/* loaded from: classes2.dex */
final class AutoValue_MusicUrlActionResult extends MusicUrlActionResult {
    private final boolean mustKeepActivityOpenForBackgroundWork;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_MusicUrlActionResult(boolean mustKeepActivityOpenForBackgroundWork) {
        this.mustKeepActivityOpenForBackgroundWork = mustKeepActivityOpenForBackgroundWork;
    }

    @Override // com.google.android.music.ui.url.MusicUrlActionResult
    public boolean mustKeepActivityOpenForBackgroundWork() {
        return this.mustKeepActivityOpenForBackgroundWork;
    }

    public String toString() {
        boolean z = this.mustKeepActivityOpenForBackgroundWork;
        StringBuilder sb = new StringBuilder(65);
        sb.append("MusicUrlActionResult{mustKeepActivityOpenForBackgroundWork=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        return (o instanceof MusicUrlActionResult) && this.mustKeepActivityOpenForBackgroundWork == ((MusicUrlActionResult) o).mustKeepActivityOpenForBackgroundWork();
    }

    public int hashCode() {
        return (this.mustKeepActivityOpenForBackgroundWork ? 1231 : 1237) ^ 1000003;
    }
}
