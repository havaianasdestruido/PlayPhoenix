package com.google.android.youtube.player;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class YouTubeStandalonePlayer {
    private static Intent a(Intent intent, Activity activity, String str, int i, boolean z, boolean z2) {
        YouTubeIntents.a(intent, activity).putExtra("developer_key", str).putExtra("autoplay", z).putExtra("lightbox_mode", z2).putExtra("start_time_millis", i).putExtra("window_has_status_bar", (activity.getWindow().getAttributes().flags & 1024) == 0);
        return intent;
    }

    public static Intent createVideoIntent(Activity activity, String str, String str2, int i, boolean z, boolean z2) {
        if (str2 != null) {
            if (str != null) {
                return a(new Intent("com.google.android.youtube.api.StandalonePlayerActivity.START").putExtra("video_id", str2), activity, str, i, z, z2);
            }
            throw new NullPointerException("The developerKey cannot be null");
        }
        throw new NullPointerException("The videoId cannot be null");
    }
}
