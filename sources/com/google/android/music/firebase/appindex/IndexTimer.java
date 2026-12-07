package com.google.android.music.firebase.appindex;

import android.os.Handler;
import android.os.Message;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class IndexTimer {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DEEPLINK);
    private final Handler handler;
    private final long timeout;

    public IndexTimer(Handler handler, long timeout) {
        this.handler = new Handler(handler.getLooper(), new Handler.Callback() { // from class: com.google.android.music.firebase.appindex.IndexTimer$$Lambda$0
            private final IndexTimer arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = IndexTimer.this;
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                return this.arg$1.bridge$lambda$0$IndexTimer(message);
            }
        });
        this.timeout = timeout;
    }

    public synchronized void start(Runnable timerCallback) {
        if (!this.handler.hasMessages(1)) {
            logv("Timer started");
            this.handler.sendMessageDelayed(Message.obtain(this.handler, 1, timerCallback), this.timeout);
        }
    }

    public void stop() {
        this.handler.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleMessage */
    public boolean bridge$lambda$0$IndexTimer(Message msg) {
        if (msg.what == 1) {
            ((Runnable) msg.obj).run();
        }
        logv("Time's up.");
        return true;
    }

    private static void logv(String msg) {
        if (LOGV) {
            Log.d("IndexTimer", msg);
        }
    }
}
