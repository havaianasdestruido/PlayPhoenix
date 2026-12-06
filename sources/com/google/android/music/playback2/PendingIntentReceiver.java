package com.google.android.music.playback2;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class PendingIntentReceiver extends LifecycleLoggedBroadcastReceiver {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        char c;
        super.onReceive(context, intent);
        Log.i("PendingIntentReceiver", String.format("onReceive intent=%s extras=%s", intent, DebugUtils.bundleToString(intent.getExtras())));
        String action = intent.getAction();
        switch (action.hashCode()) {
            case -1528036161:
                if (action.equals("com.android.music.musicservicecommand.previous")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -798643956:
                if (action.equals("com.android.music.musicservicecommand.relativeseek")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -267913029:
                if (action.equals("com.android.music.musicservicecommand.next")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -267674830:
                if (action.equals("com.android.music.musicservicecommand.veto")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 371525746:
                if (action.equals("com.google.android.music.musicservicecommand.ratingbutton")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1008689242:
                if (action.equals("com.android.music.musicservicecommand.togglepause")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            PlaybackClient.getInstance(context).togglePlayPause();
        } else if (c != 1) {
            if (c == 2) {
                PlaybackClient.getInstance(context).next();
            } else if (c == 3) {
                PlaybackClient.getInstance(context).relativeSeek(intent.getLongExtra("seekMillis", 0L));
            } else if (c == 4) {
                PlaybackClient.getInstance(context).setRating(intent.getIntExtra("rating", 0));
            } else if (c == 5) {
                PlaybackClient.getInstance(context).dismissNotification();
            } else {
                String updatePlaybackState = PlaybackClient.getInstance(context).updatePlaybackState(intent);
                if (updatePlaybackState != null) {
                    setResultData(updatePlaybackState);
                }
            }
        } else {
            PlaybackClient.getInstance(context).previous();
        }
    }
}
