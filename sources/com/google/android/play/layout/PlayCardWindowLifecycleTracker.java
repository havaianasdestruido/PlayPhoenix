package com.google.android.play.layout;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class PlayCardWindowLifecycleTracker {
    private static PlayCardWindowLifecycleTracker INSTANCE = new PlayCardWindowLifecycleTracker();
    private List<CardLifecycleListener> mListenerList = new ArrayList();

    /* loaded from: classes.dex */
    public interface CardLifecycleListener {
        void onCardAttachedToWindow(PlayCardViewBase playCardViewBase);

        void onCardDetachedFromWindow(PlayCardViewBase playCardViewBase);
    }

    private PlayCardWindowLifecycleTracker() {
    }

    public static PlayCardWindowLifecycleTracker getInstance() {
        return INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void cardAttachedToWindow(PlayCardViewBase playCardViewBase) {
        int size = this.mListenerList.size();
        while (true) {
            size--;
            if (size >= 0) {
                this.mListenerList.get(size).onCardAttachedToWindow(playCardViewBase);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void cardDetachedFromWindow(PlayCardViewBase playCardViewBase) {
        int size = this.mListenerList.size();
        while (true) {
            size--;
            if (size >= 0) {
                this.mListenerList.get(size).onCardDetachedFromWindow(playCardViewBase);
            }
        }
    }
}
