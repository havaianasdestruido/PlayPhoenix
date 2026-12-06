package com.google.android.music.ui.playback;

import android.view.KeyEvent;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.ui.BaseActivity;

/* loaded from: classes2.dex */
public class PlaybackKeyEventController {
    private final BaseActivity baseActivity;
    private final PlaybackClientInterface playbackClient;

    public PlaybackKeyEventController(BaseActivity baseActivity, PlaybackClientInterface playbackClient) {
        this.baseActivity = baseActivity;
        this.playbackClient = playbackClient;
    }

    public boolean handleDispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            return handleOnKeyDown(keyEvent);
        }
        if (keyEvent.getAction() == 1) {
            return handleOnKeyUp(keyEvent);
        }
        return false;
    }

    private boolean handleOnKeyUp(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            this.playbackClient.previous();
            return true;
        } else if (keyCode == 22) {
            this.playbackClient.next();
            return true;
        } else if (keyCode == 62) {
            this.playbackClient.togglePlayPause();
            return true;
        } else if (keyCode == 76) {
            this.baseActivity.openSearchToolbar();
            return true;
        } else {
            return false;
        }
    }

    private boolean handleOnKeyDown(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 34 && keyEvent.isCtrlPressed()) {
            this.baseActivity.openSearchToolbar();
            return true;
        }
        return false;
    }
}
