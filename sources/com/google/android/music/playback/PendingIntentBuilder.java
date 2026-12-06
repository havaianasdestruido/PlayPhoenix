package com.google.android.music.playback;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.music.playback2.MusicPlaybackService;

/* loaded from: classes2.dex */
public class PendingIntentBuilder {
    public static PendingIntent getPausePendingIntent(final Context context, int flags) {
        Bundle bundle = new Bundle();
        bundle.putString("device", "any");
        return getPendingIntent(context, "com.android.music.musicservicecommand.pause", flags, bundle);
    }

    private static PendingIntent getPendingIntent(Context context, String action, int flags, Bundle extras) {
        Intent intent = getIntent(context, action);
        if (extras != null) {
            intent.putExtras(extras);
        }
        return PendingIntent.getService(context, 0, intent, flags);
    }

    private static Intent getIntent(Context context, String action) {
        Intent intent = new Intent(action);
        intent.setClass(context, MusicPlaybackService.class);
        return intent;
    }
}
