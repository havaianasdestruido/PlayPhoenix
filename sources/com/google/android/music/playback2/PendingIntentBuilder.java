package com.google.android.music.playback2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes2.dex */
public class PendingIntentBuilder {
    public static PendingIntent getTogglePendingIntent(final Context context) {
        return getPendingIntent(context, "com.android.music.musicservicecommand.togglepause");
    }

    public static PendingIntent getPreviousPendingIntent(final Context context) {
        return getPendingIntent(context, "com.android.music.musicservicecommand.previous");
    }

    public static PendingIntent getNextPendingIntent(final Context context) {
        return getPendingIntent(context, "com.android.music.musicservicecommand.next");
    }

    public static PendingIntent getRelativeSeekIntent(final Context context, long skipMillis) {
        Intent intent = getIntent(context, "com.android.music.musicservicecommand.relativeseek");
        intent.setData(Uri.parse(Long.toString(skipMillis)));
        intent.putExtra("seekMillis", skipMillis);
        return PendingIntent.getBroadcast(context, 0, intent, 0);
    }

    public static PendingIntent getRatingButtonIntent(final Context context, final int ratingButton) {
        Intent intent = getIntent(context, "com.google.android.music.musicservicecommand.ratingbutton");
        intent.putExtra("rating", ratingButton);
        return PendingIntent.getBroadcast(context, ratingButton, intent, 0);
    }

    public static PendingIntent getNotificationVetoPendingIntent(final Context context) {
        return getPendingIntent(context, "com.android.music.musicservicecommand.veto");
    }

    private static PendingIntent getPendingIntent(Context context, String action) {
        return PendingIntent.getBroadcast(context, 0, getIntent(context, action), 0);
    }

    private static Intent getIntent(Context context, String action) {
        Intent intent = new Intent(action);
        intent.setClass(context, PendingIntentReceiver.class);
        return intent;
    }
}
