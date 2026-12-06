package com.google.android.music.ui.url;

/* loaded from: classes2.dex */
public abstract class MusicUrlActionResult {
    public abstract boolean mustKeepActivityOpenForBackgroundWork();

    public static MusicUrlActionResult newMustKeepActivityOpenForBackgroundWork() {
        return new AutoValue_MusicUrlActionResult(true);
    }

    public static MusicUrlActionResult newAllowActivityToFinish() {
        return new AutoValue_MusicUrlActionResult(false);
    }
}
